package com.ltb.microservice_client_app.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CartItem {

    @JsonProperty("cartItemId")
    private Long id;
    private Long itemId;
    private String name;
    private String description;
    private Integer amount;
}