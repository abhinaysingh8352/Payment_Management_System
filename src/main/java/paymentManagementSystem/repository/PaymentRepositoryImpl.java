package paymentManagementSystem.repository;

import paymentManagementSystem.entity.Payment;
import paymentManagementSystem.entity.PaymentCategory;
import paymentManagementSystem.enums.PaymentStatus;
import paymentManagementSystem.util.DatabaseConnectionManager;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PaymentRepositoryImpl implements PaymentRepository {

    @Override
    public Payment save(Payment payment) {
        String sql;
        if (payment.getId() == null) {
            sql = """
                INSERT INTO payments (payment_type, amount, currency, description, reference_number,
                                    status, category_id, created_by, payment_date, created_at, updated_at,
                                    client_vendor_name, account_details)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        } else {
            sql = """
                UPDATE payments SET payment_type = ?, amount = ?, currency = ?, description = ?,
                                  reference_number = ?, status = ?, category_id = ?, created_by = ?,
                                  payment_date = ?, updated_at = ?, client_vendor_name = ?, account_details = ?
                WHERE id = ?
                """;
        }

        try (Connection conn = DatabaseConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, payment.getPaymentType().toString());
            stmt.setBigDecimal(2, payment.getAmount());
            stmt.setString(3, payment.getCurrency());
            stmt.setString(4, payment.getDescription());
            stmt.setString(5, payment.getReferenceNumber());
            stmt.setString(6, payment.getStatus().toString());
            stmt.setLong(7, payment.getCategory().getId());
            stmt.setObject(8, payment.getCreatedBy().getId());
            stmt.setTimestamp(9, Timestamp.valueOf(payment.getPaymentDate()));

            if (payment.getId() == null) {
                stmt.setTimestamp(10, Timestamp.valueOf(LocalDateTime.now()));
                stmt.setTimestamp(11, Timestamp.valueOf(LocalDateTime.now()));
                stmt.setString(12, payment.getClientVendorName());
                stmt.setString(13, payment.getAccountDetails());
            } else {
                stmt.setTimestamp(10, Timestamp.valueOf(LocalDateTime.now()));
                stmt.setString(11, payment.getClientVendorName());
                stmt.setString(12, payment.getAccountDetails());
                stmt.setLong(13, payment.getId());
            }

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating/updating payment failed, no rows affected.");
            }

            if (payment.getId() == null) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        payment.setId(generatedKeys.getLong(1));
                    } else {
                        throw new SQLException("Creating payment failed, no ID obtained.");
                    }
                }
            }

            return payment;
        } catch (SQLException e) {
            throw new RuntimeException("Error saving payment", e);
        }
    }

    @Override
    public Optional<Payment> findById(Long id) {
        String sql = """
            SELECT p.*, pc.name as category_name, pc.description as category_description
            FROM payments p
            LEFT JOIN payment_categories pc ON p.category_id = pc.id
            WHERE p.id = ?
            """;

        try (Connection conn = DatabaseConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return Optional.of(mapResultSetToPayment(rs));
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException("Error finding payment by id", e);
        }
    }

    @Override
    public List<Payment> findAll() {
        String sql = """
            SELECT p.*, pc.name as category_name, pc.description as category_description
            FROM payments p
            LEFT JOIN payment_categories pc ON p.category_id = pc.id
            ORDER BY p.created_at DESC
            """;

        return executeQuery(sql);
    }

    @Override
    public List<Payment> findByStatus(PaymentStatus status) {
        String sql = """
            SELECT p.*, pc.name as category_name, pc.description as category_description
            FROM payments p
            LEFT JOIN payment_categories pc ON p.category_id = pc.id
            WHERE p.status = ?
            ORDER BY p.created_at DESC
            """;

        try (Connection conn = DatabaseConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status.toString());
            return executeQuery(stmt);
        } catch (SQLException e) {
            throw new RuntimeException("Error finding payments by status", e);
        }
    }

    @Override
    public List<Payment> findByCategory(PaymentCategory category) {
        String sql = """
            SELECT p.*, pc.name as category_name, pc.description as category_description
            FROM payments p
            LEFT JOIN payment_categories pc ON p.category_id = pc.id
            WHERE p.category_id = ?
            ORDER BY p.created_at DESC
            """;

        try (Connection conn = DatabaseConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, category.getId());
            return executeQuery(stmt);
        } catch (SQLException e) {
            throw new RuntimeException("Error finding payments by category", e);
        }
    }

    @Override
    public List<Payment> findByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        String sql = """
            SELECT p.*, pc.name as category_name, pc.description as category_description
            FROM payments p
            LEFT JOIN payment_categories pc ON p.category_id = pc.id
            WHERE p.payment_date BETWEEN ? AND ?
            ORDER BY p.payment_date DESC
            """;

        try (Connection conn = DatabaseConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setTimestamp(1, Timestamp.valueOf(startDate));
            stmt.setTimestamp(2, Timestamp.valueOf(endDate));
            return executeQuery(stmt);
        } catch (SQLException e) {
            throw new RuntimeException("Error finding payments by date range", e);
        }
    }

    @Override
    public List<Payment> findByCreatedBy(Long userId) {
        String sql = """
            SELECT p.*, pc.name as category_name, pc.description as category_description
            FROM payments p
            LEFT JOIN payment_categories pc ON p.category_id = pc.id
            WHERE p.created_by = ?
            ORDER BY p.created_at DESC
            """;

        try (Connection conn = DatabaseConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, userId);
            return executeQuery(stmt);
        } catch (SQLException e) {
            throw new RuntimeException("Error finding payments by created by", e);
        }
    }

    @Override
    public boolean existsByReferenceNumber(String referenceNumber) {
        String sql = "SELECT COUNT(*) FROM payments WHERE reference_number = ?";

        try (Connection conn = DatabaseConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, referenceNumber);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            return false;
        } catch (SQLException e) {
            throw new RuntimeException("Error checking reference number", e);
        }
    }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM payments WHERE id = ?";

        try (Connection conn = DatabaseConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            int affectedRows = stmt.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Deleting payment failed, no rows affected.");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting payment", e);
        }
    }

    private List<Payment> executeQuery(String sql) {
        List<Payment> payments = new ArrayList<>();
        try (Connection conn = DatabaseConnectionManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                payments.add(mapResultSetToPayment(rs));
            }
            return payments;
        } catch (SQLException e) {
            throw new RuntimeException("Error executing query", e);
        }
    }

    private List<Payment> executeQuery(PreparedStatement stmt) throws SQLException {
        List<Payment> payments = new ArrayList<>();
        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                payments.add(mapResultSetToPayment(rs));
            }
        }
        return payments;
    }

    private Payment mapResultSetToPayment(ResultSet rs) throws SQLException {
        Payment payment = new Payment();
        payment.setId(rs.getLong("id"));
        payment.setAmount(rs.getBigDecimal("amount"));
        payment.setCurrency(rs.getString("currency"));
        payment.setDescription(rs.getString("description"));
        payment.setReferenceNumber(rs.getString("reference_number"));
        payment.setClientVendorName(rs.getString("client_vendor_name"));
        payment.setAccountDetails(rs.getString("account_details"));

        // Set timestamps
        payment.setPaymentDate(rs.getTimestamp("payment_date").toLocalDateTime());
        payment.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());

        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) {
            payment.setUpdatedAt(updatedAt.toLocalDateTime());
        }

        return payment;
    }
}