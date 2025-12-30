package com.hlami.SecurityService2.Web;

import com.hlami.SecurityService2.Entity.AppRole;
import com.hlami.SecurityService2.Entity.AppUser;
import com.hlami.SecurityService2.Service.AccountService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AccountRestController {
    private final AccountService accountService;

    public AccountRestController(AccountService accountService) {
        this.accountService = accountService;
    }
    // une methode qui permet de routourner une liste d'utilistateur dans un premier temps
    @GetMapping(path="/users")
    public List<AppUser> appUsers(){
        return accountService.listUsers();
    }
    //methode qui ajoute un utilisateur
    @PostMapping(path="/users")
    AppUser saveUser(@RequestBody AppUser appUser){
        return accountService.addNewUser(appUser);
    }
    //methode qui ajoute role
    @PostMapping(path="/roles")
    AppRole saveRole(@RequestBody AppRole appRole){
        return accountService.addNewRole(appRole);
    }

    //methode qui affecter role a user
    @PostMapping(path="/addRoletoUser")
    public void addRoleToUser(@RequestBody RoleUserFrom roleUserFrom){
      accountService.addRoleToUser(roleUserFrom.getUsername(),roleUserFrom.getRoleName());
    }







}
