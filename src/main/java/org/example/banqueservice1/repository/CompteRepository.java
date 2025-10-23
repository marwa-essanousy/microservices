package org.example.banqueservice1.repository;

import org.example.banqueservice1.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte, Integer> {

}
