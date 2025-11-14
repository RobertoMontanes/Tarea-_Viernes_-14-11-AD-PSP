package com.salesianostriana.dam.apirestspringboot.controller;



import com.salesianostriana.dam.apirestspringboot.model.Monumento;
import com.salesianostriana.dam.apirestspringboot.service.MonumentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/monument")
public class MonumentoController {

    @Autowired
    private MonumentoService monumentoService;

    // GET /monument - Obtener TODOS los monumentos
    @GetMapping
    public ResponseEntity<List<Monumento>> getAllMonumentos() {
        List<Monumento> monumentos = monumentoService.getAllMonumentos();

        if (monumentos.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(monumentos);
    }

    // GET /monument/1 - Obtener UN monumento por ID
    @GetMapping("/{id}")
    public ResponseEntity<Monumento> getMonumentoById(@PathVariable Long id) {
        Optional<Monumento> monumento = monumentoService.getMonumentoById(id);

        if (monumento.isPresent()) {
            return ResponseEntity.ok(monumento.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // POST /monument - Crear NUEVO monumento
    @PostMapping
    public ResponseEntity<Monumento> createMonumento(@RequestBody Monumento monumento) {
        try {
            Monumento nuevoMonumento = monumentoService.createMonumento(monumento);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoMonumento);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // PUT /monument/1 - Actualizar monumento existente
    @PutMapping("/{id}")
    public ResponseEntity<Monumento> updateMonumento(@PathVariable Long id,
                                                     @RequestBody Monumento monumentoDetails) {
        if (!monumentoService.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        try {
            Monumento monumentoActualizado = monumentoService.updateMonumento(id, monumentoDetails);
            return ResponseEntity.ok(monumentoActualizado);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // DELETE /monument/1 - Eliminar monumento
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMonumento(@PathVariable Long id) {
        if (!monumentoService.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        monumentoService.deleteMonumento(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}