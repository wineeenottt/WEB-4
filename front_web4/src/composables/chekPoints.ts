import { ref, Ref } from "vue";
import { authToken } from "@/composables/flagAuth";

export interface PointResponse {
    id: number;
    x: number;
    y: number;
    r: number;
    execTime: number;
    nowTime: string;
    result: boolean;
}

export interface PointsStore {
    points: Ref<PointResponse[]>;
    message: Ref<string>;
    errorMessage: Ref<string>;
    checkPoint(x: string, y: string, r: string): Promise<PointResponse>;
    getResults(): Promise<void>;
    clearResults(): Promise<void>;
}

export default function usePoints(): PointsStore {
    const points = ref<PointResponse[]>([]);
    const message = ref("");
    const errorMessage = ref("");

    const checkPoint = async (x: string, y: string, r: string) => {
        if (!authToken.value) throw new Error("Не авторизован");

        const response = await fetch("http://localhost:4070/WEB_LAB4-1.0-SNAPSHOT/api/points/check", {
            method: "POST",
            headers: {
                "Content-Type": "application/json",
                "Authorization": `Bearer ${authToken.value}`,
            },
            body: JSON.stringify({ x, y, r }),
        });

        if (response.ok) {
            const data: PointResponse = await response.json();
            points.value.push(data);
            return data;
        } else {
            const error = await response.json();
            message.value = error.message;
            errorMessage.value = error.message;
            throw new Error(error.message);
        }
    };

    const getResults = async () => {
        if (!authToken.value) throw new Error("Не авторизован");

        const response = await fetch("http://localhost:4070/WEB_LAB4-1.0-SNAPSHOT/api/points/results", {
            method: "GET",
            headers: {
                "Authorization": `Bearer ${authToken.value}`,
            },
        });

        if (response.ok) {
            const data = await response.json();
            points.value = data.results;
        } else {
            const error = await response.json();
            message.value = error.message;
            errorMessage.value = error.message;
            throw new Error(error.message);
        }
    };

    const clearResults = async () => {
        if (!authToken.value) throw new Error("Не авторизован");

        const response = await fetch("http://localhost:4070/WEB_LAB4-1.0-SNAPSHOT/api/points/clear", {
            method: "DELETE",
            headers: {
                "Authorization": `Bearer ${authToken.value}`,
            },
        });

        if (response.ok) {
            points.value = [];
            message.value = "";
            errorMessage.value = "";
        } else {
            const error = await response.json();
            message.value = error.message;
            errorMessage.value = error.message;
            throw new Error(error.message);
        }
    };

    return { points, message, errorMessage, checkPoint, getResults, clearResults };
}