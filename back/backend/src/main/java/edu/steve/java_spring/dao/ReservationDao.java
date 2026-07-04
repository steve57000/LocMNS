package edu.steve.java_spring.dao;

import edu.steve.java_spring.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservationDao  extends JpaRepository<Reservation, Integer> {
}
