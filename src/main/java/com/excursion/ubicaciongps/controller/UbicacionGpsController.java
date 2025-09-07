package com.excursion.ubicaciongps.controller;

import com.excursion.ubicaciongps.model.UbicacionGps;
import com.excursion.ubicaciongps.service.UbicacionGpsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ubicaciones")
public class UbicacionGpsController {

    @Autowired
    private UbicacionGpsService service;

    @GetMapping
    public List<UbicacionGps> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public UbicacionGps obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PostMapping
    public void guardar(@RequestBody UbicacionGps u) {
        service.guardar(u);
    }

    @PutMapping("/{id}")
    public void actualizar(@PathVariable Long id, @RequestBody UbicacionGps u) {
        u.setIdUbicacion(id);
        service.actualizar(u);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}