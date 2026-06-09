package com.banglagym.gym.service;

import com.banglagym.gym.model.SalaryPayment;
import com.banglagym.gym.repository.SalaryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

@Service
public class SalaryService {

    private final SalaryRepository salaryRepository;

    public SalaryService(SalaryRepository salaryRepository) {
        this.salaryRepository = salaryRepository;
    }

    public List<SalaryPayment> list(Long gymId, String trainerId) {
        return salaryRepository.findByGymIdAndTrainerIdOrderByDateDesc(gymId, trainerId);
    }

    public SalaryPayment create(Long gymId, SalaryPayment incoming) {
        if (incoming.getTrainerId() == null || incoming.getTrainerId().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "trainerId is required.");
        }
        incoming.setId(UUID.randomUUID().toString());
        incoming.setGymId(gymId);
        if (incoming.getDate() == null || incoming.getDate().isBlank()) {
            incoming.setDate(LocalDate.now().toString());
        }
        if (incoming.getForMonth() == null || incoming.getForMonth().isBlank()) {
            incoming.setForMonth(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM")));
        }
        return salaryRepository.save(incoming);
    }
}
