package com.bookstore.bookstore;

import com.bookstore.bookstore.entity.Book;
import com.bookstore.bookstore.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Test
    void testSaveBook() {
        Book book = new Book();
        book.setName("Test Book");
        book.setAuthor("Author");
        book.setPrice(100.0);

        Book saved = bookRepository.save(book);

        assertNotNull(saved.getId());
    }
}