package aga_sousser.aga_sousser.entities;

import java.util.List;

import jakarta.persistence.*;

@Entity
public class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String name;

    @Column
    private String prenom;

    @Column
    private String email;

    @Column
    private String password;

    @ManyToMany(mappedBy = "participants")
    private List<Formation> formationsInscrites;

    public Long getId(){
        return this.id;
    }
    public void setId(Long id){
        this.id = id;
    }

    public String getName(){
        return this.name;
    }
    public void setName(String name){
        this.name = name;
    }

    public String getPrenom(){
        return this.prenom;
    }
    public void setPrenom(String prenom){
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelephone() {
        return password;
    }
    
    public void setTelephone(String password) {
        this.password = password;
    }

}
