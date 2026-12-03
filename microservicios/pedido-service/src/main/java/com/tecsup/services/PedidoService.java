package com.tecsup.services;

import com.tecsup.model.Pedido;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PedidoService {

    @Autowired
    private ClienteCircuitService clienteCircuitService;

    private final List<Pedido> lista = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong(2);

    public PedidoService() {
        lista.add(new Pedido(1L, "2026-12-01", 25.5, 1L));
        lista.add(new Pedido(2L, "2026-12-02", 12.6, 2L));
    }

    private Pedido completar(Pedido pedido) {
        pedido.setCliente(clienteCircuitService.obtenerCliente(pedido.getClienteId()));
        return pedido;
    }

    public List<Pedido> listar() {
        lista.forEach(this::completar);
        return lista;
    }

    public Pedido obtener(Long id) {
        for (Pedido x : lista) {
            if (x.getId().equals(id)) {
                return completar(x);
            }
        }
        return null;
    }

    public Pedido guardar(Pedido pedido) {
        pedido.setId(contador.incrementAndGet());
        lista.add(pedido);
        return completar(pedido);
    }

    public Pedido actualizar(Long id, Pedido pedido) {
        for (Pedido actual : lista) {
            if (actual.getId().equals(id)) {
                actual.setFecha(pedido.getFecha());
                actual.setTotal(pedido.getTotal());
                actual.setClienteId(pedido.getClienteId());
                return completar(actual);
            }
        }
        return null;
    }

    public boolean eliminar(Long id) {
        return lista.removeIf(x -> x.getId().equals(id));
    }
}
