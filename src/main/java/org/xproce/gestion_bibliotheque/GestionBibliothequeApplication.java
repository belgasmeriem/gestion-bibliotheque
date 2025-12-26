package org.xproce.gestion_bibliotheque;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.xproce.gestion_bibliotheque.Dao.Entities.Emprunt;
import org.xproce.gestion_bibliotheque.Dao.Entities.Livre;
import org.xproce.gestion_bibliotheque.Dao.Entities.User;
import org.xproce.gestion_bibliotheque.Dao.Enums.Status;
import org.xproce.gestion_bibliotheque.Dao.Repositories.EmpruntRepository;
import org.xproce.gestion_bibliotheque.Dao.Repositories.LivreRepository;
import org.xproce.gestion_bibliotheque.Dao.Repositories.UserRepository;
import org.xproce.gestion_bibliotheque.Service.EmpruntServiceImpl;

import java.time.LocalDate;

@SpringBootApplication
public class GestionBibliothequeApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestionBibliothequeApplication.class, args);
    }

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private LivreRepository livreRepository;
    @Autowired
    private EmpruntRepository empruntRepository;

    @Autowired
    EmpruntServiceImpl empruntService;

    @Bean
    CommandLineRunner start() {
        return args -> {
                    User user1 = new User(null, "Meriem", "Belgas", "meriem.belgas@example.com", null, null);
                    User user2 = new User(null, "Youssef", "Ait Ali", "youssef.aitali@example.com", null, null);
                    User user3 = new User(null, "Sara", "El Amrani", "sara.elamrani@example.com", null, null);

                    userRepository.save(user1);
                    userRepository.save(user2);
                    userRepository.save(user3);

                    Livre livre1 = new Livre(null, "Le Livre du Maroc", "Ahmad Seffrioui", LocalDate.of(2020, 5, 12), "ISBN123456", Status.DISPONIBLE, null, null);
                    Livre livre2 = new Livre(null, "Histoire du Sahara", "Fatima Zahra", LocalDate.of(2021, 8, 10), "ISBN654321", Status.PERDU, null, null);
                    Livre livre3 = new Livre(null, "Cuisine Marocaine", "Karim Bennis", LocalDate.of(2019, 3, 15), "ISBN987654", Status.EMPRUNTE, null, null);
                    Livre livre4 = new Livre(null, "Makeup Tutorial", "Chada Naim", LocalDate.of(2025, 10, 12), "ISBN987654", Status.DISPONIBLE, null, null);

                    livreRepository.save(livre1);
                    livreRepository.save(livre2);
                    livreRepository.save(livre3);
                    livreRepository.save(livre4);

                    Emprunt emprunt1 = new Emprunt(null, LocalDate.now().minusDays(3), LocalDate.now().plusDays(7), livre1, user1);
                    Emprunt emprunt2 = new Emprunt(null, LocalDate.now().minusDays(10), LocalDate.now().minusDays(2), livre2, user2);
                    Emprunt emprunt3 = new Emprunt(null, LocalDate.now().minusDays(1), LocalDate.now().plusDays(14), livre3, user3);

                    empruntRepository.save(emprunt1);
                    empruntRepository.save(emprunt2);
                    empruntRepository.save(emprunt3);

        };

    }

}
