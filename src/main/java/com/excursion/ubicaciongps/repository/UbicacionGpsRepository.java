package com.excursion.ubicaciongps.repository;

import com.excursion.ubicaciongps.model.UbicacionGps;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.List;

@Repository
public class UbicacionGpsRepository {

    @Autowired
    private JdbcTemplate jdbc;

    public List<UbicacionGps> findAll() {
        return jdbc.query("SELECT * FROM TBL_UBICACION_GPS", (rs, rowNum) -> {
            UbicacionGps u = new UbicacionGps();
            u.setIdUbicacion(rs.getLong("ID_UBICACION"));
            u.setLatitud(rs.getDouble("LATITUD"));
            u.setLongitud(rs.getDouble("LONGITUD"));
            u.setFechaRegistro(rs.getDate("FECHA_REGISTRO").toLocalDate());
            u.setDescripcion(rs.getString("DESCRIPCION"));
            u.setIdParada(rs.getLong("ID_PARADA"));
            return u;
        });
    }

    public UbicacionGps findById(Long id) {
        return jdbc.queryForObject("SELECT * FROM TBL_UBICACION_GPS WHERE ID_UBICACION = ?",
            new Object[]{id},
            (rs, rowNum) -> {
                UbicacionGps u = new UbicacionGps();
                u.setIdUbicacion(rs.getLong("ID_UBICACION"));
                u.setLatitud(rs.getDouble("LATITUD"));
                u.setLongitud(rs.getDouble("LONGITUD"));
                u.setFechaRegistro(rs.getDate("FECHA_REGISTRO").toLocalDate());
                u.setDescripcion(rs.getString("DESCRIPCION"));
                u.setIdParada(rs.getLong("ID_PARADA"));
                return u;
            });
    }

    public void save(UbicacionGps u) {
        jdbc.update("INSERT INTO TBL_UBICACION_GPS (LATITUD, LONGITUD, FECHA_REGISTRO, DESCRIPCION, ID_PARADA) VALUES (?, ?, ?, ?, ?)",
            u.getLatitud(), u.getLongitud(), Date.valueOf(u.getFechaRegistro()), u.getDescripcion(), u.getIdParada());
    }

    public void update(UbicacionGps u) {
        jdbc.update("UPDATE TBL_UBICACION_GPS SET LATITUD = ?, LONGITUD = ?, FECHA_REGISTRO = ?, DESCRIPCION = ?, ID_PARADA = ? WHERE ID_UBICACION = ?",
            u.getLatitud(), u.getLongitud(), Date.valueOf(u.getFechaRegistro()), u.getDescripcion(), u.getIdParada(), u.getIdUbicacion());
    }

    public void delete(Long id) {
        jdbc.update("DELETE FROM TBL_UBICACION_GPS WHERE ID_UBICACION = ?", id);
    }
}