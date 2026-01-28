package com.nhnacademy.member.domain;

import java.util.Objects;

public class Member {
    
    private final String id;
    private final String password;
    private final String name;
    private final String email;
    private final int age;

    public Member(String id, String password, String name, String email, int age) {
        //TODO#1-1 Member 생성자 구현

        if(age < 1) {
            throw new IllegalArgumentException("age 또는 id가 1 미만입니다.");
        }

        if(Objects.isNull(id) || Objects.isNull(password) || Objects.isNull(name) || Objects.isNull(email) || Objects.isNull(age)) {
            throw new IllegalArgumentException("필드가 null값입니다.");
        }

        this.id = id;
        this.password = password;
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public String getId() {
        //TODO#1-2 id를 반환합니다.
        return this.id;
    }

    public String getPassword() {
        //TODO#1-3 password를 반환합니다.
        return this.password;
    }

    public String getName() {
        //TODO#1-4 이름을 반환합니다.
        return this.name;
    }

    public String getEmail() {
        //TODO#1-5 이메일을 반환합니다.
        return this.email;
    }

    public int getAge() {
        //TODO#1-6 나이를 반환합니다.
        return this.age;
    }

}
