package com.hangulflow.hangulflow.repository;

import com.hangulflow.hangulflow.model.TutorMemory;
import org.aspectj.apache.bcel.generic.LOOKUPSWITCH;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.crypto.spec.OAEPParameterSpec;
import java.util.Optional;

public interface TutorMemoryRepository extends JpaRepository<TutorMemory, Long> {
    Optional<TutorMemory> findByUserId(Long userId);
}
