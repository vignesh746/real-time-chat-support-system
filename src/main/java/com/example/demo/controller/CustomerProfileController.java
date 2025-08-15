package com.example.demo.controller;

import com.example.demo.model.CustomerProfile;
import com.example.demo.service.CustomerProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer-profiles")
public class CustomerProfileController {

    @Autowired
    private CustomerProfileService service;

    @PostMapping
    public CustomerProfile create(@RequestBody CustomerProfile profile) {
        return service.create(profile);
    }

    @GetMapping("/{id}")
    public CustomerProfile get(@PathVariable Long id) {
        return service.get(id);
    }

    @GetMapping
    public List<CustomerProfile> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public CustomerProfile update(@PathVariable Long id, @RequestBody CustomerProfile profile) {
        return service.update(id, profile);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
