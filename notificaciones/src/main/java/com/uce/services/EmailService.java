package com.uce.services;

import com.uce.usercases.EmailUserCase;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EmailService {

    @Inject
    private EmailUserCase userCase;

    public void sendEmail(String emailDestino, String reservaId) {
        userCase.enviarConfirmacion(emailDestino, reservaId);
    }
    
}
