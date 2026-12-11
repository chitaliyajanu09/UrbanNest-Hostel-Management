package com.hostel.config;

import com.hostel.entity.Book;
import com.hostel.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner loadBooks(BookRepository bookRepository) {

        return args -> {

            if (bookRepository.count() == 0) {

                bookRepository.save(
                    new Book(
                        "Java Programming",
                        "Herbert Schildt",
                        "Programming",
                        8,
                        8
                    )
                );

                bookRepository.save(
                    new Book(
                        "Python Programming",
                        "Mark Lutz",
                        "Programming",
                        5,
                        5
                    )
                );

                bookRepository.save(
                    new Book(
                        "HTML & CSS",
                        "Jon Duckett",
                        "Web Development",
                        6,
                        6
                    )
                );

                bookRepository.save(
                    new Book(
                        "Database Management",
                        "Raghu Ramakrishnan",
                        "Database",
                        4,
                        4
                    )
                );
            }
        };
    }
}