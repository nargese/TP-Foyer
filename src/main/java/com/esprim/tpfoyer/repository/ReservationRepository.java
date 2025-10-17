package com.esprim.tpfoyer.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.esprim.tpfoyer.entity.Reservation;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, String> {
}
