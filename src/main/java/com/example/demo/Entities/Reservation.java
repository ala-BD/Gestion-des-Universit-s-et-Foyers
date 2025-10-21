package com.example.demo.Entities;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

import java.util.Date;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter


public class Reservation {


    @Id
    private long idReservation;

    private LocalDate anneeUniversitaire;

    private boolean estValide;

    //RElation avec chambre
    @ManyToMany(mappedBy = "reservations")
    private List<Chambre> chambres;


    //Relation avec Etudiant
    @ManyToMany(mappedBy = "reservations")
    private List<Etudiant> etudiants;
}
