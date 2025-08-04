package paymentManagementSystem.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Payment {
    private Long id;
    private paymentManagementSystem.enums.PaymentType paymentType;
    private BigDecimal amount;
    private String currency;
    private String description;
    private String referenceNumber;
    private paymentManagementSystem.enums.PaymentStatus status;
    private PaymentCategory category;
    private OnboardUserModel createdBy;
    private LocalDateTime paymentDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String clientVendorName;
    private String accountDetails;
}
