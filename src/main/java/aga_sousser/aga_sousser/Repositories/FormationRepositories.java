package aga_sousser.aga_sousser.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import aga_sousser.aga_sousser.entities.Formation;

public interface FormationRepositories extends JpaRepository<Formation,Long> {

    Formation findByName(String name);

    
} 
