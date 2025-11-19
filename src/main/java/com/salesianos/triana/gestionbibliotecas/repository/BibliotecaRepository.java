package com.salesianos.triana.gestionbibliotecas.repository;

import com.salesianos.triana.gestionbibliotecas.model.Biblioteca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BibliotecaRepository extends JpaRepository<Biblioteca, Long> {
    boolean existsByNombreAndCiudad(String nombre, String ciudad);
}