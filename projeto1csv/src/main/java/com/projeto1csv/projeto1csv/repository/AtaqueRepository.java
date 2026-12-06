package com.projeto1csv.projeto1csv.repository;

import com.projeto1csv.projeto1csv.model.AtaqueCibernetico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AtaqueRepository extends JpaRepository<AtaqueCibernetico, Long> {
    List<AtaqueCibernetico> findAllByFingerprintIsNull();

    @Query("select ataque.fingerprint from AtaqueCibernetico ataque where ataque.fingerprint is not null")
    List<String> findFingerprints();
}
