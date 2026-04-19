package com.phantom.api.service;

import com.phantom.api.exception.RecursoNoEncontradoException;
import com.phantom.api.model.Producto;
import com.phantom.api.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Servicio de Productos - lógica de negocio de la capa Service
 * Sigue arquitectura: Controller → Service → Repository
 */
@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    // Inyección por constructor (buena práctica TDD)
    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    // ========================
    // LISTAR TODOS
    // ========================
    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    // ========================
    // LISTAR DISPONIBLES
    // ========================
    public List<Producto> listarDisponibles() {
        return productoRepository.findByDisponible(true);
    }

    // ========================
    // OBTENER POR ID
    // ========================
    public Producto obtenerPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto", id));
    }

    // ========================
    // BUSCAR POR CATEGORÍA
    // ========================
    public List<Producto> listarPorCategoria(String categoria) {
        return productoRepository.findByCategoria(categoria);
    }

    // ========================
    // BUSCAR POR NOMBRE/MARCA
    // ========================
    public List<Producto> buscar(String query) {
        if (query == null || query.isBlank()) {
            return listarTodos();
        }
        return productoRepository.buscarPorNombreOMarca(query.trim());
    }

    // ========================
    // CREAR PRODUCTO
    // ========================
    public Producto crear(Producto producto) {
        return productoRepository.save(producto);
    }

    // ========================
    // ACTUALIZAR PRODUCTO
    // ========================
    public Producto actualizar(Long id, Producto datosActualizados) {
        Producto existente = obtenerPorId(id);

        existente.setNombre(datosActualizados.getNombre());
        existente.setMarca(datosActualizados.getMarca());
        existente.setCategoria(datosActualizados.getCategoria());
        existente.setPrecio(datosActualizados.getPrecio());
        existente.setPrecioAnterior(datosActualizados.getPrecioAnterior());
        existente.setDescripcion(datosActualizados.getDescripcion());
        existente.setImagenUrl(datosActualizados.getImagenUrl());
        existente.setStock(datosActualizados.getStock());
        existente.setDisponible(datosActualizados.getDisponible());

        return productoRepository.save(existente);
    }

    // ========================
    // ELIMINAR PRODUCTO
    // ========================
    public void eliminar(Long id) {
        Producto existente = obtenerPorId(id);
        productoRepository.delete(existente);
    }

    // ========================
    // ACTUALIZAR STOCK
    // ========================
    public Producto actualizarStock(Long id, Integer nuevoStock) {
        if (nuevoStock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
        Producto producto = obtenerPorId(id);
        producto.setStock(nuevoStock);
        producto.setDisponible(nuevoStock > 0);
        return productoRepository.save(producto);
    }
}
