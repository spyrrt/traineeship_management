package myy803.traineeshipmanagement.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import myy803.traineeshipmanagement.dto.ProfileDto;
import myy803.traineeshipmanagement.mappers.ProfileMapper;

@Service
public abstract class ProfileService<T, D extends ProfileDto> {

    @Autowired
    private ProfileMapper<T, String> profileMapper;
    
    public void saveProfile(D profileDto, Class<T> entityClass) {
        System.err.println(profileDto.toString());
        T entity;
        Optional<T> optEntity = profileMapper.findByUsername(profileDto.getUsername());

        if (optEntity.isPresent())
            entity = optEntity.get();
        else
            entity = createNewEntity(entityClass);

        buildProfile(profileDto, entity);
        profileMapper.save(entity);
    }

    public D retrieveProfile(String username, Class<D> dtoClass) {
        //System.err.println("Logged user: " + username);
        T entity;
        D profileDto;
        Optional<T> optEntity = profileMapper.findByUsername(username);

        if (optEntity.isPresent()) {
            entity = optEntity.get();
            profileDto = buildDto(entity);
        } else {
            profileDto = createNewDto(dtoClass);
            profileDto.setUsername(username);
        }

        return profileDto;
    }

    protected abstract T createNewEntity(Class<T> entityClass);
    protected abstract void buildProfile(D profileDto, T entity);
    protected abstract D createNewDto(Class<D> dtoClass);
    protected abstract D buildDto(T entity);
}