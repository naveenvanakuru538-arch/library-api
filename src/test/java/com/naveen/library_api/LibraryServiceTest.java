package com.naveen.library_api;

import com.naveen.library_api.exception.ConflictException;
import com.naveen.library_api.exception.ResourceNotFoundException;
import com.naveen.library_api.model.Book;
import com.naveen.library_api.model.Borrower;
import com.naveen.library_api.repository.BookRepository;
import com.naveen.library_api.repository.BorrowerRepository;
import com.naveen.library_api.service.LibraryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LibraryServiceTest {

    @Mock
    private BookRepository bookRepo;

    @Mock
    private BorrowerRepository borrowerRepo;

    @InjectMocks
    private LibraryService libraryService;

    private Book availableBook;
    private Borrower sampleBorrower;

    @BeforeEach
    void setUp() {
        sampleBorrower = new Borrower();
        sampleBorrower.setId(1L);
        sampleBorrower.setName("Naveen");

        availableBook = new Book();
        availableBook.setId(101L);
        availableBook.setTitle("Unit Testing 101");
        availableBook.setBorrowed(false);
    }

    @Test
    @DisplayName("Should successfully borrow an available book")
    void testBorrow_Success() {
        // Arrange
        when(bookRepo.findById(101L)).thenReturn(Optional.of(availableBook));
        when(borrowerRepo.findById(1L)).thenReturn(Optional.of(sampleBorrower));
        when(bookRepo.save(any(Book.class))).thenAnswer(i -> i.getArguments()[0]);

        // Act
        Book result = libraryService.borrow(101L, 1L);

        // Assert
        assertTrue(result.isBorrowed());
        assertEquals(sampleBorrower, result.getBorrower());
        verify(bookRepo, times(1)).save(availableBook);
    }

    @Test
    @DisplayName("Should throw ConflictException when book is already borrowed")
    void testBorrow_AlreadyBorrowed() {
        // Arrange
        availableBook.setBorrowed(true); // Manually set to borrowed
        when(bookRepo.findById(101L)).thenReturn(Optional.of(availableBook));

        // Act & Assert
        assertThrows(ConflictException.class, () -> libraryService.borrow(101L, 1L));
        verify(bookRepo, never()).save(any());
    }

    @Test
    @DisplayName("Should throw ResourceNotFoundException when book ID is invalid")
    void testBorrow_BookNotFound() {
        // Arrange
        when(bookRepo.findById(999L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> libraryService.borrow(999L, 1L));
    }

    @Test
    @DisplayName("Should successfully return a book")
    void testReturnBook_Success() {
        // Arrange: Book starts as borrowed
        availableBook.setBorrowed(true);
        availableBook.setBorrower(sampleBorrower);
        when(bookRepo.findById(101L)).thenReturn(Optional.of(availableBook));
        when(bookRepo.save(any(Book.class))).thenAnswer(i -> i.getArguments()[0]);

        // Act
        Book result = libraryService.returnBook(101L);

        // Assert
        assertFalse(result.isBorrowed());
        assertNull(result.getBorrower());
        verify(bookRepo, times(1)).save(availableBook);
    }
}