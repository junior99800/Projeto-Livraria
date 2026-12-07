package com.bookloop.bookloop_api.entitis;

import com.bookloop.bookloop_api.dto.StatusBook;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tb_books")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    private String dono;
    private String titulo;
    private String autor;
    private String descricao;
    private String capa;

    @Enumerated(EnumType.STRING)
    private StatusBook status;

    @ManyToMany
    @JoinTable(name = "tb_book_genero",
            joinColumns = @JoinColumn(name = "book_id"),
            inverseJoinColumns = @JoinColumn(name = "genero_id"))
    private Set<Genero> generos = new HashSet<>();



}
