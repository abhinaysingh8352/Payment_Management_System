package paymentManagementSystem.dao;

import paymentManagementSystem.entity.OnboardUserModel;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OnboardUserDAO {
    OnboardUserModel save(OnboardUserModel user);
    Optional<OnboardUserModel> findById(UUID id);
    List<OnboardUserModel> findAll();
    List<OnboardUserModel> findByName(String name);
    Optional<OnboardUserModel> findByEmail(String email);
    void update(OnboardUserModel user);
    void delete(UUID id);
    boolean existsByEmail(String email);
}