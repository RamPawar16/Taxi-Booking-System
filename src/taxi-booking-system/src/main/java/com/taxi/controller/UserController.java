package com.taxi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.taxi.model.Ride;
import com.taxi.model.User;
import com.taxi.repository.RideRepository;
import com.taxi.repository.UserRepository;
import com.taxi.service.RideService;

@Controller
@RequestMapping("/user")
public class UserController {

 @Autowired UserRepository userRepo;
 @Autowired RideService rideService;
 @Autowired RideRepository rideRepository;

 @GetMapping("/register")
 public String registerPage(){ return "user-register"; }

	/*
	 * @PostMapping("/register") public String register(User u){ userRepo.save(u);
	 * return "redirect:/user/login"; }
	 */
 @PostMapping("/register")
 public String register(User u, RedirectAttributes ra) {
     userRepo.save(u);
     ra.addFlashAttribute("success", true);
     return "redirect:/user/register";
 }


 @GetMapping("/login")
 public String loginPage(){ return "user-login"; }

	/*
	 * @PostMapping("/login") public String login(User u, Model m){ User user =
	 * userRepo.findByMobileAndPassword( u.getMobile(), u.getPassword());
	 * if(user!=null){ m.addAttribute("user", user); return "user-book"; } return
	 * "user-login"; }
	 */
 @PostMapping("/login")
 public String login(User u, Model model) {
     User user = userRepo.findByMobileAndPassword(
             u.getMobile(), u.getPassword());

     if (user != null) {
         model.addAttribute("user", user);
         return "user-book";
     }

     model.addAttribute("error", true);
     return "user-login";
 }


	/*
	 * @PostMapping("/book") public String book(Ride r){ rideService.bookRide(r);
	 * return "user-book"; }
	 */
 @GetMapping("/book")
 public String bookRidePage() {
     return "user-book";   // opens user-book.html
 }

 @PostMapping("/book")
 public String bookRide(Ride ride, RedirectAttributes ra) {
     ride.setStatus("BOOKED");
     rideRepository.save(ride);

     ra.addFlashAttribute("success", true);
     return "redirect:/user/book";
 }

}
