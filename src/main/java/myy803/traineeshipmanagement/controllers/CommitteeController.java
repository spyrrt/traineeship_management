package myy803.traineeshipmanagement.controllers;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import myy803.traineeshipmanagement.domainmodel.Committee;
import myy803.traineeshipmanagement.domainmodel.Interest;
import myy803.traineeshipmanagement.domainmodel.Skill;
import myy803.traineeshipmanagement.dto.CommitteeDto;
import myy803.traineeshipmanagement.dto.EvaluationDto;
import myy803.traineeshipmanagement.dto.PositionDto;
import myy803.traineeshipmanagement.dto.ProfessorDto;
import myy803.traineeshipmanagement.dto.SearchDto;
import myy803.traineeshipmanagement.dto.StudentDto;
import myy803.traineeshipmanagement.services.AttributeService;
import myy803.traineeshipmanagement.services.EvaluationService;
import myy803.traineeshipmanagement.services.PositionService;
import myy803.traineeshipmanagement.services.ProfessorService;
import myy803.traineeshipmanagement.services.ProfileService;
import myy803.traineeshipmanagement.services.SearchService;
import myy803.traineeshipmanagement.services.StudentService;


@Controller
@RequestMapping("/committee")
public class CommitteeController extends ProfileController<Committee , CommitteeDto>{
	@Autowired
	private EvaluationService evaluationService;
	
	@Autowired 
	private StudentService studentService;
	
	@Autowired
	private PositionService positionService;
	
	@Autowired
	private ProfessorService professorService;

	@Autowired
	private SearchService searchService;
	
	@Autowired
	public CommitteeController(ProfileService<Committee , CommitteeDto> committeeService , AttributeService attributeService) {
		super(committeeService , attributeService);
	}
	
	/** 
     * Returns the view name for the committee's profile page.
     * 
     * @return The string representing the profile view path.
     */
    @Override
    protected String getProfileView() {
    	return "committee/profile";
    }
    
    /** 
     * Returns the URL for viewing the committee's profile.
     * 
     * @return The string representing the profile view URL.
     */
    @Override
    protected String getViewProfileUrl() {
    	return "/committee/viewProfile";
    }
    
    /** 
     * Adds attributes to the model for the committee's profile.
     * 
     * @param model The model to which attributes are added.
     * @param committeeDto The DTO containing committee profile data.
     */
    @Override 
    protected void addAttributesToModel(Model model , CommitteeDto committeeDto) {
    	// DOESN'T ADD SKILLS OR INTERESTS
    }
    
    /** 
     * Adds selected attributes to the model based on a flag.
     * 
     * @param model The model to which attributes are added.
     * @param committeeDto The DTO containing committee profile data.
     * @param flag A boolean indicating which attributes to add.
     */
    @Override
    protected void addSelectedAttributesToModel(Model model , CommitteeDto committeeDto , boolean flag) {
   	 // DOESN'T ADD SKILLS OR INTERESTS
    }
    
    /** 
     * Updates the saved committee profile DTO with new values.
     * 
     * @param savedProfile The existing profile DTO to be updated.
     * @param committeeDto The new profile data.
     */
    @Override
    protected void updateProfileDto(CommitteeDto savedProfile, CommitteeDto committeeDto) {
     savedProfile.setFullName(committeeDto.getFullName());
    }
    
    /** 
     * Displays the profile creation form.
     * 
     * @param model The model used to pass data to the view.
     * @return The view name for the profile creation form.
     */
	@RequestMapping("/createProfile")
	public String createProfileForm(Model model) {
		return super.createProfileForm(model, CommitteeDto.class);
	}
	
	/** 
     * Saves the committee's profile after editing.
     * 
     * @param committeeDto The DTO containing the edited profile data.
     * @param model The model used to pass data to the view.
     * @return Redirects to the viewProfile page after saving.
     */
	@RequestMapping("/saveProfile")
	public String saveProfile(@ModelAttribute("committee") CommitteeDto committeeDto, Model model) {
		return super.saveProfile(committeeDto, model, Committee.class, CommitteeDto.class);
	}
    
    /** 
     * Displays the committee's profile.
     * 
     * @param model The model used to pass data to the view.
     * @return The view name for the committee's profile page.
     */
	@RequestMapping("/viewProfile")
	public String viewProfile(Model model) {
		return super.viewProfile(model,CommitteeDto.class);
	}
	
	 /** 
     * Displays the profile editing form.
     * 
     * @param model The model used to pass data to the view.
     * @return The view name for the profile editing page.
     */
	@RequestMapping("/editProfile")
	public String editProfile(Model model) {
		return super.editProfile(model, CommitteeDto.class);
	}
	
	/**
	 * Displays the available positions and students looking for traineeships
	 * and passes them to the model to be displayed in the view.
	 * 
	 * @param model The model used to pass data to the view.
	 * @return The view name for the "assignTraineeship" page.
	 */
	@RequestMapping("/assignTraineeship")
	public String assignTraineeship(@RequestParam("studentId") String studentId,
	                                @RequestParam("positionId") int positionId,
	                                @RequestParam(value = "professorId", required = false) String professorId,
	                                Model model) {
	    
	    PositionDto position = positionService.getPositionById(positionId);
	    StudentDto student = studentService.retrieveStudentProfile(studentId);

	    model.addAttribute("positions", List.of(position));
	    model.addAttribute("student", student);
	    model.addAttribute("studentId", studentId);

	    if (professorId != null) {
	        ProfessorDto selectedProfessor = professorService.retrieveProfessorProfile(professorId);
	        model.addAttribute("selectedProfessor", selectedProfessor);
	    }

	    return "committee/assignTraineeship";
	}



	/**
	 * Handles the assignment of a traineeship position to a student.
	 * This method is called when the committee member selects a student 
	 * and a position from the form and clicks the "Assign" button.
	 * 
	 * @param studentId The ID of the student being assigned the position.
	 * @param positionId The ID of the position being assigned.
	 * @return A redirect to the "assignTraineeship" page after the assignment is made.
	 */
	@PostMapping("/assignTrainee")
	public String assignTrainee(@RequestParam("studentId") String studentId,
								@RequestParam("positionId") int positionId,
								@RequestParam("professorId") String professorId) {
	    positionService.assignPositionToStudent(studentId, positionId);
	    
	    positionService.assignProfessorToPosition(professorId, positionId);
	    
	    return "redirect:/";

	}

	/** 
     * Displays a list of students who are currently looking for a traineeship.
     * 
     * @param model The model used to pass the list of students to the view.
     * @return The view name for the available students page.
     */
	@RequestMapping("/viewAvailable")
	public String viewAvailable(Model model) {
		List<StudentDto> students = studentService.getStudentsLookingForTraining();
		List<ProfessorDto> professors = professorService.getAllProfessors();
		
		model.addAttribute("students" , students);
		model.addAttribute("professors" , professors);
		return "committee/available";
	}
	

	@RequestMapping("/viewInProgressTraineeships")
	public String viewInProgressTraineeships(Model model) {
		List<PositionDto> positions = positionService.listInProgressPositions();
		model.addAttribute("positions" , positions);
		return "committee/inProgressTraineeships";
	}
	
	@RequestMapping("/searchProfessors")
	public String searchProfessors(
	        @RequestParam("positionId") int positionId,
	        @RequestParam("studentId") String studentId,
	        @RequestParam(value = "strategy", defaultValue = "Approximate") String strategy,
	        @RequestParam(value = "useInterests", defaultValue = "false") boolean useInterests,
	        Model model) {

	    StudentDto studentDto = studentService.retrieveStudentProfile(studentId);
	    PositionDto positionDto = positionService.getPositionById(positionId);

	    SearchDto searchDto = new SearchDto();

	    if (useInterests && positionDto.getPositionInterests() != null && !positionDto.getPositionInterests().isEmpty()) {
	        searchDto.setPositionInterestIds(positionDto.getPositionInterests().stream()
	                .map(Interest::getInterestId).toList());
	    }

		searchDto.setSelectedStrategy(strategy);

	    List<ProfessorDto> professorResults = searchService.searchProfessors(searchDto);

	    model.addAttribute("professors", professorResults);
	    model.addAttribute("student", studentDto);
	    model.addAttribute("position", positionDto);

	    return "committee/searchProfessorResults";
	}

	
	@RequestMapping("/viewAllPositions")
	public String viewAllPositions(Model model) {
	    List<PositionDto> allPositions = positionService.listAllAvailablePositions();

	    model.addAttribute("positions", allPositions);

	    return "committee/viewAllPositions";
	}
	
	@RequestMapping("/searchPositions")
	public String searchPositionsForStudents(
	    @RequestParam("username") String username,
	    @RequestParam(value = "strategy", defaultValue = "Approximate") String strategy,
	    @RequestParam(value = "useLocation", defaultValue = "false") boolean useLocation,
	    @RequestParam(value = "useInterests", defaultValue = "false") boolean useInterests,
	    Model model) {

	    StudentDto studentDto = studentService.retrieveStudentProfile(username);
	    SearchDto searchDto = new SearchDto();
	    
	    if (useLocation) {
	        searchDto.setPreferredLocation(studentDto.getLocation());
	    }
	    
	    if (useInterests) {
	        searchDto.setStudentInterestIds(
	            studentDto.getStudentInterests().stream()
	                .map(Interest::getInterestId)
	                .toList()
	        );
	        searchDto.setStudentSkills(
	            studentDto.getStudentSkills().stream()
	                .map(Skill::getSkillId)
	                .toList()
	        );
	    }

	    if (!useLocation && !useInterests) {
	        model.addAttribute("warning", "No search filters were selected.");
	        return "committee/searchResults";
	    }

		searchDto.setSelectedStrategy(strategy);

	    List<PositionDto> results = searchService.searchPositions(searchDto);

		if (results == null) {
			results = Collections.emptyList();
		}

	    model.addAttribute("student", studentDto);
	    model.addAttribute("results", results);
	    model.addAttribute("studentId", studentDto.getUsername());

	    return "committee/searchResults";
	}
	
	@RequestMapping("/viewEvaluation")
	public String viewEvaluation(@RequestParam("positionId") int positionId, Model model) {
	    EvaluationDto evaluation = evaluationService.getEvaluation(positionId);
	    Boolean isComplete = evaluationService.isEvaluationComplete(positionId);
	    Boolean isFinalMarkSet = evaluationService.isFinalMarkSet(positionId);

	    model.addAttribute("evaluation", evaluation);
	    model.addAttribute("positionId", positionId);
	    model.addAttribute("isComplete", isComplete);
	    model.addAttribute("isFinalMarkSet", isFinalMarkSet);

	    return "committee/viewEvaluation";
	}

	
	@RequestMapping("/setFinalMark")
	public String setFinalMark(@RequestParam("positionId") int positionId,
	                           @RequestParam("passed") Boolean passed,
	                           Model model) {
	    if (!evaluationService.isEvaluationComplete(positionId)) {
	        EvaluationDto evaluation = evaluationService.getEvaluation(positionId);
	        
	        model.addAttribute("evaluation", evaluation);
	        model.addAttribute("positionId", positionId);
	        model.addAttribute("isComplete", false);
	        model.addAttribute("errorMessage", "Evaluation is incomplete. Please ensure all evaluations are submitted before setting the final mark.");

	        return "committee/viewEvaluation";
	    }

	    evaluationService.setFinalMark(positionId, passed);
	    return "redirect:/committee/viewInProgressTraineeships";
	}


}
