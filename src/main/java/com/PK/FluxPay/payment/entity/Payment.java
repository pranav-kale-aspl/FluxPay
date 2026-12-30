package com.PK.FluxPay.payment.entity;

import com.PK.FluxPay.common.entity.Money;
import com.PK.FluxPay.common.enums.PaymentMethod;
import com.PK.FluxPay.common.enums.PaymentStatus;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;

import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "payment")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "order_id", nullable = false)
    private OrderRecord order;

    @Column(nullable = false)
    private UUID merchantId;

    @Embedded
    private Money amount;

    @Column(nullable = false, length = 100)
    private String idempotencyKey;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private PaymentMethod method;

    @JdbcTypeCode(org.hibernate.type.SqlTypes.JSON)
    @Column(name = "method_details", columnDefinition = "json")
    private Map<String,Object> methodDetails;

    @Column(length = 100)
    private String bankReference;

    @Column(length = 100)
    private String errorCode;

    @Column(length = 100)
    private String errorDescription;

    private java.time.LocalDateTime authorizedAt;

    private java.time.LocalDateTime failedAt;

    private java.time.LocalDateTime refundedAt;

}
