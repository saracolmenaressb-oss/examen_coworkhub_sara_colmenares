package com.campuslands.proyectocoworkhub.presentation.controller;

import com.campuslands.proyectocoworkhub.busisness.service.PaymentService;
import com.campuslands.proyectocoworkhub.persistence.entity.PaymentMethod;
import com.campuslands.proyectocoworkhub.persistence.entity.RoomType;
import com.campuslands.proyectocoworkhub.presentation.dto.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService paymentService;

    // Registrar un pago
    @PostMapping
    public ResponseEntity<PaymentResponseDTO> createPayment(
            @Valid @RequestBody PaymentRequestDTO dto) {

        PaymentResponseDTO responseDTO =
                paymentService.createPayment(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(responseDTO);
    }

    // Listar todos los pagos
    @GetMapping
    public ResponseEntity<List<PaymentResponseDTO>> getAllPayments() {

        return ResponseEntity.ok(
                paymentService.getAllPayments()
        );
    }

    // Buscar pago por ID
    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponseDTO> getPaymentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                paymentService.getPaymentById(id)
        );
    }

    // Buscar pagos por método
    @GetMapping("/method/{method}")
    public ResponseEntity<List<PaymentResponseDTO>> getPaymentsByMethod(
            @PathVariable PaymentMethod method) {

        return ResponseEntity.ok(
                paymentService.getPaymentsByMethod(method)
        );
    }

    // Consultar pagos de un miembro
    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<PaymentResponseDTO>> getPaymentsByMember(
            @PathVariable Long memberId) {

        return ResponseEntity.ok(
                paymentService.getPaymentsByMember(memberId)
        );
    }

    // Consultar resumen de pagos de un miembro
    @GetMapping("/member/{memberId}/summary")
    public ResponseEntity<PaymentSummaryDTO> getPaymentSummary(
            @PathVariable Long memberId) {

        return ResponseEntity.ok(
                paymentService.getPaymentSummary(memberId)
        );
    }
}
