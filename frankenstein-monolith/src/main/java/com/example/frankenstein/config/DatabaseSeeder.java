package com.example.frankenstein.config;

import com.example.frankenstein.domain.AuthorRepositoryPort;
import com.example.frankenstein.model.Author;
import com.example.frankenstein.model.Book;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class DatabaseSeeder {

    @Bean
    CommandLineRunner seedAuthors(AuthorRepositoryPort authorRepository) {
        return args -> {
            if (authorRepository.count() > 0) {
                return;
            }

            for (int index = 1; index <= 50; index++) {
                Author author = new Author();
                author.setName("Autor " + index);
                author.setCpf(String.format("%011d", index));
                author.setAnnualIncome(30000.0 + index * 1000);

                List<Book> books = new ArrayList<>();
                for (int bookIndex = 1; bookIndex <= 3; bookIndex++) {
                    Book book = new Book();
                    book.setTitle("Livro " + bookIndex + " do Autor " + index);
                    book.setAuthor(author);
                    books.add(book);
                }

                author.setBooks(books);
                authorRepository.save(author);
            }
        };
    }
}
