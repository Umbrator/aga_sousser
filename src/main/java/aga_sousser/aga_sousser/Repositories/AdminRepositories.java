package aga_sousser.aga_sousser.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import aga_sousser.aga_sousser.entities.Admin;


public interface AdminRepositories extends  JpaRepository<Admin,Long> {

    // Admin findByName(String name);
    
}
