package com.example.demo.controller;

import com.example.demo.entity.BookEntity;
import com.example.demo.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookController.class)
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookRepository bookRepository;

    @Test
    void testGetAllBooks() throws Exception {

        // Mock data
        BookEntity book1 = new BookEntity();
        book1.setId(1L);
        book1.setTitle("Spring Boot");

        BookEntity book2 = new BookEntity();
        book2.setId(2L);
        book2.setTitle("Java");

        List<BookEntity> books = Arrays.asList(book1, book2);

        // Mock repository behavior
        when(bookRepository.findAll()).thenReturn(books);

        // Perform GET request
        mockMvc.perform(get("/book"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2));
    }
}