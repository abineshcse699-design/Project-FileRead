package com.example.demo.batch;

import com.example.demo.entity.BookEntity;
import com.example.demo.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.batch.item.Chunk;

import java.util.List;

import static org.mockito.Mockito.verify;

class BookWriterTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookWriter bookWriter;

    public BookWriterTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testWrite() throws Exception {

        BookEntity book = new BookEntity();
        book.setTitle("Java");

        Chunk<BookEntity> chunk = new Chunk<>(List.of(book));

        bookWriter.write(chunk);

        verify(bookRepository).saveAll(chunk.getItems());
    }
}