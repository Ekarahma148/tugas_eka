package com.tugas5.apotek.repositories;

import com.tugas5.apotek.models.Login;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface LoginRepository extends JpaRepository<Login, Integer> {
Login findByUsernameAndPassword(String username, String password);
Login findByUsername(String username);
}