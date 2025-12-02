package aga_sousser.aga_sousser.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import aga_sousser.aga_sousser.entities.Admin;
import aga_sousser.aga_sousser.services.AdminServicempl;



@RestController
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private AdminServicempl adminServicempl;

    @PostMapping("/creatprof")
    public Admin creatprof(@RequestBody Admin admin){
        return adminServicempl.saveProf(admin);
    }

    @GetMapping("/affichetAdmin")
    public List<Admin> affichet(){
        return adminServicempl.getAllProf();
    }

    @GetMapping("/profById/{id}")
    public Admin findById(@PathVariable Long id){
        return adminServicempl.getProf(id);
    }

    // @GetMapping("/profByName/{name}")
    // public Admin findByName(@PathVariable String name){
    //     return adminServicempl.getNameProf(name);
    // }

    @DeleteMapping("/delet/{id}")
    public String deletProf(@PathVariable Long id){
        return adminServicempl.deletNameProf(id);
    }

    @PutMapping("/update{name}")
    public Admin updatprof(@RequestBody Admin admin){
        return adminServicempl.update(admin);
    }

    @PostMapping("/login")
    public Admin login(@RequestBody Admin admin) {
        Admin loggedInAdmin = adminServicempl.login(admin.getEmail(), admin.getPassword());
        if (loggedInAdmin != null) {
            return loggedInAdmin;
        } else {
            throw new RuntimeException("Invalid email or password");
        }
    }
    
}
