package com.vashanam.service;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.io.File;

public class MusicPlayerService {


    private static MediaPlayer player;

    public static void play(String filePath) {

        System.out.println("Trying to play: " + filePath);

        File file = new File(filePath);

        if (!file.exists()) {
            System.out.println("❌ File does not exist!");
            System.out.println(file.getAbsolutePath());
            return;
        }

        stop();

        Media media = new Media(file.toURI().toString());

        player = new MediaPlayer(media);

        player.setOnReady(() -> {
            System.out.println("Loaded : " + file.getName());
        });

        player.play();
    }

    public static void pause() {


        if(player != null) {

            player.pause();

            System.out.println("Paused");

        }
        else {

            System.out.println("No player");

        }

    }



    public static void resume() {


        if(player != null) {

            player.play();
            player.setOnPlaying(() -> {

                System.out.println("Playing started");

            });

            System.out.println("Resumed");

        }

    }



    public static void stop() {


        if(player != null) {


            player.stop();

            player.dispose();

            player = null;


            System.out.println("Stopped");

        }

    }



    public static MediaPlayer getPlayer() {

        return player;

    }

}