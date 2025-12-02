package aga_sousser.aga_sousser.entities;
import java.util.Date;



public class commentaires {
    private int IDCommentaire;
    private int utilisateur;
    private int IdFormation ;
    private String texte;
    private Date dateCommentaire;
    private boolean approuve;
    public int getIDCommentaire() {
        return IDCommentaire;
    }
    public int getUtilisateur() {
        return utilisateur;
    }
    public int getIdFormation() {
        return IdFormation;
    }
    public String getTexte() {
        return texte;
    }
    public Date getDateCommentaire() {
        return dateCommentaire;
    }
    public boolean isApprouve() {
        return approuve;
    }
    public void setIDCommentaire(int iDCommentaire) {
        IDCommentaire = iDCommentaire;
    }
    public void setUtilisateur(int utilisateur) {
        this.utilisateur = utilisateur;
    }
    public void setIdFormation(int idFormation) {
        IdFormation = idFormation;
    }
    public void setTexte(String texte) {
        this.texte = texte;
    }
    public void setDateCommentaire(Date dateCommentaire) {
        this.dateCommentaire = dateCommentaire;
    }
    public void setApprouve(boolean approuve) {
        this.approuve = approuve;
    }

    
}
   
    

