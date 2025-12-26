package org.xproce.gestion_bibliotheque.Dao.Entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name="users")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class User {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private String email;
    @OneToMany( mappedBy="user")
    private List<Livre> livres;

    @OneToMany(mappedBy = "user")
    private List<Emprunt> emprunts;
}
