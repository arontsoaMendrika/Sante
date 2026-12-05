package main.java.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "patient")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_patient;

    private String nom;
    private String prenom;
    @ManyToOne
    @JoinColumn(name = "id_sexe")
    private Sexe sexe;
    private LocalDate date_naissance;
    private String lieu_naissance;
    private String nom_pere;
    private String nom_mere;
    private String nationalite;
    @ManyToOne
    @JoinColumn(name = "id_situation")
    private SituationMatrimoniale situation;
    private String profession;
    private String adresse;
    private String telephone;
    private String email;

    public Patient() {
    }

    public int getIdPatient() {
        return id_patient;
    }

    public void setIdPatient(int id_patient) {
        this.id_patient = id_patient;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Sexe getSexe() {
        return sexe;
    }

    public void setSexe(Sexe sexe) {
        this.sexe = sexe;
    }

    public LocalDate getDateNaissance() {
        return date_naissance;
    }

    public void setDateNaissance(LocalDate date_naissance) {
        this.date_naissance = date_naissance;
    }

    public String getLieuNaissance() {
        return lieu_naissance;
    }

    public void setLieuNaissance(String lieu_naissance) {
        this.lieu_naissance = lieu_naissance;
    }

    public String getNomPere() {
        return nom_pere;
    }

    public void setNomPere(String nom_pere) {
        this.nom_pere = nom_pere;
    }

    public String getNomMere() {
        return nom_mere;
    }

    public void setNomMere(String nom_mere) {
        this.nom_mere = nom_mere;
    }

    public String getNationalite() {
        return nationalite;
    }

    public void setNationalite(String nationalite) {
        this.nationalite = nationalite;
    }

    public SituationMatrimoniale getSituation() {
        return situation;
    }

    public void setSituation(SituationMatrimoniale situation) {
        this.situation = situation;
    }

    public String getProfession() {
        return profession;
    }

    public void setProfession(String profession) {
        this.profession = profession;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
