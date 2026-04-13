package com.bookstore.bookstore;

import com.bookstore.bookstore.entity.MyBookList;
import com.bookstore.bookstore.repository.MyBookRepository;
import com.bookstore.bookstore.service.MyBookService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MyBookServiceTest {

    @Mock
    MyBookRepository myBookRepository;

    @InjectMocks
    MyBookService myBookService;

    public MyBookServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllBooks() {
        Mockito.when(myBookRepository.findAll())
                .thenReturn(Arrays.asList(new MyBookList(), new MyBookList()));

        assertEquals(2, myBookService.getAllBook().size());
    }

    @Test
    void testSaveMyBooks() {
        MyBookList book = new MyBookList();
        myBookService.saveMyBooks(book);

        Mockito.verify(myBookRepository).save(book);
    }

    @Test
    void testDeleteById() {
        myBookService.deleteById(1);

        Mockito.verify(myBookRepository).deleteById(1);
    }
}