package com.westminster.hotel.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class Guest {
    private Long id;

    @NotBlank(message = "Guest full name is required")
    private String fullName;

    @NotBlank(message = "Guest email is required")
    @Email(message = "Guest email must be valid")
    private String email;

    @NotBlank(message = "Loyalty tier is required")
    private String loyaltyTier;

    public Guest() {
    }

    public Guest(Long id, String fullName, String email, String loyaltyTier) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.loyaltyTier = loyaltyTier;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getLoyaltyTier() { return loyaltyTier; }
    public void setLoyaltyTier(String loyaltyTier) { this.loyaltyTier = loyaltyTier; }
}
