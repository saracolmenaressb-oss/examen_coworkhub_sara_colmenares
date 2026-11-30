package com.campuslands.proyectocoworkhub.presentation.dto;

import com.campuslands.proyectocoworkhub.persistence.entity.PaymentMethod;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PaymentResponseDTO(
        Long id,
        PaymentMethod method,
        BigDecimal amount,
        LocalDateTime createdAt,
        Long bookingId
){
}
