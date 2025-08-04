package paymentManagementSystem.dto;

import paymentManagementSystem.entity.OnboardUserModel;

import java.util.UUID;

public class OnboardUserDTO {
    private UUID id;
    private String name;
    private String email;
    private String phoneNumber;
    private String address;
    private String city;

    // Default constructor
    public OnboardUserDTO() {
    }

    // Constructor for creating DTO from entity
    public OnboardUserDTO(OnboardUserModel user) {
        this.id = user.getId();
        this.name = user.getName();
        this.email = user.getEmail();
        this.phoneNumber = user.getPhoneNumber();
        this.address = user.getAddress();
        this.city = user.getCity();
    }

    // Parameterized constructor
    public OnboardUserDTO(String name, String email, String phoneNumber, String address, String city) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.city = city;
    }

    // Convert DTO to entity
    public OnboardUserModel toEntity() {
        return new OnboardUserModel(
                this.id,
                this.name,
                this.email,
                this.phoneNumber,
                this.address,
                this.city
        );
    }

    // Getters and setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}