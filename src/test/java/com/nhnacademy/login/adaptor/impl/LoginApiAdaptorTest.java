package com.nhnacademy.login.adaptor.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nhnacademy.login.domain.LoginRequest;
import com.nhnacademy.login.domain.LoginResponse;
import com.nhnacademy.login.exception.UnauthorizedException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestTemplate;

import static org.springframework.test.web.client.match.MockRestRequestMatchers.content;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withStatus;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;


class LoginApiAdaptorTest {

    private static final Logger log = LoggerFactory.getLogger(LoginApiAdaptorTest.class);
    private static LoginApiAdaptor loginApiAdaptor = null;
    private static MockRestServiceServer mockServer;
    private static ObjectMapper objectMapper = new ObjectMapper();

    @BeforeAll
    static void setUp() {
        RestTemplate restTemplate = new RestTemplate();
        loginApiAdaptor = new LoginApiAdaptor(restTemplate);
        mockServer = MockRestServiceServer.createServer(restTemplate);
    }

    //TODO#2-3 로그인 API TEST 코드작성

    /**
     * 올바른 사용자 인증 정보로 로그인 시도 시 성공하는지 검증하는 테스트
     * 사용자 ID: nhnacademy, 비밀번호: 1234 사용
     */
    @Test
    @DisplayName("로그인 성공 테스트")
    void doLogin_success() throws JsonProcessingException {
        LoginRequest request = new LoginRequest("nhnacademy", "1234");
        String expectRequestJson = objectMapper.writeValueAsString(request);
        String mockResponseJson = "{\"cartId\": 100, \"userId\": \"nhnacademy\", \"userName\": \"NHN 아카데미\"}";

        mockServer.expect(requestTo("http://220.67.216.11:8000/api/users/login"))
                .andExpect(content().string(expectRequestJson))
                .andRespond(withSuccess(mockResponseJson, MediaType.APPLICATION_JSON));

        LoginResponse loginResponse = loginApiAdaptor.doLogin(request);

        Assertions.assertEquals(100L, loginResponse.getCartId());
        Assertions.assertEquals("nhnacademy", loginResponse.getMemberId());
        Assertions.assertEquals("NHN 아카데미", loginResponse.getMemberName());
    }

    /**
     * 잘못된 사용자 인증 정보로 로그인 시도 시 UnauthorizedException이 발생하는지 검증하는 테스트
     * 존재하지 않는 사용자 정보 사용
     */
    @Test
    @DisplayName("잘못된 인증 정보로 로그인 실패 테스트")
    void doLogin_failureWithInvalidCredentials() {
        mockServer.expect(requestTo("http://220.67.216.11:8000/api/users/login"))
                .andRespond(withStatus(HttpStatus.UNAUTHORIZED));

        Assertions.assertThrows(UnauthorizedException.class, () -> {
            loginApiAdaptor.doLogin(new LoginRequest("nhnacademy", "1234"));
        });

    }

    /**
     * 빈 문자열로 된 인증 정보로 로그인 시도 시 UnauthorizedException이 발생하는지 검증하는 테스트
     * ID와 비밀번호에 빈 문자열 사용
     */
    @Test
    @DisplayName("빈 인증 정보로 로그인 실패 테스트")
    void doLogin_failureWithEmptyCredentials() {

    }

    /**
     * null 값의 인증 정보로 로그인 시도 시 UnauthorizedException이 발생하는지 검증하는 테스트
     * ID와 비밀번호에 null 값 사용
     */
    @Test
    @DisplayName("null 인증 정보로 로그인 실패 테스트")
    void doLogin_failureWithNullCredentials() {

    }

}