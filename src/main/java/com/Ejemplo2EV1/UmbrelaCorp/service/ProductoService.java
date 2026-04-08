package com.Ejemplo2EV1.UmbrelaCorp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Ejemplo2EV1.UmbrelaCorp.dto.request.ProductoCreateRequest;
import com.Ejemplo2EV1.UmbrelaCorp.dto.response.ProductoResponse;
import com.Ejemplo2EV1.UmbrelaCorp.model.Producto;
import com.Ejemplo2EV1.UmbrelaCorp.repository.ProductoRepository;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    // Crear Producto
    public ProductoResponse guardarProducto(ProductoCreateRequest request) { // recibe un createRequest

        Producto producto = new Producto(); // Crea un producto vacio

        // Setea producto con atributos de request
        producto.setId(request.getId());
        producto.setNombre(request.getNombre());
        producto.setCategoria(request.getCategoria());
        producto.setPrecio(request.getPrecio());
        producto.setStock(request.getStock());
        producto.setMarca(request.getMarca());

        // busca si producto ya esta en la lista - Si está retorna nulo y termina metodo
        Optional<Producto> buscarProducto = productoRepository.buscarPorId(producto.getId());

        if (buscarProducto.isPresent()) {
            return null;
        }

        Producto productoGuardado = productoRepository.guardaProducto(producto); // Crea producto temporal con los datos
                                                                                 // del producto guardado para generar
                                                                                 // response
                                                                                 // Sin alterar objeto en la lista

        // retorna Response con los atributos de producto guardado
        return new ProductoResponse(
                productoGuardado.getId(),
                productoGuardado.getNombre(),
                productoGuardado.getCategoria(),
                productoGuardado.getPrecio(),
                productoGuardado.getStock(),
                productoGuardado.getMarca()

        );
    }

    // Obtener todos los productos
    public List<ProductoResponse> obtenerTodoProductos() {
        List<Producto> productos = productoRepository.obtenerProductos(); // Genera lista de productos con todos los
                                                                          // productos de la lista original
        List<ProductoResponse> respuesta = new ArrayList<>(); // Genera lista de respuesta vacía
        for (Producto producto : productos) { // Recorre la lista de productos
            ProductoResponse response = new ProductoResponse( // inicializa respuesta con atributos de producto
                    producto.getId(),
                    producto.getNombre(),
                    producto.getCategoria(),
                    producto.getPrecio(),
                    producto.getStock(),
                    producto.getMarca()

            );
            respuesta.add(response);

        }
        return respuesta; // regresa la lista de respuesta
    }

    // Obtener PRODUCTO por ID
    public ProductoResponse buscarPorId(Integer id) {// recibe id

        Producto producto = productoRepository.buscarPorId(id).orElse(null); // Instancia un producto, busca la id en la
                                                                             // lista
                                                                             // si existe carga atributos en producto,
                                                                             // si no lo deja null
        // Verifica si producto es null
        if (producto == null) {
            return null;
        }
        // Genera respuesta con atributos de producto
        return new ProductoResponse(
                producto.getId(),
                producto.getNombre(),
                producto.getCategoria(),
                producto.getPrecio(),
                producto.getStock(),
                producto.getMarca()

        );
    }

    // Actualizar un Producto
    public ProductoResponse actualizarProducto(Integer id, ProductoCreateRequest request) {
        Producto producto = new Producto(); // Instancia producto vacio
        // Setea los atributos de producto con los del request recibido
        producto.setId(id);
        producto.setNombre(request.getNombre());
        producto.setCategoria(request.getCategoria());
        producto.setPrecio(request.getPrecio());
        producto.setStock(request.getStock());
        producto.setMarca(request.getMarca());

        Producto productoActualizado = productoRepository.actualizarProducto(producto); // Recibe objeto producto
                                                                                        // seteado con el request
                                                                                        // recibido
        if (productoActualizado == null) {
            return null; // Verifica si el producto actualizado recibio atributos
        }

        // Devuelve ProductoResponse con los atributos de actualizado y la ID recibida
        return new ProductoResponse(
                producto.getId(), 
                productoActualizado.getNombre(),
                productoActualizado.getCategoria(),
                productoActualizado.getPrecio(),
                productoActualizado.getStock(),
                productoActualizado.getMarca()

        );

    }

    // Eliminar Un producto
    public boolean eliminarProducto(Integer id){
        return productoRepository.eliminarPorId(id);
    }

}
