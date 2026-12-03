package com.bookloop.bookloop_api.mapper;

import com.bookloop.bookloop_api.dto.BookDTO;
import com.bookloop.bookloop_api.dto.GeneroDTO;
import com.bookloop.bookloop_api.entitis.Book;
import com.bookloop.bookloop_api.entitis.Genero;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-01T22:15:02-0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 21.0.12 (Oracle Corporation)"
)
@Component
public class BookMapperImpl implements BookMapper {

    @Override
    public BookDTO toDTO(Book entity) {
        if ( entity == null ) {
            return null;
        }

        BookDTO bookDTO = new BookDTO();

        bookDTO.setId( entity.getId() );
        bookDTO.setDono( entity.getDono() );
        bookDTO.setTitulo( entity.getTitulo() );
        bookDTO.setAutor( entity.getAutor() );
        bookDTO.setDescricao( entity.getDescricao() );
        bookDTO.setCapa( entity.getCapa() );
        bookDTO.setStatus( entity.getStatus() );
        bookDTO.setGeneros( generoSetToGeneroDTOSet( entity.getGeneros() ) );

        return bookDTO;
    }

    @Override
    public Book toEntity(BookDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Book book = new Book();

        book.setId( dto.getId() );
        book.setDono( dto.getDono() );
        book.setTitulo( dto.getTitulo() );
        book.setAutor( dto.getAutor() );
        book.setDescricao( dto.getDescricao() );
        book.setCapa( dto.getCapa() );
        book.setStatus( dto.getStatus() );
        book.setGeneros( generoDTOSetToGeneroSet( dto.getGeneros() ) );

        return book;
    }

    protected GeneroDTO generoToGeneroDTO(Genero genero) {
        if ( genero == null ) {
            return null;
        }

        GeneroDTO generoDTO = new GeneroDTO();

        generoDTO.setId( genero.getId() );
        generoDTO.setName( genero.getName() );

        return generoDTO;
    }

    protected Set<GeneroDTO> generoSetToGeneroDTOSet(Set<Genero> set) {
        if ( set == null ) {
            return null;
        }

        Set<GeneroDTO> set1 = LinkedHashSet.newLinkedHashSet( set.size() );
        for ( Genero genero : set ) {
            set1.add( generoToGeneroDTO( genero ) );
        }

        return set1;
    }

    protected Genero generoDTOToGenero(GeneroDTO generoDTO) {
        if ( generoDTO == null ) {
            return null;
        }

        Genero genero = new Genero();

        genero.setId( generoDTO.getId() );
        genero.setName( generoDTO.getName() );

        return genero;
    }

    protected Set<Genero> generoDTOSetToGeneroSet(Set<GeneroDTO> set) {
        if ( set == null ) {
            return null;
        }

        Set<Genero> set1 = LinkedHashSet.newLinkedHashSet( set.size() );
        for ( GeneroDTO generoDTO : set ) {
            set1.add( generoDTOToGenero( generoDTO ) );
        }

        return set1;
    }
}
