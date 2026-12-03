package com.bookloop.bookloop_api.service;


import com.bookloop.bookloop_api.dto.BookDTO;
import com.bookloop.bookloop_api.dto.GeneroDTO;
import com.bookloop.bookloop_api.entitis.Book;
import com.bookloop.bookloop_api.entitis.Genero;
import com.bookloop.bookloop_api.repositories.BookRepository;
import com.bookloop.bookloop_api.repositories.GeneroRepository;
import com.bookloop.bookloop_api.service.exceptions.ResourceNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository repository;
    private final GeneroRepository generoRepository;

    @Transactional
    public void copyDtoToEntity (BookDTO dto, Book entity){

        entity.setAutor(dto.getAutor());
        entity.setCapa(dto.getCapa());
        entity.setDono(dto.getDono());
        entity.setDescricao(dto.getDescricao());
        entity.setStatus(dto.getStatus());
        entity.setTitulo(dto.getTitulo());

        entity.getGeneros().clear();
        if (dto.getGeneros() != null) {
            for (GeneroDTO genDto : dto.getGeneros()) {
                Genero genero = generoRepository.getReferenceById(genDto.getId());
                entity.getGeneros().add(genero);
            }
        }
    }

    @Transactional
    public BookDTO insert(BookDTO dto){
        Book entity = new Book();
        copyDtoToEntity(dto, entity);
        entity = repository.save(entity);
        return new BookDTO(entity);
    }

    public BookDTO findById(Long id){
        Optional<Book> obj = repository.findById(id);
        Book entity = obj.orElseThrow(() -> new ResourceNotFoundException("Entity not found"));
        return new BookDTO(entity);
    }

}
