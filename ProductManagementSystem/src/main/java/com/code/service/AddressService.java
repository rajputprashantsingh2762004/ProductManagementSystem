package com.code.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.code.dto.AddressDTO;
import com.code.entity.Address;
import com.code.entity.User;
import com.code.repository.AddressRepository;

@Service
public class AddressService {

    @Autowired
    private AddressRepository addressRepository;

    // SAVE ADDRESS
    public void saveAddress(
            AddressDTO dto,
            User user) {

        Address address = new Address();

        address.setFullName(dto.getFullName());

        address.setMobile(dto.getMobile());

        address.setAddressLine(
                dto.getAddressLine());

        address.setCity(dto.getCity());

        address.setState(dto.getState());

        address.setPincode(dto.getPincode());

        address.setUser(user);

        addressRepository.save(address);
    }

    // GET USER ADDRESSES
    public List<Address> getUserAddresses(
            User user) {

        return addressRepository.findByUser(user);
    }

    // GET ADDRESS BY ID
    public Address getAddressById(Long id) {

        return addressRepository
                .findById(id)
                .orElse(null);
    }
}