package edu.steve.java_spring.service.reservation;

import edu.steve.java_spring.model.Reservation;
import java.util.List;

public interface ReservationService {
    List<Reservation> findAllReservations();
    Reservation findReservationById(Integer id);
    Reservation createReservation(Reservation reservation);
    Reservation updateReservation(Integer id, Reservation reservation);
    boolean deleteReservation(Integer id);
}
