package com.vashanam.service;

public class DeepgramVoiceService {

    private static boolean listening = false;

    public static void startListening() {

        if (listening) {
            System.out.println("Already listening...");
            return;
        }

        listening = true;

        System.out.println("🎤 Deepgram listening started");

        Thread thread = new Thread(() -> {

            try {

                // Next step:
                // Connect microphone -> Deepgram WebSocket










            } catch (Exception e) {

                e.printStackTrace();

            }

        });

        thread.start();

    }


    public static void stopListening() {

        listening = false;

        System.out.println("🛑 Deepgram listening stopped");

    }

}