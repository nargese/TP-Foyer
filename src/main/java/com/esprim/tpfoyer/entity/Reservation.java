package com.esprim.tpfoyer.entity;

import com.esprim.tpfoyer.entity.Chamber;
import com.esprim.tpfoyer.entity.Etudiant;
import jakarta.persistence.*;
import java.util.Date;

@Entity
public class Reservation {
    @Id
    private String idReservation;

    @Temporal(TemporalType.DATE)
    private Date anneeUniversitaire;

    private boolean estValide;

    @ManyToOne
    @JoinColumn(name = "id_chambre")
    private Chamber chambre;

    @ManyToOne
    @JoinColumn(name = "id_etudiant")
    private Etudiant etudiant;

    // Getters & Setters
}

