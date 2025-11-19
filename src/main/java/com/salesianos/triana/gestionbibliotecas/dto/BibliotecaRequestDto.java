package com.salesianos.triana.gestionbibliotecas.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Datos para crear o actualizar una biblioteca")
public class BibliotecaRequestDto {

    @NotBlank
    @Schema(description = "Nombre de la ciudad", example = "Madrid")
    private String ciudad;

    @NotBlank
    @Schema(description = "Nombre de la biblioteca", example = "Biblioteca Nacional")
    private String nombre;

    @NotNull
    @Min(1000)
    @Schema(description = "Año de fundación", example = "1712")
    private Integer anioFundacion;

    @NotNull
    @Min(0)
    @Schema(description = "Número aproximado de libros", example = "50000")
    private Integer numeroLibros;

    @Size(max = 500)
    @Schema(description = "Descripción general")
    private String descripcion;

    @Schema(description = "URL oficial", example = "https://www.bne.es")
    private String urlOficial;
}