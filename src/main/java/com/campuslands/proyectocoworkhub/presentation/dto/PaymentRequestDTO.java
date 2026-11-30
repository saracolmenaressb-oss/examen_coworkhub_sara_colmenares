package com.campuslands.proyectocoworkhub.presentation.dto;

import com.campuslands.proyectocoworkhub.persistence.entity.PaymentMethod;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PaymentRequestDTO (

        @NotNull(message = "El método de pago es obligatorio")
                PaymentMethod method,

        @NotNull(message = "El ID de la reserva es obligatorio")
        Long bookingId
){
}
