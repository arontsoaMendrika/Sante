package main.java.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import main.java.model.Patient;

public interface PatientRepository extends JpaRepository<Patient, Integer> {

    List<Patient> findAllByOrderByNomAscPrenomAsc();
}
