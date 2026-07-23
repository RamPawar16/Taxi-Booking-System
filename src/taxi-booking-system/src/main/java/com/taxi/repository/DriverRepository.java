package com.taxi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taxi.model.Driver;

public interface DriverRepository extends JpaRepository<Driver,Long> {
	 Driver findByMobileAndPassword(String mobile,String password);
	}
