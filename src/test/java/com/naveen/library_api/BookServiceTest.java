package com.naveen.library_api;

import com.naveen.library_api.service.BookService;
import com.naveen.library_api.exception.ConflictException;
import com.naveen.library_api.model.Book;
import com.naveen.library_api.repository.BookRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository repo;

    @InjectMocks
    private BookService bookService;

    private Book sampleBook;

    @BeforeEach
    void setUp() {
        sampleBook = new Book();
        sampleBook.setIsbn("978-123456");
        sampleBook.setTitle("Clean Code");
        sampleBook.setAuthor("Robert Martin");
    }

    @Test
    @DisplayName("Should successfully save a book when no ISBN conflict exists")
    void testAddBook_Success() {
        // Arrange: No existing books with this ISBN
        when(repo.findByIsbn(sampleBook.getIsbn())).thenReturn(Collections.emptyList());
        when(repo.save(any(Book.class))).thenReturn(sampleBook);

        // Act
        Book savedBook = bookService.add(sampleBook);

        // Assert
        assertNotNull(savedBook);
        assertEquals("Clean Code", savedBook.getTitle());
        verify(repo, times(1)).save(sampleBook);
    }

    @Test
    @DisplayName("Should throw ConflictException when ISBN matches but Title/Author differs")
    void testAddBook_IsbnConflict() {
        // Arrange: Existing book has same ISBN but different Title
        Book existingBook = new Book();
        existingBook.setIsbn("978-123456");
        existingBook.setTitle("Different Title");
        existingBook.setAuthor("Robert Martin");

        when(repo.findByIsbn(sampleBook.getIsbn())).thenReturn(List.of(existingBook));

        // Act & Assert
        ConflictException exception = assertThrows(ConflictException.class, () -> {
            bookService.add(sampleBook);
        });

        assertEquals("ISBN conflict", exception.getMessage());
        verify(repo, never()).save(any(Book.class)); // Ensure save was NOT called
    }

    @Test
    @DisplayName("Should return list of all books")
    void testGetAllBooks() {
        // Arrange
        when(repo.findAll()).thenReturn(List.of(sampleBook));

        // Act
        List<Book> books = bookService.all();

        // Assert
        assertFalse(books.isEmpty());
        assertEquals(1, books.size());
        verify(repo, times(1)).findAll();
    }
}