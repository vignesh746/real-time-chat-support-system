package com.example.demo.service;

import com.example.demo.model.CustomerProfile;
import com.example.demo.model.User;
import com.example.demo.repository.CustomerProfileRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerProfileService {

    @Autowired
    private CustomerProfileRepository repository;

    @Autowired
    private UserRepository userRepository;

    public CustomerProfile create(CustomerProfile profile) {
        Long userId = profile.getCustomer().getUserId();
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        profile.setCustomer(user);
        return repository.save(profile);
    }

    public CustomerProfile get(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profile not found"));
    }

    public List<CustomerProfile> getAll() {
        return repository.findAll();
    }

    public CustomerProfile update(Long id, CustomerProfile updated) {
        CustomerProfile profile = get(id);
        profile.setFirstName(updated.getFirstName());
        profile.setLastName(updated.getLastName());
        profile.setEmail(updated.getEmail());
        profile.setPhone(updated.getPhone());
        profile.setPreferences(updated.getPreferences());
        profile.setAccountType(updated.getAccountType());
        profile.setRegistrationDate(updated.getRegistrationDate());
        profile.setLastInteraction(updated.getLastInteraction());
        profile.setTotalSessions(updated.getTotalSessions());
        profile.setAverageSatisfaction(updated.getAverageSatisfaction());

        if (updated.getCustomer() != null && updated.getCustomer().getUserId() != null) {
            User user = userRepository.findById(updated.getCustomer().getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found"));
            profile.setCustomer(user);
        }

        return repository.save(profile);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
