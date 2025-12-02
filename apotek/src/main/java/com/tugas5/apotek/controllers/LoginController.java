package com.tugas5.apotek.controllers;

import com.tugas5.apotek.models.Login;
import com.tugas5.apotek.services.LoginService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @Autowired
    private LoginService service;

    @GetMapping({"/", "/login"})
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          HttpSession session,
                          Model model) {

        if (service.authenticate(username, password)) {
            session.setAttribute("username", username);
            return "redirect:/home";
        }

        model.addAttribute("error", "Username atau password salah");
        return "login";
    }

    @GetMapping("/registrasi")
    public String registrasiPage(Model model) {
        model.addAttribute("user", new Login());
        return "registrasi";
    }

    @PostMapping("/register")
    public String doRegister(Login login, Model model) {

        if (service.isUserExists(login.getUsername())) {
            model.addAttribute("error", "Username sudah terdaftar");
            return "registrasi";
        }

        service.register(login);
        model.addAttribute("success", "Registrasi berhasil! Silakan login.");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
