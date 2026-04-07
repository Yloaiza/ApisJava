package com.example.artistas.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.artistas.model.Artista;
import com.example.artistas.model.CostoFunciones;

@Service
public class ArtistaService {

    private List<Artista> artistas = new ArrayList<>();
    private Long contadorId = 1L;

    // Registrar un nuevo artista
    public Artista registrarArtista(String nombre, String apellido, String generoArtistico) {
        Artista artista = new Artista(contadorId++, nombre, apellido, generoArtistico);
        artistas.add(artista);
        return artista;
    }

    // Obtener la lista de artistas
    public List<Artista> obtenerArtistas() {
        return artistas;
    }

    // Obtener un Artista por ID (corregido)
    public Optional<Artista> obtenerArtistaPorId(Long id) {
        return artistas.stream()
                .filter(a -> a.getId() != null && a.getId().longValue() == id.longValue())
                .findFirst();
    }

    // Registrar costos para un artista específico
    public Artista registrarArtistaConCostos(Long id, CostoFunciones costoFunciones) {
        Optional<Artista> artistaOpt = obtenerArtistaPorId(id);

        if (artistaOpt.isPresent()) {
            Artista artista = artistaOpt.get();
            artista.setCostoFunciones(costoFunciones);
            return artista;
        } else {
            throw new RuntimeException("Artista no encontrado con ID: " + id);
        }
    }

    // Obtener costo por tipo (lo que necesitas para el endpoint)
public Double calcularCostoTotal(Long id, String tipo, int horas) {

    Artista artista = obtenerArtistaPorId(id)
            .orElseThrow(() -> new RuntimeException("Artista no encontrado"));

    CostoFunciones costos = artista.getCostoFunciones();

    if (costos == null) {
        throw new RuntimeException("El artista no tiene costos definidos");
    }

    double costoPorHora;

    switch (tipo.toLowerCase()) {
        case "familiar":
            costoPorHora = costos.getFamiliar();
            break;
        case "empresarial":
            costoPorHora = costos.getEmpresarial();
            break;
        case "infantil":
            costoPorHora = costos.getInfantil();
            break;
        default:
            throw new RuntimeException("Tipo no válido");
    }

    return costoPorHora * horas;
}
}