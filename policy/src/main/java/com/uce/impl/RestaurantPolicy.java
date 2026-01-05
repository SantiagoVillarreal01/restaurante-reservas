package com.uce.impl;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class RestaurantPolicy {

    public int capacidadMaxima() {
        return 100;
    }

    public int numeroMesas() {
        return 20;
    }

    public int comensalesPorMesa() {
        return capacidadMaxima() / numeroMesas();
    }

    public String email() {
        return "santiagovillarreal4138@gmail.com";
    }

    public String password() {
        return System.getenv("EMAIL_PASS");
    }

}