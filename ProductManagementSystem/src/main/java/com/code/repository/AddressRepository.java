package com.code.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.code.entity.Address;
import com.code.entity.User;

public interface AddressRepository
        extends JpaRepository<Address, Long> {

    List<Address> findByUser(User user);
}