package org.xproce.gestion_bibliotheque.Dao.Repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.xproce.gestion_bibliotheque.Dao.Entities.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    public Optional<User> findByNom(String nom);
    public Optional<User> findByPrenom(String prenom);
    public Optional<User> findByEmail(String email);


}
