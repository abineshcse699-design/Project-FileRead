package com.example.demo.batch;

import com.example.demo.entity.BookEntity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BookTittleProcessorTest {

    private BookTittleProcessor processor = new BookTittleProcessor();

    @Test
    void testTitleToUpperCase() throws Exception {

        BookEntity book = new BookEntity();
        book.setTitle("spring boot");

        BookEntity result = processor.process(book);

        assertEquals("SPRING BOOT", result.getTitle());
    }
}