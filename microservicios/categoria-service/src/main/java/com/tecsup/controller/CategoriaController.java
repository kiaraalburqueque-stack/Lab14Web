package com.tecsup.controller;

import com.tecsup.model.Categoria;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final List<Categoria> lista = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong(2);

    public CategoriaController() {
        lista.add(new Categoria(1L, "Tecnologia", "Laptops y accesorios"));
        lista.add(new Categoria(2L, "Bebidas", "Gaseosas y jugos"));
    }

    @GetMapping
    public List<Categoria> listar() {
        return lista;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Categoria> buscar(@PathVariable Long id) {
        return lista.stream()
                .filter(x -> x.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Categoria guardar(@RequestBody Categoria categoria) {
        categoria.setId(contador.incrementAndGet());
        lista.add(categoria);
        return categoria;
    }

    @PutMapping("/{id}")
    public ResponseEntity<Categoria> actualizar(@PathVariable Long id, @RequestBody Categoria categoria) {
        for (Categoria actual : lista) {
            if (actual.getId().equals(id)) {
        actual.setNombre(categoria.getNombre());
        actual.setDescripcion(categoria.getDescripcion());
                return ResponseEntity.ok(actual);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean borrado = lista.removeIf(x -> x.getId().equals(id));
        return borrado ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
