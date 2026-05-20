package com.example.frankenstein.application;

import com.example.frankenstein.controller.dto.AuthorRequest;
import com.example.frankenstein.controller.dto.AuthorResponse;
import com.example.frankenstein.controller.dto.BookResponse;
import com.example.frankenstein.model.Author;
import com.example.frankenstein.model.Book;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class AuthorMapper {

    public Author toEntity(AuthorRequest request) {
        Author author = new Author();
        author.setName(request.name());
        author.setCpf(request.cpf());
        author.setAnnualIncome(request.annualIncome());

        List<Book> books = request.books() == null ? new ArrayList<>() : request.books().stream()
            .map(bookRequest -> {
                Book book = new Book();
                book.setTitle(bookRequest.title());
                book.setAuthor(author);
                return book;
            })
            .toList();

        author.setBooks(books);
        return author;
    }

    public AuthorResponse toResponse(Author author) {
        List<BookResponse> books = author.getBooks() == null ? List.of() : author.getBooks().stream()
            .map(book -> new BookResponse(book.getId(), book.getTitle()))
            .toList();

        return new AuthorResponse(
            author.getId(),
            author.getName(),
            author.getCpf(),
            author.getAnnualIncome(),
            books
        );
    }
}
