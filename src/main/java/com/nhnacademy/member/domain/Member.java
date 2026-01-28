package com.nhnacademy.member.domain;

import java.util.Objects;
import java.util.regex.Pattern;

public class Member {

    private final String id;
    private final String password;
    private final String name;
    private final String email;
    private final int age;

    // 비밀번호 검증 정규표현식 : 영문 + 숫자 조합, 8~20자
    private final static String PASSWORD_PATTERN = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,20}$";
    private final static String EMAIL_PATTERN = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
    private final static Pattern password_pattern = Pattern.compile(PASSWORD_PATTERN);
    private final static Pattern email_pattern = Pattern.compile(EMAIL_PATTERN);

    public Member(String id, String password, String name, String email, int age) {

        if(Objects.isNull(id) || Objects.isNull(name)) {
            throw new IllegalArgumentException();
        }
        if(!isValidPassword(password)) {
            throw new IllegalArgumentException();
        }
        if(!isValidEmail(email)) {
            throw new IllegalArgumentException();
        }
        if(age < 0) {
            throw new IllegalArgumentException();
        }

        this.id = id;
        this.password = password;
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public static boolean isValidPassword(String password) {
        if(password == null) return false;
        return password_pattern.matcher(password).matches();
    }

    public static boolean isValidEmail(String email) {
        if(email == null) return false;
        return email_pattern.matcher(email).matches();
    }

    public String getId() {
        return id;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }
}
