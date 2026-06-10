package com.assessment.javaapi.service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.assessment.javaapi.dto.CreateAddressRequest;
import com.assessment.javaapi.dto.UpdateAddressRequest;
import com.assessment.javaapi.exception.ResourceNotFoundException;
import com.assessment.javaapi.model.Address;

@Service
public class AddressService {
    private final Map<Long, Address> addresses = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);
    private final UserService userService;

    public AddressService(UserService userService) {
        this.userService = userService;
        create(new CreateAddressRequest(1L, "12 Market Street", "Unit 4A", "10001"));
        create(new CreateAddressRequest(1L, "88 Riverside Drive", null, "10024"));
        create(new CreateAddressRequest(2L, "45 Bonifacio Avenue", "Floor 7", "1630"));
    }

    public List<Address> findByUserId(Long userId) {
        ensureUserExists(userId);
        return addresses.values().stream()
                .filter(address -> address.getUserId().equals(userId))
                .sorted(Comparator.comparing(Address::getId))
                .map(this::copy)
                .toList();
    }

    public Address create(CreateAddressRequest request) {
        ensureUserExists(request.userId());
        Long id = nextId.getAndIncrement();
        Address address = new Address(
                id,
                request.userId(),
                request.addressLine1(),
                request.addressLine2(),
                request.zipCode()
        );
        addresses.put(id, address);
        return copy(address);
    }

    public Address update(Long id, UpdateAddressRequest request) {
        ensureUserExists(request.userId());
        Address address = getExistingAddress(id);
        address.setUserId(request.userId());
        address.setAddressLine1(request.addressLine1());
        address.setAddressLine2(request.addressLine2());
        address.setZipCode(request.zipCode());
        return copy(address);
    }

    public void delete(Long id) {
        Address removed = addresses.remove(id);
        if (removed == null) {
            throw new ResourceNotFoundException("Address with id " + id + " was not found");
        }
    }

    private void ensureUserExists(Long userId) {
        if (!userService.exists(userId)) {
            throw new ResourceNotFoundException("User with id " + userId + " was not found");
        }
    }

    private Address getExistingAddress(Long id) {
        Address address = addresses.get(id);
        if (address == null) {
            throw new ResourceNotFoundException("Address with id " + id + " was not found");
        }
        return address;
    }

    private Address copy(Address address) {
        return new Address(
                address.getId(),
                address.getUserId(),
                address.getAddressLine1(),
                address.getAddressLine2(),
                address.getZipCode()
        );
    }
}
