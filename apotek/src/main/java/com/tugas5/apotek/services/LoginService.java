package com.tugas5.apotek.services;

import com.tugas5.apotek.models.Login;
import com.tugas5.apotek.repositories.LoginRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    @Autowired
    private LoginRepository repo;

    public Login register(Login login) {
        return repo.save(login);
    }

    public boolean authenticate(String username, String password) {
        Login user = repo.findByUsername(username);
        return user != null && user.getPassword().equals(password);
    }

    public boolean isUserExists(String username) {
        return repo.findByUsername(username) != null;
    }
}
