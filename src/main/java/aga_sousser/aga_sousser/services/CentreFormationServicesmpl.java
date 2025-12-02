package aga_sousser.aga_sousser.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.*;

import aga_sousser.aga_sousser.Repositories.CentreFormationRepositories;
import aga_sousser.aga_sousser.entities.CentreFormation;
import aga_sousser.aga_sousser.entities.SalleFormation;

@Service
public class CentreFormationServicesmpl {
    @Autowired
    private CentreFormationRepositories centreFormationRepositories;

    

    public CentreFormation addCentr(CentreFormation centreFormation){
        return centreFormationRepositories.save(centreFormation);
    }

    public CentreFormation getidCenter(Long id){
        return centreFormationRepositories.findById(id).orElse(null);
    }

    public String deletCenter(Long id){
        centreFormationRepositories.deleteById(id);
        return "prof is deleted" + id;
    }

//         public CentreFormation updateCenter(CentreFormation centreFormation){
//             return centreFormationRepositories.save(centreFormation);
//    }

   public CentreFormation updateCenter(Long id, CentreFormation formateurDetails) {
    CentreFormation centreFormation = centreFormationRepositories.findById(id)
            .orElseThrow(() -> new RuntimeException("Formateur not found"));
             centreFormation.setNameCenter(centreFormation.getNameCenter());
            return centreFormationRepositories.save(centreFormation);
    }

        public SalleFormation addSalleToCentre(Long centreId, SalleFormation salle) {
            throw new UnsupportedOperationException("Unimplemented method 'addSalleToCentre'");
        }
}
