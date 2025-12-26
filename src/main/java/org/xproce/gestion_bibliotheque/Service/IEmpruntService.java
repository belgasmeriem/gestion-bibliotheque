package org.xproce.gestion_bibliotheque.Service;

import org.xproce.gestion_bibliotheque.Dao.Entities.Emprunt;
import org.xproce.gestion_bibliotheque.Dao.Entities.Livre;

import java.time.LocalDate;
import java.util.List;

public interface IEmpruntService {

    Emprunt ajouterEmprunt(Long userId, Long livreId, LocalDate dateEmprunt, LocalDate dateRetourPrevu);
    List<Livre> livresEmpruntesParUser(Long userId);
}
