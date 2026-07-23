package com.taxi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taxi.model.Ride;

public interface RideRepository extends JpaRepository<Ride,Long> {
	 List<Ride> findByStatus(String status);
	 // new add
	 List<Ride> findAll();
	 List<Ride> findByDriverName(String driverName);
	 List<Ride> findByUserMobile(String userMobile);	
	 List<Ride> findByDriverMobile(String driverMobile);
}
