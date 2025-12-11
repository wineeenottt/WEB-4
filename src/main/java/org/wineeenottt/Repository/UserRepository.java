package org.wineeenottt.Repository;

import org.wineeenottt.Domain.User;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findByUsername(String username);
    User save(User user);
    boolean existsByUsername(String username);
    Optional<User> findById(Long id);
}