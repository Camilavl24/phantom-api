package com.phantom.api.controller;

import com.phantom.api.model.Producto;
import com.phantom.api.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Controlador REST de Productos - Phantom API
 *
 * Endpoints disponibles:
 *   GET    /api/products          → listar todos los productos
 *   GET    /api/products/{id}     → obtener producto por ID
 *   GET    /api/products/search   → buscar por nombre/marca
 *   GET    /api/products/category → filtrar por categoría
 *   POST   /api/products          → crear nuevo producto
 *   PUT    /api/products/{id}     → actualizar producto completo
 *   PATCH  /api/products/{id}/stock → actualizar solo el stock
 *   DELETE /api/products/{id}     → eliminar producto
 */
@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*") // Permite conexión desde el frontend
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    // ================================================
    // GET /api/products
    // Lista todos los productos (con filtro opcional)
    // ================================================
    @GetMapping
    public ResponseEntity<List<Producto>> listarTodos(
            @RequestParam(required = false) Boolean soloDisponibles) {

        List<Producto> productos = (soloDisponibles != null && soloDisponibles)
                ? productoService.listarDisponibles()
                : productoService.listarTodos();

        return ResponseEntity.ok(productos);
    }

    // ================================================
    // GET /api/products/{id}
    // Obtiene un producto por su ID
    // ================================================
    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(productoService.obtenerPorId(id));
    }

    // ================================================
    // GET /api/products/search?q=logitech
    // Busca productos por nombre o marca
    // ================================================
    @GetMapping("/search")
    public ResponseEntity<List<Producto>> buscar(@RequestParam String q) {
        return ResponseEntity.ok(productoService.buscar(q));
    }

    // ================================================
    // GET /api/products/category?nombre=Mouse
    // Filtra por categoría
    // ================================================
    @GetMapping("/category")
    public ResponseEntity<List<Producto>> porCategoria(@RequestParam String nombre) {
        return ResponseEntity.ok(productoService.listarPorCategoria(nombre));
    }

    // ================================================
    // POST /api/products
    // Crea un nuevo producto
    // Body: JSON con datos del producto
    // ================================================
    @PostMapping
    public ResponseEntity<Producto> crear(@Valid @RequestBody Producto producto) {
        Producto creado = productoService.crear(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // ================================================
    // PUT /api/products/{id}
    // Actualiza un producto completo
    // ================================================
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Producto producto) {
        return ResponseEntity.ok(productoService.actualizar(id, producto));
    }

    // ================================================
    // PATCH /api/products/{id}/stock
    // Actualiza solo el stock del producto
    // Body: { "stock": 10 }
    // ================================================
    @PatchMapping("/{id}/stock")
    public ResponseEntity<Producto> actualizarStock(
            @PathVariable Long id,
            @RequestBody Map<String, Integer> body) {

        Integer nuevoStock = body.get("stock");
        if (nuevoStock == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(productoService.actualizarStock(id, nuevoStock));
    }

    // ================================================
    // DELETE /api/products/{id}
    // Elimina un producto por ID
    // ================================================
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
        return ResponseEntity.ok(Map.of(
                "mensaje", "Producto con ID " + id + " eliminado exitosamente"
        ));
    }
}
