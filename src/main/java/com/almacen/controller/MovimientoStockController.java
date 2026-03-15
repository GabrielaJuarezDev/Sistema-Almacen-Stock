package com.almacen.controller;

import com.almacen.entity.MovimientoStock;
import com.almacen.entity.Producto;
import com.almacen.repository.MovimientoStockRepository;
import com.almacen.repository.ProductoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/movimientos")
@CrossOrigin(origins = "*")
public class MovimientoStockController {

    private final MovimientoStockRepository movimientoRepo;
    private final ProductoRepository productoRepo;

    public MovimientoStockController(MovimientoStockRepository movimientoRepo, ProductoRepository productoRepo) {
        this.movimientoRepo = movimientoRepo;
        this.productoRepo = productoRepo;
    }

    @GetMapping
    public List<MovimientoStock> listar() {
        return movimientoRepo.findAll();
    }

    @PostMapping
    public ResponseEntity<MovimientoStock> crear(@RequestBody MovimientoStock movimiento) {
        Producto p = productoRepo.findById(movimiento.getProducto().getId()).orElse(null);
        if (p == null) return ResponseEntity.badRequest().build();
        int cant = movimiento.getCantidad();
        if ("ENTRADA".equals(movimiento.getTipo())) {
            p.setStockActual(p.getStockActual() + cant);
        } else if ("SALIDA".equals(movimiento.getTipo())) {
            p.setStockActual(Math.max(0, p.getStockActual() - cant));
        }
        productoRepo.save(p);
        movimiento.setProducto(p);
        return ResponseEntity.ok(movimientoRepo.save(movimiento));
    }
}
