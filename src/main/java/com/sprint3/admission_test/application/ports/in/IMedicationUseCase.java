package com.sprint3.admission_test.application.ports.in;

import com.sprint3.admission_test.domain.model.Medication;

import java.time.LocalDate;
import java.util.List;

public interface IMedicationUseCase {
    Medication getMedicationById(Long id);

    Medication postMedication(Medication postMedication);

    List<Medication> getMedicationByCategory(Long id, LocalDate expiration_after);
}
