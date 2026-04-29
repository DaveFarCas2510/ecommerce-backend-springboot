package com.tienda.ecommerce.controller;

import com.tienda.ecommerce.dto.ProductoResponse;
import com.tienda.ecommerce.model.Producto;
import com.tienda.ecommerce.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;


    @PostMapping("/admin")
    public Producto crear(@RequestBody Producto producto) {
        return productoService.guardar(producto);
    }

    @GetMapping
    public Page<ProductoResponse> listar(Pageable pageable) {
        return productoService.listarPaginado(pageable);
    }

    @GetMapping("/buscar")
    public Page<ProductoResponse> buscar(
            @RequestParam(required = false) Double min,
            @RequestParam(required = false) Double max,
            @RequestParam(required = false) String nombre,
            Pageable pageable
    ) {
        return productoService.filtrar(min, max, nombre, pageable);
    }
}