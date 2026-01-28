package com.nhnacademy.member.repository.impl;

import com.nhnacademy.member.domain.Member;
import com.nhnacademy.member.repository.MemberRepository;

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

/**
 * 회원 정보를 메모리(HashMap)에 저장하고 관리하는 저장소 구현체입니다.
 * 애플리케이션 실행 중에만 데이터가 유지되며, 종료 시 모든 데이터가 삭제됩니다.
 */
public class MemoryMemberRepository implements MemberRepository {

    /**
     * 회원 정보를 저장하는 Map 컬렉션
     * Key: 회원 ID (String)
     * Value: Member 객체
     * TODO#2-1 memberMap 초기화합니다.
     */
    private final Map<String, Member> memberMap = new HashMap<>();


    /**
     * 신규 회원을 저장소에 등록합니다.
     *
     * @param member 저장할 회원 정보
     * @return 저장된 회원 정보
     */
    @Override
    public Member save(Member member) {
        //TODO#2-2 구현
        memberMap.put(member.getId(), member);
        return member;
    }

    /**
     * 회원 ID로 회원을 조회합니다.
     *
     * @param id 조회할 회원의 ID
     * @return 조회된 회원 정보(Optional)
     */
    @Override
    public Optional<Member> findById(String id) {
        //TODO#2-3 구현
        return Optional.ofNullable(memberMap.get(id));
    }

    /**
     * 기존 회원 정보를 업데이트합니다.
     *
     * @param member 업데이트할 회원 정보
     * @return 업데이트된 회원 정보
     */
    @Override
    public Member update(Member member) {
        //TODO#2-4 구현
        if(memberMap.containsKey(member.getId())) {
            memberMap.replace(member.getId(), member);
            return member;
        }

        throw new IllegalArgumentException("업데이트할 멤버가 없습니다.");
    }

    /**
     * 회원 ID로 회원을 삭제합니다.
     *
     * @param id 삭제할 회원의 ID
     */
    @Override
    public void deleteById(String id) {
        //TODO#2-5 구현
        if(memberMap.containsKey(id)) {
            memberMap.remove(id);
        }
    }

    /**
     * 모든 회원 목록을 조회합니다.
     *
     * @return 전체 회원 목록
     */
    @Override
    public List<Member> findAll() {
        //TODO#2-6 구현
        return memberMap.values().stream().toList();
    }

    /**
     * 이메일로 회원 존재 여부를 확인합니다.
     *
     * @param email 확인할 이메일 주소
     * @return 이메일 존재 여부 (true: 존재함, false: 존재하지 않음)
     */
    @Override
    public boolean existsByEmail(String email) {
        //TODO#2-7 구현
        List<Member> memberList = findAll();

        for(Member member : memberList) {
            if(member.getEmail().equals(email)) {
                return true;
            }
        }
        return false;
    }
}
