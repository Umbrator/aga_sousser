package aga_sousser.aga_sousser.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import aga_sousser.aga_sousser.Repositories.UtilisateurRepositeur;
import aga_sousser.aga_sousser.entities.Utilisateur;

@Service
public class UtilisateurServices {
    @Autowired
    private UtilisateurRepositeur uRepositeur;

    public Utilisateur saveUtilisateur(Utilisateur utilisateur){
        return uRepositeur.save(utilisateur);
    }

    public List<Utilisateur> getAllUtilisateur(){
        return uRepositeur.findAll();
    }

    public Utilisateur getIdUtilisateur(Long id){
        return uRepositeur.findById(id).orElse(null);
    }

    public Utilisateur getNameUtilisateur(String name){
        return uRepositeur.findByName(name);
    }

    public String deletNameUtilisateur(Long id){
        uRepositeur.deleteById(id);
        return "prof is deleted" + id;
   }

   public Utilisateur update(Utilisateur utilisateur){
    return uRepositeur.save(utilisateur);
}
}
