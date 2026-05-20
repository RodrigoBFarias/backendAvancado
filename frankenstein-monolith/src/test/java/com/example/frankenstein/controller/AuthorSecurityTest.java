package com.example.frankenstein.controller;

import com.example.frankenstein.model.Author;
import com.example.frankenstein.repository.AuthorRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
    "app.security.admin.username=admin",
    "app.security.admin.password=admin123",
    "app.security.jwt.secret=test-secret-with-enough-size",
    "app.security.jwt.expiration-seconds=3600"
})
@AutoConfigureMockMvc
class AuthorSecurityTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AuthorRepository authorRepository;

    @Test
    void shouldRejectDeleteWithoutJwt() throws Exception {
        mockMvc.perform(delete("/authors/1"))
            .andExpect(status().isForbidden());
    }

    @Test
    void shouldAllowDeleteForAdminJwt() throws Exception {
        Author author = new Author();
        author.setName("Autor protegido");
        author.setCpf("12345678901");
        author.setAnnualIncome(1000.0);
        Long id = authorRepository.save(author).getId();

        String token = mockMvc.perform(post("/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "username": "admin",
                      "password": "admin123"
                    }
                    """))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.token").isString())
            .andReturn()
            .getResponse()
            .getContentAsString()
            .replaceAll("^.*\"token\":\"([^\"]+)\".*$", "$1");

        mockMvc.perform(delete("/authors/" + id)
                .header("Authorization", "Bearer " + token))
            .andExpect(status().isNoContent());
    }
}
