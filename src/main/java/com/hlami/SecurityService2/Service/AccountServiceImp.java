package com.hlami.SecurityService2.Service;

import com.hlami.SecurityService2.Entity.AppRole;
import com.hlami.SecurityService2.Entity.AppUser;
import com.hlami.SecurityService2.Repository.AppRoleRepository;
import com.hlami.SecurityService2.Repository.AppUserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountServiceImp implements AccountService {
    private final AppRoleRepository appRoleRepository;
    private final AppUserRepository appUserRepository;
    public AccountServiceImp(AppRoleRepository appRoleRepository, AppUserRepository appUserRepository) {
        this.appRoleRepository = appRoleRepository;
        this.appUserRepository = appUserRepository;
    }


    @Override
    public AppUser addNewUser(AppUser appUser) {
       return appUserRepository.save(appUser);
    }

    @Override
    public AppRole addNewRole(AppRole approle) {
        return appRoleRepository.save(approle);
    }

    @Override
    public void addRoleToUser(String username, String rolename) {
        AppUser appUser= appUserRepository.findByUsername(username);
        AppRole appRole= appRoleRepository.findByRolename(rolename);
        appUser.getAppRoles().add(appRole);
    }

    @Override
    public AppUser loadUserByUsername(String username) {
        return appUserRepository.findByUsername(username);
    }

    @Override
    public List<AppUser> listUsers() {
       return  appUserRepository.findAll();
    }
}
