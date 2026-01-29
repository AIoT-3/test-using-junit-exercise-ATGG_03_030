package com.nhnacademy.login.exception;

public class LoginException extends RuntimeException{
    public LoginException() {
        super("ID/PW는 필수입니다.");
    }
}
