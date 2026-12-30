package com.PK.FluxPay.payment.entity;

import com.PK.FluxPay.common.entity.Money;
import com.PK.FluxPay.common.enums.PaymentMethod;
import com.PK.FluxPay.common.enums.PaymentStatus;
import jakarta.persistence.*;

import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "payment")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private OrderRecord order;

    @Column(name ="merchant_id",nullable = false)
    private UUID merchantId;

    private Money amount;

    private String idempotencyKey;

    private PaymentStatus status;

    private PaymentMethod method;

    private Map<String,Object> methodDetails;

    private String bankReference;

    private String errorCode;

    private String errorDescription;

    private java.time.LocalDateTime authorizedAt;

    private java.time.LocalDateTime failedAt;

    private java.time.LocalDateTime refundedAt;

}
