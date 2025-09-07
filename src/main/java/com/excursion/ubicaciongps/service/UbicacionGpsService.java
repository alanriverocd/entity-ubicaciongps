package com.excursion.ubicaciongps.service;

import com.excursion.ubicaciongps.model.UbicacionGps;
import com.excursion.ubicaciongps.repository.UbicacionGpsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UbicacionGpsService {

    @Autowired
    private UbicacionGpsRepository repo;

    public List<UbicacionGps> listar() {
        return repo.findAll();
    }

    public UbicacionGps obtener(Long id) {
        return repo.findById(id);
    }

    public void guardar(UbicacionGps u) {
        repo.save(u);
    }

    public void actualizar(UbicacionGps u) {
        repo.update(u);
    }

    public void eliminar(Long id) {
        repo.delete(id);
    }
}