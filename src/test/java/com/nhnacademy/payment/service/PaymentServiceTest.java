package com.nhnacademy.payment.service;

import com.nhnacademy.cart.adaptor.CartAdaptor;
import com.nhnacademy.cart.adaptor.impl.CartApiAdaptor;
import com.nhnacademy.cart.domain.Cart;
import com.nhnacademy.login.adaptor.LoginAdaptor;
import com.nhnacademy.login.adaptor.impl.LoginApiAdaptor;
import com.nhnacademy.login.domain.LoginRequest;
import com.nhnacademy.login.domain.LoginResponse;
import com.nhnacademy.member.domain.Member;
import com.nhnacademy.member.service.MemberService;
import com.nhnacademy.member.service.impl.MemberServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.*;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class PaymentServiceTest {
    private LoginAdaptor loginAdaptor = Mockito.mock(LoginApiAdaptor.class);
    private CartAdaptor cartAdaptor = Mockito.mock(CartApiAdaptor.class);
    private MemberService memberService = Mockito.mock(MemberServiceImpl.class);
    private PaymentService paymentService = new PaymentService(loginAdaptor, cartAdaptor, memberService);

    private static Member member;
    private LoginResponse loginResponse = Mockito.mock(LoginResponse.class);
    private Cart cart = Mockito.mock(Cart.class);

    @BeforeEach
    void setUp() {
        member = new Member("testUser", "password", "테스트", "dkwa@gmail.com", 20);
    }

    @Test
    void payWithMoney_success() {
        String memberId = "testUser";
        String password = "password";
        int totalPrice = 500_000;

        when(loginAdaptor.doLogin(any(LoginRequest.class))).thenReturn(loginResponse);
        when(loginResponse.getMemberId()).thenReturn(memberId);
        when(loginResponse.getCartId()).thenReturn(1L);

        when(memberService.getMember(memberId)).thenReturn(member);

        when(cartAdaptor.getCart(eq(memberId), any())).thenReturn(cart);
        when(cart.getTotalPrice()).thenReturn(totalPrice);

        paymentService.payWithMoney(memberId, password);

        Assertions.assertEquals(500_000, member.getMoney());
    }

    @Test
    void payWithPoint_success() {
        String memberId = "pointUser";
        String password = "password";
        int totalPrice = 3000;

        when(loginAdaptor.doLogin(any(LoginRequest.class))).thenReturn(loginResponse);
        when(loginResponse.getMemberId()).thenReturn(memberId);
        when(loginResponse.getCartId()).thenReturn(1L);

        when(memberService.getMember(memberId)).thenReturn(member);

        when(cartAdaptor.getCart(eq(memberId), any())).thenReturn(cart);
        when(cart.getTotalPrice()).thenReturn(totalPrice);

        paymentService.payWithPoint(memberId, password);

        Assertions.assertEquals(997000, member.getPoint());
    }
}
