package com.ex.springboot_backend.agence.entity;


import com.ex.springboot_backend.abonne.entity.Abonne;
import com.ex.springboot_backend.mvtcpt.entity.Mvtcpt;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Objects;
import java.util.Set;


@Entity
@Table(name = "agence")
public class Agence {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_agc")
    private Integer idAgc;
    private String adresseAgc;
    private String nomAgc;

    @OneToMany(mappedBy = "agence" ,cascade=CascadeType.ALL, fetch=FetchType.LAZY)
    private Set<Abonne> abonne;

    public Agence() {
    }

    public Agence(Integer idAgc, String adresseAgc, String nomAgc, Set<Abonne> abonne) {
        this.idAgc = idAgc;
        this.adresseAgc = adresseAgc;
        this.nomAgc = nomAgc;
        this.abonne = abonne;
    }

    public Integer getIdAgc() {
        return idAgc;
    }

    public void setIdAgc(Integer idAgc) {
        this.idAgc = idAgc;
    }

    public String getAdresseAgc() {
        return adresseAgc;
    }

    public void setAdresseAgc(String adresseAgc) {
        this.adresseAgc = adresseAgc;
    }

    public String getNomAgc() {
        return nomAgc;
    }

    public void setNomAgc(String nomAgc) {
        this.nomAgc = nomAgc;
    }

    public Set<Abonne> getAbonne() {
        return abonne;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Agence agence = (Agence) o;
        return Objects.equals(idAgc, agence.idAgc) && Objects.equals(adresseAgc, agence.adresseAgc) && Objects.equals(nomAgc, agence.nomAgc) && Objects.equals(abonne, agence.abonne);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idAgc, adresseAgc, nomAgc, abonne);
    }

    public void setAbonne(Set<Abonne> abonne) {
        this.abonne = abonne;
    }

    @Override
    public String toString() {
        return "Agence{" +
                "idAgc=" + idAgc +
                ", adresseAgc='" + adresseAgc + '\'' +
                ", nomAgc='" + nomAgc + '\'' +
                ", abonne=" + abonne +
                '}';
    }
}
