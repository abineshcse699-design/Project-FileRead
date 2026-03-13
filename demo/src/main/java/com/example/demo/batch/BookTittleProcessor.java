package com.example.demo.batch;

import com.example.demo.entity.BookEntity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.item.ItemProcessor;


@Slf4j
public class BookTittleProcessor implements ItemProcessor<BookEntity,BookEntity> {


    @Override
    public BookEntity process(BookEntity item) throws Exception {
        log.info("processing tittle for {}",item);
        item.setTitle(item.getTitle().toUpperCase());
        return item;
    }
}
