package com.example.repository;

import com.example.entity.Participant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ParticipantRepository extends JpaRepository<Participant, Long> {

    List<Participant> findAllByOrderByCreatedAtDesc();

    @Query("SELECT COUNT(p) FROM Participant p")
    Long countParticipants();
}