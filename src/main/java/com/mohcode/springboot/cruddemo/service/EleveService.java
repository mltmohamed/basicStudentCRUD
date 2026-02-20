package com.mohcode.springboot.cruddemo.service;

import com.mohcode.springboot.cruddemo.dto.EleveCreateDTO;
import com.mohcode.springboot.cruddemo.dto.EleveDTO;
import com.mohcode.springboot.cruddemo.dto.EleveUpdateDTO;
import com.mohcode.springboot.cruddemo.entity.Eleve;

import java.util.List;

public interface EleveService {
    EleveDTO findEleveById(int id);
    List<EleveDTO> touverTousLesEleves();
    String supprimerEleveById(int id);
    EleveDTO mettreAjourUnEleve(int id, EleveUpdateDTO eleve);
    EleveDTO ajouterEleve(EleveCreateDTO dto);
}
