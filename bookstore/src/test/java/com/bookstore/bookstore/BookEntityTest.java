package com.bookstore.bookstore;

import com.bookstore.bookstore.entity.Book;
import com.bookstore.bookstore.entity.MyBookList;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BookEntityTest {

    @Test
    void testBookGettersSetters() {
        Book book = new Book();

        book.setId(1);
        book.setName("Test Book");
        book.setAuthor("Author");
        book.setPrice(100.0);

        assertEquals(1, book.getId());
        assertEquals("Test Book", book.getName());
        assertEquals("Author", book.getAuthor());
        assertEquals(100.0, book.getPrice());
    }

    @Test
    void testBookConstructor() {
        Book book = new Book(1, "Test", "Author", 200.0);

        assertEquals(1, book.getId());
        assertEquals("Test", book.getName());
        assertEquals("Author", book.getAuthor());
        assertEquals(200.0, book.getPrice());
    }

    @Test
    void testMyBookList() {
        MyBookList myBook = new MyBookList();

        myBook.setId(1);
        myBook.setName("My Book");
        myBook.setAuthor("Author");
        myBook.setPrice(150.0);

        assertEquals(1, myBook.getId());
        assertEquals("My Book", myBook.getName());
        assertEquals("Author", myBook.getAuthor());
        assertEquals(150.0, myBook.getPrice());
    }

    @Test
    void testMyBookListConstructor() {
        MyBookList myBook = new MyBookList(1, "My Book", "Author", 150.0);

        assertEquals(1, myBook.getId());
        assertEquals("My Book", myBook.getName());
        assertEquals("Author", myBook.getAuthor());
        assertEquals(150.0, myBook.getPrice());
    }
}