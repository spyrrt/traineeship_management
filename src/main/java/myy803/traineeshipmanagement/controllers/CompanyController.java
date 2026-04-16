package myy803.traineeshipmanagement.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import myy803.traineeshipmanagement.domainmodel.Company;
import myy803.traineeshipmanagement.dto.CompanyDto;
import myy803.traineeshipmanagement.dto.PositionDto;
import myy803.traineeshipmanagement.services.AttributeService;
import myy803.traineeshipmanagement.services.EvaluationService;
import myy803.traineeshipmanagement.services.PositionService;
import myy803.traineeshipmanagement.services.ProfileService;


@Controller
@RequestMapping("/company")
public class CompanyController extends ProfileController<Company , CompanyDto> {
	@Autowired
	private PositionService positionService;
	
	@Autowired
	private EvaluationService evaluationService;
	
	@Autowired
	public CompanyController(ProfileService<Company , CompanyDto> companyService , AttributeService attributeService) {
		super(companyService , attributeService);
	}

	/** 
     * Returns the view name for the company's profile page.
     * 
     * @return The string representing the profile view path.
     */
    @Override
    protected String getProfileView() {
    	return "company/profile";
    }
    
    /** 
     * Returns the URL for viewing the company's profile.
     * 
     * @return The string representing the profile view URL.
     */
    @Override
    protected String getViewProfileUrl() {
    	return "/company/viewProfile";
    }
    
    /** 
     * Adds attributes to the model for the company's profile.
     * 
     * @param model The model to which attributes are added.
     * @param companyDto The DTO containing company profile data.
     */
    @Override 
    protected void addAttributesToModel(Model model , CompanyDto companyDto) {
    	// DOESN'T ADD SKILLS OR INTERESTS
    }
    
    /** 
     * Adds selected attributes to the model based on a flag.
     * 
     * @param model The model to which attributes are added.
     * @param companyDto The DTO containing company profile data.
     * @param flag A boolean indicating which attributes to add.
     */
    @Override
    protected void addSelectedAttributesToModel(Model model , CompanyDto companyDto , boolean flag) {
   	 // DOESN'T ADD SKILLS OR INTERESTS
    }
    
    /** 
     * Updates the saved company profile DTO with new values.
     * 
     * @param savedProfile The existing profile DTO to be updated.
     * @param companyDto The new profile data.
     */
    @Override
    protected void updateProfileDto(CompanyDto savedProfile, CompanyDto companyDto) {
    	 savedProfile.setFullName(companyDto.getFullName());
    	 savedProfile.setLocation(companyDto.getLocation());
    }
		
    @RequestMapping("/evaluateStudent")
    public String evaluateStudentForm(@RequestParam("positionId") int positionId, Model model, @RequestParam("companyUsername") String companyUsername) {
    	
        PositionDto position = positionService.getPositionById(positionId);
        
        if (position == null) {
            model.addAttribute("error", "Position not found.");
            return "company/evaluateStudent";
        }

        if (!position.getCompanyUsername().equals(companyUsername)) {
            model.addAttribute("error", "You are not supervising this position.");
            return "company/evaluateStudent";
        }
        
        if(position.getTraineeUsername() == null) {
        	 model.addAttribute("error", "This position is not assigned to any student.");
             return "company/evaluateStudent";
        }

        evaluationService.getEvaluation(positionId);
        if (evaluationService.hasCompanyEvaluation(positionId)) {
            model.addAttribute("error", "You've already submitted an evaluation for this position.");
            return "company/evaluateStudent";
        }

        model.addAttribute("positionId", positionId);
        return "company/evaluateStudent";
    }


    
    @RequestMapping("/submitStudentEvaluation")
    public String submitStudentEvaluation(@RequestParam("positionId") int positionId,
                                          @RequestParam Map<String, String> allParams) {
        Map<String, Integer> evaluation = new HashMap<>();

        evaluation.put("motivation", Integer.valueOf(allParams.get("motivation")));
        evaluation.put("effectiveness", Integer.valueOf(allParams.get("effectiveness")));
        evaluation.put("efficiency", Integer.valueOf(allParams.get("efficiency")));

        evaluationService.submitCompanyEvaluation(positionId, evaluation);
        return "redirect:/";
    }
    
	/** 
     * Displays the profile creation form.
     * 
     * @param model The model used to pass data to the view.
     * @return The view name for the profile creation form.
     */
	@RequestMapping("/createProfile")
	public String createProfileForm(Model model) {
		return super.createProfileForm(model, CompanyDto.class);
	}
	
	/** 
     * Saves the company's profile after editing.
     * 
     * @param companyDto The DTO containing the edited profile data.
     * @param model The model used to pass data to the view.
     * @return Redirects to the viewProfile page after saving.
     */
	@RequestMapping("/saveProfile")
	public String saveProfile(@ModelAttribute("company") CompanyDto companyDto, Model model) {
		return super.saveProfile(companyDto, model, Company.class, CompanyDto.class);
	}
	
	/** 
     * Displays the company's profile.
     * 
     * @param model The model used to pass data to the view.
     * @return The view name for the company's profile page.
     */
	@RequestMapping("/viewProfile")
	public String viewProfile(Model model) {
		return super.viewProfile(model, CompanyDto.class);
	}
	
    /** 
     * Displays the profile editing form.
     * 
     * @param model The model used to pass data to the view.
     * @return The view name for the profile editing page.
     */
	@RequestMapping("/editProfile")
	public String editProfile(Model model) {
		return super.editProfile(model, CompanyDto.class);
	}
}
