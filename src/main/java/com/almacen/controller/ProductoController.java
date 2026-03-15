package com.almacen.controller;

import com.almacen.entity.Producto;
import com.almacen.repository.ProductoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ProductoController {

    private final ProductoRepository repository;

    public ProductoController(ProductoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Producto> listar() {
        return repository.findAll();
    }

    @GetMapping("/bajo-stock")
    public List<Producto> bajoStock() {
        return repository.findAll().stream()
                .filter(p -> p.getStockMinimo() != null && p.getStockActual() <= p.getStockMinimo())
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtener(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Producto crear(@RequestBody Producto producto) {
        return repository.save(producto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(@PathVariable Long id, @RequestBody Producto producto) {
        return repository.findById(id)
                .map(p -> {
                    producto.setId(id);
                    return ResponseEntity.ok(repository.save(producto));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
