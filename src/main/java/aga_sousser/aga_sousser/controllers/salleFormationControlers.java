package aga_sousser.aga_sousser.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import aga_sousser.aga_sousser.entities.SalleFormation;
import aga_sousser.aga_sousser.services.SalleFormationServices;

@RestController
@RequestMapping("/salle")
public class salleFormationControlers {
    @Autowired
    private SalleFormationServices sFormationServices;

    @PostMapping("/addSalle")
    public SalleFormation addSalle(@RequestBody SalleFormation salleFormation){
        return sFormationServices.saveSalle(salleFormation);
    }

    @GetMapping("/afficherSalle")
    public List<SalleFormation> afficherSalle(){
        return sFormationServices.getAllSalle();
    }

    @GetMapping("/afficheridSalle/{id}")
    public SalleFormation afficherIdsalle(@PathVariable Long id){
        return sFormationServices.getIDSalle(id);
    } 

    @DeleteMapping("/deletSalle/{id}")
    public String deleteSalle(@PathVariable Long id){
        return sFormationServices.deletsalle(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<SalleFormation> updateFormateur(@PathVariable Long id, @RequestBody SalleFormation salleFormation) {
        SalleFormation updatedSalle= sFormationServices.updateSalle(id, salleFormation);
        return ResponseEntity.ok(updatedSalle);
    }

}
