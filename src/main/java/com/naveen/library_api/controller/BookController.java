package com.naveen.library_api.controller;

import com.naveen.library_api.dto.BookDTO;
import com.naveen.library_api.dto.BookResponseDTO;
import com.naveen.library_api.mapper.BookMapper;
import com.naveen.library_api.model.Book;

import com.naveen.library_api.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/books")
@Tag(name = "Books", description = "Book APIs")
public class BookController {

    @Autowired
    private BookService service;

    @Autowired
    private BookMapper mapper;

    @PostMapping
    @Operation(summary = "Add a new book")
    public ResponseEntity<BookResponseDTO> add(@Valid @RequestBody BookDTO dto) {

        Book book = mapper.toEntity(dto);
        Book saved = service.add(book);

        return ResponseEntity.ok(mapper.toDTO(saved));
    }

    @GetMapping
    @Operation(summary = "Get all books")
    public List<BookResponseDTO> all() {
        return service.all().stream()
                .map(mapper::toDTO)
                .toList();
    }
}