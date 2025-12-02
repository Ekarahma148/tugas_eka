package com.tugas5.apotek.repositories;

import com.tugas5.apotek.models.Obat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ObatRepository extends JpaRepository<Obat, Integer> {
}