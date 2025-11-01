package com.ex.springboot_backend.mvtcpt.entity;


import com.ex.springboot_backend.abonne.entity.Abonne;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.Optional;

@Data
@Entity
@Table(name = "mvtcpt")
public class Mvtcpt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_mc")
    private Integer idMc;

    private String numeroCompt;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date dateMouvmnt;
    private Integer indexMvt;
    private String type;
    private String observation;

    @ManyToOne
    @JoinColumn (name = "id_ab",referencedColumnName = "id_ab")
    private Abonne abonne;



}
