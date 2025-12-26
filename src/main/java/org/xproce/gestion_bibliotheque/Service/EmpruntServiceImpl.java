package org.xproce.gestion_bibliotheque.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.xproce.gestion_bibliotheque.Dao.Entities.Emprunt;
import org.xproce.gestion_bibliotheque.Dao.Entities.Livre;
import org.xproce.gestion_bibliotheque.Dao.Entities.User;
import org.xproce.gestion_bibliotheque.Dao.Enums.Status;
import org.xproce.gestion_bibliotheque.Dao.Repositories.EmpruntRepository;
import org.xproce.gestion_bibliotheque.Dao.Repositories.LivreRepository;
import org.xproce.gestion_bibliotheque.Dao.Repositories.UserRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmpruntServiceImpl implements IEmpruntService {

    @Autowired
    private final EmpruntRepository empruntRepository;
    private final LivreRepository livreRepository;
    private final UserRepository userRepository;

    @Override
    public Emprunt ajouterEmprunt(Long userId,Long livreId,LocalDate dateEmprunt,LocalDate dateRetourPrevu) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User introuvable"));
        Livre livre = livreRepository.findById(livreId).orElseThrow(() -> new RuntimeException("Livre introuvable"));

        if (livre.getStatus() != Status.DISPONIBLE) {
            throw new RuntimeException("Livre déjà emprunté");
        }
        Emprunt emprunt = new Emprunt();
        emprunt.setUser(user);
        emprunt.setLivre(livre);
        emprunt.setDateEmprunt(dateEmprunt);
        emprunt.setDateRetourPrevu(dateRetourPrevu);

        livre.setStatus(Status.EMPRUNTE);
        livreRepository.save(livre);
        return empruntRepository.save(emprunt);
    }

    @Override
    public List<Livre> livresEmpruntesParUser(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User introuvable"));

        return user.getEmprunts().stream().map(Emprunt::getLivre).collect(Collectors.toList());
    }

}
