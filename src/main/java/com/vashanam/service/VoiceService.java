package com.vashanam.service;


import org.springframework.stereotype.Service;

@Service
public class VoiceService {

    public void startListening() {

        System.out.println("🎤 Voice service started");

        new Thread(() -> {

            VoiceRecognitionService.startListening();

        }).start();

    }

}