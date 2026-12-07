package com.bookloop.bookloop_api.controllers;

import com.bookloop.bookloop_api.dto.BookDTO;
import com.bookloop.bookloop_api.entitis.Book;
import com.bookloop.bookloop_api.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping(value = "/books")
public class BookController {

    @Autowired
    private BookService service;


    @PostMapping
    public ResponseEntity<BookDTO> insert(@Valid @RequestBody BookDTO dto){
        dto = service.insert(dto);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(dto.getId()).toUri();
        return ResponseEntity.created(uri).body(dto);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<BookDTO> findById(@PathVariable Long id) {
        BookDTO dto = service.findById(id);
        return ResponseEntity.ok().body(dto);
    }

    @GetMapping
    public ResponseEntity<Page<BookDTO>> findAllPage(Pageable pageable){
        Page<BookDTO> list = service.findAllPage(pageable);
        return ResponseEntity.ok().body(list);
    }

}
