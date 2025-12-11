package org.wineeenottt.Repository;

import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import lombok.extern.java.Log;
import org.wineeenottt.Domain.User;

import java.util.Optional;

@Stateless
@Log
public class UserRepositoryImpl implements UserRepository {

    @PersistenceContext(unitName = "MyPU")
    private EntityManager entityManager;

    @Override
    public Optional<User> findByUsername(String username) {
        try {
            TypedQuery<User> query = entityManager.createNamedQuery("User.findByUsername", User.class);
            query.setParameter("username", username);
            User user = query.getSingleResult();
            return Optional.of(user);
        } catch (NoResultException e) {
            log.fine("Пользователь не найден: " + username);
            return Optional.empty();
        }
    }

    @Override
    public Optional<User> findById(Long id) {
        User user = entityManager.find(User.class, id);
        return Optional.ofNullable(user);
    }

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    @Override
    public User save(User user) {
            entityManager.persist(user);
            log.info("Новый пользователь добавлен: " + user.getUsername());
            return user;
    }

    @Override
    public boolean existsByUsername(String username) {
        return findByUsername(username).isPresent();
    }
}
