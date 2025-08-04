package paymentManagementSystem.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import paymentManagementSystem.enums.PaymentStatus;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentAuditTrail {
    private Long id;
    private Payment payment;
    private PaymentStatus oldStatus;
    private PaymentStatus newStatus;
    private String changedByUsername;
    private String changeReason;
    private LocalDateTime changedAt;
    private String additionalNotes;
}


