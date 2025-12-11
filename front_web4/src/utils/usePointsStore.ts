import { inject, computed, ComputedRef } from "vue";
import type { PointsStore } from "@/composables/chekPoints";

export interface UsePointsStoreReturn {
    points: PointsStore["points"];
    checkPoint: PointsStore["checkPoint"];
    clearResults: PointsStore["clearResults"];
    getResults: PointsStore["getResults"];
    errorMessage: PointsStore["errorMessage"];
}

export function usePointsStore(): UsePointsStoreReturn {
    const pointsStore = inject<PointsStore>("pointsStore");
    if (!pointsStore) throw new Error("pointsStore не найден");

    const points = pointsStore.points;
    const checkPoint = pointsStore.checkPoint;
    const clearResults = pointsStore.clearResults;
    const getResults = pointsStore.getResults;
    const errorMessage = pointsStore.errorMessage;

    return { points, checkPoint, clearResults, getResults, errorMessage };
}