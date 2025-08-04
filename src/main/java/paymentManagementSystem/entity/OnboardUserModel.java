package paymentManagementSystem.entity;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;
@Getter
@Setter
public class OnboardUserModel {
   private UUID id;
   private String name;
   private String email;
   private String phoneNumber;
   private String address;
   private String city;

   // Default constructor that automatically generates a UUID
   public OnboardUserModel() {
      this.id = UUID.randomUUID();
   }

   // Parameterized constructor
   public OnboardUserModel(String name, String email, String phoneNumber, String address, String city) {
      this.id = UUID.randomUUID();
      this.name = name;
      this.email = email;
      this.phoneNumber = phoneNumber;
      this.address = address;
      this.city = city;
   }

   // Constructor with ID
   public OnboardUserModel(UUID id, String name, String email, String phoneNumber, String address, String city) {
      this.id = id != null ? id : UUID.randomUUID();
      this.name = name;
      this.email = email;
      this.phoneNumber = phoneNumber;
      this.address = address;
      this.city = city;
   }
}