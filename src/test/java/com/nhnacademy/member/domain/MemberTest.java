package com.nhnacademy.member.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MemberTest {

    private Member member;
    
    /**
     *
     * @BeforeEach 애노테이션이 붙은 메서드는 각각의 테스트 메서드가 실행되기 전에 실행됩니다.
     * 여기서는 각 테스트에서 사용할 Member 객체를 생성하여 초기화합니다.
     */
    @BeforeEach
    void setUp() {
        /**
         *  TODO#1-1 Member 객체를 생성합니다.
         *  id = marco
         *  password = password123
         *  name = 마르코
         *  email = marco@nhnacademy.com
         *  age = 30
         */
        member = new Member("marco", "password123", "마르코", "marco@nhnacademy.com", 30);
    }

    @Test
    @DisplayName("회원 아이디 조회 성공")
    void getId_returnsCorrectId() {
        /**
         *          assertEquals는 첫 번째 매개변수(기대값)와 두 번째 매개변수(실제값)가 동일한지 검증합니다.
         *          두 값이 다르면 AssertionError가 발생하며 테스트가 실패합니다.
         *
         *          예제:
         *          String expected = "hello";
         *          String actual = getText();
         *          assertEquals(expected, actual);
         *
         *          // 숫자 비교
         *          int expected = 5;
         *          int actual = calculate();
         *          assertEquals(expected, actual);
         */

        //TODO#1-2 member.getId()를 호출 시 "marco" 반환되는지 검증합니다.
        assertEquals("marco", member.getId());
    }

    @Test
    @DisplayName("회원 비밀번호 조회 성공")
    void getPassword_returnsCorrectPassword() {
        //TODO#1-3 member.getPassword() 호출 시 "password123" 반환되는지 검증합니다.
        assertEquals("password123", member.getPassword());
    }

    @Test
    @DisplayName("회원 이름 조회 성공")
    void getName_returnsCorrectName() {
        //TODO#1-4 member.getName() 호출 시 "마르코" 반환되는지 검증합니다.
        assertEquals("마르코", member.getName());
    }

    @Test
    @DisplayName("회원 이메일 조회 성공")
    void getEmail_returnsCorrectEmail() {
        //TODO#1-5 member.getEmail() 호출 시 "marco@nhnacademy.com" 반환되는지 검증합니다.
        assertEquals("marco@nhnacademy.com", member.getEmail());
    }

    @Test
    @DisplayName("회원 나이 조회 성공")
    void getAge_returnsCorrectAge() {
        //TODO#1-6 member.getAge() 호출 시 30 반환되는지 검증합니다.
        assertEquals(30, member.getAge());
    }

    @Test
    @DisplayName("회원 전체 속성 검증")
    void validateAllMemberProperties() {
        /**
         * assertAll은 여러 검증을 그룹화하여 한 번에 실행합니다.
         * 모든 검증이 실행되며, 실패한 검증이 있더라도 나머지 검증이 계속 실행됩니다.
         * 이를 통해 한 번의 테스트로 여러 속성을 검증할 수 있으며,
         * 실패한 경우 모든 실패 케이스를 한꺼번에 확인할 수 있습니다.
         *
         * 사용예시:
         * assertAll(
         *    () -> assertEquals(expectedId, user.getId()),
         *    () -> assertEquals(expectedName, user.getName()),
         *    () -> assertTrue(user.isActive())
         * );
         */
        //TODO#1-7 assertAll를 사용해서 모든 속성을 그룹화하여 한 번에 검증합니다.
        assertAll (
                () -> assertEquals("marco", member.getId()),
                () -> assertEquals("password123", member.getPassword()),
                () -> assertEquals("마르코", member.getName()),
                () -> assertEquals("marco@nhnacademy.com", member.getEmail()),
                () -> assertEquals(30, member.getAge())
        );
    }
}
