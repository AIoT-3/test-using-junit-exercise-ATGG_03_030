package com.nhnacademy.login.adaptor.impl;

import com.nhnacademy.login.adaptor.LoginAdaptor;
import com.nhnacademy.login.domain.LoginRequest;
import com.nhnacademy.login.domain.LoginResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoginApiAdaptor implements LoginAdaptor {

    private static final String API_URL = "http://220.67.216.11:8000";

    private final Logger log = LoggerFactory.getLogger(this.getClass());


    @Override
    public LoginResponse doLogin(LoginRequest loginRequest) {

        //TODO#2-2 LoginApi 구현, 테스트 코드(필수) 반드시 작성할 것

        String apiUrl = API_URL + "/api/users/login";

        return null;

    }
}
