package com.taxi.service;

import org.springframework.stereotype.Service;

import com.taxi.model.Ride;

@Service
public class FareService {
	// Constant rate charged per kilometer
	 public static final double RATE_PER_KM = 20;

	    public void applyFare(Ride ride) {
	    	// Set the rate per kilometer for the ride
	        ride.setRatePerKm(RATE_PER_KM);
	     // Calculate total fare = distance (km) * rate per km
	        ride.setTotalFare(ride.getDistanceKm() * RATE_PER_KM);
	    }
	

}
