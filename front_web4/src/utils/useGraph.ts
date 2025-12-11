import { computed, ComputedRef, Ref } from "vue";
import type { PointResponse } from "@/composables/chekPoints";
import { usePointsStore } from "@/utils/usePointsStore";

export interface GraphReturn {
    RLabel: ComputedRef<string>;
    RHalfLabel: ComputedRef<string>;
    MinusRLabel: ComputedRef<string>;
    MinusRHalfLabel: ComputedRef<string>;
    displayPoints: ComputedRef<PointResponse[]>; // Изменено
    toSvgCoords(x: number, y: number): { sx: number; sy: number };
    handleSvgClick(event: MouseEvent): Promise<void>;
    isPointInside(x: number, y: number): boolean;
}

export function useGraph(rStr: Ref<string>): GraphReturn {
    const pointsStore = usePointsStore();
    const { points, checkPoint, errorMessage } = pointsStore;

    const r = computed(() => {
        const num = parseFloat(rStr.value);
        return isNaN(num) || num <= 0 ? 3 : num;
    });

    const svgWidth = 600;
    const svgHeight = 600;
    const centerX = svgWidth / 2;
    const centerY = svgHeight / 2;
    const scale = 225;

    const RLabel = computed(() => r.value.toString());
    const RHalfLabel = computed(() => (r.value / 2).toString());
    const MinusRLabel = computed(() => (-r.value).toString());
    const MinusRHalfLabel = computed(() => (-r.value / 2).toString());

    function toSvgCoords(x: number, y: number) {
        return {
            sx: centerX + (x * scale) / r.value,
            sy: centerY - (y * scale) / r.value,
        };
    }

    const isPointInside = (x: number, y: number): boolean => {
        const R = r.value;
        if (x >= 0 && y >= 0 && x <= R && y <= R / 2) return true;
        if (x >= 0 && y <= 0 && x * x + y * y <= R * R) return true;
        if (x <= 0 && y >= 0 && y <= 2 * x + R) return true;
        return false;
    };

    const displayPoints = computed(() => {
        const valid: PointResponse[] = [];
        const invalid: PointResponse[] = [];

        for (const p of points.value) {
            const { sx, sy } = toSvgCoords(p.x, p.y);
            if (sx >= 0 && sx <= svgWidth && sy >= 0 && sy <= svgHeight) {
                valid.push(p);
            } else {
                invalid.push(p);
            }
        }

        if (invalid.length > 0) {
            errorMessage.value = `Невозможно определить координаты точки/точек. Она/они выходит/ят за пределы графика при текущем R`;
        } else {
            errorMessage.value = "";
        }

        return valid;
    });

    function fromSvgClick(event: MouseEvent): { x: number; y: number } {
        const svg = event.currentTarget as SVGSVGElement;
        const rect = svg.getBoundingClientRect();
        const sx = ((event.clientX - rect.left) / rect.width) * svgWidth;
        const sy = ((event.clientY - rect.top) / rect.height) * svgHeight;
        const x = ((sx - centerX) / scale) * r.value;
        const y = ((centerY - sy) / scale) * r.value;
        return { x, y };
    }

    async function handleSvgClick(event: MouseEvent) {
        try {
            const { x, y } = fromSvgClick(event);
            await checkPoint(x.toString(), y.toString(), rStr.value);
        } catch (err) {
            console.error("Ошибка при добавлении точки через график:", err);
        }
    }

    return {
        RLabel,
        RHalfLabel,
        MinusRLabel,
        MinusRHalfLabel,
        displayPoints,
        toSvgCoords,
        handleSvgClick,
        isPointInside,
    };
}