package com.nhnacademy.login.adaptor.impl;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.nhnacademy.login.adaptor.LoginAdaptor;
import com.nhnacademy.login.domain.LoginRequest;
import com.nhnacademy.login.domain.LoginResponse;
import com.nhnacademy.login.exception.LoginException;
import com.nhnacademy.login.exception.UnauthorizedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.attribute.UserPrincipalNotFoundException;


public class LoginApiAdaptor implements LoginAdaptor {

    private static final String API_URL = "http://220.67.216.11:8000";
    private final Logger log = LoggerFactory.getLogger(this.getClass());
    private final ObjectMapper objectMapper;

    public LoginApiAdaptor(ObjectMapper objectMapper) { this.objectMapper = objectMapper; }

    @Override
    public LoginResponse doLogin(LoginRequest loginRequest) {
        //TODO#2-2 LoginApi 구현, 테스트 코드(필수) 반드시 작성할 것
        if (loginRequest.getUserId() == null || loginRequest.getUserId().trim().isEmpty() ||
                loginRequest.getUserPassword() == null || loginRequest.getUserPassword().trim().isEmpty()) {
            throw new LoginException();
        }
        String apiUrl = API_URL + "/api/users/login";

        try(
                HttpClient httpClient = HttpClient.newHttpClient()
        )
        {
            String requestBody = objectMapper.writeValueAsString(loginRequest);

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(apiUrl))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();
            HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                log.info("로그인 성공: {}", response);
                return objectMapper.readValue(response.body(), LoginResponse.class);
            } else if (response.statusCode() == 401) {
                throw new UnauthorizedException();
            }
        } catch (IOException | InterruptedException e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            throw new RuntimeException(e);
        }
        throw new RuntimeException("예상치 못한 로그인 오류 발생");
    }
}
