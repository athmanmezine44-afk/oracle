package com.GestionNote.exam.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/admin")
    public String admin() {
        return "redirect:/admin.html";
    }

    @GetMapping("/enseignant")
    public String enseignant() {
        return "redirect:/index.html";
    }

    @GetMapping("/etudiant")
    public String etudiant() {
        return "redirect:/etuaint.html";
    }
}
