package com.hangulflow.hangulflow.service;

import com.hangulflow.hangulflow.model.VocabularyCard;
import com.hangulflow.hangulflow.repository.UserRepository;
import com.hangulflow.hangulflow.repository.VocabularyCardRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Vector;

@Service
public class VocabularyService {
    private final VocabularyCardRepository vocabularyCardRepository;

    @Autowired
    public VocabularyService(VocabularyCardRepository vocabularyCardRepository) {
        this.vocabularyCardRepository = vocabularyCardRepository;
    }

//
//    Actualizează cardul conform algoritmului SM-2.
//    quality scor între 0 și 5 (0-2 = uitat/greu -> reset la 1 zi; 3 = ok; 4 = bine; 5 = foarte ușor)
//
    @Transactional
    public VocabularyCard reviewCard(Long cardId, int quality){
        if( quality<1 || quality>5){
            throw new IllegalArgumentException("Quality must be between 1 and 5 (inclusive)!");
        }

        VocabularyCard card= vocabularyCardRepository.findById(cardId)
                .orElseThrow(()-> new IllegalArgumentException("Vocabulary Card Id not found!"));

        double easeFactor= card.getEaseFactor();
        int intervalDays=card.getIntervalDays();

        if(quality<3){
            intervalDays=1;
        } else{
            if(intervalDays==1){
                intervalDays=3;
            }else{
                intervalDays= (int) Math.round(intervalDays * easeFactor);
            }
        }

        double newEase= easeFactor + (0.1 - (5 - quality) * (0.08 + (5 - quality) * 0.02));
        card.setEaseFactor(Math.max(1.3,newEase));
        card.setIntervalDays(intervalDays);
        card.setNextReviewDate(LocalDate.now().plusDays(intervalDays));

        return vocabularyCardRepository.save(card);

    }
}
