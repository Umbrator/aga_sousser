package aga_sousser.aga_sousser.Repositories;


import org.springframework.data.jpa.repository.JpaRepository;

import aga_sousser.aga_sousser.entities.Formateur;

public interface FormateurRepositories extends JpaRepository<Formateur,Long>{

    // Formateur findByName(String nom);


    
} 
