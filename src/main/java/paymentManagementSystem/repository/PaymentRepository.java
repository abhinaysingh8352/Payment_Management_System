package paymentManagementSystem.repository;

import paymentManagementSystem.enums.PaymentStatus;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface PaymentRepository {
    paymentManagementSystem.entity.Payment save(paymentManagementSystem.entity.Payment payment);
    Optional<paymentManagementSystem.entity.Payment> findById(Long id);
    List<paymentManagementSystem.entity.Payment> findAll();
    List<paymentManagementSystem.entity.Payment> findByStatus(PaymentStatus status);
    List<paymentManagementSystem.entity.Payment> findByCategory(paymentManagementSystem.entity.PaymentCategory category);
    List<paymentManagementSystem.entity.Payment> findByDateRange(LocalDateTime startDate, LocalDateTime endDate);
    List<paymentManagementSystem.entity.Payment> findByCreatedBy(Long userId);
    boolean existsByReferenceNumber(String referenceNumber);
    void deleteById(Long id);
}
