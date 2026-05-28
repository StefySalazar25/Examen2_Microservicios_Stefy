package com.stefy.productosservice.controller;
import com.stefy.productosservice.model.Producto;
import com.stefy.productosservice.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    @Autowired
    private ProductoRepository repository;

    @GetMapping
    public List<Producto> listar() { return repository.findAll(); }

    @PostMapping
    public Producto guardar(@RequestBody Producto p) { return repository.save(p); }
}