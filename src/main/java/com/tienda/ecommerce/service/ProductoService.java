package com.tienda.ecommerce.service;

import com.tienda.ecommerce.dto.ProductoResponse;
import com.tienda.ecommerce.model.Producto;
import com.tienda.ecommerce.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public Producto guardar(Producto producto) {
        return productoRepository.save(producto);
    }

    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    public Page<ProductoResponse> listarPaginado(Pageable pageable){
        return productoRepository.findAll(pageable)
                .map(p -> new ProductoResponse(
                        p.getId(),
                        p.getNombre(),
                        p.getPrecio()
                ));
    }

    public Page<ProductoResponse> filtrar(Double min, Double max, String nombre, Pageable pageable) {

        if (nombre != null) {
            return productoRepository.findByNombreContainingIgnoreCase(nombre, pageable)
                    .map(p -> new ProductoResponse(p.getId(), p.getNombre(), p.getPrecio()));
        }

        if (min != null && max != null) {
            return productoRepository.findByPrecioBetween(min, max, pageable)
                    .map(p -> new ProductoResponse(p.getId(), p.getNombre(), p.getPrecio()));
        }

        return productoRepository.findAll(pageable)
                .map(p -> new ProductoResponse(p.getId(), p.getNombre(), p.getPrecio()));
    }
}