package myy803.traineeshipmanagement.controllers;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;

import myy803.traineeshipmanagement.dto.CommitteeDto;
import myy803.traineeshipmanagement.dto.CompanyDto;
import myy803.traineeshipmanagement.dto.ProfessorDto;
import myy803.traineeshipmanagement.dto.ProfileDto;
import myy803.traineeshipmanagement.dto.StudentDto;
import myy803.traineeshipmanagement.services.AttributeService;
import myy803.traineeshipmanagement.services.ProfileService;

/**
 * Abstract controller that provides common functionality for managing user profiles.
 * Supports different profile types such as Student, Company, Professor, and Committee.
 *
 * @param <T> The entity type representing the profile.
 * @param <D> The DTO type extending ProfileDto.
 */
public abstract class ProfileController<T, D extends ProfileDto> {
    protected final ProfileService<T, D> profileService;
    protected final AttributeService attributeService;

    /**
     * Constructor initializing the profile and attribute services.
     *
     * @param profileService The service handling profile data.
     * @param attributeService The service handling additional profile attributes.
     */
    protected ProfileController(ProfileService<T, D> profileService, AttributeService attributeService) {
        this.profileService = profileService;
        this.attributeService = attributeService;
    }

    /**
     * Retrieves the username of the currently logged-in user.
     *
     * @return The username as a string.
     */
    protected String getLoggedInUsername() {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return userDetails.getUsername();
    }

    /**
     * Determines the appropriate model attribute name based on the profile type.
     *
     * @param profileDto The profile DTO instance.
     * @return The model attribute name corresponding to the profile type.
     */
    protected String getModelAttributeName(D profileDto) {
        if (profileDto instanceof StudentDto) {
            return "student";
        } else if (profileDto instanceof CompanyDto) {
            return "company";
        } else if (profileDto instanceof ProfessorDto) {
            return "professor";
        } else if (profileDto instanceof CommitteeDto) {
            return "committee";
        }
        return "profile"; // Default fallback
    }

    /**
     * Displays the profile creation form for the given profile type.
     *
     * @param model The model used to pass data to the view.
     * @param dtoClass The class type of the profile DTO.
     * @return The view name for the profile creation form.
     */
    public String createProfileForm(Model model, Class<D> dtoClass) {
        String username = getLoggedInUsername();
        D profileDto = profileService.retrieveProfile(username, dtoClass);
        
        String attributeName = getModelAttributeName(profileDto);
        model.addAttribute(attributeName, profileDto);
        model.addAttribute("isViewMode", false);

        addAttributesToModel(model, profileDto);
        addSelectedAttributesToModel(model, profileDto, false);

        return getProfileView();
    }

    /**
     * Saves the user's profile after editing and redirects to the profile view page.
     *
     * @param profileDto The profile DTO containing the updated data.
     * @param model The model used to pass data to the view.
     * @param entityClass The class type of the profile entity.
     * @param dtoClass The class type of the profile DTO.
     * @return A redirection URL to the profile view page.
     */
    public String saveProfile(@ModelAttribute("profile") D profileDto, Model model, Class<T> entityClass, Class<D> dtoClass) {
        String username = getLoggedInUsername();
        String attributeName = getModelAttributeName(profileDto);

        if (profileDto.getUsername() == null) {
            profileDto.setUsername(username);
        }

        D savedProfile = profileService.retrieveProfile(username, dtoClass);
        updateProfileDto(savedProfile, profileDto);
        
        profileService.saveProfile(profileDto, entityClass);
   
        model.addAttribute(attributeName, savedProfile);
        addAttributesToModel(model, savedProfile);
        addSelectedAttributesToModel(model, savedProfile, false);
        model.addAttribute("isViewMode", true);

        return "redirect:" + getViewProfileUrl();
    }


    /**
     * Displays the user's profile.
     *
     * @param model The model used to pass data to the view.
     * @param dtoClass The class type of the profile DTO.
     * @return The view name for the profile page.
     */
    public String viewProfile(Model model, Class<D> dtoClass) {
        String username = getLoggedInUsername();
        D profileDto = profileService.retrieveProfile(username, dtoClass);

        String attributeName = getModelAttributeName(profileDto);
        model.addAttribute(attributeName, profileDto);
        model.addAttribute("isViewMode", true);

        addSelectedAttributesToModel(model, profileDto, false);

        return getProfileView();
    }

    /**
     * Displays the profile editing form for the user.
     *
     * @param model The model used to pass data to the view.
     * @param dtoClass The class type of the profile DTO.
     * @return The view name for the profile editing page.
     */
    public String editProfile(Model model, Class<D> dtoClass) {
        String username = getLoggedInUsername();
        D profileDto = profileService.retrieveProfile(username, dtoClass);

        String attributeName = getModelAttributeName(profileDto);
        model.addAttribute(attributeName, profileDto);
        model.addAttribute("isViewMode", false);

        addAttributesToModel(model, profileDto);
        addSelectedAttributesToModel(model, profileDto, true);

        return getProfileView();
    }

    /**
     * Abstract method to be implemented by subclasses to define the profile view name.
     *
     * @return The view name for the profile page.
     */
    protected abstract String getProfileView();

    /**
     * Abstract method to be implemented by subclasses to define the profile view URL.
     *
     * @return The URL for viewing the profile.
     */
    protected abstract String getViewProfileUrl();

    /**
     * Abstract method to add profile-related attributes to the model.
     *
     * @param model The model to which attributes should be added.
     * @param profileDto The profile DTO containing user data.
     */
    protected abstract void addAttributesToModel(Model model, D profileDto);

    /**
     * Abstract method to add selected attributes (like skills or interests) to the model.
     *
     * @param model The model to which attributes should be added.
     * @param profileDto The profile DTO containing user data.
     * @param flag A boolean indicating whether to add the selected attributes.
     */
    protected abstract void addSelectedAttributesToModel(Model model, D profileDto, boolean flag);

    /**
     * Abstract method to update a saved profile DTO with new values.
     *
     * @param savedProfile The existing profile DTO to be updated.
     * @param profileDto The new profile data.
     */
    protected abstract void updateProfileDto(D savedProfile, D profileDto);
}
