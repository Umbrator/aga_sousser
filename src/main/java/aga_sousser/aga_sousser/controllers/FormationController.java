package aga_sousser.aga_sousser.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import aga_sousser.aga_sousser.entities.Formation;
import aga_sousser.aga_sousser.services.FormationServices;

@RestController
@RequestMapping("/formation")
public class FormationController {
    @Autowired
    private FormationServices sFormationServices;

    @PostMapping("/saveFormation/{salleId}/{formateurId}")
    public Formation saveFormation(@RequestBody Formation formation, @PathVariable Long salleId,@PathVariable Long formateurId){
        return sFormationServices.saveFormation(formation , salleId, formateurId);
    }

    @GetMapping("/affichetFormation")
    public List<Formation> affichetFormation(){
        return sFormationServices.getAllFormations();
    } 

    @GetMapping("/getIDFormations/{id}")
    public Formation getIDFormations(@PathVariable Long id){
        return sFormationServices.getIDFormations(id);
    }

    @GetMapping("/getNameFormation/{name}")
    public Formation getNameFormation(@PathVariable String name){
        return sFormationServices.getNameFormation(name);
    }
}
