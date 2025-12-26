package org.xproce.gestion_bibliotheque.Web;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.xproce.gestion_bibliotheque.Dao.Entities.Emprunt;
import org.xproce.gestion_bibliotheque.Dao.Entities.Livre;
import org.xproce.gestion_bibliotheque.Dao.Entities.User;
import org.xproce.gestion_bibliotheque.Dao.Repositories.LivreRepository;
import org.xproce.gestion_bibliotheque.Dao.Repositories.UserRepository;
import org.xproce.gestion_bibliotheque.Service.IEmpruntService;
import org.springframework.ui.Model;

import java.time.LocalDate;
import java.util.List;


@Controller
@RequestMapping("/emprunts")
@RequiredArgsConstructor
public class EmpruntController {
    @Autowired
    private final IEmpruntService empruntService;
    private final LivreRepository livreRepository;
    private final UserRepository userRepository;

    @GetMapping("/user")
    public String empruntsParUser(@RequestParam Long userId, Model model) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));
        List<Emprunt> emprunts = user.getEmprunts();
        model.addAttribute("user", user);
        model.addAttribute("emprunts", emprunts);
        return "emprunt/list";
    }

    @GetMapping("/add")
    public String AddFormulaire(Model model) {
        List<User> users= userRepository.findAll();
        model.addAttribute("users", users);

        List<Livre> livres= livreRepository.findAll();
        model.addAttribute("livres", livres);

        model.addAttribute("today", LocalDate.now());
        return "emprunt/add";
    }

    @PostMapping("/save")
    public String saveEmprunt(
            @RequestParam Long userId,
            @RequestParam Long livreId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateEmprunt,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateRetourPrevu,
            Model model) {

        try {
            empruntService.ajouterEmprunt(userId, livreId, dateEmprunt, dateRetourPrevu);
            return "redirect:/emprunts/user?userId=" + userId;

        } catch (RuntimeException e) {
            // si le livre est déjà emprunté
            model.addAttribute("error", e.getMessage());
            model.addAttribute("users", userRepository.findAll());
            model.addAttribute("livres", livreRepository.findAll());
            return "emprunt/add";
        }
    }


}