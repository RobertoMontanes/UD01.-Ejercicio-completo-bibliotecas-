package com.salesianos.triana.gestionbibliotecas.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Datos de respuesta de una biblioteca")
public class BibliotecaResponseDto {

    @Schema(description = "ID único", example = "1")
    private Long id;

    @Schema(description = "Nombre de la ciudad", example = "Madrid")
    private String ciudad;

    @Schema(description = "Nombre de la biblioteca", example = "Biblioteca Nacional")
    private String nombre;

    @Schema(description = "Año de fundación", example = "1712")
    private Integer anioFundacion;

    @Schema(description = "Número aproximado de libros", example = "50000")
    private Integer numeroLibros;

    @Schema(description = "Descripción general")
    private String descripcion;

    @Schema(description = "URL oficial", example = "https://www.bne.es")
    private String urlOficial;
}