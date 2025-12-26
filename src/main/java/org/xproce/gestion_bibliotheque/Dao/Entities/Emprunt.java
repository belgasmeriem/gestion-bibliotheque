package org.xproce.gestion_bibliotheque.Dao.Entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@AllArgsConstructor @NoArgsConstructor
@Setter @Getter
public class Emprunt {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateEmprunt;
    private LocalDate dateRetourPrevu;

    @ManyToOne
    @JoinColumn(name = "livre_id")

    private Livre livre;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
