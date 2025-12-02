package aga_sousser.aga_sousser.entities;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class formations {
    @Id
    @GeneratedValue
    Integer id;


    @ManyToOne
    @JoinColumn(referencedColumnName = "IDFormateur")
    private int IDFormation;

    @Column
    private String titre;

    @Column
    private String description;
    @Column
    private Date dateDebut;
    @Column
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
    

