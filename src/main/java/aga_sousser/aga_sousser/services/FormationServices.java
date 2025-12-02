package aga_sousser.aga_sousser.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.*;

import aga_sousser.aga_sousser.Repositories.FormateurRepositories;
import aga_sousser.aga_sousser.Repositories.FormationRepositories;
import aga_sousser.aga_sousser.Repositories.SalleFormationRepositories;
import aga_sousser.aga_sousser.entities.Formateur;
import aga_sousser.aga_sousser.entities.Formation;
import aga_sousser.aga_sousser.entities.SalleFormation;

@Service
public class FormationServices {
    @Autowired
    private FormationRepositories forepositories;
    @Autowired
    private FormateurRepositories formateurRepository;
    @Autowired
    private SalleFormationRepositories salleFormationRepository;
    
    // public Formation saveFormation(Formation formation){
    //     return forepositories.save(formation);
    // }

    public Formation saveFormation(Formation formation, Long salleId, Long formateurId) {
        Optional<SalleFormation> salleFormation = salleFormationRepository.findById(salleId);
        Optional<Formateur> formateur = formateurRepository.findById(formateurId);

        if (salleFormation.isPresent() && formateur.isPresent()) {
            formation.setSalleFormation(salleFormation.get());
            formation.setFormateur(formateur.get());
            return forepositories.save(formation);
        } else {
            throw new RuntimeException("SalleFormation or Formateur not found");
        }
    }

    public List<Formation> getAllFormations(){
        return forepositories.findAll();
    }

    public Formation getIDFormations(Long id){
         Formation formation=forepositories.findById(id).get();
         return formation;
    }

    public Formation getNameFormation(String name){
        return forepositories.findByName(name);
    }
}
