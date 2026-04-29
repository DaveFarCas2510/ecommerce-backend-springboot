package com.tienda.ecommerce.controller;

import com.tienda.ecommerce.dto.PedidoRequest;
import com.tienda.ecommerce.model.Pedido;
import com.tienda.ecommerce.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @PostMapping
    public Pedido crear(@RequestBody PedidoRequest request, Authentication auth) {

        String email = auth.getName();

        return pedidoService.crearPedido(request, email);
    }

}