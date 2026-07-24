package com.vashanam.service;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class WhisperVoiceService {

    public static String startListening() {

        try {

            System.out.println("🎤 Recording...");

            AudioFormat format = new AudioFormat(
                    16000,
                    16,
                    1,
                    true,
                    false
            );

            DataLine.Info info =
                    new DataLine.Info(TargetDataLine.class, format);

            TargetDataLine microphone =
                    (TargetDataLine) AudioSystem.getLine(info);

            microphone.open(format);
            microphone.start();

            AudioInputStream audioStream =
                    new AudioInputStream(microphone);

            File wavFile = new File("voice.wav");

            Thread recorder = new Thread(() -> {

                try {

                    AudioSystem.write(
                            audioStream,
                            AudioFileFormat.Type.WAVE,
                            wavFile
                    );

                } catch (IOException e) {
                    e.printStackTrace();
                }

            });

            recorder.start();

            // Record for 5 seconds
            Thread.sleep(5000);

            microphone.stop();
            microphone.close();

            System.out.println("Recording Finished.");

            ProcessBuilder builder = new ProcessBuilder(

                    "python",
                    "-m",
                    "whisper",
                    "voice.wav",
                    "--model",
                    "turbo"

            );

            builder.redirectErrorStream(true);

            Process process = builder.start();

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream())
            );

            String line;
            String command = "";

            while ((line = reader.readLine()) != null) {

                System.out.println(line);

                if (line.contains("-->")) {

                    int index = line.indexOf("]");
                    if (index != -1) {
                        command = line.substring(index + 1).trim();
                    }

                }

            }

            process.waitFor();

            System.out.println("Command : " + command);

            return command;
        } catch (Exception e) {

            e.printStackTrace();
            return "";

        }

    }

}