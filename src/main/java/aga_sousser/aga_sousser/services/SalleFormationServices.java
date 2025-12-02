package aga_sousser.aga_sousser.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import aga_sousser.aga_sousser.Repositories.SalleFormationRepositories;
import aga_sousser.aga_sousser.entities.SalleFormation;

@Service
public class SalleFormationServices {
    
    @Autowired
    private SalleFormationRepositories sFormationRepositories;

    public SalleFormation saveSalle(SalleFormation salleFormation){
        return sFormationRepositories.save(salleFormation);
    }

    public List<SalleFormation> getAllSalle(){
        return sFormationRepositories.findAll();
    }

    public SalleFormation getIDSalle(Long id){
        return sFormationRepositories.findById(id).orElse(null);
    }

    public String deletsalle(Long id){
        sFormationRepositories.deleteById(id);
        return "salle is deleted" + id;
   }

//    public SalleFormation update(SalleFormation salleFormation){
//         return sFormationRepositories.save(salleFormation);
//    }

public SalleFormation updateSalle(Long id, SalleFormation salleFormation) {
    SalleFormation salleFormation2 = sFormationRepositories.findById(id)
            .orElseThrow(() -> new RuntimeException("Formateur not found"));
             salleFormation2.setNumeroSall(salleFormation.getNumeroSall());
             salleFormation2.setCentreFormation(salleFormation.getCentreFormation());
            return sFormationRepositories.save(salleFormation2);
    }
}
