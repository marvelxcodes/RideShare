package com.marvelxcodes.rideshare.model;

import java.util.UUID;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("User")
public class UserModel {

    @Id
    UUID id;

    String username;
    String password;
    String role; // (ROLE_USER, ROLE_DRIVER)
}
