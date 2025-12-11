package org.wineeenottt.Service;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import org.wineeenottt.DTO.PointRequest;
import org.wineeenottt.DTO.PointResponse;
import org.wineeenottt.Domain.Point;
import org.wineeenottt.Domain.User;
import org.wineeenottt.Exception.ProblemException;
import org.wineeenottt.Repository.PointRepository;
import org.wineeenottt.Utility.CheckAreaShape;
import org.wineeenottt.Utility.CoordValidation;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Stateless
public class PointService {

    @EJB
    private PointRepository pointRepository;

    public PointResponse checkPoint(PointRequest request, User user) throws ProblemException {
        long startTime = System.nanoTime();
        BigDecimal x = new BigDecimal(request.x());
        BigDecimal y = new BigDecimal(request.y());
        BigDecimal r = new BigDecimal(request.r());
        validatePointRequest(x,y,r);

        boolean result = checkHit(x, y, r);
        long execTime = (System.nanoTime() - startTime) / 1_000;

        Point pointCheck = new Point(
                x,
                y,
                r,
                result,
                execTime,
                user
        );

        Point savedPointCheck = pointRepository.save(pointCheck);

        return PointResponse.builder()
                .id(savedPointCheck.getId())
                .x(savedPointCheck.getX())
                .y(savedPointCheck.getY())
                .r(savedPointCheck.getR())
                .result(savedPointCheck.getResult())
                .nowTime(savedPointCheck.getNowTime())
                .execTime(savedPointCheck.getExecTime())
                .build();
    }

    public List<PointResponse> getUserResults(Long userId) {
        return pointRepository.findByUserId(userId)
                .stream()
                .map(pc -> PointResponse.builder()
                        .id(pc.getId())
                        .x(pc.getX())
                        .y(pc.getY())
                        .r(pc.getR())
                        .result(pc.getResult())
                        .nowTime(pc.getNowTime())
                        .execTime(pc.getExecTime())
                        .build())
                .collect(Collectors.toList());
    }

    public void clearUserResults(Long userId) {
        pointRepository.deleteByUserId(userId);
    }


    private void validatePointRequest(BigDecimal x, BigDecimal y, BigDecimal r) throws ProblemException {
        if (!CoordValidation.checkX(x)) {
            throw new ProblemException("X должен быть в диапазоне [-3; 3]");
        }
        if (!CoordValidation.checkY(y)) {
            throw new ProblemException("Y должен быть в диапазоне [-5; 5]");
        }
        if (r.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ProblemException("R должен быть строго больше 0");
        }
        if (!CoordValidation.checkR(r)) {
            throw new ProblemException("R должен быть в диапазоне [1; 3]");
        }
    }



    private boolean checkHit(BigDecimal x, BigDecimal y, BigDecimal r){
        return CheckAreaShape.areaCheck(x, y, r);
    }
}
