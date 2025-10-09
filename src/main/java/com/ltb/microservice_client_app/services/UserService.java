package com.ltb.microservice_client_app.services;

import com.ltb.microservice_client_app.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class UserService {

    @Autowired
    @LoadBalanced
    RestTemplate restTemplate;

    @Autowired
    PasswordEncoder passwordEncoder;

    public User getUser(String username) {
        ResponseEntity<User> response =
                restTemplate.getForEntity(
                        "http://USER-MICROSERVICE/user/username/" + username, User.class);
        if (response.getStatusCode().is2xxSuccessful()
                && response.getBody() != null) {
            return response.getBody();
        } else {
            return null;
        }
    }

    public User createNewUser(User newUser) {

        newUser.setPassword(passwordEncoder.encode(newUser.getPassword()));

        ResponseEntity<User> response =
                restTemplate.postForEntity(
                        "http://USER-MICROSERVICE/user", newUser, User.class);
        if (response.getStatusCode().is2xxSuccessful()
                && response.getBody() != null) {
            return response.getBody();
        } else {
            return null;
        }
    }



}
