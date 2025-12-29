package com.hlami.SecurityService2.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor

@Data
public class AppRole {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    private String rolename;

    public AppRole(Long id,String rolename) {
        this.id = id;
        this.rolename=rolename;
    }
  /*
  ici je n'ai pas besoin d'utiliser une relation bidirectionnelle
   moi ce qui m'interesse c'est quand je charge un utilisateur
    j'ai besoin de connaitre les rolles de cet utilisateur
    l'inverse ne m'interesse pas */

}
