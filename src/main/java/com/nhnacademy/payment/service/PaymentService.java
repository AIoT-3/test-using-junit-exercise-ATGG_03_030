package com.nhnacademy.payment.service;

import com.nhnacademy.cart.adaptor.CartAdaptor;
import com.nhnacademy.cart.domain.Cart;
import com.nhnacademy.login.adaptor.LoginAdaptor;
import com.nhnacademy.login.adaptor.impl.LoginApiAdaptor;
import com.nhnacademy.login.domain.LoginRequest;
import com.nhnacademy.login.domain.LoginResponse;
import com.nhnacademy.member.domain.Member;
import com.nhnacademy.member.service.MemberService;

public class PaymentService {

    private final LoginAdaptor loginAdaptor;
    private final CartAdaptor cartAdaptor;
    private final MemberService memberService;

    public PaymentService(LoginAdaptor loginAdaptor, CartAdaptor cartAdaptor, MemberService memberService) {
        //TODO#4-1 LoginAdaptor, CartAdaptor, MemberService 를 초기화합니다.
        this.loginAdaptor = loginAdaptor;
        this.cartAdaptor = cartAdaptor;
        this.memberService = memberService;
    }

    public void payWithMoney(String memberId, String password){
        //TODO#4-2 현금결제를 구현합니다. mockito를 활용한 테스트 코드 작성
        //로그인
        LoginResponse loginResponse =  loginAdaptor.doLogin(new LoginRequest(memberId, password));
        //회원조회
        Member member = memberService.getMember(loginResponse.getMemberId());
        //장바구니 조회
        Cart cart = cartAdaptor.getCart(loginResponse.getMemberId(), loginResponse.getCartId());
        //현금결제 구현
        member.payWithMoney(cart.getTotalPrice());

    }

    public void payWithPoint(String memberId, String password){
        //TODO#4-3 포인트결제를 구현합니다. mockito를 활용한 테스트 코드 작성
        //로그인
        LoginResponse loginResponse =  loginAdaptor.doLogin(new LoginRequest(memberId, password));
        //회원조회
        Member member = memberService.getMember(loginResponse.getMemberId());
        //장바구니 조회
        Cart cart = cartAdaptor.getCart(loginResponse.getMemberId(), loginResponse.getCartId());
        //포인트결제 구현
        member.payWithPoint(cart.getTotalPrice());
    }

}
