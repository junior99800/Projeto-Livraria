package com.bookloop.bookloop_api.dto;

import com.bookloop.bookloop_api.entitis.Book;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookDTO {

    private Long id;

    @Size(min = 5, max = 60, message = "Deve ter entre 5 e 60 caracteres")
    @NotBlank(message = "Campo requerido")
    private String dono;

    @Size(min = 5, max = 60, message = "Deve ter entre 5 e 60 caracteres")
    @NotBlank(message = "Campo requerido")
    private String titulo;

    @Size(min = 5, max = 60, message = "Deve ter entre 5 e 60 caracteres")
    @NotBlank(message = "Campo requerido")
    private String autor;

    @Size(min = 5, max = 60, message = "Deve ter entre 5 e 60 caracteres")
    @NotBlank(message = "Campo requerido")
    private String descricao;

    private String capa;

    @NotNull(message = "O status é obrigatório")
    private StatusBook status;

    private Set<GeneroDTO> generos = new HashSet<>();


    public BookDTO(Book entity) {
        this.id = entity.getId();
        this.dono = entity.getDono();
        this.titulo = entity.getTitulo();
        this.autor = entity.getAutor();
        this.descricao = entity.getDescricao();
        this.capa = entity.getCapa();
        this.status = entity.getStatus();

        if (entity.getGeneros() != null) {
            entity.getGeneros().forEach(genero ->
                    this.generos.add(new GeneroDTO(genero.getId(), genero.getName()))
            );
        }
    }
}