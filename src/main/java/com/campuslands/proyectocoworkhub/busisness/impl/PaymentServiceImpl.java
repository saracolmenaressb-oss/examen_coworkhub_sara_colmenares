package com.campuslands.proyectocoworkhub.busisness.impl;

import com.campuslands.proyectocoworkhub.busisness.service.PaymentService;
import com.campuslands.proyectocoworkhub.persistence.entity.*;
import com.campuslands.proyectocoworkhub.persistence.repository.BookingRepository;
import com.campuslands.proyectocoworkhub.persistence.repository.PaymentRepository;
import com.campuslands.proyectocoworkhub.presentation.dto.PaymentRequestDTO;
import com.campuslands.proyectocoworkhub.presentation.dto.PaymentResponseDTO;
import com.campuslands.proyectocoworkhub.presentation.dto.PaymentSummaryDTO;
import com.campuslands.proyectocoworkhub.presentation.mapper.PaymentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;
    private final PaymentMapper paymentMapper;
    private final Clock clock;

    @Override
    public PaymentResponseDTO createPayment(PaymentRequestDTO dto) {
        if (dto == null) {
            throw new IllegalArgumentException(
                    "La información del pago es obligatoria"
            );
        }

        // 1. Buscar la reserva
        Booking booking = bookingRepository.findById(dto.bookingId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró la reserva"
                ));

        // 2. Verificar que la reserva esté COMPLETED
        if (booking.getStatus() != BookingStatus.COMPLETED) {
            throw new IllegalStateException(
                    "Solo se pueden pagar reservas terminadas"
            );
        }

        // 3. Verificar que no tenga un pago registrado
        if (paymentRepository.existsByBooking_Id(booking.getId())) {
            throw new IllegalStateException(
                    "Esta reserva ya tiene un pago registrado"
            );
        }

        // 4. Obtener el monto desde la reserva
        BigDecimal amount = booking.getTotalCost();

        // 5. Obtener la fecha mediante Clock
        LocalDateTime createdAt = LocalDateTime.now(clock);

        // 6. Convertir DTO a entidad
        Payment payment = paymentMapper.toEntity(
                dto,
                booking,
                amount,
                createdAt
        );

        // 7. Guardar el pago
        Payment savedPayment = paymentRepository.save(payment);

        // 8. Convertir entidad a DTO de respuesta
        return paymentMapper.toResponseDTO(savedPayment);
    }

    @Override
    public List<PaymentResponseDTO> getAllPayments() {
        return paymentRepository.findAll()
                .stream()
                .map(paymentMapper::toResponseDTO)
                .toList();
    }

    @Override
    public PaymentResponseDTO getPaymentById(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró el pago con ID: " + id
                ));

        return paymentMapper.toResponseDTO(payment);
    }

    @Override
    public List<PaymentResponseDTO> getPaymentsByMethod(PaymentMethod method) {
        return paymentRepository.findByMethod(method)
                .stream()
                .map(paymentMapper::toResponseDTO)
                .toList();
    }

    @Override
    public List<PaymentResponseDTO> getPaymentsByMember(Long memberId) {
        return paymentRepository.findByBooking_Member_Id(memberId)
                .stream()
                .map(paymentMapper::toResponseDTO)
                .toList();
    }

    @Override
    public PaymentSummaryDTO getPaymentSummary(Long memberId) {
        List<Payment> payments =
                paymentRepository.findByBooking_Member_Id(memberId);

        BigDecimal totalPaid = payments.stream()
                .map(Payment::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new PaymentSummaryDTO(
                memberId,
                (long) payments.size(),
                totalPaid
        );
    }
}
