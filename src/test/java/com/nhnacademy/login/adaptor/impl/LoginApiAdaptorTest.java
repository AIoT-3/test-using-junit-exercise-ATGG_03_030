package com.nhnacademy.login.adaptor.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nhnacademy.login.domain.LoginRequest;
import com.nhnacademy.login.domain.LoginResponse;
import com.nhnacademy.login.exception.LoginException;
import com.nhnacademy.login.exception.UnauthorizedException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


class LoginApiAdaptorTest {

    private static final Logger log = LoggerFactory.getLogger(LoginApiAdaptorTest.class);
    private static LoginApiAdaptor loginApiAdaptor = null;

    @BeforeAll
    static void setUp() {
        ObjectMapper objectMapper = new ObjectMapper();
        loginApiAdaptor  = new LoginApiAdaptor(objectMapper);
    }

    //TODO#2-3 로그인 API TEST 코드작성

    /**
     * 올바른 사용자 인증 정보로 로그인 시도 시 성공하는지 검증하는 테스트
     * 사용자 ID: nhnacademy, 비밀번호: 1234 사용
     */
    @Test
    @DisplayName("로그인 성공 테스트")
    void doLogin_success() {
        LoginRequest loginRequest = new LoginRequest("nhnacademy", "1234");

        LoginResponse response = loginApiAdaptor.doLogin(loginRequest);
        Assertions.assertNotNull(response);

        Assertions.assertAll(
                () -> Assertions.assertEquals(1000L, response.getCartId()),
                () -> Assertions.assertEquals("nhnacademy", response.getMemberId()),
                () -> Assertions.assertEquals("아카데미", response.getMemberName())
        );

    }

    /**
     * 잘못된 사용자 인증 정보로 로그인 시도 시 UnauthorizedException이 발생하는지 검증하는 테스트
     * 존재하지 않는 사용자 정보 사용
     */
    @Test
    @DisplayName("잘못된 인증 정보로 로그인 실패 테스트")
    void doLogin_failureWithInvalidCredentials() {
        LoginRequest loginRequest = new LoginRequest("nhnacadeadwmdy", "1234");

        Assertions.assertThrows(UnauthorizedException.class, () -> loginApiAdaptor.doLogin(loginRequest));
    }

    /**
     * 빈 문자열로 된 인증 정보로 로그인 시도 시 UnauthorizedException이 발생하는지 검증하는 테스트
     * ID와 비밀번호에 빈 문자열 사용
     */
    @Test
    @DisplayName("빈 인증 정보로 로그인 실패 테스트")
    void doLogin_failureWithEmptyCredentials() {
        LoginRequest loginRequest = new LoginRequest("", "");

        Assertions.assertThrows(LoginException.class, () -> loginApiAdaptor.doLogin(loginRequest));
    }

    /**
     * null 값의 인증 정보로 로그인 시도 시 UnauthorizedException이 발생하는지 검증하는 테스트
     * ID와 비밀번호에 null 값 사용
     */
    @Test
    @DisplayName("null 인증 정보로 로그인 실패 테스트")
    void doLogin_failureWithNullCredentials() {
        LoginRequest loginRequest = new LoginRequest(null, null);

        Assertions.assertThrows(LoginException.class, () -> loginApiAdaptor.doLogin(loginRequest));
    }

}