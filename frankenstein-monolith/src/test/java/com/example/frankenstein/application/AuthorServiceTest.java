package com.example.frankenstein.application;

import com.example.frankenstein.controller.dto.AuthorRequest;
import com.example.frankenstein.controller.dto.AuthorResponse;
import com.example.frankenstein.controller.dto.BookRequest;
import com.example.frankenstein.domain.AuthorRepositoryPort;
import com.example.frankenstein.domain.CpfValidator;
import com.example.frankenstein.domain.IncomeTaxCalculator;
import com.example.frankenstein.model.Author;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthorServiceTest {

    @Mock
    private AuthorRepositoryPort authorRepository;

    @Test
    void shouldApplyTaxRuleAndSaveAuthorThroughPort() {
        AuthorService service = new AuthorService(
            authorRepository,
            new CpfValidator(),
            new IncomeTaxCalculator(),
            new AuthorMapper()
        );

        when(authorRepository.save(any(Author.class))).thenAnswer(invocation -> invocation.getArgument(0));

        AuthorResponse response = service.create(new AuthorRequest(
            "Machado de Assis",
            "12345678901",
            60000.0,
            List.of(new BookRequest("Dom Casmurro"))
        ));

        ArgumentCaptor<Author> authorCaptor = ArgumentCaptor.forClass(Author.class);
        verify(authorRepository).save(authorCaptor.capture());

        assertThat(authorCaptor.getValue().getAnnualIncome()).isEqualTo(51000.0);
        assertThat(response.annualIncome()).isEqualTo(51000.0);
        assertThat(response.books()).hasSize(1);
    }

    @Test
    void shouldRejectInvalidCpfBeforeSaving() {
        AuthorService service = new AuthorService(
            authorRepository,
            new CpfValidator(),
            new IncomeTaxCalculator(),
            new AuthorMapper()
        );

        AuthorRequest request = new AuthorRequest("Autor", "123", 1000.0, List.of());

        assertThatThrownBy(() -> service.create(request))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("CPF invalido");
    }
}
