package main.java.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import main.java.model.Sexe;

public interface SexeRepository extends JpaRepository<Sexe, Integer> {
}
