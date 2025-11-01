package com.ex.springboot_backend.mvtcpt.repository;




import com.ex.springboot_backend.mvtcpt.entity.Mvtcpt;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public interface MvtCptRepository extends JpaRepository<Mvtcpt, Integer> {



}
