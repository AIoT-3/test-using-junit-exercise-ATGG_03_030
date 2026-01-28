package com.nhnacademy.member.service.impl;

import com.nhnacademy.member.domain.Member;
import com.nhnacademy.member.repository.MemberRepository;
import com.nhnacademy.member.service.MemberService;

import java.util.List;
import java.util.Objects;


/**
 * 회원 서비스의 구현체 클래스입니다.
 * 회원과 관련된 비즈니스 로직을 처리합니다.
 */
public class MemberServiceImpl implements MemberService {
    private final MemberRepository memberRepository;

    /**
     * MemberServiceImpl 생성자
     *
     * @param memberRepository 회원 저장소 구현체
     */
    public MemberServiceImpl(MemberRepository memberRepository) {
        //TODO#3-1 외부에서 생성된 MemberRepository를 주입 받습니다.
        if(Objects.isNull(memberRepository)) {
            throw new IllegalArgumentException("memberRepository 값이 null");
        }

        this.memberRepository = memberRepository;
    }

    /**
     * 새로운 회원을 생성합니다.
     *
     * @param member 생성할 회원 정보
     */
    @Override
    public void createMember(Member member) {
        //TODO#3-2 구현
        memberRepository.save(member);
    }

    /**
     * ID로 회원을 조회합니다.
     *
     * @param id 조회할 회원의 ID
     * @return 조회된 회원 정보
     */
    @Override
    public Member getMember(String id) {
        //TODO#3-3 구현
        return memberRepository.findById(id).orElseThrow();
    }

    /**
     * 모든 회원 목록을 조회합니다.
     *
     * @return 전체 회원 목록
     */
    @Override
    public List<Member> getAllMembers() {
        //TODO#3-3 구현
        return memberRepository.findAll();
    }

    /**
     * 회원 정보를 업데이트합니다.
     *
     * @param member 업데이트할 회원 정보
     */
    @Override
    public void updateMember(Member member) {
        //TODO#3-4 구현
        memberRepository.update(member);
    }

    /**
     * ID로 회원을 삭제합니다.
     *
     * @param id 삭제할 회원의 ID
     */
    @Override
    public void deleteMember(String id) {
        //TODO#3-5 구현
        memberRepository.deleteById(id);
    }

}
