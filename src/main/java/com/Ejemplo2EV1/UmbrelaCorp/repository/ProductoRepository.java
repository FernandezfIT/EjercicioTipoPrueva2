package com.Ejemplo2EV1.UmbrelaCorp.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.Ejemplo2EV1.UmbrelaCorp.model.Producto;

@Repository
public class ProductoRepository {

    // Arreglo para guardar productos
    private List<Producto> lista = new ArrayList<>();

    // Guardar en la lista
    public Producto guardaProducto(Producto producto) {
        lista.add(producto);
        return producto;
    }

    // Listar todos los productos
    public List<Producto> obtenerProductos() {
        return new ArrayList<>(lista);
    }

    // Listar solo 1 producto por ID
    public Optional<Producto> buscarPorId(Integer id) {
        for (Producto producto : lista) {
            if (id.equals(producto.getId())) {
                return Optional.of(producto);
            }
        }
        return Optional.empty();

    }

    // Actualizar producto por ID
    public Producto actualizarProducto(Producto actualizar) {
        for (Producto producto : lista) {
            if (actualizar.getId() == producto.getId()) {
                producto.setNombre(actualizar.getNombre());
                producto.setCategoria(actualizar.getCategoria());
                producto.setPrecio(actualizar.getPrecio());
                producto.setStock(actualizar.getStock());
                producto.setMarca(actualizar.getMarca());

                return producto;
            }
        }
        return null;

    }

    // Eliminar un Producto por ID
    public boolean eliminarPorId(Integer id) {
        for (Producto producto : lista) {
            if (id.equals(producto.getId())) {
                lista.remove(producto);
                return true;

            }
        }
        return false;

    }

}
