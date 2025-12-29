package com.hlami.SecurityService2.Repository;

import com.hlami.SecurityService2.Entity.AppRole;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppRoleRepository extends JpaRepository<AppRole, Long> {
    AppRole findByRolename(String rolename);

}
