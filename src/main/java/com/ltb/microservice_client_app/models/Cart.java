package com.ltb.microservice_client_app.models;

import lombok.*;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Cart {

    private Long id;
    private String username;
    private List<CartItem> items;

}
