package myy803.traineeshipmanagement.mappers;

import java.util.Optional;

public interface ProfileMapper<T, ID> {
    Optional<T> findByUsername(String username);
    T save(T entity);
}