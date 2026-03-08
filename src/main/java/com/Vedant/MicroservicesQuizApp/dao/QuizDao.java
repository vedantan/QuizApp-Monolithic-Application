package com.Vedant.MicroservicesQuizApp.dao;

import com.Vedant.MicroservicesQuizApp.entity.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizDao extends JpaRepository<Quiz,Integer> {
}
