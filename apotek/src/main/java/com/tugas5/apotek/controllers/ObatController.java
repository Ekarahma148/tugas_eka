package com.tugas5.apotek.controllers;

import com.tugas5.apotek.models.Obat;
import com.tugas5.apotek.services.ObatService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ObatController {

    @Autowired
    private ObatService service;

    @GetMapping("/home")
    public String home(Model model, HttpSession session) {
        if (session.getAttribute("username") == null) {
            return "redirect:/login";
        }

        model.addAttribute("listObat", service.getAll());
        model.addAttribute("username", session.getAttribute("username"));

        return "home";
    }

    @GetMapping("/add-obat")
    public String addObatPage(Model model, HttpSession session) {
        if (session.getAttribute("username") == null) {
            return "redirect:/login";
        }

        model.addAttribute("obat", new Obat());
        return "add-obat";
    }

    @PostMapping("/add-obat")
    public String saveObat(Obat obat) {
        service.addObat(obat);
        return "redirect:/home";
    }

    @GetMapping("/delete")
    public String deleteObat(@RequestParam Integer id) {
        service.deleteById(id);
        return "redirect:/home";
    }
}
