package com.taxi.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.taxi.model.Driver;
import com.taxi.model.Ride;
import com.taxi.repository.DriverRepository;
import com.taxi.repository.RideRepository;

@Controller
@RequestMapping("/driver")
public class DriverController {

 @Autowired DriverRepository driverRepo;
 @Autowired RideRepository rideRepo;

 @GetMapping("/register")
 public String register(){ return "driver-register"; }

	/*
	 * @PostMapping("/register") public String save(Driver d){ driverRepo.save(d);
	 * return "redirect:/driver/login"; }
	 */
 @PostMapping("/register")
 public String registerDriver(Driver driver, RedirectAttributes ra) {
     driverRepo.save(driver);
     ra.addFlashAttribute("success", true);
     return "redirect:/driver/register";
 }

 @GetMapping("/login")
 public String loginPage() {
     return "driver-login";
 }


 // DRIVER LOGIN
 @PostMapping("/login")
 public String login(Driver d, Model model) {

     Driver driver = driverRepo.findByMobileAndPassword(
             d.getMobile(), d.getPassword());

     if (driver == null) {
         model.addAttribute("error", "Invalid mobile or password");
         return "driver-login";
     }

     loadDashboard(driver, model);
     return "driver-dashboard";
 }

 // ACCEPT RIDE
 @GetMapping("/accept/{rideId}/{driverId}")
 public String acceptRide(@PathVariable Long rideId,
                          @PathVariable Long driverId,
                          Model model) {

     Ride ride = rideRepo.findById(rideId).get();

     if ("BOOKED".equals(ride.getStatus())) {
         Driver driver = driverRepo.findById(driverId).get();
         ride.setDriverName(driver.getDriverName());
         ride.setCarNumber(driver.getCarNumber());
         ride.setStatus("ACCEPTED");
         rideRepo.save(ride);

         loadDashboard(driver, model);
         return "driver-dashboard";
     }
     return "redirect:/driver/login";
 }

 // COMPLETE RIDE
 @GetMapping("/complete/{rideId}/{driverId}")
 public String completeRide(@PathVariable Long rideId,
                            @PathVariable Long driverId,
                            Model model) {

     Ride ride = rideRepo.findById(rideId).get();

     if ("ACCEPTED".equals(ride.getStatus())) {
         ride.setStatus("COMPLETED");
         rideRepo.save(ride);
     }

     Driver driver = driverRepo.findById(driverId).get();
     loadDashboard(driver, model);
     return "driver-dashboard";
 }

 // 🔥 CORE METHOD (THIS FIXES YOUR ISSUE)
 private void loadDashboard(Driver driver, Model model) {

     List<Ride> rides = new ArrayList<>();

     // 1️⃣ SHOW ALL BOOKED RIDES (VISIBLE TO ALL DRIVERS)
     rides.addAll(rideRepo.findByStatus("BOOKED"));

     // 2️⃣ SHOW ONLY THIS DRIVER’S RIDES
     rides.addAll(
             rideRepo.findByDriverName(driver.getDriverName())
     );

     model.addAttribute("driver", driver);
     model.addAttribute("rides", rides);
 }
}

 
 