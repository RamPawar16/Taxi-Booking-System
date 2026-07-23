package com.taxi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.taxi.model.Ride;
import com.taxi.repository.RideRepository;

@Service
public class RideService {

 @Autowired RideRepository repo;

 public void bookRide(Ride r){
  r.setStatus("BOOKED");
  repo.save(r);
 }

 public List<Ride> availableRides(){
  return repo.findByStatus("BOOKED");
 }




}
