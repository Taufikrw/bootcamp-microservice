package org.bootcamp.schedulerservice.services.impl;

import feign.FeignException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bootcamp.schedulerservice.exceptions.DataNotFoundException;
import org.bootcamp.schedulerservice.rest.PokemonClient;
import org.bootcamp.schedulerservice.services.SchedulerService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class SchedulerServiceImpl implements SchedulerService {
    private final PokemonClient pokemonClient;

    @Scheduled(cron = "${scheduler.test.cron}")
    public void syncPokemonScheduler() {
        try {
            pokemonClient.syncDataPokemon();
            log.info("Sukses");
        } catch (FeignException e) {
            log.error("Error calling Pokemon API: {}", e.getMessage());
        }
    }
}
