package com.campuslands.proyectocoworkhub.presentation.mapper;

import com.campuslands.proyectocoworkhub.persistence.entity.Booking;
import com.campuslands.proyectocoworkhub.persistence.entity.Payment;
import com.campuslands.proyectocoworkhub.presentation.dto.PaymentRequestDTO;
import com.campuslands.proyectocoworkhub.presentation.dto.PaymentResponseDTO;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class PaymentMapper {
    public Payment toEntity(
            PaymentRequestDTO dto,
            Booking booking,
            BigDecimal amount,
            LocalDateTime createdAt) {

        return new Payment(
                dto.method(),
                amount,
                booking,
                createdAt
        );
    }
    public PaymentResponseDTO toResponseDTO(Payment payment) {

        return new PaymentResponseDTO(
                payment.getId(),
                payment.getMethod(),
                payment.getAmount(),
                payment.getCreatedAt(),
                payment.getBooking().getId()
        );
    }
}
