package paymentManagementSystem.service;


import paymentManagementSystem.dto.OnboardUserDTO;
import paymentManagementSystem.entity.OnboardUserModel;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OnboardUserService {
    OnboardUserDTO createUser(OnboardUserDTO userDTO);
    Optional<OnboardUserDTO> getUserById(UUID id);
    List<OnboardUserDTO> getAllUsers();
    List<OnboardUserDTO> getUsersByName(String name);
    Optional<OnboardUserDTO> getUserByEmail(String email);
    OnboardUserDTO updateUser(UUID id, OnboardUserDTO userDTO);
    void deleteUser(UUID id);
    boolean isEmailTaken(String email);
}