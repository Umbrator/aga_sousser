package aga_sousser.aga_sousser.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import aga_sousser.aga_sousser.entities.Utilisateur;
import aga_sousser.aga_sousser.services.UtilisateurServices;

@RestController
@RequestMapping("/Utilisateur")
public class UtilisateurCotroller {

    @Autowired
    private UtilisateurServices utilisateurServices;

    @PostMapping("/saveUtilisateur")
    public Utilisateur saveUtilisateur(@RequestBody Utilisateur utilisateur){
        return utilisateurServices.saveUtilisateur(utilisateur);
    }

    @GetMapping("/getAllUtilisateur")
    public List<Utilisateur> getAllUtilisateur(){
        return utilisateurServices.getAllUtilisateur();
    }

    @GetMapping("/getIdUtilisateur/{id}")
    public Utilisateur getIdUtilisateur(@PathVariable Long id){
        return utilisateurServices.getIdUtilisateur(id);
    }

    @GetMapping("/getNameUtilisateur/{name}")
    public Utilisateur getNameUtilisateur(@PathVariable String name){
        return utilisateurServices.getNameUtilisateur(name);
    }

    @DeleteMapping("/deletNameUtilisateur/{id}")
    public String deletNameUtilisateur(@PathVariable Long id){
        return utilisateurServices.deletNameUtilisateur(id);
    }

    @PutMapping("/updatUtilisateur{name}")
    public Utilisateur updatUtilisateur(@RequestBody Utilisateur utilisateur){
        return utilisateurServices.update(utilisateur);
    }


}
