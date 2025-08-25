package com.js.ration_booking.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "ration_card", schema = "ration")
@IdClass(RationCardId.class)
public class RationCard {

	@Id
    private String rationNumber;

    @Id
    @ManyToOne
    @JoinColumn(name = "ration_shop_id")
    private RationShop rationShop;

    @Column(nullable = false, unique = true)
    private String aadhaarNumber;

 

    @Column(nullable = false)
    private String phoneNumber;

    public RationCard(String rationNumber, String aadhaarNumber, String phoneNumber, RationShop rationShop) {
		super();
		this.rationNumber = rationNumber;
		this.aadhaarNumber = aadhaarNumber;
		this.phoneNumber = phoneNumber;
		
		this.rationShop = rationShop;
	}

	// Getters and Setters
 
    public String getRationNumber() {
        return rationNumber;
    }
 
    public void setRationNumber(String rationNumber) {
        this.rationNumber = rationNumber;
    }
 
    public String getAadhaarNumber() {
        return aadhaarNumber;
    }
 
    public void setAadhaarNumber(String aadhaarNumber) {
        this.aadhaarNumber = aadhaarNumber;
    }
 
    public String getPhoneNumber() {
        return phoneNumber;
    }
 
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
 
    public RationShop getRationShop() {
        return rationShop;
    }
 
    public void setRationShop(RationShop rationShop) {
        this.rationShop = rationShop;
    }
 
}
