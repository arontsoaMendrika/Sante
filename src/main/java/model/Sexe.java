package main.java.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "sexe")
public class Sexe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_sexe;

    private String sexe;

    public Sexe() {
    }

    public int getIdSexe() {
        return id_sexe;
    }

    public void setIdSexe(int id_sexe) {
        this.id_sexe = id_sexe;
    }

    public String getSexe() {
        return sexe;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }
}
