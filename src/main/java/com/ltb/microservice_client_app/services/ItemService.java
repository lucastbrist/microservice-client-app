package com.ltb.microservice_client_app.services;

import com.ltb.microservice_client_app.models.Item;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ItemService {

    @Autowired
    @LoadBalanced
    RestTemplate restTemplate;


    public Item[] getAllItems() {
        ResponseEntity<Item[]> response =
                restTemplate.getForEntity(
                        "http://ITEM-MICROSERVICE/item", Item[].class);
        if (response.getStatusCode().is2xxSuccessful()
                && response.getBody() != null) {
            return response.getBody();
        } else {
            return null;
        }
    }
}
