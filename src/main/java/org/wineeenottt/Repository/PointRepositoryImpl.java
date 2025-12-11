package org.wineeenottt.Repository;

import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import lombok.extern.java.Log;
import org.wineeenottt.Domain.Point;

import java.util.List;

@Stateless
@Log
public class PointRepositoryImpl implements PointRepository {

    @PersistenceContext(unitName = "MyPU")
    private EntityManager entityManager;

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    @Override
    public Point save(Point point) {
            point.setId(null);
            entityManager.persist(point);
            log.fine("Сохранена новая точка для пользователя: " + point.getUser().getId());
            return point;
        }


    @Override
    public List<Point> findByUserId(Long userId) {
        TypedQuery<Point> query = entityManager.createNamedQuery("Point.findByUser", Point.class);
        query.setParameter("userId", userId);
        List<Point> results = query.getResultList();
        log.fine("Найдено " + results.size() + " точек пользователя: " + userId);
        return results;
    }

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    @Override
    public void deleteByUserId(Long userId) {
        TypedQuery<Point> query = entityManager.createNamedQuery("Point.findByUser", Point.class);
        query.setParameter("userId", userId);
        List<Point> results = query.getResultList();

        for (Point pointCheck : results) {
            entityManager.remove(pointCheck);
        }

        log.info("Удалено " + results.size() + " точек пользователя: " + userId);
    }
}