package com.hangulflow.hangulflow.repository;

import com.hangulflow.hangulflow.model.VocabularyCard;
import org.aspectj.apache.bcel.generic.LOOKUPSWITCH;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface VocabularyCardRepository extends JpaRepository<VocabularyCard, Long> {
    //  doar cartonașele scadente azi (nextReviewDate <= azi) pentru sesiunea de recapitulare
    List<VocabularyCard> findByUserIdAndNextReviewDateLessThanEqual(Long userId, LocalDate date);

    // Toate cuvintele salvate de utilizator
    List<VocabularyCard> findByUserIdOrderByIdDesc(Long userId);

}
