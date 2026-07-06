package com.sprint3.admission_test.infrastructure.adapter.out.persistence.jpaRepository;

import com.sprint3.admission_test.domain.model.Medication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MedicationJpaRepository extends JpaRepository<Medication, Long> {

    @Query(value = "SELECT m.* FROM medications m " +
            "INNER JOIN categories c ON m.category_id = c.id " +
            "WHERE c.id = :id AND m.expiration_date > :expiration_after",
            nativeQuery = true)
    List<Medication> findByCategory(@Param("id") Long id, @Param("expiration_after") LocalDate expiration_after);

}
