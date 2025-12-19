package com.reuniones.reuniones.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.reuniones.reuniones.data.ReunionRepository;
import com.reuniones.reuniones.models.Reunion;

@Service
public class ReunionService {

    private final ReunionRepository reunionRepository;

    public ReunionService(ReunionRepository reunionRepository) {
        this.reunionRepository = reunionRepository;
    }

    public List<Reunion> getAllReuniones() {
        return reunionRepository.findAll();
    }

    public Optional<Reunion> getByID(Long id) {
        return reunionRepository.findById(id);
    }

}
