package com.hostel.service;

import com.hostel.entity.Book;
import com.hostel.entity.IssuedBook;
import com.hostel.repository.BookRepository;
import com.hostel.repository.IssuedBookRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class IssuedBookService {

    private final IssuedBookRepository issuedBookRepository;
    private final BookRepository bookRepository;

    public IssuedBookService(
            IssuedBookRepository issuedBookRepository,
            BookRepository bookRepository) {

        this.issuedBookRepository = issuedBookRepository;
        this.bookRepository = bookRepository;
    }

    // ==========================
    // ISSUE BOOK
    // ==========================
    public String issueBook(Long bookId, String studentEmail) {

        Book book = bookRepository.findById(bookId)
                .orElse(null);

        if (book == null) {
            return "Book not found";
        }

        if (book.getAvailableCopies() <= 0) {
            return "Book is not available";
        }

        // Check if student already has this book
        List<IssuedBook> issuedBooks =
                issuedBookRepository
                        .findByStudentEmailAndStatus(
                                studentEmail,
                                "ISSUED"
                        );

        for (IssuedBook issuedBook : issuedBooks) {

            if (issuedBook.getBookId().equals(bookId)) {
                return "You already have this book";
            }
        }

        // Create issued book record
        IssuedBook issuedBook = new IssuedBook(
                book.getId(),
                book.getTitle(),
                studentEmail,
                LocalDate.now(),
                "ISSUED"
        );

        issuedBookRepository.save(issuedBook);

        // Decrease available copies
        book.setAvailableCopies(
                book.getAvailableCopies() - 1
        );

        bookRepository.save(book);

        return "Book issued successfully";
    }

    // ==========================
    // GET STUDENT'S BOOKS
    // ==========================
    public List<IssuedBook> getStudentIssuedBooks(
            String studentEmail) {

        return issuedBookRepository
                .findByStudentEmailAndStatus(
                        studentEmail,
                        "ISSUED"
                );
    }

    // ==========================
    // RETURN BOOK
    // ==========================
    public String returnBook(
            Long issuedBookId,
            String studentEmail) {

        IssuedBook issuedBook =
                issuedBookRepository
                        .findById(issuedBookId)
                        .orElse(null);

        if (issuedBook == null) {
            return "Issued book not found";
        }

        // Security check
        if (!issuedBook
                .getStudentEmail()
                .equals(studentEmail)) {

            return "You cannot return this book";
        }

        if (!"ISSUED".equals(issuedBook.getStatus())) {
            return "Book is already returned";
        }

        // Find original book
        Book book = bookRepository
                .findById(issuedBook.getBookId())
                .orElse(null);

        if (book != null) {

            book.setAvailableCopies(
                    book.getAvailableCopies() + 1
            );

            bookRepository.save(book);
        }

        // Update issued book
        issuedBook.setStatus("RETURNED");
        issuedBook.setReturnDate(LocalDate.now());

        issuedBookRepository.save(issuedBook);

        return "Book returned successfully";
    }
}