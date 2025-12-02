package aga_sousser.aga_sousser.daos;

import java.util.Date;

import jakarta.persistence.Id;

public class formationsDao {
     @Id
    private int IDFormation;
    private String titre;
    private String description;
    private Date dateDebut;
    private double cout;
    
    public int getIDFormation() {
        return IDFormation;
    }
    public String getTitre() {
        return titre;
    }
    public String getDescription() {
        return description;
    }
    public Date getDateDebut() {
        return dateDebut;
    }
    public double getCout() {
        return cout;
    }
    public void setIDFormation(int iDFormation) {
        IDFormation = iDFormation;
    }
    public void setTitre(String titre) {
        this.titre = titre;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }
    public void setCout(double cout) {
        this.cout = cout;
    }
}
