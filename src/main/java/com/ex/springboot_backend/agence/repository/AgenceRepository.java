package com.ex.springboot_backend.agence.repository;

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
public interface AgenceRepository extends JpaRepository<Agence, Integer> {
  Page<Agence> findByNomAgcContainingIgnoreCase(String keyword, Pageable pageable);


}
