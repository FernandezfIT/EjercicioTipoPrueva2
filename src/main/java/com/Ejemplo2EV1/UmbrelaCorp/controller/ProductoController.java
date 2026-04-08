package com.Ejemplo2EV1.UmbrelaCorp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Ejemplo2EV1.UmbrelaCorp.dto.request.ProductoCreateRequest;
import com.Ejemplo2EV1.UmbrelaCorp.dto.response.ProductoResponse;
import com.Ejemplo2EV1.UmbrelaCorp.service.ProductoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/umbrelaCorp")
public class ProductoController {

    @Autowired
    private ProductoService productoService; // inicializa service para poder usar métodos

    // EndPoint Para listar todas las fiestas
    @GetMapping
    public ResponseEntity<?> obtenerTodo() {
        List<ProductoResponse> productos = productoService.obtenerTodoProductos();
        return ResponseEntity.ok(productos); // Devuelve 200 OK y toda la lista
    }

    // EndPoint para buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Integer id) {
        ProductoResponse producto = productoService.buscarPorId(id);
        if (producto == null) {
            return ResponseEntity.notFound().build();// Devuelve 404 Not found
        }
        return ResponseEntity.ok(producto);// Devuelve 200 OK y toda la lista
    }

    // EndPont para Crear Producto
    @PostMapping
    public ResponseEntity<?> guardarProducto(@Valid @RequestBody ProductoCreateRequest request) {
        ProductoResponse productoGuardado = productoService.guardarProducto(request);
        if (productoGuardado == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build(); // Devuelve 409 por ya existir un registro igual
        } else {
            return ResponseEntity.status(HttpStatus.CREATED).body(productoGuardado); // devuelve 201 Created con el
                                                                                     // objeto creado
        }

    }

    // EndPoint para Actualizar una Fiesta
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarProducto(
            @PathVariable Integer id,
            @Valid @RequestBody ProductoCreateRequest request) {

        ProductoResponse productoActualizado = productoService.actualizarProducto(Id, request);
        if (productoActualizado == null) {
            return ResponseEntity.notFound().build();// Devuelve 404 Not found
        }
        return ResponseEntity.ok(productoActualizado);// Devuelve 200 OK y toda la lista

    }

    // Endpoint para eliminar Prodcuto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Integer id){
        boolean eliminado = productoService.eliminarProducto(id);
        if (!eliminado) {
            return ResponseEntity.notFound().build();// Devuelve 404 Not found
        }
        return ResponseEntity.noContent().build(); // Devuelve 204(No CONTENT) Operacion exitosa pero sin contenido
    }
}
