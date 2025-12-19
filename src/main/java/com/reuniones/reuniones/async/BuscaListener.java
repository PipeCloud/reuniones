package com.reuniones.reuniones.async;

import org.springframework.stereotype.Component;

import com.reuniones.reuniones.models.Persona;
import com.reuniones.reuniones.models.Reunion;
import com.reuniones.reuniones.services.PersonaService;
import com.reuniones.reuniones.services.ReunionService;

import tools.jackson.databind.ObjectMapper;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class BuscaListener {
    private static final Logger LOG = LoggerFactory.getLogger(BuscaListener.class);

    private final ObjectMapper objectMapper;
    private final PersonaService personaService;
    private final ReunionService reunionService;

    public BuscaListener(ObjectMapper objectMapper, PersonaService personaService, ReunionService reunionService) {
        this.objectMapper = objectMapper;
        this.personaService = personaService;
        this.reunionService = reunionService;
    }

    public void recibirMensaje(String mensaje) {
        try {
            InfoBusca infoBusca = objectMapper.readValue(mensaje, InfoBusca.class);
            Optional<Persona> persona = personaService.getByID(infoBusca.getIdAsistente());
            if (persona.isEmpty()) {
                LOG.error("Persona no encontrada");
                return;
            }
            Optional<Reunion> reunion = reunionService.getByID(infoBusca.getIdReunion());
            if (reunion.isEmpty()) {
                LOG.error("Reunion no encontrada");
                return;
            }
            LOG.info("{} {} tiene una reunion a las {}", persona.get().getNombre(), persona.get().getApellidos(),
                    reunion.get().getFecha());

        } catch (Exception e) {
            LOG.error("Error al recibir mensaje: " + e.getMessage());
        }
    }

}
