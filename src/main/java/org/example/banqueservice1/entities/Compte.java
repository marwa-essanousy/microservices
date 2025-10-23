package org.example.banqueservice1.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Compte {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nom;
    private String tel;
    private Double solde;

}

