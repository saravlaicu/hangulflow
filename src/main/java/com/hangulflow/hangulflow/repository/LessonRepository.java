package com.hangulflow.hangulflow.repository;

import com.hangulflow.hangulflow.model.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LessonRepository extends JpaRepository<Lesson,Long> {
    List<Lesson> findByUserIdOrderByCreatedAtDesc(Long userId);
    List<Lesson> findByUserIdAndCompletedFalseOrderByCreatedAtAsc(Long userId);
}
