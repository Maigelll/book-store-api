package com.example.BookStore;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MascotaRepository extends JpaRepository<Mascota, Long> {

    // Buscar por especie (ej: todos los perros)
    List<Mascota> findByEspecie(String especie);

    // Buscar por nombre del dueño
    List<Mascota> findByDueno(String dueno);
}
