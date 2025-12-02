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

import aga_sousser.aga_sousser.entities.Formateur;
import aga_sousser.aga_sousser.services.FormateurServices;

@RestController
@RequestMapping("/formateur")
public class FormateurController {
    @Autowired
    private FormateurServices sFormateurServices;

    @PostMapping("/saveFormateur")
    public Formateur saveFormateur(@RequestBody Formateur formateur){
        return sFormateurServices.saveFormateur(formateur);
    }

    @GetMapping("/affichetFormateur")
    public List<Formateur> affichetFormateur(){
        return sFormateurServices.getAllFormateurs();
    }

    @GetMapping("/affichetFormateurId/{id}")
    public Formateur getIdFormateur(@PathVariable Long id){
        return sFormateurServices.getIdFormateur(id);
    }

    @DeleteMapping("/deletFormateur/{id}")
    public String deletFormateur(@PathVariable Long id){
        return sFormateurServices.deletNameFormateur(id);
    }

    // @PostMapping("/update/{id}")
    // public Formateur updatprof(@RequestBody Formateur formateur ){
    //     return sFormateurServices.update(formateur);
    // }

    @PutMapping("/update/{id}")
    public ResponseEntity<Formateur> updateFormateur(@PathVariable Long id, @RequestBody Formateur formateurDetails) {
        Formateur updatedFormateur = sFormateurServices.updateFormateur(id, formateurDetails);
        return ResponseEntity.ok(updatedFormateur);
    }
}
