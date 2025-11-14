package com.salesianostriana.dam.apirestspringboot.service;


import com.salesianostriana.dam.apirestspringboot.model.Monumento;
import com.salesianostriana.dam.apirestspringboot.repository.MonumentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MonumentoService {

    @Autowired
    private MonumentoRepository monumentoRepository;

    public List<Monumento> getAllMonumentos() {
        return monumentoRepository.findAll();
    }

    public Optional<Monumento> getMonumentoById(Long id) {
        return monumentoRepository.findById(id);
    }

    public Monumento createMonumento(Monumento monumento) {
        return monumentoRepository.save(monumento);
    }

    public Monumento updateMonumento(Long id, Monumento monumentoDetails) {

        Monumento monumento = monumentoRepository.findById(id).orElseThrow(() -> new RuntimeException("Monumento no encontrado con id: " + id));
        monumento.setCodigoPais(monumentoDetails.getCodigoPais());
        monumento.setNombrePais(monumentoDetails.getNombrePais());
        monumento.setCiudad(monumentoDetails.getCiudad());
        monumento.setLatitud(monumentoDetails.getLatitud());
        monumento.setLongitud(monumentoDetails.getLongitud());
        monumento.setNombre(monumentoDetails.getNombre());
        monumento.setDescripcion(monumentoDetails.getDescripcion());
        monumento.setUrlFoto(monumentoDetails.getUrlFoto());

        return monumentoRepository.save(monumento);
    }

    public void deleteMonumento(Long id) {
        monumentoRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return monumentoRepository.existsById(id);
    }
}