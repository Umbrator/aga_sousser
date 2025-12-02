package aga_sousser.aga_sousser.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import aga_sousser.aga_sousser.entities.Utilisateur;

public interface UtilisateurRepositeur extends JpaRepository<Utilisateur,Long>  {

    Utilisateur findByName(String name);
    
}
