package aga_sousser.aga_sousser.controllers;

import org.hibernate.mapping.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import aga_sousser.aga_sousser.entities.CentreFormation;
import aga_sousser.aga_sousser.entities.SalleFormation;
import aga_sousser.aga_sousser.services.CentreFormationServicesmpl;


@RestController
@RequestMapping("/centre")
public class CentreFormationControllers {
    @Autowired
    private CentreFormationServicesmpl servicescentre;

    @PostMapping("/addcentre")
    public CentreFormation addcentre(@RequestBody CentreFormation centreFormation){
        
        return servicescentre.addCentr(centreFormation);
    }

    @GetMapping("/affichetCentre/{id}")
    public CentreFormation affichetCentre(@PathVariable Long id){
        return servicescentre.getidCenter(id);
    }

    // @DeleteMapping("/deletCenter/{id}")
    // public String deleteCenter(@PathVariable Long id){
    //     return servicescentre.deletCenter(id);
    // }

    

    @PutMapping("/update/{id}")
    public ResponseEntity<CentreFormation> updateCenter(@PathVariable Long id, @RequestBody CentreFormation centreFormation) {
        CentreFormation updateCenter = servicescentre.updateCenter(id , centreFormation);
        return ResponseEntity.ok(updateCenter);
    }

    

    
}


// }
