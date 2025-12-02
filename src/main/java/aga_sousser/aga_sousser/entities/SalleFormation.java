package aga_sousser.aga_sousser.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;

@Entity
public class SalleFormation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String numeroSall;

    @ManyToOne
    @JoinColumn(name = "id_centre")
    private CentreFormation centreFormation;

    @JsonIgnoreProperties("salleFormation")
    @OneToMany(mappedBy = "salleFormation")
    private List<Formation> formations;

    public Long getId(){
        return this.id;
    }
    public void setId(Long id){
        this.id = id;
    }

    public String getNumeroSall(){
        return this.numeroSall;
    }

    public void setNumeroSall(String numeroSall){
        this.numeroSall = numeroSall;
    }

    public CentreFormation getCentreFormation() {
        return centreFormation;
    }
    
    public void setCentreFormation(CentreFormation centreFormation) {
        this.centreFormation = centreFormation;
    }
}