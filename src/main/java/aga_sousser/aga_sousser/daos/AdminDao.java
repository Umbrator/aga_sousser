package aga_sousser.aga_sousser.daos;

public class AdminDao {
    private int IDAdmin;
    private String InformationSupplementaire;
    
    public int getIDAdmin() {
        return IDAdmin;
    }
    public String getInformationSupplementaire() {
        return InformationSupplementaire;
    }
    public void setIDAdmin(int iDAdmin) {
        IDAdmin = iDAdmin;
    }
    public void setInformationSupplementaire(String informationSupplementaire) {
        InformationSupplementaire = informationSupplementaire;
    }
}
