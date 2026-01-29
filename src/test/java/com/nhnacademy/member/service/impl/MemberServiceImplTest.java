package com.nhnacademy.member.service.impl;

import com.nhnacademy.member.domain.Member;
import com.nhnacademy.member.exception.DuplicateMemberEmailException;
import com.nhnacademy.member.exception.DuplicateMemberIdException;
import com.nhnacademy.member.exception.MemberNotFoundException;
import com.nhnacademy.member.repository.MemberRepository;
import com.nhnacademy.member.service.MemberService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;


/**
 * Mockito는 Java의 단위 테스트를 위한 Mocking 프레임워크입니다.
 * 실제 객체의 동작을 모방하는 가짜(Mock) 객체를 생성하여 테스트를 수행할 수 있게 해줍니다.
 * 이를 통해 외부 의존성을 격리하고 테스트하고자 하는 코드에만 집중할 수 있습니다.
 */
class MemberServiceImplTest {
    
    MemberService memberService;
    MemberRepository memberRepository;

    @BeforeEach
    void setUp() {
        //TODO#2-1 Mockito.mock()을 사용하여 MemberRepository의 가짜 객체를 생성합니다.
        memberRepository = Mockito.mock();

        // TODO#2-2 생성된 가짜 객체를 MemberServiceImpl에 주입합니다.
        memberService =  new MemberServiceImpl(memberRepository);
    }

    @Test
    @DisplayName("중복된 회원 ID로 가입 시 예외 발생")
    void createMember_duplicateId_throwsException() {
        //TODO#2-3 Test Code를 작성하고 해당 Test Case를 만족할 수 있도록 MemberServiceImpl을 구현합니다.
        Member member = new Member("marco", "password123", "마르코", "marco@nhnacademy.com", 30);
        // when()을 사용하여 mock 객체의 메소드 호출에 대한 동작을 정의합니다.
        // anyString()은 어떤 문자열 매개변수가 전달되더라도 항상 true를 반환하도록 설정합니다.
        // 이는 이미 동일한 ID가 존재하는 상황을 시뮬레이션합니다.
        when(memberRepository.existsById(anyString())).thenReturn(true);

        // 중복된 ID를 가진 회원을 생성하려고 할 때
        // DuplicateMemberIdException이 발생하는지 검증합니다.
        // 이는 시스템이 중복 ID를 올바르게 감지하고 처리하는지 확인하는 테스트입니다.
        assertThrows(DuplicateMemberIdException.class, () -> memberService.createMember(member));
    }

    @Test
    @DisplayName("중복된 이메일로 가입 시 예외 발생")
    void createMember_duplicateEmail_throwsException() {
        //TODO#2-4 Test Code를 작성하고 해당 Test Case를 만족할 수 있도록 MemberServiceImpl을 구현합니다.

        // 테스트를 위한 회원 데이터 생성
        // ID: marco, 비밀번호: password123, 이름: 마르코, 이메일: marco@nhnacademy.com, 나이: 30
        Member member = new Member("marco", "password123", "마르코", "marco@nhnacademy.com", 30);

        // ID 중복 검사는 통과하도록 설정 (existsById가 false를 반환)
        // 이는 새로운 ID로 가입을 시도하는 상황을 시뮬레이션
        when(memberRepository.existsById(anyString())).thenReturn(false);

        // 이메일 중복 상황 설정 (existsByEmail이 true를 반환)
        // 이는 이미 동일한 이메일이 시스템에 존재하는 상황을 시뮬레이션
        when(memberRepository.existsByEmail(anyString())).thenReturn(true);

        // 중복된 이메일 주소로 회원 가입을 시도할 때
        // DuplicateMemberEmailException이 발생하는지 검증
        // 이는 시스템이 중복 이메일을 올바르게 감지하고 처리하는지 확인하는 테스트
        assertThrows(DuplicateMemberEmailException.class, () -> memberService.createMember(member));
    }

    @Test
    @DisplayName("회원 생성 성공")
    void createMember_success() {
        //TODO#2-5 Test Code를 작성

        // 테스트용 Member 객체 생성
        Member member = new Member("marco", "password123", "마르코", "marco@nhnacademy.com", 30);
        // ID 중복 없음 설정
        when(memberRepository.existsById(anyString())).thenReturn(false);
        // 이메일 중복 없음 설정
        when(memberRepository.existsByEmail(anyString())).thenReturn(false);
        // save 메소드 호출 시 member 객체 반환하도록 설정
        when(memberRepository.save(any(Member.class))).thenReturn(member);

        memberService.createMember(member);

        // verify()를 사용하여 mock 객체의 메소드가 실제로 호출되었는지 검증합니다.
        Mockito.verify(memberRepository).existsById(anyString());
        Mockito.verify(memberRepository).existsByEmail(anyString());
        Mockito.verify(memberRepository).save(any(Member.class));

        // verifyNoMoreInteractions()를 사용하여 위에서 verify한 메소드들 외에 다른 호출이 없었는지 확인합니다.
        Mockito.verifyNoMoreInteractions(memberRepository);
    }

    @Test
    @DisplayName("존재하지 않는 회원 조회 시 예외 발생")
    void getMember_notFound_throwsException() {
        // TODO#2-6 Test Code를 작성하고 해당 Test Case를 만족할 수 있도록 MemberServiceImpl을 구현합니다.

        // findById 메소드가 호출될 때 빈 Optional을 반환하도록 설정
        // 이는 회원을 찾을 수 없는 상황을 시뮬레이션
        when(memberRepository.findById(anyString())).thenReturn(Optional.empty());

        // 존재하지 않는 회원 ID로 조회 시도 시
        // MemberNotFoundException이 발생하는지 검증
        assertThrows(MemberNotFoundException.class, () -> memberService.getMember("marco"));

    }

    @Test
    @DisplayName("회원 조회 성공")
    void getMember_success() {
        //TODO#2-7 Test Code를 작성하고 해당 Test Case를 만족할 수 있도록 MemberServiceImpl을 구현합니다.

        // 테스트 설명: 존재하는 회원의 ID로 조회했을 때 해당 회원의 정보가 정확히 반환되는지 검증
        // 1. 테스트용 Member 객체를 생성하여 예상되는 결과값 설정
        // 2. memberRepository.findById() 메소드가 호출될 때 생성한 Member 객체를 반환하도록 설정
        // 3. 실제로 회원 조회 서비스를 실행
        // 4. 반환된 회원 정보의 모든 필드가 예상값과 일치하는지 검증

        // 테스트용 Member 객체 생성
        Member member = new Member("marco", "password123", "마르코", "marco@nhnacademy.com", 30);
        memberService.createMember(member);

        // findById 메소드 호출 시 Optional로 감싼 member 객체 반환하도록 설정
        when(memberRepository.findById(anyString())).thenReturn(Optional.of(member));

        // 회원 조회 실행
        Member foundMember = memberService.getMember("marco");

        // 조회된 회원 정보가 원본과 일치하는지 모든 필드 검증
        assertAll(
                () -> assertEquals(member.getId(), foundMember.getId()),
                () -> assertEquals(member.getPassword(), foundMember.getPassword()),
                () -> assertEquals(member.getName(), foundMember.getName()),
                () -> assertEquals(member.getEmail(), foundMember.getEmail()),
                () -> assertEquals(member.getAge(), foundMember.getAge())
                //이름 검증
                //이메일 검증
                //나이 검증
        );
    }

    @Test
    @DisplayName("전체 회원 조회 - 빈 리스트 반환")
    void getAllMembers_empty() {
        // TODO#2-8 Test Code를 작성하고 해당 Test Case를 만족할 수 있도록 MemberServiceImpl을 구현합니다.
        // 테스트 설명: 회원이 한 명도 없는 경우, 빈 리스트가 반환되는지 검증
        // 1. findAll() 메소드가 빈 리스트를 반환하도록 설정
        // 2. 전체 회원 조회 서비스 실행
        // 3. 반환된 결과가 빈 리스트인지 검증

        // findAll 메소드 호출 시 빈 리스트 반환하도록 설정
        when(memberRepository.findAll()).thenReturn(List.of());

        // 전체 회원 조회 실행
        List<Member> members = memberService.getAllMembers();

        // 반환된 리스트가 비어있는지 검증
        assertTrue(members.isEmpty());

    }

    @Test
    @DisplayName("전체 회원 조회 - 나이 기준 내림차순 정렬")
    void getAllMembers_sortedByAgeDesc() {
        // TODO#2-9 Test Code를 작성하고 해당 Test Case를 만족할 수 있도록 MemberServiceImpl을 구현합니다.
        // 서로 다른 나이를 가진 회원들로 테스트용 리스트 생성
        List<Member> members = new ArrayList<>() {{
            add(new Member("user1", "password123", "유저1", "user1@test.com", 20));
            add(new Member("user2", "password123", "유저2", "user2@test.com", 35));
            add(new Member("user3", "password123", "유저3", "user3@test.com", 25));
        }};

        // findAll 메소드 호출 시 생성한 리스트 반환하도록 설정
        when(memberRepository.findAll()).thenReturn(members);

        // 전체 회원 조회 실행
        List<Member> result = memberService.getAllMembers();

        // 나이 기준 내림차순 정렬이 올바르게 되었는지 검증
        assertEquals(35, result.get(0).getAge());

        // age=25, 20 추가 검증
        assertEquals(25, result.get(1).getAge());
        assertEquals(20, result.get(2).getAge());
    }


    @Test
    @DisplayName("존재하지 않는 회원 수정 시 예외 발생")
    void updateMember_notFound_throwsException() {
        // TODO#2-10 Test Code를 작성하고 해당 Test Case를 만족할 수 있도록 MemberServiceImpl을 구현합니다.
        // 테스트 설명: 존재하지 않는 회원 정보를 수정하려 할 때 예외가 발생하는지 검증
        // 1. 존재하지 않는 회원 ID를 가진 Member 객체 생성
        // 2. findById 메소드가 빈 Optional을 반환하도록 설정 (회원이 존재하지 않는 상황 시뮬레이션)
        // 3. 존재하지 않는 회원 정보 수정 시도 시 MemberNotFoundException이 발생하는지 검증

        Member member = new Member("user1", "password123", "유저1", "user1@test.com", 20);

        when(memberRepository.findById(anyString())).thenReturn(Optional.empty());

        assertThrows(MemberNotFoundException.class, () -> memberService.updateMember(member));

    }

    @Test
    @DisplayName("중복된 이메일로 회원 수정 시 예외 발생")
    void updateMember_duplicateEmail_throwsException() {
        // TODO#2-11 Test Code를 작성하고 해당 Test Case를 만족할 수 있도록 MemberServiceImpl을 구현합니다.

        // 현재 회원 정보를 생성합니다.
        Member member = new Member("user1", "password123", "유저1", "user1@test.com", 20);

        // 수정하려는 회원 정보를 생성합니다.
        Member update = new Member("user1", "password1234", "유저1", "usedasr1@test.com", 30);

        // 회원을 조회할 때 현재 회원 정보를 반환하도록 설정합니다.
        when(memberRepository.findById(anyString())).thenReturn(Optional.of(member));

        // 이메일이 이미 존재하는 것으로 설정합니다.
        when(memberRepository.existsByEmail(anyString())).thenReturn(true);

        // 수정하려는 회원의 이메일이 이미 존재하는 경우 DuplicateMemberEmailException이 발생하는지 검증합니다.
        assertThrows(DuplicateMemberEmailException.class, () -> memberService.updateMember(update));
    }

    @Test
    @DisplayName("회원 수정 성공")
    void updateMember_success() {
        // TODO#2-12 Test Code를 작성하고 해당 Test Case를 만족할 수 있도록 MemberServiceImpl을 구현합니다.

        // 기존 회원과 수정될 회원 정보 생성
        Member existingMember = new Member("user1", "password123", "유저1", "user1@test.com", 20);
        Member updatedMember = new Member("user1", "password123", "유저1", "user1642@test.com", 20);

        // findById 시 기존 회원 반환
        when(memberRepository.findById(anyString())).thenReturn(Optional.of(existingMember));
        // 이메일 중복 검사 통과
        when(memberRepository.existsByEmail(anyString())).thenReturn(false);
        // update 시 수정된 회원 정보 반환
        when(memberRepository.update(updatedMember)).thenReturn(updatedMember);

        // 회원 정보 수정 실행
        Member result = memberService.updateMember(updatedMember);

        // 필요한 메소드들이 호출되었는지 검증
        Mockito.verify(memberRepository).findById(anyString());
        Mockito.verify(memberRepository).existsByEmail(anyString());
        Mockito.verify(memberRepository).update(any(Member.class));

        // 수정된 회원 정보의 모든 필드가 예상값과 일치하는지 검증
        assertAll(
                //id, password, name, email, age 검증
                () -> assertEquals(updatedMember.getId(), result.getId()),
                () -> assertEquals(updatedMember.getPassword(), result.getPassword()),
                () -> assertEquals(updatedMember.getName(), result.getName()),
                () -> assertEquals(updatedMember.getEmail(), result.getEmail()),
                () -> assertEquals(updatedMember.getAge(), result.getAge())
        );
    }

    @Test
    @DisplayName("존재하지 않는 회원 삭제 시 예외 발생")
    void deleteMember_notFound_throwsException() {
        // TODO#2-13 Test Code를 작성하고 해당 Test Case를 만족할 수 있도록 MemberServiceImpl을 구현합니다.

        // findById 메소드가 호출될 때 빈 Optional을 반환하도록 설정
        // 이는 회원을 찾을 수 없는 상황을 시뮬레이션
        when(memberRepository.findById(anyString())).thenReturn(Optional.empty());

        // 존재하지 않는 회원 ID로 삭제 시도 시 
        // MemberNotFoundException이 발생하는지 검증
        assertThrows(MemberNotFoundException.class, () -> memberService.deleteMember("marco"));
    }

    @Test
    @DisplayName("회원 삭제 성공")
    void deleteMember_success() {
        // TODO#2-14 Test Code를 작성하고 해당 Test Case를 만족할 수 있도록 MemberServiceImpl을 구현합니다.
        
        // 삭제할 회원 정보 생성
        Member member = new Member("user1", "password123", "유저1", "user1@test.com", 20);
        // findById 시 삭제할 회원 정보 반환하도록 설정
        when(memberRepository.findById(anyString())).thenReturn(Optional.of(member));

        // 회원 삭제 실행
        memberService.deleteMember("user1");

        // findById와 deleteById 메소드가 각각 한 번씩 호출되었는지 검증
        Mockito.verify(memberRepository).findById(anyString());
        Mockito.verify(memberRepository).deleteById(anyString());
    }

}