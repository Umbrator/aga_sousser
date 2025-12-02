package aga_sousser.aga_sousser.daos;

import java.util.Date;

import aga_sousser.aga_sousser.entities.Utilisateur;

public class InscriptoinDao {
    private int IDInscription;
    private Utilisateur utilisateur;
    private int IdFormation ;
    private Date dateInscription;
    private String statut;
    public int getIDInscription() {
        return IDInscription;
    }
    public Utilisateur getUtilisateur() {
        return utilisateur;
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
    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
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
