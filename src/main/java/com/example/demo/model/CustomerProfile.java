package com.example.demo.model;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "customer_profiles")
public class CustomerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long profileId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "customer_id", nullable = false)
    private User customer;

    private String firstName;
    private String lastName;
    private String email;
    private String phone;

    @Column(columnDefinition = "TEXT")
    private String preferences;

    private String accountType;
    private Timestamp registrationDate;
    private Timestamp lastInteraction;
    private int totalSessions = 0;
    private double averageSatisfaction;

    // Getters and Setters
    // (Include all as you already have in your version)
    public Long getProfileId() {
    return profileId;
}

public void setProfileId(Long profileId) {
    this.profileId = profileId;
}

public User getCustomer() {
    return customer;
}

public void setCustomer(User customer) {
    this.customer = customer;
}

public String getFirstName() {
    return firstName;
}

public void setFirstName(String firstName) {
    this.firstName = firstName;
}

public String getLastName() {
    return lastName;
}

public void setLastName(String lastName) {
    this.lastName = lastName;
}

public String getEmail() {
    return email;
}

public void setEmail(String email) {
    this.email = email;
}

public String getPhone() {
    return phone;
}

public void setPhone(String phone) {
    this.phone = phone;
}

public String getPreferences() {
    return preferences;
}

public void setPreferences(String preferences) {
    this.preferences = preferences;
}

public String getAccountType() {
    return accountType;
}

public void setAccountType(String accountType) {
    this.accountType = accountType;
}

public Timestamp getRegistrationDate() {
    return registrationDate;
}

public void setRegistrationDate(Timestamp registrationDate) {
    this.registrationDate = registrationDate;
}

public Timestamp getLastInteraction() {
    return lastInteraction;
}

public void setLastInteraction(Timestamp lastInteraction) {
    this.lastInteraction = lastInteraction;
}

public int getTotalSessions() {
    return totalSessions;
}

public void setTotalSessions(int totalSessions) {
    this.totalSessions = totalSessions;
}

public double getAverageSatisfaction() {
    return averageSatisfaction;
}

public void setAverageSatisfaction(double averageSatisfaction) {
    this.averageSatisfaction = averageSatisfaction;
}

}
