package com.salesianos.triana.gestionbibliotecas.controller;

import com.salesianos.triana.gestionbibliotecas.dto.BibliotecaRequestDto;
import com.salesianos.triana.gestionbibliotecas.dto.BibliotecaResponseDto;
import com.salesianos.triana.gestionbibliotecas.service.BibliotecaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bibliotecas")
@RequiredArgsConstructor
@Tag(name = "Bibliotecas", description = "API para gestión de bibliotecas públicas")
public class BibliotecaController {

    private final BibliotecaService bibliotecaService;

    @GetMapping
    @Operation(summary = "Obtener todas las bibliotecas")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Bibliotecas encontradas"),
            @ApiResponse(responseCode = "404", description = "No hay bibliotecas registradas")
    })
    public ResponseEntity<List<BibliotecaResponseDto>> getAllBibliotecas() {
        return ResponseEntity.ok(bibliotecaService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener biblioteca por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Biblioteca encontrada"),
            @ApiResponse(responseCode = "404", description = "Biblioteca no encontrada")
    })
    public ResponseEntity<BibliotecaResponseDto> getBibliotecaById(@PathVariable Long id) {
        return ResponseEntity.ok(bibliotecaService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Crear nueva biblioteca")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Biblioteca creada"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    public ResponseEntity<BibliotecaResponseDto> createBiblioteca(
            @Valid @RequestBody BibliotecaRequestDto requestDto) {
        BibliotecaResponseDto created = bibliotecaService.create(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar biblioteca existente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Biblioteca actualizada"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "404", description = "Biblioteca no encontrada")
    })
    public ResponseEntity<BibliotecaResponseDto> updateBiblioteca(
            @PathVariable Long id,
            @Valid @RequestBody BibliotecaRequestDto requestDto) {
        return ResponseEntity.ok(bibliotecaService.update(id, requestDto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar biblioteca")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Biblioteca eliminada"),
            @ApiResponse(responseCode = "404", description = "Biblioteca no encontrada")
    })
    public ResponseEntity<Void> deleteBiblioteca(@PathVariable Long id) {
        bibliotecaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}