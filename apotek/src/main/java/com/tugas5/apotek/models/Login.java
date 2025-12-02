package com.tugas5.apotek.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "login")
public class Login {


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Integer id;


@Column(nullable = false, unique = true)
private String username;


@Column(nullable = false)
private String password;
}