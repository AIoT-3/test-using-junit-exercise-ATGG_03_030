package com.nhnacademy.member.test;

import com.nhnacademy.member.domain.Member;
import com.nhnacademy.member.repository.impl.MemoryMemberRepository;
import com.nhnacademy.member.service.MemberService;
import com.nhnacademy.member.service.impl.MemberServiceImpl;

import java.util.List;
import java.util.Objects;

/**
 * 회원 관리 시스템의 테스트 케이스를 포함하는 클래스입니다.
 * 회원 생성, 조회, 수정, 삭제 및 전체 조회 기능을 테스트합니다.
 */
public class TestCase1 {

    /**
     * 새로운 회원을 생성하는 테스트를 수행합니다.
     * 회원을 생성하고 저장된 정보가 올바른지 확인합니다.
     *
     * @param memberService 회원 서비스 구현체
     */
    private static void testCreateMember(MemberService memberService) {

        /** TODO#4-1 다음 메시지가 출력될 수 있도록 구현합니다.
         * Create Member Test:
         * Expected ID: marco1, Actual ID: marco1
         * Expected Name: 마르코, Actual Name: 마르코
         * Expected Email: marco1@nhnacademy.com, Actual Email: marco1@nhnacademy.com
         * Expected Age: 30, Actual Age: 30
         */
        Member mem = new Member("marco1", "1234", "마르코", "marco1@nhnacademy.com", 30);
        memberService.createMember(mem);

        Member actual = memberService.getMember("marco1");

        System.out.println("Create Member Test:");
        System.out.println("Expected ID: marco1, Actual ID: " + actual.getId());
        System.out.println("Expected Name: 마르코, Actual Name: " + actual.getName());
        System.out.println("Expected Email: marco1@nhnacademy.com, Actual Email: " + actual.getEmail());
        System.out.println("Expected Age: 30, Actual Age: " + actual.getAge());
    }

    /**
     * 회원 조회 테스트를 수행합니다.
     * 특정 ID로 회원을 조회하고 결과를 출력합니다.
     *
     * @param memberService 회원 서비스 구현체
     */
    private static void testGetMember(MemberService memberService) {
        /** TODO#4-2 다음 메시지가 출력될 수 있도록 구현합니다.
         * Get Member Test:
         * Found member: true
         * Member ID: marco1
         * Member Name: 마르코
         * Member Email: marco1@nhnacademy.com
         * Member Age: 30
         */
        Member mem = new Member("marco1", "1234", "마르코", "marco1@nhnacademy.com", 30);
        memberService.createMember(mem);

        Member actual = memberService.getMember("marco1");

        System.out.println("Get Member Test:");
        System.out.println("Found member: " + Objects.nonNull(actual));
        System.out.println("Member ID: " + actual.getId());
        System.out.println("Member Name: " + actual.getName());
        System.out.println("Member Email: " + actual.getEmail());
        System.out.println("Member Age: " + actual.getAge());
    }

    /**
     * 회원 정보 수정 테스트를 수행합니다.
     * 기존 회원의 정보를 수정하고 변경된 정보가 올바른지 확인합니다.
     *
     * @param memberService 회원 서비스 구현체
     */
    private static void testUpdateMember(MemberService memberService) {
        /** TODO#4-3 다음 메시지가 출력될 수 있도록 구현합니다.
         * Update Member Test:
         * Expected Name: 마르코2, Actual Name: 마르코2
         * Expected Email: marco2@nhnacademy.com, Actual Email: marco2@nhnacademy.com
         * Expected Age: 31, Actual Age: 31
         */
        Member mem = new Member("marco1", "1234", "마르코", "marco1@nhnacademy.com", 30);
        Member mem2 = new Member("marco1", "1234", "마르코2", "marco2@nhnacademy.com", 31);
        memberService.createMember(mem);
        Member actual = memberService.getMember("marco1");
        System.out.println("Member ID: " + actual.getId());
        System.out.println("Member name: " + actual.getName());

        memberService.updateMember(mem2);
        Member actual2 = memberService.getMember("marco1");
        System.out.println("Expected Name: 마르코2, Actual Name: " + actual2.getName());
        System.out.println("Expected Email: marco2@nhnacademy.com, Actual Email: " + actual2.getEmail());
        System.out.println("Expected Age: 31, Actual Age: " + actual2.getAge());
    }

    /**
     * 회원 삭제 테스트를 수행합니다.
     * 특정 회원을 삭제하고 실제로 삭제되었는지 확인합니다.
     *
     * @param memberService 회원 서비스 구현체
     */
    private static void testDeleteMember(MemberService memberService) {
        /** TODO#4-4 다음 메시지가 출력될 수 있도록 구현합니다.
         * Delete Member Test:
         * Member successfully deleted: true
         */
        boolean deleted = false;
        Member mem = new Member("marco1", "1234", "마르코", "marco1@nhnacademy.com", 30);
        memberService.createMember(mem);
        memberService.deleteMember(mem.getId());

        if(memberService.getAllMembers().size() == 0) {
            deleted = true;
        }
        System.out.println("Delete Member Test:");
        System.out.println("Member successfully deleted: " + deleted);
    }

    /**
     * 전체 회원 조회 테스트를 수행합니다.
     * 여러 회원을 생성하고 모든 회원 목록을 조회합니다.
     *
     * @param memberService 회원 서비스 구현체
     */
    private static void testGetAllMembers(MemberService memberService) {

        /**  TODO#4-5 다음 메시지가 출력될 수 있도록 구현합니다.
         * Get All Members Test:
         * Number of members: 2
         *
         * Member ID: test2
         * Member Name: 테스트2
         * Member Email: test2@nhnacademy.com
         * Member Age: 30
         *
         * Member ID: test1
         * Member Name: 테스트1
         * Member Email: test1@nhnacademy.com
         * Member Age: 25
         */
        Member mem = new Member("test2", "1234", "테스트2", "test2@nhnacademy.com", 30);
        Member mem2 = new Member("test1", "1234", "테스트1", "test1@nhnacademy.com", 25);
        memberService.createMember(mem);
        memberService.createMember(mem2);

        List<Member> getAllMembers = memberService.getAllMembers();
        Member member1 = getAllMembers.get(0);
        Member member2 = getAllMembers.get(1);


        System.out.println(String.format("* Get All Members Test:\n" +
                "* Number of members: %d\n" +
                "* Member ID: %s\n" +
                "* Member Name: %s\n" +
                "* Member Email: %s\n" +
                "* Member Age: %d\n" +
                "* Member ID: %s\n" +
                "* Member Name: %s\n" +
                "* Member Email: %s\n" +
                "* Member Age: %d", getAllMembers.size(), member1.getId(), member1.getName(), member1.getEmail(), member1.getAge(),
                member2.getId(), member2.getName(), member2.getEmail(), member2.getAge()));

    }

    public static void main(String[] args) {
        /**
         * TODO#4-0 테스트 메서드가 순서대로 실행됩니다.
         * MemberService 객체를 생성합니다.
         */
        MemberService memberService = new MemberServiceImpl(new MemoryMemberRepository());

        testCreateMember(memberService);
        System.out.println();

        testGetMember(memberService);
        System.out.println();

        testUpdateMember(memberService);
        System.out.println();

        testDeleteMember(memberService);
        System.out.println();

        testGetAllMembers(memberService);
    }


}
