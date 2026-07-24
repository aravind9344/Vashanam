package com.vashanam.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {

    private static final String URL = "jdbc:sqlite:vashanam.db";


    public static Connection connect() throws SQLException {

        return DriverManager.getConnection(URL);

    }


    public static void initialize() {

        try (Connection connection = connect();
             Statement statement = connection.createStatement()) {


            // ================= SONGS TABLE =================

            statement.execute("""
                    CREATE TABLE IF NOT EXISTS songs(
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        title TEXT,
                        artist TEXT,
                        album TEXT,
                        genre TEXT,
                        file_path TEXT,
                        duration REAL,
                        album_art BLOB
                    );
                    """);



            // ================= FAVORITE DJ SLOTS =================

            statement.execute("""
                    CREATE TABLE IF NOT EXISTS favorite_slots(
                        slot_number INTEGER PRIMARY KEY,
                        song_id INTEGER
                    );
                    """);



            // ================= PLAYLIST TABLE =================

            statement.execute("""
                    CREATE TABLE IF NOT EXISTS playlists(
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        name TEXT NOT NULL
                    );
                    """);



            // ================= PLAYLIST SONGS TABLE =================

            statement.execute("""
                    CREATE TABLE IF NOT EXISTS playlist_songs(
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        playlist_id INTEGER,
                        song_id INTEGER
                    );
                    """);



            System.out.println("Database Initialized.");


        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}