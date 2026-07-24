package com.vashanam.service;

import com.mpatric.mp3agic.ID3v2;
import com.mpatric.mp3agic.Mp3File;
import com.vashanam.model.Song;
import com.vashanam.repository.SongRepository;

import java.io.File;

public class SongImportService {

    private final SongRepository repository = new SongRepository();

    public void importFolder(String folderPath) {

        File folder = new File(folderPath);

        if (!folder.exists() || !folder.isDirectory()) {
            return;
        }

        File[] files = folder.listFiles();

        if (files == null) {
            return;
        }

        for (File file : files) {

            if (!file.isFile() ||
                    !file.getName().toLowerCase().endsWith(".mp3")) {
                continue;
            }

            try {

                Song song = new Song();

                Mp3File mp3 = new Mp3File(file);

                String fileName = file.getName();
                fileName = fileName.substring(0, fileName.lastIndexOf("."));

                // Default values
                song.setTitle(fileName);
                song.setArtist("Unknown");
                song.setAlbum("Unknown");
                song.setGenre("Unknown");
                song.setDuration(mp3.getLengthInSeconds());
                song.setFilePath(file.getAbsolutePath());

                // Read ID3 Metadata
                if (mp3.hasId3v2Tag()) {

                    ID3v2 tag = mp3.getId3v2Tag();
                    // Album Cover
                    if (tag.getAlbumImage() != null) {
                        song.setAlbumArt(tag.getAlbumImage());
                    }


                    if (tag.getTitle() != null && !tag.getTitle().isBlank()) {
                        song.setTitle(tag.getTitle());
                    }

                    if (tag.getArtist() != null && !tag.getArtist().isBlank()) {
                        song.setArtist(tag.getArtist());
                    }

                    if (tag.getAlbum() != null && !tag.getAlbum().isBlank()) {
                        song.setAlbum(tag.getAlbum());
                    }

                    if (tag.getGenreDescription() != null &&
                            !tag.getGenreDescription().isBlank()) {

                        song.setGenre(tag.getGenreDescription());

                    }

                }

                repository.save(song);

                System.out.println("----------------------------------");
                System.out.println("Imported : " + song.getTitle());
                System.out.println("Artist   : " + song.getArtist());
                System.out.println("Album    : " + song.getAlbum());
                System.out.println("Genre    : " + song.getGenre());
                System.out.println("Duration : " + song.getDuration());
                System.out.println("----------------------------------");

            } catch (Exception e) {

                System.out.println("Failed : " + file.getName());
                e.printStackTrace();

            }

        }

        System.out.println("✅ Import Completed");

    }

}