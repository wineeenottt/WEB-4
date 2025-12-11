package org.wineeenottt.Controller;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lombok.extern.java.Log;
import org.wineeenottt.DTO.AuthRequest;
import org.wineeenottt.DTO.AuthResponse;
import org.wineeenottt.DTO.ErrorResponse;
import org.wineeenottt.Domain.User;
import org.wineeenottt.Exception.ProblemException;
import org.wineeenottt.Service.JwtService;
import org.wineeenottt.Service.UserService;

@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Log
public class AuthController {

    @EJB
    private UserService userService;

    @EJB
    private JwtService jwtService;

    @POST
    @Path("/login")
    public Response login(AuthRequest authRequest) {
        try {
            log.info("Попытка входа пользователя: " + authRequest.username());

            User user = userService.findByUsername(authRequest.username());

            if (user != null && userService.validateUser(authRequest.username(), authRequest.password())) {
                String token = jwtService.generateToken(user.getId(), user.getUsername());

                AuthResponse response = AuthResponse.builder()
                        .token(token)
                        .userId(user.getId())
                        .username(user.getUsername())
                        .message("Вход выполнен успешно")
                        .build();

                log.info("Пользователь вошел: " + authRequest.username());
                return Response.ok(response).build();
            } else {
                log.warning("Неверные учетные данные для пользователя: " + authRequest.username());
                return Response.status(Response.Status.UNAUTHORIZED)
                        .entity(ErrorResponse.builder()
                                .error("Ошибка аутентификации")
                                .message("Неверные учетные данные")
                                .timestamp(System.currentTimeMillis())
                                .build())
                        .build();
            }
        } catch (Exception e) {
            log.severe("Ошибка входа: " + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(ErrorResponse.builder()
                            .error("Ошибка аутентификации")
                            .message("Ошибка входа")
                            .timestamp(System.currentTimeMillis())
                            .build())
                    .build();
        }
    }

    @POST
    @Path("/logout")
    public Response logout() {
        log.info("Пользователь вышел");
        return Response.ok("{\"message\": \"Выход выполнен успешно\"}").build();
    }

    @POST
    @Path("/register")
    public Response register(AuthRequest authRequest) {
        try {
            log.info("Попытка регистрации пользователя: " + authRequest.username());
            User user = userService.createUser(authRequest.username(), authRequest.password());

            AuthResponse response = AuthResponse.builder()
                    .userId(user.getId())
                    .username(user.getUsername())
                    .message("Регистрация прошла успешно")
                    .build();

            log.info("Пользователь зарегистрирован: " + authRequest.username());
            return Response.status(Response.Status.CREATED).entity(response).build();

        } catch (ProblemException e) {
            log.warning("Пользователь уже существует: " + authRequest.username());
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(ErrorResponse.builder()
                            .error("Ошибка регистрации")
                            .message("Пользователь уже существует")
                            .timestamp(System.currentTimeMillis())
                            .build())
                    .build();
        } catch (Exception e) {
            log.severe("Ошибка регистрации: " + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(ErrorResponse.builder()
                            .error("Ошибка регистрации")
                            .message("Ошибка регистрации")
                            .timestamp(System.currentTimeMillis())
                            .build())
                    .build();
        }
    }
}
