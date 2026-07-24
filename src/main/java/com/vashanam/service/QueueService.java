package com.vashanam.service;

import com.vashanam.model.Song;

import java.util.ArrayList;
import java.util.List;


public class QueueService {

    private static final List<Song> queue = new ArrayList<>();
    private static int currentIndex = -1;

    public static void addSong(Song song) {

        queue.add(song);

        if (currentIndex == -1) {
            currentIndex = 0;
        }

    }

    public static Song getCurrentSong() {

        if (currentIndex >= 0 && currentIndex < queue.size()) {
            return queue.get(currentIndex);
        }

        return null;
    }

    public static Song next() {

        if (currentIndex < queue.size() - 1) {
            currentIndex++;
            return queue.get(currentIndex);
        }

        return null;
    }

    public static Song previous() {

        if (currentIndex > 0) {
            currentIndex--;
            return queue.get(currentIndex);
        }

        return null;
    }

    public static List<Song> getQueue() {
        return queue;
    }

    public static void clear() {
        queue.clear();
        currentIndex = -1;
    }

}