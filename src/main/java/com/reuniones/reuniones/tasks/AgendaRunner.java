package com.reuniones.reuniones.tasks;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.reuniones.reuniones.services.ReunionService;

@Component
public class AgendaRunner implements ApplicationRunner {
    private static final Logger LOG = LoggerFactory.getLogger(AgendaRunner.class);

    @Autowired
    private ReunionService reunionService;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        LOG.info("Cargando reuniones...");
        reunionService.getAllReuniones().forEach(reunion -> LOG.info(reunion.toString()));
        LOG.info("Fin del cargado de reuniones");
    }

}
