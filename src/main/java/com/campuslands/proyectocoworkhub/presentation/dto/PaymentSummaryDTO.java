package com.campuslands.proyectocoworkhub.presentation.dto;

import java.math.BigDecimal;

public record PaymentSummaryDTO (
        Long memberId,
        Long totalPayments,
        BigDecimal totalPaid
){
}
