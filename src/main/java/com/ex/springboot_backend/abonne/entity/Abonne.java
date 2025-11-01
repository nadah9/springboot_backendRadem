package com.ex.springboot_backend.abonne.entity;


import com.ex.springboot_backend.agence.entity.Agence;
import com.ex.springboot_backend.etude.entity.Etude;
import com.ex.springboot_backend.mvtcpt.entity.Mvtcpt;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "abonne")
public class Abonne {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ab")
    private Integer idAb;
    private String police;
    private String tournée;
    private String nom;
    private String prenom;
    private String adress;
    private String cin;

    @OneToOne (cascade=CascadeType.ALL)
    @JoinColumn (name = "id_etd", referencedColumnName = "id_etd")
    private Etude etude;

    @ManyToOne
    @JoinColumn (name = "id_agc" , referencedColumnName = "id_agc" )
    private Agence agence;

    @OneToMany(mappedBy = "abonne" ,cascade=CascadeType.ALL, fetch=FetchType.LAZY)
    private Set<Mvtcpt> mvtCpt;

    public Abonne() {

    }

}
