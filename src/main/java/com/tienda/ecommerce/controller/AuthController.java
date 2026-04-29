package com.tienda.ecommerce.controller;


import com.tienda.ecommerce.dto.LoginRequest;
import com.tienda.ecommerce.dto.LoginResponse;
import com.tienda.ecommerce.model.Usuario;
import com.tienda.ecommerce.security.JwtUtil;
import com.tienda.ecommerce.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/register")
    public Usuario registrar(@Valid @RequestBody Usuario usuario) {
        return usuarioService.registrar(usuario);
    }

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        Usuario usuario = usuarioService.login(request.getEmail(), request.getPassword());

        String token = jwtUtil.generarToken(usuario.getEmail(), usuario.getRol());

        return new LoginResponse(token);
    }
}
