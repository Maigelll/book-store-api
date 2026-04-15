package com.example.BookStore;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/mascotas")
@CrossOrigin(origins = "*") // Permite llamadas desde frontend / Postman
public class MascotaController {

    @Autowired
    private MascotaRepository MascotaRepository;

    // ✅ GET /api/mascotas → Listar todas las mascotas
    @GetMapping
    public List<Mascota> listarTodas() {
        return MascotaRepository.findAll();
    }

    // ✅ GET /api/mascotas/{id} → Obtener una mascota por ID
    @GetMapping("/{id}")
    public ResponseEntity<Mascota> obtenerPorId(@PathVariable Long id) {
        Optional<Mascota> mascota = MascotaRepository.findById(id);
        if (mascota.isPresent()) {
            return ResponseEntity.ok(mascota.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // ✅ GET /api/mascotas/especie/{especie} → Filtrar por especie
    @GetMapping("/especie/{especie}")
    public List<Mascota> obtenerPorEspecie(@PathVariable String especie) {
        return MascotaRepository.findByEspecie(especie);
    }

    // ✅ GET /api/mascotas/dueno/{dueno} → Filtrar por dueño
    @GetMapping("/dueno/{dueno}")
    public List<Mascota> obtenerPorDueno(@PathVariable String dueno) {
        return MascotaRepository.findByDueno(dueno);
    }

    // ✅ POST /api/mascotas → Crear nueva mascota
    @PostMapping
    public ResponseEntity<Mascota> crear(@RequestBody Mascota mascota) {
        Mascota nueva = MascotaRepository.save(mascota);
        return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
    }

    // ✅ PUT /api/mascotas/{id} → Actualizar mascota existente
    @PutMapping("/{id}")
    public ResponseEntity<Mascota> actualizar(@PathVariable Long id, @RequestBody Mascota datos) {
        Optional<Mascota> optMascota = MascotaRepository.findById(id);
        if (optMascota.isPresent()) {
            Mascota mascota = optMascota.get();
            mascota.setNombre(datos.getNombre());
            mascota.setEspecie(datos.getEspecie());
            mascota.setRaza(datos.getRaza());
            mascota.setEdad(datos.getEdad());
            mascota.setDueno(datos.getDueno());
            return ResponseEntity.ok(MascotaRepository.save(mascota));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // ✅ DELETE /api/mascotas/{id} → Eliminar mascota
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (MascotaRepository.existsById(id)) {
            MascotaRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
