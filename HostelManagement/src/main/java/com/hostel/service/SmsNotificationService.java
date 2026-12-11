package com.hostel.service;

import com.hostel.entity.ParentAccount;
import com.hostel.entity.User;
import com.hostel.repository.ParentAccountRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.LinkedHashMap;
import java.util.Map;

/** Sends MSG91 Flow template messages to numbers already stored for the student/parent. */
@Service
public class SmsNotificationService {
    private static final Logger log = LoggerFactory.getLogger(SmsNotificationService.class);
    private final ParentAccountRepository parentRepository;
    private final RestClient restClient = RestClient.create();

    @Value("${msg91.auth-key:}") private String authKey;
    @Value("${msg91.template-id:}") private String templateId;
    @Value("${msg91.enabled:false}") private boolean enabled;

    public SmsNotificationService(ParentAccountRepository parentRepository) {
        this.parentRepository = parentRepository;
    }

    public void notifyStudentAndParent(User student, String message) {
        if (student == null) return;
        send(student.getMobile(), message);
        parentRepository.findByStudentId(student.getId())
                .map(ParentAccount::getMobile)
                .ifPresent(number -> send(number, message));
    }

    public void notifyParent(User student, String message) {
        if (student == null) return;
        parentRepository.findByStudentId(student.getId())
                .map(ParentAccount::getMobile)
                .ifPresent(number -> send(number, message));
    }

    public void notifyStudent(User student, String message) {
        if (student != null) send(student.getMobile(), message);
    }

    private void send(String number, String message) {
        if (number == null || number.isBlank()) return;
        if (!enabled || authKey.isBlank() || templateId.isBlank()) {
            log.info("SMS not sent (MSG91 not configured). Recipient ending {}. Message: {}",
                    number.length() > 4 ? number.substring(number.length() - 4) : "****", message);
            return;
        }
        String mobile = number.replaceAll("[^0-9]", "");
        if (mobile.length() == 10) mobile = "91" + mobile;
        if (mobile.length() < 12 || mobile.length() > 13) {
            log.warn("Skipping SMS for invalid stored mobile number.");
            return;
        }
        try {
            Map<String, Object> recipient = new LinkedHashMap<>();
            recipient.put("mobiles", mobile);
            recipient.put("var1", message);
            Map<String, Object> body = new LinkedHashMap<>();
            body.put("template_id", templateId);
            body.put("recipients", new Object[]{recipient});
            restClient.post()
                    .uri("https://control.msg91.com/api/v5/flow/")
                    .header(HttpHeaders.AUTHORIZATION, authKey)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(body)
                    .retrieve()
                    .toBodilessEntity();
            log.info("MSG91 SMS request accepted for number ending {}", mobile.substring(mobile.length() - 4));
        } catch (Exception ex) {
            // SMS failures must not roll back the hostel operation.
            log.error("MSG91 SMS request failed: {}", ex.getMessage());
        }
    }
}
