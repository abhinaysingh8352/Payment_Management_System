package paymentManagementSystem.entity;

import paymentManagementSystem.enums.UserRole;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private Long id;
    private String username;
    private String passwordHash;
    private String email;
    private String fullName;
    private UserRole role;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public boolean hasPermission(String permission) {
        switch (role) {
            case ADMIN:
                return true;
            case FINANCE_MANAGER:
                return permission.equals("READ") || permission.equals("WRITE") || permission.equals("UPDATE");
            case VIEWER:
                return permission.equals("READ");
            default:
                return false;
        }
    }
}
