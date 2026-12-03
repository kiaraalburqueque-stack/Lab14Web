package com.tecsup.controller;

import com.tecsup.model.Cliente;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final List<Cliente> lista = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong(2);

    public ClienteController() {
        lista.add(new Cliente(1L, "Ana Torres", "72345678", "ana@gmail.com"));
        lista.add(new Cliente(2L, "Luis Ramos", "70112233", "luis@gmail.com"));
    }

    @GetMapping
    public List<Cliente> listar() {
        return lista;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscar(@PathVariable Long id) {
        return lista.stream()
                .filter(x -> x.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Cliente guardar(@RequestBody Cliente cliente) {
        cliente.setId(contador.incrementAndGet());
        lista.add(cliente);
        return cliente;
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizar(@PathVariable Long id, @RequestBody Cliente cliente) {
        for (Cliente actual : lista) {
            if (actual.getId().equals(id)) {
        actual.setNombre(cliente.getNombre());
        actual.setDni(cliente.getDni());
        actual.setCorreo(cliente.getCorreo());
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
