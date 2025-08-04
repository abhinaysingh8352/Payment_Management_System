package paymentManagementSystem.service;

import paymentManagementSystem.dao.OnboardUserDAO;
import paymentManagementSystem.dto.OnboardUserDTO;
import paymentManagementSystem.entity.OnboardUserModel;
import paymentManagementSystem.service.OnboardUserService;
import paymentManagementSystem.util.AuditLogger;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

public class OnboardUserServiceImpl implements OnboardUserService {

    private final OnboardUserDAO userDAO;
    private final AuditLogger auditLogger;

    public OnboardUserServiceImpl(OnboardUserDAO userDAO, AuditLogger auditLogger) {
        this.userDAO = userDAO;
        this.auditLogger = auditLogger;
    }

    @Override
    public OnboardUserDTO createUser(OnboardUserDTO userDTO) {
        // Check if email is already in use
        if (userDAO.existsByEmail(userDTO.getEmail())) {
            throw new IllegalArgumentException("Email is already in use: " + userDTO.getEmail());
        }

        // Convert DTO to entity
        OnboardUserModel user = userDTO.toEntity();

        // Save user
        OnboardUserModel savedUser = userDAO.save(user);

        // Log the action
        auditLogger.logAction("SYSTEM", "CREATE_USER", savedUser.getId().toString(), null, savedUser);

        // Return DTO
        return new OnboardUserDTO(savedUser);
    }

    @Override
    public Optional<OnboardUserDTO> getUserById(UUID id) {
        return userDAO.findById(id).map(OnboardUserDTO::new);
    }

    @Override
    public List<OnboardUserDTO> getAllUsers() {
        return userDAO.findAll().stream()
                .map(OnboardUserDTO::new)
                .collect(Collectors.toList());
    }

    @Override
    public List<OnboardUserDTO> getUsersByName(String name) {
        return userDAO.findByName(name).stream()
                .map(OnboardUserDTO::new)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<OnboardUserDTO> getUserByEmail(String email) {
        return userDAO.findByEmail(email).map(OnboardUserDTO::new);
    }

    @Override
    public OnboardUserDTO updateUser(UUID id, OnboardUserDTO userDTO) {
        // Check if the user exists
        OnboardUserModel existingUser = userDAO.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + id));

        // Check if email is already in use by another user
        if (!existingUser.getEmail().equals(userDTO.getEmail()) &&
                userDAO.existsByEmail(userDTO.getEmail())) {
            throw new IllegalArgumentException("Email is already in use: " + userDTO.getEmail());
        }

        // Convert DTO to entity
        OnboardUserModel user = userDTO.toEntity();
        user.setId(id); // Ensure ID is preserved

        // Update user
        userDAO.update(user);

        // Log the action
        auditLogger.logAction("SYSTEM", "UPDATE_USER", user.getId().toString(), existingUser, user);

        // Return updated DTO
        return new OnboardUserDTO(user);
    }

    @Override
    public void deleteUser(UUID id) {
        // Check if the user exists
        OnboardUserModel existingUser = userDAO.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + id));

        // Delete user
        userDAO.delete(id);

        // Log the action
        auditLogger.logAction("SYSTEM", "DELETE_USER", id.toString(), existingUser, null);
    }

    @Override
    public boolean isEmailTaken(String email) {
        return userDAO.existsByEmail(email);
    }
}