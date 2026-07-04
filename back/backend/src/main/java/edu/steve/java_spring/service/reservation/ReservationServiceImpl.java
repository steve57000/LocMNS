package edu.steve.java_spring.service.reservation;

import edu.steve.java_spring.dao.ReservationDao;
import edu.steve.java_spring.model.Reservation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ReservationServiceImpl implements ReservationService {

    protected ReservationDao reservationDao;

    @Autowired
    public ReservationServiceImpl(ReservationDao reservationDao) {
        this.reservationDao = reservationDao;
    }

    @Override
    public List<Reservation> findAllReservations() {
        return reservationDao.findAll();
    }

    @Override
    public Reservation findReservationById(Integer id) {
        Optional<Reservation> reservation = reservationDao.findById(id);
        return reservation.orElse(null);
    }

    @Override
    public Reservation createReservation(Reservation reservation) {
        return reservationDao.save(reservation);
    }

    @Override
    public Reservation updateReservation(Integer id, Reservation reservation) {
        Reservation existingReservation = findReservationById(id);
        if (existingReservation != null) {
            existingReservation.setReservationDate(reservation.getReservationDate());
            existingReservation.setStartDate(reservation.getStartDate());
            existingReservation.setEndDate(reservation.getEndDate());
            existingReservation.setStatus(reservation.getStatus());
            existingReservation.setUser(reservation.getUser());
            existingReservation.setEquipment(reservation.getEquipment());
            return reservationDao.save(existingReservation);
        }
        return null;
    }

    @Override
    public boolean deleteReservation(Integer id) {
        if (reservationDao.existsById(id)) {
            reservationDao.deleteById(id);
            return true;
        }
        return false;
    }
}
