package com.example.frankenstein.application;

import com.example.frankenstein.controller.dto.AuthorRequest;
import com.example.frankenstein.controller.dto.AuthorResponse;
import com.example.frankenstein.domain.AuthorRepositoryPort;
import com.example.frankenstein.domain.CpfValidator;
import com.example.frankenstein.domain.IncomeTaxCalculator;
import com.example.frankenstein.model.Author;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AuthorService {

    private final AuthorRepositoryPort authorRepository;
    private final CpfValidator cpfValidator;
    private final IncomeTaxCalculator incomeTaxCalculator;
    private final AuthorMapper authorMapper;

    public AuthorService(
        AuthorRepositoryPort authorRepository,
        CpfValidator cpfValidator,
        IncomeTaxCalculator incomeTaxCalculator,
        AuthorMapper authorMapper
    ) {
        this.authorRepository = authorRepository;
        this.cpfValidator = cpfValidator;
        this.incomeTaxCalculator = incomeTaxCalculator;
        this.authorMapper = authorMapper;
    }

    @Transactional(readOnly = true)
    public List<AuthorResponse> listAll() {
        return authorRepository.findAllWithBooks().stream()
            .map(authorMapper::toResponse)
            .toList();
    }

    @Transactional
    public AuthorResponse create(AuthorRequest request) {
        cpfValidator.validate(request.cpf());

        Author author = authorMapper.toEntity(request);
        double income = request.annualIncome() == null ? 0 : request.annualIncome();
        author.setAnnualIncome(incomeTaxCalculator.calculateNetIncome(income));

        return authorMapper.toResponse(authorRepository.save(author));
    }

    @Transactional
    public void delete(Long id) {
        authorRepository.deleteById(id);
    }
}
