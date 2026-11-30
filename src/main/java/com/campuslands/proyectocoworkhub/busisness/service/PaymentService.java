package com.campuslands.proyectocoworkhub.busisness.service;

import com.campuslands.proyectocoworkhub.persistence.entity.Payment;
import com.campuslands.proyectocoworkhub.persistence.entity.PaymentMethod;
import com.campuslands.proyectocoworkhub.presentation.dto.PaymentRequestDTO;
import com.campuslands.proyectocoworkhub.presentation.dto.PaymentResponseDTO;
import com.campuslands.proyectocoworkhub.presentation.dto.PaymentSummaryDTO;

import java.util.List;

public interface PaymentService {
    // Crear el pago
    PaymentResponseDTO createPayment(PaymentRequestDTO dto);
    // Listar todos los pagos
    List<PaymentResponseDTO> getAllPayments();
    // Buscar un pago por el id
    PaymentResponseDTO getPaymentById(Long id);
    // Listar pagos por método
    List<PaymentResponseDTO> getPaymentsByMethod(PaymentMethod method);
    // Listar pagos de un miembro
    List<PaymentResponseDTO> getPaymentsByMember(Long memberId);
    // Consultar los pagos de un miembro
    PaymentSummaryDTO getPaymentSummary(Long memberId);
}
