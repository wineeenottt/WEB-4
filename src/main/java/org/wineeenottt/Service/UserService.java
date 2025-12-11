package org.wineeenottt.Service;

import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import lombok.extern.java.Log;
import org.wineeenottt.Domain.User;
import org.wineeenottt.Exception.ProblemException;
import org.wineeenottt.Repository.UserRepository;

import java.util.Optional;

@Stateless
@Log
public class UserService {

    @EJB
    private UserRepository userRepository;

    public User findByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }

    public User findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public boolean validateUser(String username, String password) {
        Optional<User> opt = userRepository.findByUsername(username);
        if (opt.isEmpty()) return false;

        User user = opt.get();
        Argon2 argon2 = Argon2Factory.create();
        try {
            return argon2.verify(user.getPasswordHash(), password.toCharArray());
        } finally {
            argon2.wipeArray(password.toCharArray());
        }
    }

    public User createUser(String username, String password) throws ProblemException {
        if (userRepository.existsByUsername(username)) {
            throw new ProblemException("Пользователь уже существует");
        }

        Argon2 argon2 = Argon2Factory.create();
        String hash;
        try {
            hash = argon2.hash(2, 65536, 1, password.toCharArray());
        } finally {
            argon2.wipeArray(password.toCharArray());
        }

        User user = new User();
        user.setUsername(username);
        user.setPasswordHash(hash);

        return userRepository.save(user);
    }
}
