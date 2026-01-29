package com.nhnacademy.login.exception;

public class UnauthorizedException extends RuntimeException{
    public UnauthorizedException() {
        super("잘못된 사용자 인증 정보입니다.");
    }
}
