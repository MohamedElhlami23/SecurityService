package com.hlami.SecurityService2.Service;

import com.hlami.SecurityService2.Entity.AppRole;
import com.hlami.SecurityService2.Entity.AppUser;

import java.util.List;

public interface AccountService {
    //methode pour ajouter un utilisateur
    AppUser addNewUser(AppUser appUser);
    //pour ajouter un role
    AppRole addNewRole(AppRole approle);
    //ajoute un role pour un utilisateur
    void addRoleToUser(String username, String rolename);
    //methode qui permet de return un utilisateur
    AppUser loadUserByUsername(String username);
    //pour consulter list des utilisateurs
    List<AppUser> listUsers();
}
