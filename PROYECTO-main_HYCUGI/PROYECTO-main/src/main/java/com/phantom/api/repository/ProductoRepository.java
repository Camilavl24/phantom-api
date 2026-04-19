package com.phantom.api.repository;

import com.phantom.api.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio de Productos - acceso a base de datos con Spring Data JPA
 */
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // Buscar por categoría
    List<Producto> findByCategoria(String categoria);

    // Buscar por disponibilidad
    List<Producto> findByDisponible(Boolean disponible);

    // Buscar por categoría y disponibilidad
    List<Producto> findByCategoriaAndDisponible(String categoria, Boolean disponible);

    // Buscar por nombre o marca (búsqueda parcial, sin distinción de mayúsculas)
    @Query("SELECT p FROM Producto p WHERE " +
           "LOWER(p.nombre) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(p.marca) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Producto> buscarPorNombreOMarca(@Param("query") String query);

    // Verificar si existe producto por nombre y marca
    boolean existsByNombreAndMarca(String nombre, String marca);
}
