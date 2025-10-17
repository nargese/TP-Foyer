package com.esprim.tpfoyer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.esprim.tpfoyer.entity.Universite;

@Repository
public interface UniversiteRepository extends JpaRepository<Universite, Long> {
}
