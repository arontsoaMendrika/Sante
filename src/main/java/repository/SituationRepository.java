package main.java.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import main.java.model.SituationMatrimoniale;

public interface SituationRepository extends JpaRepository<SituationMatrimoniale, Integer> {
}
