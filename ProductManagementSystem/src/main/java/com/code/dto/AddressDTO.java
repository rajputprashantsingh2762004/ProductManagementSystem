package com.code.dto;

import jakarta.validation.constraints.NotBlank;

public class AddressDTO {

    private Long id;

    @NotBlank(message = "Full Name Required")
    private String fullName;

    @NotBlank(message = "Mobile Required")
    private String mobile;

    @NotBlank(message = "Address Required")
    private String addressLine;

    @NotBlank(message = "City Required")
    private String city;

    @NotBlank(message = "State Required")
    private String state;

    @NotBlank(message = "Pincode Required")
    private String pincode;

    // GETTERS & SETTERS

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getAddressLine() {
        return addressLine;
    }

    public void setAddressLine(String addressLine) {
        this.addressLine = addressLine;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }
}