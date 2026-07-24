package com.vashanam.repository;

import com.vashanam.database.Database;
import com.vashanam.model.Playlist;
import com.vashanam.model.Song;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlaylistRepository {


    // Create Playlist
    public void save(Playlist playlist) {

        String sql = """
                INSERT INTO playlists(name)
                VALUES(?)
                """;

        try(Connection connection = Database.connect();
            PreparedStatement statement = connection.prepareStatement(sql)) {


            statement.setString(1, playlist.getName());

            statement.executeUpdate();


        } catch(Exception e) {

            e.printStackTrace();

        }

    }



    // Get all playlists
    public List<Playlist> findAll() {

        List<Playlist> playlists = new ArrayList<>();

        String sql = "SELECT * FROM playlists";


        try(Connection connection = Database.connect();
            Statement statement = connection.createStatement();
            ResultSet result = statement.executeQuery(sql)) {


            while(result.next()) {

                Playlist playlist = new Playlist();

                playlist.setId(result.getInt("id"));
                playlist.setName(result.getString("name"));

                playlists.add(playlist);

            }


        } catch(Exception e) {

            e.printStackTrace();

        }


        return playlists;

    }




    // Add song to playlist
    public void addSong(int playlistId, int songId) {


        String sql = """
                INSERT INTO playlist_songs(
                    playlist_id,
                    song_id
                )
                VALUES(?,?)
                """;


        try(Connection connection = Database.connect();
            PreparedStatement statement = connection.prepareStatement(sql)) {


            statement.setInt(1, playlistId);
            statement.setInt(2, songId);

            statement.executeUpdate();


        } catch(Exception e) {

            e.printStackTrace();

        }

    }




    // Get songs from playlist
    public List<Song> getSongs(int playlistId) {


        List<Song> songs = new ArrayList<>();


        String sql = """
                SELECT songs.*
                FROM songs
                JOIN playlist_songs
                ON songs.id = playlist_songs.song_id
                WHERE playlist_songs.playlist_id = ?
                """;


        try(Connection connection = Database.connect();
            PreparedStatement statement = connection.prepareStatement(sql)) {


            statement.setInt(1, playlistId);


            ResultSet result = statement.executeQuery();


            while(result.next()) {


                Song song = new Song();

                song.setId(result.getInt("id"));
                song.setTitle(result.getString("title"));
                song.setArtist(result.getString("artist"));
                song.setAlbum(result.getString("album"));
                song.setGenre(result.getString("genre"));
                song.setFilePath(result.getString("file_path"));
                song.setDuration(result.getDouble("duration"));


                songs.add(song);

            }


        } catch(Exception e) {

            e.printStackTrace();

        }


        return songs;

    }

}