package aga_sousser.aga_sousser.entities;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="inscriptoins")
public class Inscriptoin {
    @Id
    @GeneratedValue(generator = "INSCRIPTOINS_GENERATOR")
    @SequenceGenerator(
        name = "INSCRIPTOINS_GENERATOR",
        sequenceName = ""
    )
    private int IDInscription;
    
    private int Idutilisateur;
    private int IdFormation ;
    private Date dateInscription;
    private String statut;
    public int getIDInscription() {
        return IDInscription;
    }
    public int getUtilisateur() {
        return Idutilisateur;
    }
    public int getIdFormation() {
        return IdFormation;
    }
    public Date getDateInscription() {
        return dateInscription;
    }
    public String getStatut() {
        return statut;
    }
    public void setIDInscription(int iDInscription) {
        IDInscription = iDInscription;
    }
    public void setUtilisateur(int utilisateur) {
        this.Idutilisateur = utilisateur;
    }
    public void setIdFormation(int idFormation) {
        IdFormation = idFormation;
    }
    public void setDateInscription(Date dateInscription) {
        this.dateInscription = dateInscription;
    }
    public void setStatut(String statut) {
        this.statut = statut;
    }

    
}
