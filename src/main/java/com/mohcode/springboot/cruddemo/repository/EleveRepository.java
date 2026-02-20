package com.mohcode.springboot.cruddemo.repository;

import com.mohcode.springboot.cruddemo.entity.Eleve;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EleveRepository extends JpaRepository<Eleve,Integer> {
    //rien à insérer jusque là
}
