package com.mohcode.springboot.cruddemo.service;

import com.mohcode.springboot.cruddemo.dto.EleveCreateDTO;
import com.mohcode.springboot.cruddemo.dto.EleveDTO;
import com.mohcode.springboot.cruddemo.dto.EleveUpdateDTO;
import com.mohcode.springboot.cruddemo.entity.Eleve;
import com.mohcode.springboot.cruddemo.exceptions.EleveErorResponse;
import com.mohcode.springboot.cruddemo.exceptions.EleveNontrouveException;
import com.mohcode.springboot.cruddemo.repository.EleveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;
import java.util.Optional;

@Service
public class EleveServiceImpl implements EleveService {
    private EleveRepository eleveRepository;
    @Autowired
    public EleveServiceImpl(EleveRepository theEleveRepository){
        eleveRepository = theEleveRepository;
    }
    @Override
    public EleveDTO findEleveById(int id) {
       Eleve eleve = eleveRepository.findById(id)
               .orElseThrow(() -> new EleveNontrouveException("eleve non trouvé avec l'id " + id));
       return toDTO(eleve);
    }

    @Override
    public List<EleveDTO> touverTousLesEleves() {
        return eleveRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public String supprimerEleveById(int id) {
      eleveRepository.findById(id).ifPresentOrElse(
              eleve -> eleveRepository.delete(eleve),
              ()->{throw new EleveNontrouveException("eleve non trouvé avec l'id " + id);}
      );


    }

    @Override
    public EleveDTO mettreAjourUnEleve(int id, EleveUpdateDTO dto) {
        Eleve elev = eleveRepository.findById(id)
                .orElseThrow(()->new EleveNontrouveException("eleve non trouvé " + id));
        if(dto.nom() !=null){
            elev.setNom(dto.nom());
        }
        if(dto.email() !=null){
            elev.setEmail(dto.email());
        }
        Eleve update = eleveRepository.save(elev);
        return toDTO(update);
    }

    @Override
    public EleveDTO ajouterEleve(EleveCreateDTO dto) {
        Eleve eleve1 = new Eleve(dto.nom(),dto.email());
        Eleve saved = eleveRepository.save(eleve1);
        return toDTO(saved);
    }

    // toDTO
    private EleveDTO toDTO(Eleve eleve){
        return new EleveDTO(eleve.getId(), eleve.getNom(),eleve.getEmail());
    }
}
