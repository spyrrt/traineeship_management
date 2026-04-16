package myy803.traineeshipmanagement.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import myy803.traineeshipmanagement.dto.EvaluationDto;
import myy803.traineeshipmanagement.dto.PositionDto;
import myy803.traineeshipmanagement.services.AttributeService;
import myy803.traineeshipmanagement.services.EvaluationService;
import myy803.traineeshipmanagement.services.PositionService;

@Controller
@RequestMapping("/position")
public class PositionController {
    
    @Autowired
    private PositionService positionService;
    
    @Autowired
    private AttributeService attributeService;

    @Autowired
    private EvaluationService evaluationService;
    
    /**
     * @param model Model to add attributes
     * @return newPosition view path
     */
    @RequestMapping("/new")
    public String newPositionForm(Model model) {
        model.addAttribute("position", new PositionDto());
        model.addAttribute("allSkills", attributeService.getAllSkills());
        model.addAttribute("allInterests", attributeService.getAllInterests());
        return "position/newPosition";
    }
    
    /**
     * @param positionDto Submitted position data
     * @return Redirect to company profile
     */
    @RequestMapping("/announce")
    public String announcePosition(@ModelAttribute("position") PositionDto positionDto) {
        String companyUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        positionDto.setCompanyUsername(companyUsername);
        positionService.savePosition(companyUsername, positionDto);
        return "redirect:/";
    }
    
    /**
     * @param positionId ID of position to remove 
     * @return Redirect to positions list
     */
    @RequestMapping(value = "/remove/{positionId}", method = RequestMethod.POST)
    public String removePosition(@PathVariable("positionId") int positionId) {
        positionService.deletePosition(positionId);
        return "redirect:/position/list";
    }
    
    /**
     * @param model Model to add positions list
     * @return listPositions view path
     */
    @RequestMapping("/list")
    public String listPosition(Model model) {
        String companyUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        model.addAttribute("positions", positionService.listPositions(companyUsername));
        return "position/listPositions";
    }
    
    /**
     * @param model Model to add assigned positions  
     * @return listAssignedPositions view path
     */
    @RequestMapping("/listAssigned")
    public String listAssignedPositions(Model model) {
        String companyUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        model.addAttribute("assignedPositions", positionService.listAssignedPositions(companyUsername));
        return "position/listAssignedPositions";
    }
    
    @RequestMapping("/available")
    public String listAllAvailablePositions(Model model) {
        model.addAttribute("positions", positionService.listAllAvailablePositions());
        return "position/listAvailablePositions";
    }

    @RequestMapping("/studentPosition")
    public String listStudentPosition(Model model) {
        String studentUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        PositionDto position = positionService.getAssignedPosition(studentUsername);
        EvaluationDto evaluation = null;

        if (position != null)
            evaluation = evaluationService.getEvaluation(position.getPositionId());

        model.addAttribute("position", position); 
        model.addAttribute("evaluation", evaluation); 
        return "position/studentPosition";
    }
}