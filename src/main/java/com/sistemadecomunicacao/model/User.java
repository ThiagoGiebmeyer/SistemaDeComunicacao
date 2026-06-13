package com.sistemadecomunicacao.model;

import java.security.KeyPair;

public class User {

    private final String name;
    private final String email;
    private final KeyPair keyPair;
    private final Certificate certificate;

    public User(String name, String email, KeyPair keyPair, Certificate certificate) {
        this.name = name;
        this.email = email;
        this.keyPair = keyPair;
        this.certificate = certificate;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public KeyPair getKeyPair() {
        return keyPair;
    }

    public Certificate getCertificate() {
        return certificate;
    }
}