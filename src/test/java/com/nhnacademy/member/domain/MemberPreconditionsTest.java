package com.nhnacademy.member.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MemberPreconditionsTest {
    private Member member;
    /**
     *   Member객체 생성 조건
     *      - id: 영문자로 구성된 문자열
     *      - password: 영문 + 숫자 조합, 8~20자 문자열
     *      - name: 한글 또는 영문으로 구성된 문자열
     *      - email: 이메일 형식을 준수하는 문자열
     *      - age: 양의 정수
     */
    @BeforeEach
    void setUp() {
        member = new Member("Soki", "pass24Kowia5", "보람",
                        "dlwifka@gmail.com", 20);
    }


    @Test
    @DisplayName("회원 생성 실패 - 아이디 null")
    void createMember_WithNullId() {
        // TODO#2-1  다음 요구사항을 만족하는 테스트 코드를 작성하고 테스트가 통과할 수 있도록 Member 구현합니다.

        // 구현: id가 null일 경우 IllegalArgumentException 발생
        // - 예외 메시지: "아이디는 필수 입력값입니다."
        // - id는 회원의 고유 식별자이므로 null이 될 수 없음

        // assertThrows는 특정 예외가 발생하는지 검증하는 메서드입니다.
        // 첫 번째 파라미터: 발생이 예상되는 예외 클래스
        // 두 번째 파라미터: 예외가 발생할 것으로 예상되는 코드를 담은 람다식
        // 사용예시: assertThrows(예외클래스, () -> 테스트할_메서드())

        assertThrows(IllegalArgumentException.class, () -> {
           new Member(null, "pass245", "보람",
                   "dlwifka@gmail.com", 20);
        }, "아이디는 필수 입력값입니다.");

    }
    
    @Test
    @DisplayName("회원 생성 실패 - 비밀번호 null")
    void createMember_WithNullPassword() {
        // TODO#2-2  다음 요구사항을 만족하는 테스트 코드를 작성하고 테스트가 통과할 수 있도록 Member 구현합니다.
        // 구현: password가 null일 경우 IllegalArgumentException 발생
        // - 예외 메시지: "비밀번호는 필수 입력값입니다."
        // - 보안을 위해 password는 null이 될 수 없음
        assertThrows(IllegalArgumentException.class, () -> {
            new Member("Soki", null, "보람",
                    "dlwifka@gmail.com", 20);
        }, "비밀번호는 필수 입력 값입니다.");
        
    }

    @Test
    @DisplayName("회원 생성 실패 - 비밀번호 길이 부족")
    void createMember_WithShortPassword() {
        // TODO#2-3  다음 요구사항을 만족하는 테스트 코드를 작성하고 테스트가 통과할 수 있도록 Member 구현합니다.
        // 구현: 비밀번호가 8자 미만일 경우 IllegalArgumentException 발생
        // - 예외 메시지: "비밀번호는 8자 이상이어야 합니다."
        // - 보안을 위해 비밀번호는 최소 8자 이상이어야 함
        // - 테스트에서는 5자리 비밀번호를 입력하여 예외 발생 검증
        assertThrows(IllegalArgumentException.class, () -> {
            new Member("Soki", "pass5", "보람",
                    "dlwifka@gmail.com", 20);
        }, "비밀번호는 8자 이상이어야 합니다.");
        
    }

    @Test
    @DisplayName("회원 생성 실패 - 비밀번호 길이 초과 : 20자이상 입력")
    void createMember_WithLongPassword() {
        // TODO#2-4  다음 요구사항을 만족하는 테스트 코드를 작성하고 테스트가 통과할 수 있도록 Member 구현합니다.
        // 구현: 비밀번호가 20자를 초과할 경우 IllegalArgumentException 발생
        // - 예외 메시지: "비밀번호는 20자 이하여야 합니다."
        // - 보안과 사용성을 고려하여 비밀번호는 최대 20자로 제한
        // - 테스트에서는 21자리 비밀번호를 입력하여 예외 발생 검증
        assertThrows(IllegalArgumentException.class, () -> {
            new Member("Soki", "djijikakwiwuwidkwjfksj2fwas", "보람",
                    "dlwifka@gmail.com", 20);
        }, "비밀번호는 20자 이하여야 합니다.");
    }

    @Test
    @DisplayName("회원 생성 실패 - 비밀번호 문자 누락(숫자만 입력)")
    void createMember_WithOnlyNumbers() {
        // TODO#2-5  다음 요구사항을 만족하는 테스트 코드를 작성하고 테스트가 통과할 수 있도록 Member 구현합니다.
        // 구현: 비밀번호가 숫자로만 구성되었을 경우 IllegalArgumentException 발생
        // - 예외 메시지: "비밀번호는 영문과 숫자를 모두 포함해야 합니다."
        // - 보안을 위해 비밀번호는 영문과 숫자의 조합이어야 함
        // - 테스트에서는 숫자로만 구성된 8자리 비밀번호를 입력하여 예외 발생 검증
        assertThrows(IllegalArgumentException.class, () -> {
            new Member("Soki", "32547545", "보람",
                    "dlwifka@gmail.com", 20);
        }, "비밀번호는 영문과 숫자를 모두 포함해야 합니다.");
    }

    @Test
    @DisplayName("회원 생성 실패 - 비밀번호 숫자 누락(문자만 입력)")
    void createMember_WithOnlyLetters() {
        // TODO#2-6  다음 요구사항을 만족하는 테스트 코드를 작성하고 테스트가 통과할 수 있도록 Member 구현합니다.
        // 구현: 비밀번호가 영문자로만 구성되었을 경우 IllegalArgumentException 발생
        // - 예외 메시지: "비밀번호는 영문과 숫자를 모두 포함해야 합니다."
        // - 보안을 위해 비밀번호는 영문과 숫자의 조합이어야 함
        // - 테스트에서는 영문자로만 구성된 8자리 비밀번호를 입력하여 예외 발생 검증
        assertThrows(IllegalArgumentException.class, () -> {
            new Member("Soki", "asdfgher", "보람",
                    "dlwifka@gmail.com", 20);
        }, "비밀번호는 영문과 숫자를 모두 포함해야 합니다.");
    }

    @Test
    @DisplayName("회원 생성 실패 - 이름 null")
    void createMember_WithNullName() {
        // TODO#2-7  다음 요구사항을 만족하는 테스트 코드를 작성하고 테스트가 통과할 수 있도록 Member 구현합니다.
        // 구현: name이 null일 경우 IllegalArgumentException 발생
        // - 예외 메시지: "이름은 필수 입력값입니다."
        // - 회원의 실명 정보는 필수이므로 null이 될 수 없음
        assertThrows(IllegalArgumentException.class, () -> {
            new Member("Soki", "pass24dwafs5", null,
                    "dlwifka@gmail.com", 20);
        }, "이름은 필수 입력값입니다.");
    }

    @Test
    @DisplayName("회원 생성 실패 - 이메일 형식 오류")
    void createMember_WithInvalidEmail() {
        // TODO#2-8  다음 요구사항을 만족하는 테스트 코드를 작성하고 테스트가 통과할 수 있도록 Member 구현합니다.
        // 구현: 이메일 형식이 올바르지 않을 경우 IllegalArgumentException 발생
        // - 예외 메시지: "올바른 이메일 형식이 아닙니다."
        // - 이메일은 'xxx@xxx.xxx' 형식을 준수해야 함
        // - 정규식 패턴 검증 필요
        assertThrows(IllegalArgumentException.class, () -> {
            new Member("Soki", "pass24dwafs5", "보람",
                    "dlwifkagmail.com", 20);
        }, "올바른 이메일 형식이 아닙니다.");
    }

    @Test
    @DisplayName("회원 생성 실패 - 나이 음수")
    void createMember_WithNegativeAge() {
        // TODO#2-9  다음 요구사항을 만족하는 테스트 코드를 작성하고 테스트가 통과할 수 있도록 Member 구현합니다.
        // 구현: age가 음수일 경우 IllegalArgumentException 발생
        // - 예외 메시지: "나이는 0보다 작을 수 없습니다."
        // - 나이는 양의 정수만 허용
        assertThrows(IllegalArgumentException.class, () -> {
            new Member("Soki", "pass24dwafs5", "보람",
                    "dlwifka@gmail.com", -1);
        }, "나이는 0보다 작을 수 없습니다.");
    }


    @Test
    @DisplayName("회원 생성 - 올바른 입력값")
    void createMember_WithValidInput() {
        
        // TODO#2-10  다음 요구사항을 만족하는 테스트 코드를 작성하고 테스트가 통과할 수 있도록 Member 구현합니다.
        // 구현: 모든 필드가 유효한 값으로 입력되었을 때 Member 객체가 정상적으로 생성되어야 함
        // - id: 영문자로 구성된 문자열
        // - password: 영문 + 숫자 조합, 8~20자 문자열
        // - name: 한글 또는 영문으로 구성된 문자열
        // - email: 이메일 형식을 준수하는 문자열
        // - age: 양의 정수

        // assertNotNull은 객체가 null이 아님을 검증하는 메서드입니다.
        // 파라미터로 전달된 객체가 null이 아니면 테스트 성공, null이면 테스트 실패
        // 사용예시: assertNotNull(검증할_객체)
        // 예상 결과: Member 객체가 정상적으로 생성되어 null이 아님을 확인
        assertNotNull(
            new Member("Soki", "pass24dwafs5", "보람",
                    "dlwifka@gmail.com", 3)
        );

    }
    
}