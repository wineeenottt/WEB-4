package org.wineeenottt.Repository;

import org.wineeenottt.Domain.Point;

import java.util.List;

public interface PointRepository {
    Point save(Point pointCheck);
    List<Point> findByUserId(Long userId);
    void deleteByUserId(Long userId);
}