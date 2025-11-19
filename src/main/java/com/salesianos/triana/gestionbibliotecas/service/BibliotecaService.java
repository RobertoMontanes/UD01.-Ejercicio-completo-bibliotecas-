package com.salesianos.triana.gestionbibliotecas.service;

import com.salesianos.triana.gestionbibliotecas.dto.BibliotecaRequestDto;
import com.salesianos.triana.gestionbibliotecas.dto.BibliotecaResponseDto;
import com.salesianos.triana.gestionbibliotecas.exception.BibliotecaNotFoundException;
import com.salesianos.triana.gestionbibliotecas.exception.InvalidBibliotecaDataException;
import com.salesianos.triana.gestionbibliotecas.model.Biblioteca;
import com.salesianos.triana.gestionbibliotecas.repository.BibliotecaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Year;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class BibliotecaService {

    private final BibliotecaRepository bibliotecaRepository;

    public List<BibliotecaResponseDto> findAll() {
        List<Biblioteca> bibliotecas = bibliotecaRepository.findAll();
        if (bibliotecas.isEmpty()) {
            throw new BibliotecaNotFoundException("No hay bibliotecas registradas");
        }
        return bibliotecas.stream()
                .map(this::convertToDto)
                .toList();
    }

    public BibliotecaResponseDto findById(Long id) {
        Biblioteca biblioteca = bibliotecaRepository.findById(id)
                .orElseThrow(() -> new BibliotecaNotFoundException("Biblioteca no encontrada con ID: " + id));
        return convertToDto(biblioteca);
    }

    public BibliotecaResponseDto create(BibliotecaRequestDto requestDto) {
        validarDatosBiblioteca(requestDto);

        if (bibliotecaRepository.existsByNombreAndCiudad(requestDto.getNombre(), requestDto.getCiudad())) {
            throw new InvalidBibliotecaDataException(
                    "Ya existe una biblioteca con nombre '" + requestDto.getNombre() +
                            "' en la ciudad de " + requestDto.getCiudad());
        }

        Biblioteca biblioteca = convertToEntity(requestDto);
        Biblioteca saved = bibliotecaRepository.save(biblioteca);
        return convertToDto(saved);
    }

    public BibliotecaResponseDto update(Long id, BibliotecaRequestDto requestDto) {
        Biblioteca existing = bibliotecaRepository.findById(id)
                .orElseThrow(() -> new BibliotecaNotFoundException("Biblioteca no encontrada con ID: " + id));

        validarDatosBiblioteca(requestDto);

        Biblioteca biblioteca = convertToEntity(requestDto);
        biblioteca.setId(id);
        Biblioteca updated = bibliotecaRepository.save(biblioteca);
        return convertToDto(updated);
    }

    public void delete(Long id) {
        if (!bibliotecaRepository.existsById(id)) {
            throw new BibliotecaNotFoundException("Biblioteca no encontrada con ID: " + id);
        }
        bibliotecaRepository.deleteById(id);
    }

    private BibliotecaResponseDto convertToDto(Biblioteca biblioteca) {
        return BibliotecaResponseDto.builder()
                .id(biblioteca.getId())
                .ciudad(biblioteca.getCiudad())
                .nombre(biblioteca.getNombre())
                .anioFundacion(biblioteca.getAnioFundacion())
                .numeroLibros(biblioteca.getNumeroLibros())
                .descripcion(biblioteca.getDescripcion())
                .urlOficial(biblioteca.getUrlOficial())
                .build();
    }

    private Biblioteca convertToEntity(BibliotecaRequestDto requestDto) {
        return Biblioteca.builder()
                .ciudad(requestDto.getCiudad())
                .nombre(requestDto.getNombre())
                .anioFundacion(requestDto.getAnioFundacion())
                .numeroLibros(requestDto.getNumeroLibros())
                .descripcion(requestDto.getDescripcion())
                .urlOficial(requestDto.getUrlOficial())
                .build();
    }

    private void validarDatosBiblioteca(BibliotecaRequestDto requestDto) {
        if (requestDto.getAnioFundacion() > Year.now().getValue()) {
            throw new InvalidBibliotecaDataException("El año de fundación no puede ser futuro");
        }

        if (requestDto.getUrlOficial() != null && !requestDto.getUrlOficial().isEmpty()) {
            if (!requestDto.getUrlOficial().startsWith("http://") &&
                    !requestDto.getUrlOficial().startsWith("https://")) {
                throw new InvalidBibliotecaDataException("La URL debe comenzar con http:// o https://");
            }
        }
    }
}