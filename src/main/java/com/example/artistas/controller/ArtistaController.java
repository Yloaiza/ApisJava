package com.example.artistas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.artistas.model.Artista;
import com.example.artistas.model.CostoFunciones;
import com.example.artistas.service.ArtistaService;

@RestController
@RequestMapping("/api/artistas")
public class ArtistaController {

    @Autowired
    private ArtistaService servicio;

    // Ruta para crear un artista
    @PostMapping("/crear")
    public Artista crear(
            @RequestParam String nombre,
            @RequestParam String apellido,
            @RequestParam String generoArtistico) {

        return servicio.registrarArtista(nombre, apellido, generoArtistico);
    }

    // Listar artistas
    @GetMapping
    public List<Artista> listar() {
        return servicio.obtenerArtistas();
    }

    // Registrar costos a un artista
    @PostMapping("/{id}/costos")
    public Artista registrarCostos(
            @PathVariable Long id,
            @RequestBody CostoFunciones costoFunciones) {

        return servicio.registrarArtistaConCostos(id, costoFunciones);
    }

    // Obtener costo por tipo
    @GetMapping("/{id}/costoHora")
    public Double obtenerCostoHora(
            @PathVariable Long id,
            @RequestParam String tipo) {

        return servicio.calcularCostoTotal(id, tipo);
    }

    @GetMapping("/{id}/calcular")
public Double calcularCosto(
        @PathVariable Long id,
        @RequestParam String tipo,
        @RequestParam int horas) {

    return servicio.calcularCostoTotal(id, tipo, horas);
}
    
}
