package main.java.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import main.java.model.Patient;
import main.java.model.Sexe;
import main.java.model.SituationMatrimoniale;
import main.java.repository.PatientRepository;
import main.java.repository.SexeRepository;
import main.java.repository.SituationRepository;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private SexeRepository sexeRepository;

    @Autowired
    private SituationRepository situationRepository;

    @Autowired
    private PatientQueueProducer patientQueueProducer;

    public List<Patient> lister() {
        return patientRepository.findAllByOrderByNomAscPrenomAsc();
    }

    public Patient trouver(int id) {
        return patientRepository.findById(id).orElse(null);
    }

  public List<Sexe> listerSexes() {
        List<Sexe> l = new java.util.ArrayList<>(sexeRepository.findAll());
        l.sort(java.util.Comparator.comparingInt(Sexe::getIdSexe));
        return l;
    }


   public List<SituationMatrimoniale> listerSituations() {
        List<SituationMatrimoniale> l = new java.util.ArrayList<>(situationRepository.findAll());
        l.sort(java.util.Comparator.comparingInt(SituationMatrimoniale::getIdSituation));
        return l;
    }

    @Transactional
    public String enregistrer(Patient patient) {
        if (patient.getNom() == null || patient.getNom().isBlank()) {
            return "Le nom est obligatoire";
        }
        if (patient.getPrenom() == null || patient.getPrenom().isBlank()) {
            return "Le prénom est obligatoire";
        }
        if (patient.getDateNaissance() == null) {
            return "La date de naissance est obligatoire";
        }

        Sexe sexeSaisi = patient.getSexe();
        if (sexeSaisi == null || sexeSaisi.getIdSexe() <= 0) {
            return "Le sexe est obligatoire";
        }
        Sexe sexe = sexeRepository.findById(sexeSaisi.getIdSexe()).orElse(null);
        if (sexe == null) {
            return "Le sexe sélectionné est invalide";
        }
        patient.setSexe(sexe);

        SituationMatrimoniale situationSaisie = patient.getSituation();
        if (situationSaisie == null || situationSaisie.getIdSituation() <= 0) {
            patient.setSituation(null);
        } else {
            SituationMatrimoniale situation = situationRepository
                    .findById(situationSaisie.getIdSituation()).orElse(null);
            if (situation == null) {
                return "La situation matrimoniale sélectionnée est invalide";
            }
            patient.setSituation(situation);
        }

        boolean nouveau = patient.getIdPatient() == 0;
        Patient patientEnregistre = patientRepository.save(patient);

        // Sprint 3 : on envoie l'id dans RabbitMQ seulement APRES le commit,
        // sinon le consumer pourrait lire un id qui n'existe pas encore en base.
        if (nouveau) {
            int id = patientEnregistre.getIdPatient();
            TransactionSynchronizationManager.registerSynchronization(
                    new TransactionSynchronization() {
                        @Override
                        public void afterCommit() {
                            patientQueueProducer.publier(id);
                        }
                    });
        }
        return null;
    }

    @Transactional
    public void supprimer(int id) {
        patientRepository.deleteById(id);
    }
}
