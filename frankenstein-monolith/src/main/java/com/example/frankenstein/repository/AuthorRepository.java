package com.example.frankenstein.repository;

import com.example.frankenstein.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author, Long> {
    @Query("select distinct author from Author author left join fetch author.books")
    List<Author> findAllWithBooks();
}
