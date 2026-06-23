package com.GestionNote.exam.Controller;

import com.GestionNote.exam.Entity.Oracle.Ensiegnant;
import com.GestionNote.exam.Entity.Oracle.Etudiant;
import com.GestionNote.exam.Entity.Oracle.Users;
import com.GestionNote.exam.Entity.mongo.Note;
import com.GestionNote.exam.Repository.Oracle.EtudiantRepository;
import com.GestionNote.exam.Repository.Oracle.userRepository;
import com.GestionNote.exam.Repository.mongo.Noterepo;
import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@AllArgsConstructor
public class LoginController {

    private final userRepository userRepository;
    private final EtudiantRepository etudiantRepository;  // AJOUTÉ
    private final Noterepo noterepo;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/home")
    public String home(Authentication authentication) {

        if (authentication.getAuthorities()
                .stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            return "redirect:/admin/home";
        }

        if (authentication.getAuthorities()
                .stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ENSIEGNANT"))) {
            return "redirect:/enseignant/home";
        }

        if (authentication.getAuthorities()
                .stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ETUDIANT"))) {
            return "redirect:/etudiant/home";
        }

        return "redirect:/login";
    }

    @GetMapping("/admin/home")
    public String adminHome() {
        return "admin/home";
    }

    @GetMapping("/enseignant/home")
    public String enseignantHome(Authentication authentication, Model model) {
        String username = authentication.getName();
        Users user = userRepository.findByUsername(username).orElseThrow();
        Ensiegnant enseignant = user.getEnsiegnant();

        // Récupérer tous les étudiants (ou filtrer par enseignant si relation existe)
        List<Etudiant> etudiants = etudiantRepository.findAllEtudiants();

        // Récupérer toutes les notes pour affichage/modification
        List<Note> notes = noterepo.findAll();

        model.addAttribute("enseignant", enseignant);
        model.addAttribute("etudiants", etudiants);
        model.addAttribute("notes", notes);
        return "enseignant/home";
    }

    @GetMapping("/etudiant/home")
    public String etudiantHome(Authentication authentication, Model model) {
        String username = authentication.getName();
        Users user = userRepository.findByUsername(username).orElseThrow();
        Etudiant etudiant = user.getEtudiant();
        List<Note> notes = noterepo.findByEtudiantId(etudiant.getId_etudiant());

        model.addAttribute("etudiant", etudiant);
        model.addAttribute("notes", notes);
        return "etudiant/home";
    }
}