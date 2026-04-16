package myy803.traineeshipmanagement.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import myy803.traineeshipmanagement.dto.UserDto;
import myy803.traineeshipmanagement.services.UserService;
import myy803.traineeshipmanagement.utils.Role;


/**
 * AuthController handles authentication related requests such as user registration and login.
 */
@Controller
@RequestMapping("/auth")
public class AuthController{
  
  @Autowired
  private UserService userService;
  
  /**
   * Displays the login form to the user.
   *
   * @param model The model to pass data to the view.
   * @return The name of the view to render the login form.
   */
  @RequestMapping("/login")
  public String login(Model model) {
      model.addAttribute("user", new UserDto("", "", null));
      return "auth/login";
  }
  
  /**
   * Displays the register form to the user.
   *
   * @param model The model to pass data to the view.
   * @return The name of the view to render the registration form.
   */
  @RequestMapping("/register")
  public String register(Model model){
    model.addAttribute("user", new UserDto("" , "" , null));
    
    boolean committeeExists = userService.doesCommitteeUserExist();
    model.addAttribute("committeeExists", committeeExists);
    
    return "auth/register";
  }
  	
  /**
   * Register a new user if the user does not already exist.
   *
   * @param userDto The userDto object containing user details.
   * @param model The model to pass data to the view.
   * @return The view name to redirect to after registration (login form).
   */
  @RequestMapping("/save")
  public String registerUser(Model model , @ModelAttribute("user") UserDto userDto){    
    boolean committeeExists = userService.doesCommitteeUserExist();
    model.addAttribute("committeeExists", committeeExists);

    if(userService.doesUserExist(userDto.getUsername())){
        model.addAttribute("failure" , "User already registered");
        return "auth/register";
      }
    if(userDto.getRole() == Role.COMMITTEE && userService.doesCommitteeUserExist()) {
        model.addAttribute("failure", "Reserved role.");
        return "auth/register";
    }
    if (userDto.getUsername() == null || userDto.getUsername().isEmpty()) {
      model.addAttribute("failure" , "Username is required");
      return "auth/register";
    }
    
    if (userDto.getPassword() == null || userDto.getPassword().isEmpty()) {
      model.addAttribute("failure" , "Password is required");
      return "auth/register";
    }
    
    if (userDto.getRole() == null) {
          model.addAttribute("failure", "Role is required.");
          return "auth/register";
      }
    
      userService.saveUser(userDto);

      model.addAttribute("success" , "User registered successfully");
      return "redirect:/auth/login";
  }
}
