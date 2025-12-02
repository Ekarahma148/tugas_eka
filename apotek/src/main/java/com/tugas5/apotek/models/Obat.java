package com.tugas5.apotek.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "obat")
public class Obat {


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Integer id;


@Column(nullable = false)
private String namaObat;


private Long price;


@Column(columnDefinition = "TEXT")
private String description;
}