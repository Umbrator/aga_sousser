package aga_sousser.aga_sousser.daos;

public class UtilisateurDao {
    private int ID;
    private String nom;
    private String email;
    private String motDePasse;
    private String role;

    
    public int getID() {
        return ID;
    }
    public String getNom() {
        return nom;
    }
    public String getEmail() {
        return email;
    }
    public String getMotDePasse() {
        return motDePasse;
    }
    public String getRole() {
        return role;
    }

    public void setID(int iD) {
        ID = iD;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }
    public void setRole(String role) {
        this.role = role;
    }
}
