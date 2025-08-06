package com.chatbot.emiglia.repository;

import com.chatbot.emiglia.entity.Psychologist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PsychoRepository extends JpaRepository <Psychologist, Long> {
    Long id(Long id);
}
