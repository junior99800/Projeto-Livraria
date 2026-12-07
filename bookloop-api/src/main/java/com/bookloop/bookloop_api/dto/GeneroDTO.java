package com.bookloop.bookloop_api.dto;


import com.bookloop.bookloop_api.entitis.Genero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GeneroDTO {

    private Long id;
    private String name;

    public GeneroDTO(Genero entity) {
        this.id = entity.getId();
        this.name = entity.getName();
    }
}
