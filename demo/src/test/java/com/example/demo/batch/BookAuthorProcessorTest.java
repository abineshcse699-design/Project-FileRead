package com.example.demo.batch;

import com.example.demo.entity.BookEntity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BookAuthorProcessorTest {

    private BookAuthorProcessor processor = new BookAuthorProcessor();

    @Test
    void testAuthorProcessing() throws Exception {

        BookEntity book = new BookEntity();
        book.setAuthor("John");

        BookEntity result = processor.process(book);

        assertEquals("ByJohn", result.getAuthor());
    }
}