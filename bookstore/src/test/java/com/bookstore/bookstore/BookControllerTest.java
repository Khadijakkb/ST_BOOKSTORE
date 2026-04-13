package com.bookstore.bookstore;

import com.bookstore.bookstore.entity.Book;
import com.bookstore.bookstore.service.BookService;
import com.bookstore.bookstore.service.MyBookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookService bookService;

    @MockBean
    private MyBookService myBookService;

    @Test
    void testHomePage() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk());
    }

    @Test
    void testBookRegisterPage() throws Exception {
        mockMvc.perform(get("/book_register"))
                .andExpect(status().isOk());
    }

    @Test
    void testAvailableBooks() throws Exception {
        when(bookService.getAllBook()).thenReturn(Arrays.asList(new Book(), new Book()));

        mockMvc.perform(get("/available_books"))
                .andExpect(status().isOk());
    }

    @Test
    void testMyBooks() throws Exception {
        mockMvc.perform(get("/my_books"))
                .andExpect(status().isOk());
    }

    @Test
    void testDeleteBook() throws Exception {
        mockMvc.perform(get("/deletebook/1"))
                .andExpect(status().is3xxRedirection());
    }

    @Test
    void testEditBook() throws Exception {
        when(bookService.getBookById(1)).thenReturn(new Book());

        mockMvc.perform(get("/editBook/1"))
                .andExpect(status().isOk());
    }
}