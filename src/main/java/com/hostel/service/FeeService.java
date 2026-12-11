package com.hostel.service;

import com.hostel.entity.Fee;
import com.hostel.entity.User;
import com.hostel.repository.FeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeeService {

    private final FeeRepository feeRepository;
    private final SmsNotificationService smsNotificationService;

    public FeeService(FeeRepository feeRepository, SmsNotificationService smsNotificationService) {
        this.feeRepository = feeRepository;
        this.smsNotificationService = smsNotificationService;
    }

    public List<Fee> getAllFees() {
        return feeRepository.findAll();
    }

    public List<Fee> getUserFees(User user) {
        return feeRepository.findByUser(user);
    }

    public Fee addFee(Fee fee) {
        calculateFeeDetails(fee);
        Fee saved = feeRepository.save(fee);
        smsNotificationService.notifyStudentAndParent(saved.getUser(), "UrbanNest: A " + saved.getFeeType() + " fee has been added. Pending amount: Rs. " + saved.getPendingAmount() + ".");
        return saved;
    }

    public Fee updateFee(Fee fee) {
        calculateFeeDetails(fee);
        Fee saved = feeRepository.save(fee);
        smsNotificationService.notifyStudentAndParent(saved.getUser(), "UrbanNest: Fee update - " + saved.getFeeType() + ". Paid: Rs. " + saved.getPaidAmount() + ", pending: Rs. " + saved.getPendingAmount() + ".");
        return saved;
    }

    public void deleteFee(Long id) {
        feeRepository.deleteById(id);
    }

    public Fee getFeeById(Long id) {
        return feeRepository.findById(id).orElse(null);
    }

    private void calculateFeeDetails(Fee fee) {

        double pending = fee.getTotalAmount() - fee.getPaidAmount();

        if (pending < 0) {
            pending = 0;
        }

        fee.setPendingAmount(pending);

        if (pending == 0) {
            fee.setStatus("Paid");
        } else if (fee.getPaidAmount() > 0) {
            fee.setStatus("Partial");
        } else {
            fee.setStatus("Pending");
        }
    }
}