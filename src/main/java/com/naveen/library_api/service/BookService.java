package com.naveen.library_api.service;

import com.naveen.library_api.exception.ConflictException;
import com.naveen.library_api.model.Book;
import com.naveen.library_api.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository repo;

    public Book add(Book book) {

        List<Book> existing = repo.findByIsbn(book.getIsbn());

        for (Book b : existing) {
            if (!b.getTitle().equals(book.getTitle()) ||
                    !b.getAuthor().equals(book.getAuthor())) {
                throw new ConflictException("ISBN conflict");
            }
        }

        return repo.save(book);
    }

    public List<Book> all() {
        return repo.findAll();
    }
}