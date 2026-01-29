package com.nhnacademy.login.adaptor.impl;

import com.nhnacademy.login.adaptor.LoginAdaptor;
import com.nhnacademy.login.domain.LoginRequest;
import com.nhnacademy.login.domain.LoginResponse;

import com.nhnacademy.login.exception.LoginException;
import com.nhnacademy.login.exception.UnauthorizedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;


public class LoginApiAdaptor implements LoginAdaptor {

    private static final String API_URL = "http://220.67.216.11:8000";
    private final RestTemplate restTemplate;
    private final Logger log = LoggerFactory.getLogger(this.getClass());

    public LoginApiAdaptor(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public LoginResponse doLogin(LoginRequest loginRequest) {

        if(loginRequest.getUserId() == null || loginRequest.getUserId().trim().isEmpty() ||
           loginRequest.getUserPassword() == null || loginRequest.getUserPassword().trim().isEmpty()) {
            throw new LoginException();
        }

        try {
            //TODO#2-2 LoginApi 구현, 테스트 코드(필수) 반드시 작성할 것
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("X-USER-ID", loginRequest.getUserId());

            HttpEntity<LoginRequest> requestEntity = new HttpEntity<>(loginRequest, headers);

            LoginResponse response = restTemplate.postForObject(API_URL, loginRequest, LoginResponse.class);
            log.info("로그인 성공: {}", response);
            return response;
        } catch (HttpClientErrorException.Unauthorized e) {
            throw new UnauthorizedException();
        }

    }

}
