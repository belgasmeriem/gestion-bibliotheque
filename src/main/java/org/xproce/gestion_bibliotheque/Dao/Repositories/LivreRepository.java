package org.xproce.gestion_bibliotheque.Dao.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.xproce.gestion_bibliotheque.Dao.Entities.Livre;
import org.xproce.gestion_bibliotheque.Dao.Enums.Status;

import java.time.LocalDate;
import java.util.Optional;

public interface LivreRepository extends JpaRepository<Livre,Long> {
    public Optional<Livre> findByTitre(String titre);
    public Optional<Livre> findByAuteur(String auteur);
    public Optional<Livre> findByDatePublication(LocalDate datePublication);
    public Optional<Livre> findByIsbn(String isbn);
    public Optional<Livre> findByStatus(Status status);

}
