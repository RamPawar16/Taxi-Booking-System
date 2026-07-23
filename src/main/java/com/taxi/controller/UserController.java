package com.taxi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.taxi.model.Ride;
import com.taxi.model.User;
import com.taxi.repository.RideRepository;
import com.taxi.repository.UserRepository;
import com.taxi.service.FareService;
import com.taxi.service.RideService;

@Controller
@RequestMapping("/user")
public class UserController {

 @Autowired UserRepository userRepo;
 @Autowired RideService rideService;
 @Autowired RideRepository rideRepository;
 @Autowired FareService fareService;
 
 
 
 @GetMapping("/register")
 public String registerPage(){
	 return "user-register";
	 }

	
 @PostMapping("/register")
 public String register(User u, RedirectAttributes ra) {
     userRepo.save(u);
     ra.addFlashAttribute("success", true);
     return "redirect:/user/register";
 }


//🔹 LOGIN PAGE
//LOGIN PAGE
 @GetMapping("/login")
 public String loginPage() {
     return "user-login";
 }

 // LOGIN ACTION
 @PostMapping("/login")
 public String login(User u, Model model) {

     User user = userRepo.findByMobileAndPassword(
             u.getMobile(), u.getPassword());

     if (user == null) {
         model.addAttribute("error", "Invalid mobile or password");
         return "user-login";
     }

     // ✅ SEND USER TO VIEW
     model.addAttribute("user", user);
     return "user-profile";
 }

 // ✅ BOOK PAGE (THIS FIXES YOUR ERROR)
 @GetMapping("/book")
 public String bookPage(@RequestParam String mobile, Model model) {

     User user = userRepo.findByMobile(mobile);

     // 🔥 THIS LINE IS THE KEY
     model.addAttribute("user", user);

     return "user-book";
 }

 // BOOK RIDE ACTION
 @PostMapping("/book")
 public String bookRide(Ride ride,
                        @RequestParam String mobile,
                        RedirectAttributes ra) {

     fareService.applyFare(ride);
     ride.setStatus("BOOKED");
     rideRepository.save(ride);

     ra.addFlashAttribute("success", true);

     return "redirect:/user/book?mobile=" + mobile;
 }


 @GetMapping("/history")
 public String history(
         @RequestParam(required = false) String mobile,
         Model model) {

     if (mobile == null) {
         return "redirect:/user/profile"; // or login page
     }

     model.addAttribute("rides", rideRepository.findByUserMobile(mobile));
     return "user-ride-history";
 }

}