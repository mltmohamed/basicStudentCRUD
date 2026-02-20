package com.mohcode.springboot.cruddemo.rest;

import com.mohcode.springboot.cruddemo.dto.EleveCreateDTO;
import com.mohcode.springboot.cruddemo.dto.EleveDTO;
import com.mohcode.springboot.cruddemo.dto.EleveUpdateDTO;
import com.mohcode.springboot.cruddemo.entity.Eleve;
import com.mohcode.springboot.cruddemo.exceptions.EleveErorResponse;
import com.mohcode.springboot.cruddemo.exceptions.EleveNontrouveException;
import com.mohcode.springboot.cruddemo.service.EleveService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api")
public class EleveController {
    private EleveService eleveService;
    @Autowired
    public EleveController(EleveService theEleveService){
        eleveService = theEleveService;
    }
    //trouver tous les élèves
    @GetMapping("/eleves")
    public List<EleveDTO> trouverTousLesEleves(){
       return eleveService.touverTousLesEleves();
    }
    //trouver Eleves par son Id
    @GetMapping("/eleves/{eleveId}")
    public EleveDTO findEleveById(@PathVariable int eleveId){
       return eleveService.findEleveById(eleveId);
    }
    @DeleteMapping("/eleves/supprimer/{eleveId}")
    public ResponseEntity<String> supprimerUnEleveId(@PathVariable int eleveId){
        eleveService.supprimerEleveById(eleveId);
        return ResponseEntity.noContent().build();
    }
    //mettre à jour un eleve
    @PutMapping("/eleves/{id}")
    public EleveDTO mettreAJourEleve(@PathVariable int id, @RequestBody EleveUpdateDTO dto ){
        return eleveService.mettreAjourUnEleve(id,dto);

    }
    //ajouter un eleve
    @PostMapping("/eleves")
    public ResponseEntity<EleveDTO> ajouter(@Valid @RequestBody EleveCreateDTO dto){
        EleveDTO created = eleveService.ajouterEleve(dto);
        return ResponseEntity
                .created(URI.create("api/eleves" + created.id()))
                .body(created);
    }

}
