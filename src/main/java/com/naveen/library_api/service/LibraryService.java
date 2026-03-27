package com.naveen.library_api.service;

import com.naveen.library_api.exception.ConflictException;
import com.naveen.library_api.exception.ResourceNotFoundException;
import com.naveen.library_api.model.Book;
import com.naveen.library_api.model.Borrower;
import com.naveen.library_api.repository.BookRepository;
import com.naveen.library_api.repository.BorrowerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class LibraryService {

    @Autowired
    private BookRepository bookRepo;

    @Autowired
    private BorrowerRepository borrowerRepo;

    public Book borrow(Long bookId, Long borrowerId) {

        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));

        if (book.isBorrowed()) {
            throw new ConflictException("Already borrowed");
        }

        Borrower borrower = borrowerRepo.findById(borrowerId)
                .orElseThrow(() -> new ResourceNotFoundException("Borrower not found"));

        book.setBorrowed(true);
        book.setBorrower(borrower);

        return bookRepo.save(book);
    }

    public Book returnBook(Long bookId) {

        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));

        book.setBorrowed(false);
        book.setBorrower(null);

        return bookRepo.save(book);
    }
}