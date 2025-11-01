package com.ex.springboot_backend.etude.entity;


import com.ex.springboot_backend.abonne.entity.Abonne;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "etude")
public class Etude {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_etd")
    private Integer idEtd;
    private String calibreDisj;
    private String numeroTrv;

   @OneToOne (cascade=CascadeType.ALL )
   @JoinColumn (name = "id_AncAbonne", referencedColumnName = "id_ab")
   private Abonne abonne;
}
