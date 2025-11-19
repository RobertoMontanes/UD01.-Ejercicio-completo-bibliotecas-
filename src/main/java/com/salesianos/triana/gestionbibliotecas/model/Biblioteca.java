package com.salesianos.triana.gestionbibliotecas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Builder
@Table(name = "bibliotecas")
public class Biblioteca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre de la ciudad es obligatorio")
    private String ciudad;

    @NotBlank(message = "El nombre de la biblioteca es obligatorio")
    private String nombre;

    @NotNull(message = "El año de fundación es obligatorio")
    @Min(value = 1000, message = "El año debe ser mayor a 1000")
    private Integer anioFundacion;

    @NotNull(message = "El número de libros es obligatorio")
    @Min(value = 0, message = "El número de libros no puede ser negativo")
    private Integer numeroLibros;

    @Size(max = 500)
    private String descripcion;

    private String urlOficial;
}