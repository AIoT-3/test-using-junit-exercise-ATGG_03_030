package com.nhnacademy.cart.adaptor.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nhnacademy.cart.adaptor.CartAdaptor;
import com.nhnacademy.cart.domain.Cart;

import com.nhnacademy.cart.domain.Product;
import com.nhnacademy.cart.exception.CartException;
import com.nhnacademy.login.exception.UnauthorizedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class CartApiAdaptor implements CartAdaptor {

    private final static Logger log = LoggerFactory.getLogger(CartApiAdaptor.class);
    private final String API_URL = "http://220.67.216.11:8000";

    private final ObjectMapper objectMapper;
    private final HttpClient httpClient;

    public CartApiAdaptor(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(2))
                .build();
    }

    //TODO#3-2 - 장바구니 api 구현, 테스트 코드 작성 (필수)
    @Override
    public Cart getCart(String memberId, Long cartId) {
        Cart cart = new Cart(memberId, cartId);

        String apiUrl = API_URL + "/api/nhnmart/shopping-cart/" + cartId;

        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(apiUrl))
                .header("Content-Type", "application/json")
                .header("X-USER-ID", memberId)
                .GET()
                .build();

        try{
            HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

            if(response.statusCode() == 200) {
                Product[] products = objectMapper.readValue(response.body(), Product[].class);

                for(Product product : products) {
                    cart.addProduct(product);
                }
                log.debug("장바구니 조회 성공. 총{}개를 불러왔습니다.", products.length);
                return cart;
            }else if(response.statusCode() == 401){
                throw new UnauthorizedException();
            }else if(response.statusCode() == 404) {
                throw new CartException();
            }
            else {
                log.error("장바구니 조회 실패. 상태코드: {}", response.statusCode());
                throw new RuntimeException("예상치 못한 장바구니 불러오기 오류 발생");
            }
        } catch (IOException | InterruptedException e) {
            if(e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            throw new RuntimeException(e);
        }
    }

}
