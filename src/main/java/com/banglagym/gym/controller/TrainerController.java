package com.banglagym.gym.controller;

import com.banglagym.gym.model.Trainer;
import com.banglagym.gym.security.AuthUser;
import com.banglagym.gym.service.TrainerService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trainers")
public class TrainerController {

    private final TrainerService trainerService;

    public TrainerController(TrainerService trainerService) {
        this.trainerService = trainerService;
    }

    @GetMapping
    public List<Trainer> all(@AuthenticationPrincipal AuthUser user) {
        return trainerService.list(user.gymId());
    }

    @PostMapping
    public Trainer create(@AuthenticationPrincipal AuthUser user, @RequestBody Trainer trainer) {
        return trainerService.create(user.gymId(), trainer);
    }

    @PutMapping("/{id}")
    public Trainer update(@AuthenticationPrincipal AuthUser user,
                          @PathVariable String id,
                          @RequestBody Trainer trainer) {
        return trainerService.update(user.gymId(), id, trainer);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@AuthenticationPrincipal AuthUser user, @PathVariable String id) {
        trainerService.delete(user.gymId(), id);
        return ResponseEntity.ok().build();
    }
}
