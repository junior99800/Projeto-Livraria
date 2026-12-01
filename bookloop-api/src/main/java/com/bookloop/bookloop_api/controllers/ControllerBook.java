package com.bookloop.bookloop_api.controllers;

import com.bookloop.bookloop_api.dto.BookDTO;
import com.bookloop.bookloop_api.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

public class ControllerBook {

    private BookService service;

  /*  public ResponseEntity<BookDTO> insert(@Valid @RequestBody BookDTO dto){
        dto = service.insert(dto);
    */}

}
