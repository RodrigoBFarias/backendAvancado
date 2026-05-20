package com.example.frankenstein.repository;

import com.example.frankenstein.model.Author;
import com.example.frankenstein.model.Book;
import jakarta.persistence.EntityManagerFactory;
import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest(properties = "spring.jpa.properties.hibernate.generate_statistics=true")
class AuthorRepositoryTest {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private EntityManagerFactory entityManagerFactory;

    @Test
    void shouldFetchAuthorsAndBooksWithSingleQuery() {
        createAuthor("Autor 1", "11111111111", "Livro 1", "Livro 2");
        createAuthor("Autor 2", "22222222222", "Livro 3");
        entityManager.flush();
        entityManager.clear();

        Statistics statistics = entityManagerFactory.unwrap(SessionFactory.class).getStatistics();
        statistics.clear();

        List<Author> authors = authorRepository.findAllWithBooks();
        authors.forEach(author -> assertThat(author.getBooks()).isNotEmpty());

        assertThat(authors).hasSize(2);
        assertThat(statistics.getPrepareStatementCount()).isEqualTo(1);
    }

    private void createAuthor(String name, String cpf, String... bookTitles) {
        Author author = new Author();
        author.setName(name);
        author.setCpf(cpf);
        author.setAnnualIncome(1000.0);
        author.setBooks(List.of());

        List<Book> books = List.of(bookTitles).stream()
            .map(title -> {
                Book book = new Book();
                book.setTitle(title);
                book.setAuthor(author);
                return book;
            })
            .toList();

        author.setBooks(books);
        entityManager.persist(author);
    }
}
