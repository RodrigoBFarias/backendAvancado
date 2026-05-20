package com.example.frankenstein.adapter.persistence;

import com.example.frankenstein.domain.AuthorRepositoryPort;
import com.example.frankenstein.model.Author;
import com.example.frankenstein.repository.AuthorRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JpaAuthorRepositoryAdapter implements AuthorRepositoryPort {

    private final AuthorRepository authorRepository;

    public JpaAuthorRepositoryAdapter(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    public List<Author> findAllWithBooks() {
        return authorRepository.findAllWithBooks();
    }

    @Override
    public Author save(Author author) {
        return authorRepository.save(author);
    }

    @Override
    public void deleteById(Long id) {
        authorRepository.deleteById(id);
    }

    @Override
    public long count() {
        return authorRepository.count();
    }
}
