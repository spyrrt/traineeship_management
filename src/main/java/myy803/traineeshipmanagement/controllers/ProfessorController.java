package myy803.traineeshipmanagement.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import myy803.traineeshipmanagement.domainmodel.Interest;
import myy803.traineeshipmanagement.domainmodel.Professor;
import myy803.traineeshipmanagement.dto.AttributeDto;
import myy803.traineeshipmanagement.dto.PositionDto;
import myy803.traineeshipmanagement.dto.ProfessorDto;
import myy803.traineeshipmanagement.services.AttributeService;
import myy803.traineeshipmanagement.services.EvaluationService;
import myy803.traineeshipmanagement.services.PositionService;
import myy803.traineeshipmanagement.services.ProfileService;

@Controller
@RequestMapping("/professor")
public class ProfessorController extends ProfileController<Professor , ProfessorDto> {
	@Autowired
	private EvaluationService evaluationService;
	
	@Autowired
	private PositionService positionService;
	
	@Autowired
	public ProfessorController(ProfileService<Professor , ProfessorDto> professorService , AttributeService attributeService) {
		super(professorService , attributeService);
	}

	
	/** 
     * Returns the view name for the professor's profile page.
     * 
     * @return The string representing the profile view path.
     */
	@Override
	protected String getProfileView() {
		return "professor/profile";
	}
	
	/** 
     * Returns the URL for viewing the professor's profile.
     * 
     * @return The string representing the profile view URL.
     */
	@Override
	protected String getViewProfileUrl() {
		return "/professor/viewProfile";
	}
	
	/** 
     * Adds attributes to the model for the professor's profile.
     * 
     * @param model The model to which attributes are added.
     * @param professorDto The DTO containing professor profile data.
     */
     @Override
     protected void addAttributesToModel(Model model, ProfessorDto professorDto) {
     List<AttributeDto> allInterests = attributeService.getAllInterests();
     model.addAttribute("allInterests", allInterests);
     }

	
	/** 
     * Adds selected interests to the model based on a flag.
     * 
     * @param model The model to which attributes are added.
     * @param professorDto The DTO containing professor profile data.
     * @param flag A boolean indicating whether to add selected interests.
     */
	@Override
	protected void addSelectedAttributesToModel(Model model , ProfessorDto professorDto , boolean flag) {
		Set<Integer> selectedInterestIds = professorDto.getProfessorInterests().stream()
                .map(Interest::getInterestId)
                .collect(Collectors.toSet());
		if(flag) {
   		 model.addAttribute("selectedInterestIds" , selectedInterestIds);
   	 	}
	}
	
	/** 
     * Updates the saved professor profile DTO with new values.
     * 
     * @param savedProfile The existing profile DTO to be updated.
     * @param professorDto The new profile data.
     */
	@Override
	protected void updateProfileDto(ProfessorDto savedProfile , ProfessorDto professorDto) {
		savedProfile.setFullName(professorDto.getFullName());
		savedProfile.setProfessorInterests(professorDto.getProfessorInterests());
	}

	/** 
     * Displays the profile creation form.
     * 
     * @param model The model used to pass data to the view.
     * @return The view name for the profile creation form.
     */
	@RequestMapping("/createProfile")
	public String createProfile(Model model) {
		return super.createProfileForm(model, ProfessorDto.class);
	}
	
	/** 
     * Saves the professor's profile after editing.
     * 
     * @param professorDto The DTO containing the edited profile data.
     * @param model The model used to pass data to the view.
     * @return Redirects to the viewProfile page after saving.
     */
    @RequestMapping("/saveProfile")
    public String saveProfile(@ModelAttribute("professor") ProfessorDto professorDto , Model model) {
    	return super.saveProfile(professorDto, model, Professor.class, ProfessorDto.class);
    }
    
    /** 
     * Displays the professor's profile.
     * 
     * @param model The model used to pass data to the view.
     * @return The view name for the professor's profile page.
     */
    @RequestMapping("/viewProfile")
    public String viewProfile(Model model) {
    	 return super.viewProfile(model, ProfessorDto.class);
    }
    
    /** 
     * Displays the profile editing form.
     * 
     * @param model The model used to pass data to the view.
     * @return The view name for the profile editing page.
     */
    @RequestMapping("/editProfile")
    public String editProfile(Model model) {
    	return super.editProfile(model, ProfessorDto.class);
    }
    
    @RequestMapping("/viewSupervisedPositions")
    public String viewSupervisedPositions(Model model) {
    	String professorUsername = getLoggedInUsername();
    	List<PositionDto> supervisedPositions = positionService.listSupervisedPositions(professorUsername);
    	
    	model.addAttribute("supervisedPositions" , supervisedPositions);
    	return "professor/supervisedPositions";
    }
    
    @RequestMapping("/evaluatePosition")
    public String evaluatePositionForm(@RequestParam("positionId") int positionId, Model model) {

        PositionDto position = positionService.getPositionById(positionId);

        if (position == null) {
            model.addAttribute("error", "Position not found.");
            return "professor/evaluatePosition";
        }

          if (evaluationService.hasProfessorEvaluation(positionId)) {
               model.addAttribute("error", "You've already submitted an evaluation for this position.");
               return "professor/evaluatePosition";
          }

        model.addAttribute("positionId", positionId);
        model.addAttribute("position", position);

        return "professor/evaluatePosition";
    }
    
    @RequestMapping("/submitEvaluation")
    public String submitEvaluation(@RequestParam("positionId") int positionId,
                                   @RequestParam Map<String, String> allParams,
                                   Model model) {

        Map<String, Integer> professorStudentEvaluation = new HashMap<>();
        professorStudentEvaluation.put("motivation", Integer.parseInt(allParams.get("motivation")));
        professorStudentEvaluation.put("effectiveness", Integer.parseInt(allParams.get("effectiveness")));
        professorStudentEvaluation.put("efficiency", Integer.parseInt(allParams.get("efficiency")));

        Map<String, Integer> professorCompanyEvaluation = new HashMap<>();
        professorCompanyEvaluation.put("facilities", Integer.parseInt(allParams.get("companyFacilities")));
        professorCompanyEvaluation.put("guidance", Integer.parseInt(allParams.get("companyGuidance")));

        evaluationService.submitProfessorEvaluation(positionId, professorStudentEvaluation, professorCompanyEvaluation);
        
        model.addAttribute("success", "Evaluation submitted successfully!");

        return "redirect:/professor/viewSupervisedPositions";
    }

}
