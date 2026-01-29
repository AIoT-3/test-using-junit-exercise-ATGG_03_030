package com.nhnacademy.member.repository.impl;

import com.nhnacademy.member.domain.Member;
import com.nhnacademy.member.repository.MemberRepository;
import org.junit.jupiter.api.*;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;


/**
 * @TestMethodOrder는 JUnit Jupiter에서 테스트 메서드의 실행 순서를 지정하는 데 사용되는 어노테이션입니다.
 * <p>
 * 주요 MethodOrderer 구현체:
 * - MethodOrderer.OrderAnnotation: @Order 어노테이션의 값을 기준으로 정렬
 * - MethodOrderer.DisplayName: 테스트 메서드의 표시 이름을 기준으로 알파벳 순 정렬
 * - MethodOrderer.MethodName: 메서드 이름을 기준으로 알파벳 순 정렬
 * - MethodOrderer.Random: 무작위 순서로 테스트 실행
 * <p>
 * 현재 이 테스트 클래스는 OrderAnnotation을 사용하여 @Order 어노테이션에 지정된
 * 순서대로 테스트가 실행됩니다. 이는 테스트 간 의존성이 있거나 특정 순서로
 * 테스트를 실행해야 할 때 유용합니다.
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class MemoryMemberRepositoryTest {
    static MemberRepository memberRepository;


    /**
     * 모든 테스트 메서드들이 실행되기 전에 단 한 번만 실행되는 초기화 메서드입니다.
     * JUnit의 @BeforeAll 어노테이션은 테스트 클래스에서 가장 먼저 실행되며,
     * static 메서드로 선언되어야 합니다.
     * <p>
     * 이 메서드에서는 모든 테스트 케이스에서 공통으로 사용할 memberRepository 인스턴스를
     * MemoryMemberRepository 구현체로 초기화합니다.
     * 이렇게 생성된 memberRepository는 모든 테스트 메서드에서 공유되어 사용됩니다.
     */
    @BeforeAll
    static void setUp() {
        // memberRepository를 생성합니다.
        memberRepository = new MemoryMemberRepository();
    }

    @Test
    @Order(1)
    @DisplayName("회원 저장 성공")
    void save_success() {
        // TODO#1-1: 회원 저장 테스트
        // - 새로운 회원 객체를 생성하고 저장 (아이디: marco, 비밀번호: password123, 이름: 마르코, 이메일: marco@nhnacademy.com, 나이: 30)
        // - 저장된 회원이 입력한 회원과 동일한지 assertEquals로 검증
        // - 동일성 검증은 Member 클래스의 모든 필드값 비교를 통해 이루어짐

        Member member = new Member("marco", "passworld123", "마르코", "marco@nhnacademy.com", 30);
        Member savedMember = memberRepository.save(member);
        assertEquals(member, savedMember);
    }

    @Test
    @Order(2)
    @DisplayName("회원 아이디로 조회 성공")
    void findById_success() {
        // TODO#1-2: 회원 아이디로 조회 테스트
        // - 이전 테스트에서 저장된 회원을 "marco" ID로 조회
        // - Optional이 비어있지 않은지 assertTrue로 확인
        // - 조회된 회원의 ID가 "marco"와 일치하는지 assertEquals로 검증
        // - Optional.get()을 통해 실제 Member 객체에 접근

        Optional<Member> member = memberRepository.findById("marco");
        assertTrue(member.isPresent());
        assertEquals("marco",member.get().getId());

    }

    @Test
    @Order(3)
    @DisplayName("회원 정보 수정 성공")
    void update_success() {
        // TODO#1-3: 회원 정보 수정 테스트
        // - 기존 marco 회원의 정보를 새로운 데이터로 수정 (비밀번호: newpassword123, 나이: 31)
        // - repository의 update 메소드를 호출하여 회원 정보 업데이트
        // - 수정된 회원의 나이가 31로 변경되었는지 assertEquals로 검증
        // - 다른 필드들은 기존 값이 유지되어야 함

        Member member = new Member("marco", "newpassword123", "마르코", "marco@nhnacademy.com", 31);
        Member updatedMember = memberRepository.update(member);
        assertEquals(31, updatedMember.getAge());

    }

    @Test
    @Order(4)
    @DisplayName("전체 회원 목록 조회")
    void findAll_success() {
        // TODO#1-4: 전체 회원 목록 조회 테스트
        // - repository의 findAll 메소드를 호출하여 전체 회원 목록을 List<Member>로 조회
        // - assertFalse로 회원 목록이 비어있지 않은지 확인
        // - assertEquals로 현재 저장된 회원 수가 정확히 1명인지 검증
        // - 여러 회원이 저장된 경우에도 정확한 회원 수가 반환되어야 함

        List<Member> members =memberRepository.findAll();

        assertFalse(members.isEmpty());
        assertEquals(members.size(), 1);

    }


    @Test
    @Order(5)
    @DisplayName("회원 삭제 성공")
    void deleteById_success() {

        // TODO#1-5: 회원 삭제 테스트
        // - "marco" ID를 사용하여 deleteById 메소드로 회원 삭제
        // - findById로 삭제된 회원을 다시 조회
        // - assertTrue로 Optional이 비어있는지 확인하여 삭제 검증
        // - 삭제 후에는 해당 ID로 회원을 찾을 수 없어야 함
        memberRepository.deleteById("marco");
        Optional<Member> foundMember = memberRepository.findById("marco");
        assertTrue(foundMember.isEmpty());

    }

    @Test
    @Order(6)
    @DisplayName("아이디 존재 여부 체크 - 존재하지 않는 경우")
    void existsById_nonExistentId_returnsFalse() {
        // TODO#1-6: 존재하지 않는 ID 체크 테스트
        // - "non-existent-id"와 같이 데이터베이스에 없는 ID로 existsById 메소드 호출
        // - assertFalse로 존재하지 않음을 검증
        // - 저장소에 존재하지 않는 ID에 대해서는 항상 false를 반환해야 함
        Member member = new Member("kkoo", "passworld123", "마르코", "marco@nhnacademy.com", 30);
        memberRepository.save(member);

        assertFalse(memberRepository.existsById("marco"));
    }


    @Test
    @Order(7)
    @DisplayName("아이디 존재 여부 체크 - 존재하는 경우")
    void existsById_existingId_returnsTrue() {
        // TODO#1-7: 존재하는 ID 체크 테스트
        // - 새로운 회원(marco)을 save 메소드로 저장소에 추가
        // - existsById 메소드로 "marco" ID의 존재 여부 확인
        // - assertTrue로 저장된 ID가 존재함을 검증
        // - 저장소에 존재하는 ID에 대해서는 항상 true를 반환해야 함

        //위 nonExistentId 테스트의 kkoo에 덮어 씌움
        Member member = new Member("kkoo", "passworld123", "마르코", "marco@nhnacademy.com", 30);
        memberRepository.save(member);
        assertTrue(memberRepository.existsById("kkoo"));
    }



    @Test
    @Order(8)
    @DisplayName("이메일 중복 체크 - 중복된 경우")
    void existsByEmail_duplicateEmail_returnsTrue() {
        // TODO#1-8: 중복 이메일 체크 테스트
        // - 새로운 회원을 "marco@nhnacademy.com" 이메일로 저장소에 저장
        // - existsByEmail 메소드로 "marco@nhnacademy.com" 이메일 존재 여부 확인
        // - assertTrue로 해당 이메일이 이미 사용 중임을 검증
        // - 이메일 중복 체크는 회원 가입 시 중요한 유효성 검사 항목

        Member member = new Member("kkoo", "passworld123", "마르코", "marco@nhnacademy.com", 30);
        memberRepository.save(member);
        assertTrue(memberRepository.existsByEmail("marco@nhnacademy.com"));

    }


    @Test
    @Order(9)
    @DisplayName("이메일 존재 여부 체크 - 존재하지 않는 경우")
    void existsByEmail_nonExistentEmail_returnsFalse() {
        // TODO#1-9: 존재하지 않는 이메일 체크 테스트
        // - "non-existent@email.com"와 같이 저장소에 없는 이메일로 existsByEmail 메소드 호출
        // - assertFalse로 존재하지 않음을 검증
        // - 저장소에 존재하지 않는 이메일에 대해서는 항상 false를 반환해야 함
        // - 새로운 회원 가입 시 이메일 사용 가능 여부 확인에 활용
        Member member = new Member("kkoo", "passworld123", "마르코", "marco@nhnacademy.com", 30);
        memberRepository.save(member);

        assertFalse(memberRepository.existsByEmail("non-existent@email.com"));
    }


}