package com.tecsup.services;

import com.tecsup.model.Producto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductoService {

    @Autowired
    private CategoriaCircuitService categoriaCircuitService;

    private final List<Producto> lista = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong(2);

    public ProductoService() {
        lista.add(new Producto(1L, "Laptop", 2500.0, 10, 1L));
        lista.add(new Producto(2L, "Inca Kola 1L", 5.5, 40, 2L));
    }

    private Producto completar(Producto producto) {
        producto.setCategoria(categoriaCircuitService.obtenerCategoria(producto.getCategoriaId()));
        return producto;
    }

    public List<Producto> listar() {
        lista.forEach(this::completar);
        return lista;
    }

    public Producto obtener(Long id) {
        for (Producto x : lista) {
            if (x.getId().equals(id)) {
                return completar(x);
            }
        }
        return null;
    }

    public Producto guardar(Producto producto) {
        producto.setId(contador.incrementAndGet());
        lista.add(producto);
        return completar(producto);
    }

    public Producto actualizar(Long id, Producto producto) {
        for (Producto actual : lista) {
            if (actual.getId().equals(id)) {
                actual.setNombre(producto.getNombre());
                actual.setPrecio(producto.getPrecio());
                actual.setStock(producto.getStock());
                actual.setCategoriaId(producto.getCategoriaId());
                return completar(actual);
            }
        }
        return null;
    }

    public boolean eliminar(Long id) {
        return lista.removeIf(x -> x.getId().equals(id));
    }
}
