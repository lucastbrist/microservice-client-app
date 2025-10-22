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
        ResponseEntity<Cart> response = restTemplate.postForEntity(
                            "http://CART-MICROSERVICE/cart/" + username + "?item-id=" + cartItemId, Item.class, Cart.class);
    }

    public void minusCartItem(String username, Long cartItemId, int amount) {
        Cart response = restTemplate.patchForObject(
                "http://CART-MICROSERVICE/cart/" + username + "/" + cartItemId + "?amount=" + amount, Item.class, Cart.class);
    }


    public List<CartItem> enrichCart(String username) {
        Cart cart = this.getCart(username);

        if (cart == null || cart.getItems() == null) {
            return new ArrayList<>();
        } else {

            List<CartItem> enrichedItems = new ArrayList<>();

            for (CartItem cartItem : cart.getItems()) {
                Item item = restTemplate.getForObject("http://ITEM-MICROSERVICE/item/" + cartItem.getItemId(), Item.class);

                CartItem enrichedItem = new CartItem(
                        cartItem.getId(),
                        item.getId(),
                        item.getName(),
                        item.getDescription(),
                        cartItem.getAmount()
                );

                enrichedItems.add(enrichedItem);
            }

            return enrichedItems;
        }

    }

}
