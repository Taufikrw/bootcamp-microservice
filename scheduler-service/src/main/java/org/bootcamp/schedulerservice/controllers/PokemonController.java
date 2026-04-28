package org.bootcamp.schedulerservice.controllers;

import lombok.RequiredArgsConstructor;
import org.bootcamp.schedulerservice.dto.response.BaseResponse;
import org.bootcamp.schedulerservice.services.SchedulerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/scheduler")
@RequiredArgsConstructor
public class PokemonController {
    private final SchedulerService schedulerService;

    @GetMapping("/pokemon/sync")
    public ResponseEntity<BaseResponse<Object>> syncPokemon() {
        schedulerService.syncPokemonScheduler();
        BaseResponse<Object> res = BaseResponse.success("Success Get Pokemon", null);
        return ResponseEntity.ok(res);
    }
}
