package com.phantom.api.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.phantom.api.model.Producto;
import com.phantom.api.service.ProductoService;
import com.phantom.api.exception.RecursoNoEncontradoException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Tests de integración del Controlador REST - TDD
 * Prueba los endpoints HTTP de la API
 */
@WebMvcTest(ProductoController.class)
@DisplayName("Tests de ProductoController (Endpoints REST)")
class ProductoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductoService productoService;

    @Autowired
    private ObjectMapper objectMapper;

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
    // GET /api/products
    // ========================
    @Test
    @DisplayName("GET /api/products → 200 OK con lista de productos")
    void getProducts_retornaLista200() throws Exception {
        when(productoService.listarTodos()).thenReturn(List.of(productoEjemplo));

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].nombre").value("Logitech G321 Auriculares"))
                .andExpect(jsonPath("$[0].marca").value("Logitech"))
                .andExpect(jsonPath("$[0].precio").value(279.90));
    }

    @Test
    @DisplayName("GET /api/products → 200 OK con lista vacía")
    void getProducts_listaVacia_retorna200() throws Exception {
        when(productoService.listarTodos()).thenReturn(List.of());

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$").isEmpty());
    }

    // ========================
    // GET /api/products/{id}
    // ========================
    @Test
    @DisplayName("GET /api/products/1 → 200 OK con producto")
    void getProductById_existente_retorna200() throws Exception {
        when(productoService.obtenerPorId(1L)).thenReturn(productoEjemplo);

        mockMvc.perform(get("/api/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Logitech G321 Auriculares"));
    }

    @Test
    @DisplayName("GET /api/products/99 → 404 Not Found")
    void getProductById_noExistente_retorna404() throws Exception {
        when(productoService.obtenerPorId(99L))
                .thenThrow(new RecursoNoEncontradoException("Producto", 99L));

        mockMvc.perform(get("/api/products/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").exists());
    }

    // ========================
    // POST /api/products
    // ========================
    @Test
    @DisplayName("POST /api/products → 201 Created con nuevo producto")
    void postProduct_valido_retorna201() throws Exception {
        Producto nuevo = new Producto("Mouse Razer", "Razer",
                "Periféricos", new BigDecimal("779.00"), 6);
        nuevo.setId(2L);

        when(productoService.crear(any(Producto.class))).thenReturn(nuevo);

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(nuevo)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nombre").value("Mouse Razer"))
                .andExpect(jsonPath("$.marca").value("Razer"));
    }

    @Test
    @DisplayName("POST /api/products sin nombre → 400 Bad Request")
    void postProduct_sinNombre_retorna400() throws Exception {
        Producto invalido = new Producto();
        invalido.setMarca("Razer");
        invalido.setCategoria("Periféricos");
        invalido.setPrecio(new BigDecimal("779.00"));
        invalido.setStock(5);

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalido)))
                .andExpect(status().isBadRequest());
    }

    // ========================
    // PUT /api/products/{id}
    // ========================
    @Test
    @DisplayName("PUT /api/products/1 → 200 OK con producto actualizado")
    void putProduct_valido_retorna200() throws Exception {
        when(productoService.actualizar(eq(1L), any(Producto.class)))
                .thenReturn(productoEjemplo);

        mockMvc.perform(put("/api/products/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(productoEjemplo)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    // ========================
    // DELETE /api/products/{id}
    // ========================
    @Test
    @DisplayName("DELETE /api/products/1 → 200 OK con mensaje de confirmación")
    void deleteProduct_existente_retorna200() throws Exception {
        doNothing().when(productoService).eliminar(1L);

        mockMvc.perform(delete("/api/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.mensaje").exists());
    }

    @Test
    @DisplayName("DELETE /api/products/99 → 404 Not Found")
    void deleteProduct_noExistente_retorna404() throws Exception {
        doThrow(new RecursoNoEncontradoException("Producto", 99L))
                .when(productoService).eliminar(99L);

        mockMvc.perform(delete("/api/products/99"))
                .andExpect(status().isNotFound());
    }

    // ========================
    // GET /api/products/search
    // ========================
    @Test
    @DisplayName("GET /api/products/search?q=logitech → 200 OK")
    void searchProducts_retornaResultados() throws Exception {
        when(productoService.buscar("logitech")).thenReturn(List.of(productoEjemplo));

        mockMvc.perform(get("/api/products/search").param("q", "logitech"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].marca").value("Logitech"));
    }
}
