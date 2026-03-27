package com.naveen.library_api.controller;
import com.naveen.library_api.dto.BookResponseDTO;
import com.naveen.library_api.mapper.BookMapper;
import com.naveen.library_api.service.LibraryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/library")
@Tag(name = "Library", description = "Borrow/Return APIs")
public class LibraryController {

    @Autowired
    private LibraryService service;

    @Autowired
    private BookMapper mapper;

    @PostMapping("/borrow")
    @Operation(summary = "Borrow a book")
    public BookResponseDTO borrow(@RequestParam Long bookId , @RequestParam Long borrowerId) {
        return mapper.toDTO(service.borrow(bookId, borrowerId));
    }

    @PostMapping("/return")
    @Operation(summary = "Return a book")
    public BookResponseDTO returnBook(@RequestParam Long bookId) {
        return mapper.toDTO(service.returnBook(bookId));
    }
}