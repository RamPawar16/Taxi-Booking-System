package com.taxi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Ride {
 @Id @GeneratedValue
 private Long id;

 private String userName;
 private String userMobile;
 private String fromLocation;
 private String toLocation;

 private String driverName;
 private String carNumber;

 private String status; // BOOKED, ACCEPTED, COMPLETED

public Long getId() {
	return id;
}

public void setId(Long id) {
	this.id = id;
}

public String getUserName() {
	return userName;
}

public void setUserName(String userName) {
	this.userName = userName;
}

public String getUserMobile() {
	return userMobile;
}

public void setUserMobile(String userMobile) {
	this.userMobile = userMobile;
}

public String getFromLocation() {
	return fromLocation;
}

public void setFromLocation(String fromLocation) {
	this.fromLocation = fromLocation;
}

public String getToLocation() {
	return toLocation;
}

public void setToLocation(String toLocation) {
	this.toLocation = toLocation;
}

public String getDriverName() {
	return driverName;
}

public void setDriverName(String driverName) {
	this.driverName = driverName;
}

public String getCarNumber() {
	return carNumber;
}

public void setCarNumber(String carNumber) {
	this.carNumber = carNumber;
}

public String getStatus() {
	return status;
}

public void setStatus(String status) {
	this.status = status;
}
 
 
 
}
