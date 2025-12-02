package aga_sousser.aga_sousser.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import aga_sousser.aga_sousser.Repositories.FormateurRepositories;
import aga_sousser.aga_sousser.entities.Formateur;

@Service
public class FormateurServices {
    
    @Autowired
    private FormateurRepositories fRepositories;

     public Formateur saveFormateur(Formateur formateur){
        return fRepositories.save(formateur);
    }

    public List<Formateur> getAllFormateurs(){
        return fRepositories.findAll();
    }

    public Formateur getIdFormateur(Long id){
        return fRepositories.findById(id).orElse(null);
    }

    // public Formateur getNamFormateur(String nom){
    //     return fRepositories.findByName(nom);
    // }

    public String deletNameFormateur(Long id){
        fRepositories.deleteById(id);;
        return "prof is deleted" + id;
    }

    
    // public Formateur update(Formateur formateur){
    //     Formateur editeFormateur = fRepositories.findById(formateur.getId()).orElse(null);
    //     editeFormateur.setEmail(formateur.getEmail());
    //     editeFormateur.setNom(formateur.getNom());
    //     editeFormateur.setPassword(formateur.getPrenom());
    //     return fRepositories.save(editeFormateur);
    // }

    public Formateur updateFormateur(Long id, Formateur formateurDetails) {
        Formateur formateur = fRepositories.findById(id)
                .orElseThrow(() -> new RuntimeException("Formateur not found"));
        
        formateur.setNom(formateurDetails.getNom());
        formateur.setPrenom(formateurDetails.getPrenom());
        formateur.setEmail(formateurDetails.getEmail());
        formateur.setPassword(formateurDetails.getPassword());
        return fRepositories.save(formateur);
    }
}
