package myy803.traineeshipmanagement.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import myy803.traineeshipmanagement.dto.CommitteeDto;
import myy803.traineeshipmanagement.dto.CompanyDto;
import myy803.traineeshipmanagement.dto.ProfessorDto;
import myy803.traineeshipmanagement.dto.StudentDto;
import myy803.traineeshipmanagement.services.CommitteeService;
import myy803.traineeshipmanagement.services.CompanyService;
import myy803.traineeshipmanagement.services.PositionService;
import myy803.traineeshipmanagement.services.ProfessorService;
import myy803.traineeshipmanagement.services.StudentService;

/**
 * HomeController is responsible for displaying the homepage for profiles.
 */
@Controller
public class HomeController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private CompanyService companyService;
    
    @Autowired
    private ProfessorService professorService;
    
    @Autowired
    private CommitteeService committeeService;

    @Autowired
    private PositionService positionService;

    /**
     * Handles the root URL and returns the homepage.
     * @return The name of the homepage view.
     */
    @GetMapping("/")
    public String showHomePage(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    
        if (authentication == null || !authentication.isAuthenticated() || authentication.getPrincipal() == null) 
            return "redirect:/auth/login";
        
        Object principal = authentication.getPrincipal();
        String username;
        String role;

        if (principal instanceof UserDetails userDetails) {
            username = userDetails.getUsername();
            role = userDetails.getAuthorities().iterator().next().getAuthority();
        } else if (principal instanceof String strUsername) {
            username = strUsername;
            role = authentication.getAuthorities().iterator().next().getAuthority();
        } else {
            return "redirect:/auth/login";
        }

        switch (role) {

            case "STUDENT":
                StudentDto studentDto = studentService.retrieveStudentProfile(username);
                boolean studentProfileExists = (studentDto != null &&
                                                studentDto.getFullName() != null &&
                                                studentDto.getAm() != -1 &&
                                                studentDto.getLocation() != null);
                model.addAttribute("studentProfileExists", studentProfileExists);
                break;

        
            case "COMPANY":
                CompanyDto companyDto = companyService.retrieveCompanyProfile(username);
                boolean companyProfileExists = (companyDto != null &&
                                                companyDto.getFullName() != null &&
                                                companyDto.getLocation() != null);
                model.addAttribute("companyProfileExists", companyProfileExists);
            
                boolean hasCompanyPositions = false;
                if (companyProfileExists) {
                    hasCompanyPositions = !positionService.listPositions(username).isEmpty();
                }
                model.addAttribute("hasCompanyPositions", hasCompanyPositions);
                break;
            case "PROFESSOR":
                ProfessorDto professorDto = professorService.retrieveProfessorProfile(username);
                boolean professorProfileExists = (professorDto.getFullName() != null);
                
                model.addAttribute("professorProfileExists" , professorProfileExists);
                break;
            case "COMMITTEE":
                CommitteeDto committeeDto = committeeService.retrieveCommitteeProfile(username);
                boolean committeeProfileExists = (committeeDto != null &&
                                                committeeDto.getFullName() != null);
                
                model.addAttribute("committeeProfileExists" , committeeProfileExists);
                break;
        }
        
        return "homepage";
    }
}
