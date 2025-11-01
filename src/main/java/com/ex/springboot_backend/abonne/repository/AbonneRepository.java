package com.ex.springboot_backend.abonne.repository;

import com.ex.springboot_backend.abonne.entity.Abonne;
import com.ex.springboot_backend.agence.entity.Agence;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public interface AbonneRepository extends JpaRepository<Abonne, Integer> {
    Page<Abonne> findByNomContainingIgnoreCase(String keyword, Pageable pageable);
    Abonne findByPoliceContainingIgnoreCase(String keyword);

    Page<Abonne> findByPoliceContainingIgnoreCase(String keyword, Pageable pageable);

}
