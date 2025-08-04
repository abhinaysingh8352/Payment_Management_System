package paymentManagementSystem.service;

import paymentManagementSystem.dto.request.CreatePaymentRequest;
import paymentManagementSystem.dto.request.GenerateReportRequest;
import paymentManagementSystem.dto.request.UpdatePaymentStatusRequest;
import paymentManagementSystem.dto.response.PaymentResponse;
import paymentManagementSystem.dto.response.ReportDTO;
import paymentManagementSystem.entity.Payment;
import paymentManagementSystem.enums.PaymentStatus;
import paymentManagementSystem.enums.PaymentType;
import paymentManagementSystem.repository.PaymentRepository;
import paymentManagementSystem.util.AuditLogger;
import java.util.Optional;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final AuditLogger auditLogger;

    public PaymentServiceImpl(PaymentRepository paymentRepository, AuditLogger auditLogger) {
        this.paymentRepository = paymentRepository;
        this.auditLogger = auditLogger;
    }

    @Override
    public PaymentResponse createPayment(CreatePaymentRequest request, String userId) {
        // Implementation here
        return PaymentResponse.builder().build();
    }

    @Override
    public PaymentResponse updatePaymentStatus(UpdatePaymentStatusRequest request, String userId) {
        // Implementation here
        return PaymentResponse.builder().build();
    }

    @Override
    public List<PaymentResponse> getAllPayments() {
        return paymentRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<PaymentResponse> getPaymentsByType(PaymentType paymentType) {
        // Implementation here
        return List.of();
    }

    @Override
    public List<PaymentResponse> getPaymentsByStatus(PaymentStatus status) {
        return paymentRepository.findByStatus(status).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    @Override
    public Optional<PaymentResponse> getPaymentById(Long id) {
        return paymentRepository.findById(id)
                .map(this::convertToResponse);
    }

    @Override
    public ReportDTO generateReport(GenerateReportRequest request) {
        // Implementation here
        return ReportDTO.builder()
                .reportType(request.getReportType())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .totalIncoming(BigDecimal.ZERO)
                .totalOutgoing(BigDecimal.ZERO)
                .netAmount(BigDecimal.ZERO)
                .payments(List.of())
                .build();
    }

    private PaymentResponse convertToResponse(Payment payment) {
        return PaymentResponse.builder()
                .id(payment.getId())
                .paymentType(payment.getPaymentType())
                .amount(payment.getAmount())
                .currency(payment.getCurrency())
                .description(payment.getDescription())
                .status(payment.getStatus())
                .clientVendorName(payment.getClientVendorName())
                .paymentDate(payment.getPaymentDate())
                .createdAt(payment.getCreatedAt())
                .build();
    }
}