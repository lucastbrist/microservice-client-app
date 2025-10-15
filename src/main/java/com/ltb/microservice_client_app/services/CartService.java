package com.ltb.microservice_client_app.services;

import com.ltb.microservice_client_app.models.Cart;
import com.ltb.microservice_client_app.models.CartItem;
import com.ltb.microservice_client_app.models.Item;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class CartService {

    @Autowired
    private RestTemplate restTemplate;

    public Cart getCart(String username) {
        ResponseEntity<Cart> response =
                restTemplate.getForEntity(
                        "http://CART-MICROSERVICE/cart/" + username, Cart.class);
        if (response.getStatusCode().is2xxSuccessful()
                && response.getBody() != null) {
            return response.getBody();
        } else {
            return null;
        }
    }

    public void addCartItem(String username, Long cartItemId) {
        restTemplate.postForEntity("http://CART-MICROSERVICE/cart/" + username + "?item-id=" + cartItemId, null, Void.class);
    }

}
