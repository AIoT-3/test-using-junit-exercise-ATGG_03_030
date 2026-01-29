package com.nhnacademy.member.domain;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.validator.routines.EmailValidator;

public class Member {

    private final String id;
    private final String password;
    private final String name;
    private final String email;
    private final int age;

    //TODO#1-1 - money, point 추가됨
    private int money;
    private int point;

    public Member(String id, String password, String name, String email, int age) {
        validateId(id);
        //validatePassword(password);
        validateName(name);
        validateEmail(email);
        validateAge(age);
        validateMoney(money);

        this.id = id;
        this.password = password;
        this.name = name;
        this.email = email;
        this.age = age;
        //TODO#1-2  money, point 을 100_0000 초기화합니다.
        this.money = 100_0000;
        this.point = 100_0000;
    }
    
    private void validateId(String id) {
        if(StringUtils.isEmpty(id)){
            throw new IllegalArgumentException("아이디는 필수 입력값입니다.");
        }
    }

    private void validatePassword(String password) {
        if (StringUtils.isEmpty(password)) {
            throw new IllegalArgumentException("비밀번호는 필수 입력값입니다.");
        }

        // 영문 + 숫자 조합, 8~20자
        String pattern = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,20}$";
        if (!password.matches(pattern)) {
            throw new IllegalArgumentException("비밀번호는 8~20자리의 영문자, 숫자를 포함해야 합니다.");
        }

    }

    private void validateName(String name) {
        if (StringUtils.isEmpty(name)) {
            throw new IllegalArgumentException("이름은 필수 입력값입니다.");
        }
    }

    private void validateEmail(String email) {
        EmailValidator emailValidator = EmailValidator.getInstance();
        if(!emailValidator.isValid(email)){
            throw new IllegalArgumentException("올바른 이메일 형식이 아닙니다.");
        }
    }

    private void validateAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("나이는 0보다 작을 수 없습니다.");
        }
    }

    private void validateMoney(int money) {
        if (money < 0) {
            throw new IllegalArgumentException("금액은 0보다 작을 수 없습니다.");
        }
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

    //TODO#1-3 money, point get method를 추가합니다.
    public int getMoney() { return money; }

    public int getPoint() { return point; }

    //TODO#1-4 현금결제 구현
    public void payWithMoney(int amount) {
        if(amount < 0) {
            throw new IllegalArgumentException();
        }
        this.money -= amount;
    }

    //TODO#1-5 포인트결제 구현
    public void payWithPoint(int amount) {
        if(amount < 0) {
            throw new IllegalArgumentException();
        }
        // 포인트에서 차감
        this.point -= amount;

        // 포인트 차감이후 포인트 -대이면 남은 대금 money로 결제
        // 포인트는 0으로 초기화
        if(this.point < 0) {
            this.money += point;
            point = 0;
        }
    }


}
