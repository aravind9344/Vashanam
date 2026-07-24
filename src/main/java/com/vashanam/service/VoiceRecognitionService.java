package com.vashanam.service;

import org.vosk.Model;
import org.vosk.Recognizer;

import javax.sound.sampled.*;

public class VoiceRecognitionService {

    private static final String MODEL_PATH =
            "C:\\Users\\sarav\\Vashanam\\src\\main\\java\\com\\vashanam\\model\\vosk-model-small-en-us-0.15";

    private static Model model;

    static {
        try {
            model = new Model(MODEL_PATH);
            System.out.println("✅ Vosk model loaded.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void startListening() {

        new Thread(() -> {

            try {

                AudioFormat format =
                        new AudioFormat(16000,16,1,true,false);

                TargetDataLine microphone =
                        (TargetDataLine) AudioSystem.getLine(
                                new DataLine.Info(TargetDataLine.class, format));

                microphone.open(format);
                microphone.start();

                Recognizer recognizer =
                        new Recognizer(model,16000);

                byte[] buffer = new byte[4096];

                System.out.println("🎤 Listening...");

                while (true) {

                    int bytesRead =
                            microphone.read(buffer,0,buffer.length);

                    if(recognizer.acceptWaveForm(buffer,bytesRead)){

                        String text = recognizer.getResult()
                                .replace("{","")
                                .replace("}","")
                                .replace("\"text\"","")
                                .replace(":","")
                                .replace("\"","")
                                .trim();

                        if(!text.isBlank()){

                            System.out.println("You said : " + text);

                            CommandService.execute(text);

                            break;
                        }
                    }
                }

                recognizer.close();

                microphone.stop();
                microphone.close();

            }
            catch(Exception e){
                e.printStackTrace();
            }

        }).start();

    }
}