package aga_sousser.aga_sousser.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;


@Entity

public class CentreFormation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column()
    private String nameCenter;

    @JsonIgnoreProperties("centreFormation")
    @OneToMany(mappedBy = "centreFormation", fetch = FetchType.LAZY)
    private List<SalleFormation> salles;

    //liste des formations

    public List<SalleFormation> getSalles() {
        return salles;
    }
    public void setSalles(List<SalleFormation> salles) {
        this.salles = salles;
    }
    public Long getId(){
        return this.id;
    }
    public void setId(Long id){
        this.id = id;
    }
    public String getNameCenter(){
        return this.nameCenter;
    }
    public void setNameCenter(String nameCenter){
        this.nameCenter = nameCenter;
    }
    
    
}
