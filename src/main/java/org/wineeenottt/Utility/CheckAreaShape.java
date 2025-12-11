package org.wineeenottt.Utility;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CheckAreaShape {

    private static final BigDecimal TWO = BigDecimal.valueOf(2);
    private static final BigDecimal ZERO = BigDecimal.ZERO;

    public static boolean areaRectangle(BigDecimal x, BigDecimal y, BigDecimal r) {
        if (x.compareTo(ZERO) < 0 || x.compareTo(r) > 0) return false;
        BigDecimal halfR = r.divide(TWO, 10, RoundingMode.HALF_UP);
        return y.compareTo(ZERO) >= 0 && y.compareTo(halfR) <= 0;
    }

    public static boolean areaCircle(BigDecimal x, BigDecimal y, BigDecimal r) {
        if (x.compareTo(ZERO) < 0 || y.compareTo(ZERO) > 0) return false;
        BigDecimal radiusSquared = r.pow(2);
        BigDecimal xSq = x.pow(2);
        BigDecimal ySq = y.pow(2);
        return xSq.add(ySq).compareTo(radiusSquared) <= 0;
    }

    public static boolean areaTriangle(BigDecimal x, BigDecimal y, BigDecimal r) {
        if (x.compareTo(ZERO) > 0 || y.compareTo(ZERO) < 0) return false;
        BigDecimal twoX = x.multiply(TWO);
        BigDecimal expr = twoX.add(r).subtract(y);
        return expr.compareTo(ZERO) >= 0;
    }

    public static boolean areaCheck(BigDecimal x, BigDecimal y, BigDecimal r) {
        return areaCircle(x, y, r) || areaRectangle(x, y, r) || areaTriangle(x, y, r);
    }
}