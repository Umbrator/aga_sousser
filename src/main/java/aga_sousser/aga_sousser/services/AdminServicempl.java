package aga_sousser.aga_sousser.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import aga_sousser.aga_sousser.Repositories.AdminRepositories;
import aga_sousser.aga_sousser.entities.Admin;
import java.util.List;

@Service
public class AdminServicempl {

    @Autowired
    private AdminRepositories repositories;

    public Admin saveProf(Admin admin) {
        return repositories.save(admin);
    }

    public List<Admin> getAllProf() {
        return repositories.findAll();
    }

    public Admin getProf(Long id) {
        return repositories.findById(id).orElse(null);
    }

    // public Admin getNameProf(String name){
    //     return repositories.findByName(name);
    // }

    public String deletNameProf(Long id) {
        repositories.deleteById(id);
        return "prof is deleted" + id;
    }

    public Admin update(Admin admin) {
        //Admin updateAdmin=repositories.(admin.getId()).orElse(null);
        return repositories.save(admin);
    }

    /**
     * Simple login method to authenticate an admin by email and password.
     *
     * @param email    The email of the admin.
     * @param password The password of the admin.
     * @return The authenticated admin or null if authentication fails.
     */
    public Admin login(String email, String password) {
        List<Admin> admins = repositories.findAll();
        for (Admin admin : admins) {
            if (admin.getEmail().equals(email) && admin.getPassword().equals(password)) {
                return admin;
            }
        }
        return null;
    }
}
