package com.example.demo.repository;

import com.example.demo.entity.BookEntity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository repository;

    @Test
    void testSaveBook() {

        BookEntity book = new BookEntity();
        book.setTitle("Spring");
        book.setAuthor("John");

        BookEntity saved = repository.save(book);

        assertNotNull(saved.getId());
        assertEquals("Spring", saved.getTitle());
    }
}