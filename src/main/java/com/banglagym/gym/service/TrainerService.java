package com.banglagym.gym.service;

import com.banglagym.gym.model.Trainer;
import com.banglagym.gym.repository.TrainerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class TrainerService {

    private final TrainerRepository trainerRepository;

    public TrainerService(TrainerRepository trainerRepository) {
        this.trainerRepository = trainerRepository;
    }

    public List<Trainer> list(Long gymId) {
        return trainerRepository.findByGymId(gymId);
    }

    public Trainer create(Long gymId, Trainer incoming) {
        if (incoming.getFullName() == null || incoming.getFullName().trim().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Trainer name is required.");
        }
        incoming.setId(UUID.randomUUID().toString());
        incoming.setGymId(gymId);
        if (incoming.getStatus() == null || incoming.getStatus().isBlank()) {
            incoming.setStatus("Active");
        }
        if (incoming.getJoinDate() == null || incoming.getJoinDate().isBlank()) {
            incoming.setJoinDate(LocalDate.now().toString());
        }
        return trainerRepository.save(incoming);
    }

    public Trainer update(Long gymId, String id, Trainer incoming) {
        Trainer existing = trainerRepository.findByIdAndGymId(id, gymId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Trainer not found."));
        existing.setFullName(incoming.getFullName());
        existing.setPhone(incoming.getPhone());
        existing.setGender(incoming.getGender());
        existing.setAddress(incoming.getAddress());
        existing.setSpecialization(incoming.getSpecialization());
        existing.setMonthlySalary(incoming.getMonthlySalary());
        existing.setStatus(incoming.getStatus());
        return trainerRepository.save(existing);
    }

    public void delete(Long gymId, String id) {
        Trainer existing = trainerRepository.findByIdAndGymId(id, gymId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Trainer not found."));
        trainerRepository.delete(existing);
    }
}
