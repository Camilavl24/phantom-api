package com.phantom.api.service;

import com.phantom.api.exception.RecursoNoEncontradoException;
import com.phantom.api.model.Producto;
import com.phantom.api.repository.ProductoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests unitarios para ProductoService - TDD
 * Se prueban todas las operaciones CRUD y casos borde
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Tests de ProductoService")
class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private ProductoService productoService;

    private Producto productoEjemplo;

    @BeforeEach
    void setUp() {
        productoEjemplo = new Producto(
                "Logitech G321 Auriculares", "Logitech",
                "Periféricos", new BigDecimal("279.90"), 15
        );
        productoEjemplo.setId(1L);
    }

    // ========================
    // LISTAR TODOS
    // ========================
    @Test
    @DisplayName("Debe retornar todos los productos")
    void listarTodos_retornaListaCompleta() {
        // Given
        List<Producto> productos = Arrays.asList(productoEjemplo,
                new Producto("Mouse Razer", "Razer", "Periféricos",
                        new BigDecimal("779.00"), 6));
        when(productoRepository.findAll()).thenReturn(productos);

        // When
        List<Producto> resultado = productoService.listarTodos();

        // Then
        assertThat(resultado).hasSize(2);
        assertThat(resultado.get(0).getNombre()).isEqualTo("Logitech G321 Auriculares");
        verify(productoRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Debe retornar lista vacía si no hay productos")
    void listarTodos_listaVacia() {
        when(productoRepository.findAll()).thenReturn(List.of());

        List<Producto> resultado = productoService.listarTodos();

        assertThat(resultado).isEmpty();
    }

    // ========================
    // OBTENER POR ID
    // ========================
    @Test
    @DisplayName("Debe retornar producto cuando el ID existe")
    void obtenerPorId_existente_retornaProducto() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(productoEjemplo));

        Producto resultado = productoService.obtenerPorId(1L);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(1L);
        assertThat(resultado.getNombre()).isEqualTo("Logitech G321 Auriculares");
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando el ID no existe")
    void obtenerPorId_noExistente_lanzaExcepcion() {
        when(productoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productoService.obtenerPorId(99L))
                .isInstanceOf(RecursoNoEncontradoException.class)
                .hasMessageContaining("99");
    }

    // ========================
    // CREAR
    // ========================
    @Test
    @DisplayName("Debe crear y retornar el producto guardado")
    void crear_productoValido_retornaGuardado() {
        Producto nuevo = new Producto("Teclado RGB", "Redragon",
                "Periféricos", new BigDecimal("329.00"), 20);
        when(productoRepository.save(nuevo)).thenReturn(nuevo);

        Producto resultado = productoService.crear(nuevo);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getNombre()).isEqualTo("Teclado RGB");
        verify(productoRepository).save(nuevo);
    }

    // ========================
    // ACTUALIZAR
    // ========================
    @Test
    @DisplayName("Debe actualizar los datos del producto existente")
    void actualizar_productoExistente_actualizaDatos() {
        Producto actualizado = new Producto("Logitech G321 V2", "Logitech",
                "Periféricos", new BigDecimal("299.90"), 20);

        when(productoRepository.findById(1L)).thenReturn(Optional.of(productoEjemplo));
        when(productoRepository.save(any(Producto.class))).thenReturn(productoEjemplo);

        Producto resultado = productoService.actualizar(1L, actualizado);

        assertThat(resultado).isNotNull();
        verify(productoRepository).save(any(Producto.class));
    }

    @Test
    @DisplayName("Debe lanzar excepción al actualizar ID inexistente")
    void actualizar_idNoExistente_lanzaExcepcion() {
        when(productoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productoService.actualizar(99L, productoEjemplo))
                .isInstanceOf(RecursoNoEncontradoException.class);
    }

    // ========================
    // ELIMINAR
    // ========================
    @Test
    @DisplayName("Debe eliminar el producto cuando existe")
    void eliminar_productoExistente_eliminaCorrectamente() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(productoEjemplo));

        productoService.eliminar(1L);

        verify(productoRepository).delete(productoEjemplo);
    }

    @Test
    @DisplayName("Debe lanzar excepción al eliminar ID inexistente")
    void eliminar_idNoExistente_lanzaExcepcion() {
        when(productoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productoService.eliminar(99L))
                .isInstanceOf(RecursoNoEncontradoException.class);
    }

    // ========================
    // ACTUALIZAR STOCK
    // ========================
    @Test
    @DisplayName("Debe actualizar el stock correctamente")
    void actualizarStock_stockValido_actualizaYGuarda() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(productoEjemplo));
        when(productoRepository.save(any())).thenReturn(productoEjemplo);

        Producto resultado = productoService.actualizarStock(1L, 50);

        verify(productoRepository).save(any(Producto.class));
        assertThat(resultado).isNotNull();
    }

    @Test
    @DisplayName("Debe lanzar excepción con stock negativo")
    void actualizarStock_stockNegativo_lanzaExcepcion() {
        assertThatThrownBy(() -> productoService.actualizarStock(1L, -5))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("negativo");
    }

    @Test
    @DisplayName("Producto debe quedar no disponible si stock es 0")
    void actualizarStock_ceroStock_marcaNoDisponible() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(productoEjemplo));
        when(productoRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Producto resultado = productoService.actualizarStock(1L, 0);

        assertThat(resultado.getDisponible()).isFalse();
        assertThat(resultado.getStock()).isEqualTo(0);
    }

    // ========================
    // BUSCAR
    // ========================
    @Test
    @DisplayName("Debe buscar productos por nombre")
    void buscar_queryValida_retornaResultados() {
        when(productoRepository.buscarPorNombreOMarca("logitech"))
                .thenReturn(List.of(productoEjemplo));

        List<Producto> resultado = productoService.buscar("logitech");

        assertThat(resultado).hasSize(1);
    }

    @Test
    @DisplayName("Debe retornar todos si query está vacío")
    void buscar_queryVacia_retornaTodos() {
        when(productoRepository.findAll()).thenReturn(List.of(productoEjemplo));

        List<Producto> resultado = productoService.buscar("");

        assertThat(resultado).hasSize(1);
        verify(productoRepository).findAll();
    }
}
