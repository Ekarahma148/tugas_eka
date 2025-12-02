package com.tugas5.apotek.services;

import com.tugas5.apotek.models.Obat;
import com.tugas5.apotek.repositories.ObatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;


@Service
public class ObatService {


@Autowired
private ObatRepository repo;


public Obat addObat(Obat obat) {
return repo.save(obat);
}


public List<Obat> getAll() {
return repo.findAll();
}


public void deleteById(Integer id) {
repo.deleteById(id);
}
}