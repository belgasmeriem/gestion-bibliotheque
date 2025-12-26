package org.xproce.gestion_bibliotheque.Dao.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.xproce.gestion_bibliotheque.Dao.Entities.Emprunt;

import java.time.LocalDate;
import java.util.Optional;

public interface EmpruntRepository extends JpaRepository<Emprunt, Long> {
    public Optional<Emprunt> findByDateEmprunt(LocalDate dateEmprunt);
    public Optional<Emprunt> findByDateRetourPrevu(LocalDate dateRetourPrevu);

}
