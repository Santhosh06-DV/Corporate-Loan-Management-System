package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Guarantor {
    @Id
    private Long guarantorId;

    @Column
    private String guarantorName;

    @Column
    private String email;

    @Column
    private String phone;

    @Column
    private String address;

    public Guarantor() {}

    public Guarantor(Long guarantorId, String guarantorName, String email, String phone, String address) {
        this.guarantorId = guarantorId;
        this.guarantorName = guarantorName;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }

    public Long getGuarantorId() {
        return guarantorId;
    }

    public void setGuarantorId(Long guarantorId) {
        this.guarantorId = guarantorId;
    }

    public String getGuarantorName() {
        return guarantorName;
    }

    public void setGuarantorName(String guarantorName) {
        this.guarantorName = guarantorName;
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}