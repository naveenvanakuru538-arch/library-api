package com.naveen.library_api.controller;

import com.naveen.library_api.dto.BorrowerDTO;
import com.naveen.library_api.model.Borrower;
import com.naveen.library_api.repository.BorrowerRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/borrowers")
@Tag(name = "Borrowers", description = "Borrower APIs")
public class BorrowerController {

    @Autowired
    private BorrowerRepository repo;

    @PostMapping
    @Operation(summary = "Register borrower")
    public Borrower add(@RequestBody BorrowerDTO dto) {

        Borrower b = new Borrower();
        b.setName(dto.getName());
        b.setEmail(dto.getEmail());

        return repo.save(b);
    }
}
