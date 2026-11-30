package com.alpha.theaterService.dto;

import com.alpha.theaterService.entity.Address;

public class TheaterDto {

    private String name;
    private String description;
    private String city;
    private long contactNumber;
    private String mailId;
    private int totalScreens;
    private String status;
    private Address address;

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public long getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(long contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getMailId() {
        return mailId;
    }

    public void setMailId(String mailId) {
        this.mailId = mailId;
    }

    public int getTotalScreens() {
        return totalScreens;
    }

    public void setTotalScreens(int totalScreens) {
        this.totalScreens = totalScreens;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "TheaterDto [name=" + name +
                ", description=" + description +
                ", city=" + city +
                ", contactNumber=" + contactNumber +
                ", mailId=" + mailId +
                ", totalScreens=" + totalScreens +
                ", status=" + status +
                ", address=" + address + "]";
    }
}