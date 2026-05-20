package com.example.frankenstein.domain;

import com.example.frankenstein.model.Author;

import java.util.List;

public interface AuthorRepositoryPort {
    List<Author> findAllWithBooks();

    Author save(Author author);

    void deleteById(Long id);

    long count();
}
