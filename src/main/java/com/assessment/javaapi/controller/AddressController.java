package com.assessment.javaapi.controller;

import java.net.URI;
import java.util.List;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.assessment.javaapi.dto.CreateAddressRequest;
import com.assessment.javaapi.dto.UpdateAddressRequest;
import com.assessment.javaapi.model.Address;
import com.assessment.javaapi.service.AddressService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/addresses")
public class AddressController {
    private final AddressService addressService;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    @GetMapping("/user/{userId}")
    public List<Address> getAddressesByUserId(@PathVariable Long userId) {
        return addressService.findByUserId(userId);
    }

    @PostMapping
    public ResponseEntity<Address> createAddress(@Valid @RequestBody CreateAddressRequest request) {
        Address address = addressService.create(request);
        return ResponseEntity.created(URI.create("/api/addresses/" + address.getId())).body(address);
    }

    @PutMapping("/{id}")
    public Address updateAddress(@PathVariable Long id, @Valid @RequestBody UpdateAddressRequest request) {
        return addressService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAddress(@PathVariable Long id) {
        addressService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
