package com.campuslands.proyectocoworkhub.persistence.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "El método de pago es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentMethod method;

    @NotNull(message = "El monto del pago es obligatorio")
    @PositiveOrZero(message = "El monto del pago no puede ser negativo")
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    // Relación: un pago pertenece a una única reserva
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "booking_id",
            nullable = false,
            unique = true
    )
    private Booking booking;

    // Constructor
    public Payment(PaymentMethod method, BigDecimal amount,
                   Booking booking, LocalDateTime createdAt) {
        this.method = method;
        this.amount = amount;
        this.booking = booking;
        this.createdAt = createdAt;
    }

    protected Payment() {
    }
    //getters

    public Long getId() {
        return id;
    }

    public PaymentMethod getMethod() {
        return method;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Booking getBooking() {
        return booking;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    //setters

    public void setMethod(PaymentMethod method) {
        this.method = method;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }
}
