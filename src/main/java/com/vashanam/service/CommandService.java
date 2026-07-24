package com.vashanam.service;

import com.vashanam.model.Song;
import com.vashanam.repository.SongRepository;

import java.util.List;

public class CommandService {

    private static final SongRepository repository = new SongRepository();

    public static void execute(String command) {

        command = command.toLowerCase().trim();

        System.out.println("Command : " + command);

        // ================= PAUSE =================

        if (command.contains("pause")) {
            MusicPlayerService.pause();
            return;
        }

        // ================= RESUME =================

        if (command.contains("resume")) {
            MusicPlayerService.resume();
            return;
        }

        // ================= STOP =================

        if (command.contains("stop")) {
            MusicPlayerService.stop();
            return;
        }

        // ================= NEXT =================

        if (command.contains("next")) {
            System.out.println("Next Song");
            return;
        }

        // ================= PREVIOUS =================

        if (command.contains("previous")) {
            System.out.println("Previous Song");
            return;
        }

        // ================= REMOVE "PLAY" =================

        if (command.startsWith("play ")) {
            command = command.substring(5).trim();
        }

        // ================= SEARCH SONG =================

        List<Song> songs = repository.search(command);

        if (!songs.isEmpty()) {

            Song song = songs.get(0);

            System.out.println("Playing : " + song.getTitle());
            System.out.println("File Path : " + song.getFilePath());

            MusicPlayerService.play(song.getFilePath());

            return;
        }

        // ================= SONG NOT FOUND =================

        System.out.println("Song not found.");
    }
}