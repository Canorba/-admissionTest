package com.sprint3.admission_test.infrastructure.adapter.in.web;

import com.sprint3.admission_test.application.ports.in.IMedicationUseCase;
import com.sprint3.admission_test.domain.model.Medication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/medications")
public class MedicationController {

    @Autowired
    private IMedicationUseCase medicationUseCase;

    @GetMapping("/{id}")
    public ResponseEntity<Medication> getMedicationById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(medicationUseCase.getMedicationById(id));
    }

    @PostMapping()
    public ResponseEntity<Medication> postMedicationById(@RequestBody Medication medicationDto) {
        return ResponseEntity.status(HttpStatus.OK).body(medicationUseCase.postMedication(medicationDto));
    }

    @GetMapping("/category/{id}")
    public ResponseEntity<List<Medication>> getMedicationByCategory(@PathVariable Long id,
                                                                    @RequestParam LocalDate expiration_after) {
        return ResponseEntity.status(HttpStatus.OK).body(medicationUseCase
                .getMedicationByCategory(id, expiration_after));
    }
}