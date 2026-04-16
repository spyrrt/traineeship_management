package myy803.traineeshipmanagement.controllers;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import myy803.traineeshipmanagement.domainmodel.Interest;
import myy803.traineeshipmanagement.domainmodel.Skill;
import myy803.traineeshipmanagement.domainmodel.Student;
import myy803.traineeshipmanagement.dto.AttributeDto;
import myy803.traineeshipmanagement.dto.LogbookDto;
import myy803.traineeshipmanagement.dto.PositionDto;
import myy803.traineeshipmanagement.dto.StudentDto;
import myy803.traineeshipmanagement.services.AttributeService;
import myy803.traineeshipmanagement.services.LogbookService;
import myy803.traineeshipmanagement.services.PositionService;
import myy803.traineeshipmanagement.services.ProfileService;
import myy803.traineeshipmanagement.services.StudentService;

/**
 * StudentController handles requests related to the student's profile management.
 */
@Controller
@RequestMapping("/student")
public class StudentController extends ProfileController<Student , StudentDto> {
	@Autowired StudentService studentService;
	
	@Autowired
	private LogbookService logbookService;

	@Autowired
	private PositionService positionService;
	
    @Autowired
    public StudentController(ProfileService<Student , StudentDto> studentService , AttributeService attributeService) {
    	super(studentService , attributeService);
    }
    
    
    /** 
     * Returns the view name for the student's profile page.
     * 
     * @return The string representing the profile view path.
     */
    @Override
    protected String getProfileView() {
    	return "student/profile";
    }
    
    /** 
     * Returns the URL for viewing the student's profile.
     * 
     * @return The string representing the profile view URL.
     */
    @Override
    protected String getViewProfileUrl() {
    	return "/student/viewProfile";
    }
    
    /** 
     * Adds attributes to the model for the student's profile, including interests and skills.
     * 
     * @param model The model to which attributes are added.
     * @param studentDto The DTO containing student profile data.
     */
    @Override 
    protected void addAttributesToModel(Model model, StudentDto studentDto) {
        List<AttributeDto> allInterests = attributeService.getAllInterests();
        List<AttributeDto> allSkills = attributeService.getAllSkills();
        
        model.addAttribute("allInterests", allInterests);
        model.addAttribute("allSkills", allSkills);
    }
    
    /** 
     * Updates the saved student profile DTO with new values.
     * 
     * @param savedProfile The existing profile DTO to be updated.
     * @param studentDto The new profile data.
     */
    @Override
    protected void updateProfileDto(StudentDto savedProfile, StudentDto studentDto) {
    	 savedProfile.setFullName(studentDto.getFullName());
    	 savedProfile.setAm(studentDto.getAm());
    	 savedProfile.setAvgGrade(studentDto.getAvgGrade());
    	 savedProfile.setLocation(studentDto.getLocation());
    	 savedProfile.setLookingForTraining(studentDto.isLookingForTraining());
    	 savedProfile.setStudentInterests(studentDto.getStudentInterests());
    	 savedProfile.setStudentSkills(studentDto.getStudentSkills());
    }
    
    /** 
     * Adds selected interests and skills to the model based on a flag.
     * 
     * @param model The model to which attributes are added.
     * @param studentDto The DTO containing student profile data.
     * @param flag A boolean indicating whether to add selected interests and skills.
     */
    @Override
    protected void addSelectedAttributesToModel(Model model , StudentDto studentDto , boolean flag) {
    	 Set<Integer> selectedInterestIds = studentDto.getStudentInterests().stream()
                 .map(Interest::getInterestId)
                 .collect(Collectors.toSet());

    	 Set<Integer> selectedSkillIds = studentDto.getStudentSkills().stream()
              .map(Skill::getSkillId)
              .collect(Collectors.toSet());
    	 
    	 if(flag) {
    		 model.addAttribute("selectedInterestIds" , selectedInterestIds);
        	 model.addAttribute("selectedSkillIds" , selectedSkillIds);
    	 }
    	
    }

    @RequestMapping("/createLogbook")
    public String createLogbook(@RequestParam(value = "positionId", required = false) Integer positionId, Model model) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        PositionDto position = positionService.getAssignedPosition(username);
        if (position == null) {
            model.addAttribute("error", "You don't have any assigned traineeship positions.");
            return "student/logbook";
        }

        if (positionId == null) {
            positionId = position.getPositionId();
        }

        LogbookDto logbookDto = logbookService.getPositionLogbook(positionId);
        if (logbookDto == null) {
            logbookDto = new LogbookDto();
        }

        boolean hasEntryDescriptions = logbookDto.getEntryDescriptions() != null && !logbookDto.getEntryDescriptions().isEmpty();

        model.addAttribute("logbook", logbookDto);
        model.addAttribute("positions", List.of(position)); 
        model.addAttribute("selectedPositionId", positionId);
        model.addAttribute("hasEntryDescriptions", hasEntryDescriptions);

        return "student/logbook";
    }

    @RequestMapping("/submitLogbook")
    public String submitLogbook(@RequestParam("description") String description,
                                @RequestParam("entryDate") String entryDateStr,
                                @RequestParam("positionId") int positionId,
                                Model model) {

        LocalDate entryDate = LocalDate.parse(entryDateStr);

        LogbookDto logbook = logbookService.getPositionLogbook(positionId);

        boolean dateExists = false;
        if (logbook.getEntryDates() != null) {
            dateExists = logbook.getEntryDates().stream().anyMatch(date -> date.equals(entryDate));
        }

        if (dateExists) {
            model.addAttribute("errorMessage", "An entry with this date already exists.");
            model.addAttribute("selectedPositionId", positionId);
            model.addAttribute("logbook", logbook);

            String username = SecurityContextHolder.getContext().getAuthentication().getName();
            PositionDto position = positionService.getAssignedPosition(username);

            model.addAttribute("positions", position != null ? List.of(position) : List.of());
            model.addAttribute("hasEntryDescriptions", logbook.getEntryDescriptions() != null && !logbook.getEntryDescriptions().isEmpty());

            return "student/logbook";
        }

        logbookService.addNewEntry(positionId, description, entryDate);
        return "redirect:/student/createLogbook?positionId=" + positionId;
    }

    
    /** 
     * Displays the profile creation form.
     * 
     * @param model The model used to pass data to the view.
     * @return The view name for the profile creation form.
     */
    @RequestMapping("/createProfile")
    public String createProfileForm(Model model) {
    	model.addAttribute("isAssignedToPosition", false);
    	return super.createProfileForm(model, StudentDto.class);
    }

    /** 
     * Saves the student's profile after editing.
     * 
     * @param studentDto The DTO containing the edited profile data.
     * @param model The model used to pass data to the view.
     * @return Redirects to the viewProfile page after saving.
     */
    @RequestMapping("/saveProfile")
    public String saveProfile(@ModelAttribute("student") StudentDto studentDto, Model model) {
        Integer am = studentDto.getAm();
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();

        boolean isAssignedToPosition = positionService.isStudentAssignedToPosition(currentUsername);
        model.addAttribute("isAssignedToPosition", isAssignedToPosition);

        if (studentService.doesAmExist(am)) {
            Student existing = studentService.findByAm(am);
            if (existing != null && !existing.getUsername().equals(currentUsername)) {
                model.addAttribute("errorMessage", "A User with this University ID is already registered.");
                addAttributesToModel(model, studentDto);
                addSelectedAttributesToModel(model, studentDto, true);
                model.addAttribute("student", studentDto);
                model.addAttribute("isViewMode", false);
                return "student/profile";
            }
        }

        try {
            return super.saveProfile(studentDto, model, Student.class, StudentDto.class);
        } catch (DataIntegrityViolationException ex) {
            model.addAttribute("errorMessage", "A User with this University ID is already registered.");
            addAttributesToModel(model, studentDto);
            addSelectedAttributesToModel(model, studentDto, true);
            model.addAttribute("student", studentDto);
            model.addAttribute("isViewMode", false);
            return "student/profile";
        }
    }




    /** 
     * Displays the student's profile.
     * 
     * @param model The model used to pass data to the view.
     * @return The view name for the student's profile page.
     */
    @RequestMapping("/viewProfile")
    public String viewProfile(Model model) {
       return super.viewProfile(model, StudentDto.class);
    }

    /** 
     * Displays the profile editing form.
     * 
     * @param model The model used to pass data to the view.
     * @return The view name for the profile editing page.
     */
    @RequestMapping("/editProfile")
    public String editProfile(Model model) {
    	String username = SecurityContextHolder.getContext().getAuthentication().getName();
    	boolean isAssigned = positionService.isStudentAssignedToPosition(username);
    	model.addAttribute("isAssignedToPosition", isAssigned);
        return super.editProfile(model, StudentDto.class);
    }
}
