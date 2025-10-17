package com.esprim.tpfoyer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.esprim.tpfoyer.entity.Bloc;
import com.esprim.tpfoyer.entity.Etudiant;

@Repository
public interface BlocRepository extends JpaRepository<Bloc, Long> {
}