package org.wineeenottt.Controller;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lombok.extern.java.Log;
import org.wineeenottt.DTO.ErrorResponse;
import org.wineeenottt.DTO.PointRequest;
import org.wineeenottt.DTO.PointResponse;
import org.wineeenottt.Domain.User;
import org.wineeenottt.Exception.ProblemException;
import org.wineeenottt.Service.JwtService;
import org.wineeenottt.Service.PointService;
import org.wineeenottt.Service.UserService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Path("/points")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Log
public class PointController {

    @EJB
    private PointService pointService;

    @EJB
    private UserService userService;

    @EJB
    private JwtService jwtService;

    @POST
    @Path("/check")
    public Response checkPoint(PointRequest pointRequest,
                               @HeaderParam("Authorization") String authHeader) {
        try {
            Long userId = extractUserId(authHeader);
            if (userId == null) return unauthorized("Ошибка авторизации");

            User user = userService.findById(userId);
            PointResponse response = pointService.checkPoint(pointRequest, user);
            return Response.ok(response).build();

        } catch (ProblemException e) {
            return badRequest(e.getMessage());
        } catch (Exception e) {
            return serverError("Не удалось выполнить проверку точки", e.getMessage());
        }
    }

    @GET
    @Path("/results")
    public Response getResults(@HeaderParam("Authorization") String authHeader) {
        try {
            Long userId = extractUserId(authHeader);
            if (userId == null) return unauthorized("Ошибка авторизации");

            List<PointResponse> results = pointService.getUserResults(userId);
            Map<String, Object> response = new HashMap<>();
            response.put("results", results);

            log.info("Возвращено " + results.size() + " результатов для пользователя: " + userId);
            return Response.ok(response).build();

        } catch (Exception e) {
            return serverError("Не удалось получить результаты", e.getMessage());
        }
    }

    @DELETE
    @Path("/clear")
    public Response clearResults(@HeaderParam("Authorization") String authHeader) {
        try {
            Long userId = extractUserId(authHeader);
            if (userId == null) return unauthorized("Ошибка авторизации");

            pointService.clearUserResults(userId);
            log.info("Результаты очищены для пользователя: " + userId);
            return Response.ok("{\"message\": \"Результаты успешно очищены\"}").build();

        }
        catch (IllegalArgumentException e) {
        return badRequest(e.getMessage());
    } catch (Exception e) {
        return serverError("Не удалось выполнить проверку точки", e.getMessage());
    }

}

    private Long extractUserId(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) return null;
        String token = authHeader.substring(7);
        try {
            Jws<Claims> claims = jwtService.validate(token);
            return claims.getBody().get("userId", Long.class);
        } catch (Exception e) {
            return null;
        }
    }

    private Response unauthorized(String message) {
        return Response.status(Response.Status.UNAUTHORIZED)
                .entity(ErrorResponse.builder()
                        .error(message)
                        .message("Требуется авторизация")
                        .timestamp(System.currentTimeMillis())
                        .build())
                .build();
    }

    private Response badRequest(String message) {
        return Response.status(Response.Status.BAD_REQUEST)
                .entity(ErrorResponse.builder()
                        .error("Ошибка валидации")
                        .message(message)
                        .timestamp(System.currentTimeMillis())
                        .build())
                .build();
    }

    private Response serverError(String error, String message) {
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(ErrorResponse.builder()
                        .error(error)
                        .message("Ошибка сервера")
                        .timestamp(System.currentTimeMillis())
                        .build())
                .build();
    }
}
