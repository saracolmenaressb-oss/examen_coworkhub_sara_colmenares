package com.campuslands.proyectocoworkhub.persistence.repository;

import com.campuslands.proyectocoworkhub.persistence.entity.Booking;
import com.campuslands.proyectocoworkhub.persistence.entity.BookingStatus;
import com.campuslands.proyectocoworkhub.persistence.entity.Payment;
import com.campuslands.proyectocoworkhub.persistence.entity.PaymentMethod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    // Buscar el pago asociado a una reserva
    Optional<Payment> findByBooking_Id(Long bookingId);

    // Listar pagos por método de pago
    List<Payment> findByMethod(PaymentMethod method);

    // Consultar pagos de un miembro
    List<Payment> findByBooking_Member_Id(Long memberId);

    //para ver si existe el pago
    boolean existsByBooking_Id(Long bookingId);
}
