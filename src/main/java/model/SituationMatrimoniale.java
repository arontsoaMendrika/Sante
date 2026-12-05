package main.java.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "situation_matrimoniale")
public class SituationMatrimoniale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_situation;

    private String situation;

    public SituationMatrimoniale() {
    }

    public int getIdSituation() {
        return id_situation;
    }

    public void setIdSituation(int id_situation) {
        this.id_situation = id_situation;
    }

    public String getSituation() {
        return situation;
    }

    public void setSituation(String situation) {
        this.situation = situation;
    }
}
