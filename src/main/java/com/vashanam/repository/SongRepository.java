package com.vashanam.repository;

import com.vashanam.database.Database;
import com.vashanam.model.Song;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SongRepository {

    public void save(Song song) {

        String sql = """
                INSERT OR IGNORE INTO songs
                (title, artist, album, genre, file_path, duration, album_art)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection con = Database.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, song.getTitle());
            ps.setString(2, song.getArtist());
            ps.setString(3, song.getAlbum());
            ps.setString(4, song.getGenre());
            ps.setString(5, song.getFilePath());
            ps.setDouble(6, song.getDuration());
            ps.setBytes(7, song.getAlbumArt());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Song> findAll() {

        List<Song> songs = new ArrayList<>();

        String sql = "SELECT * FROM songs ORDER BY title";

        try (Connection con = Database.connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Song song = new Song();

                song.setId(rs.getInt("id"));
                song.setTitle(rs.getString("title"));
                song.setArtist(rs.getString("artist"));
                song.setAlbum(rs.getString("album"));
                song.setGenre(rs.getString("genre"));
                song.setFilePath(rs.getString("file_path"));
                song.setDuration(rs.getDouble("duration"));
                song.setAlbumArt(rs.getBytes("album_art"));

                songs.add(song);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return songs;
    }

    public List<Song> search(String keyword) {

        List<Song> songs = new ArrayList<>();

        String sql = """
                SELECT * FROM songs
                WHERE LOWER(title) LIKE LOWER(?)
                   OR LOWER(artist) LIKE LOWER(?)
                   OR LOWER(album) LIKE LOWER(?)
                ORDER BY title
                """;

        try (Connection con = Database.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String search = "%" + keyword + "%";

            ps.setString(1, search);
            ps.setString(2, search);
            ps.setString(3, search);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Song song = new Song();

                song.setId(rs.getInt("id"));
                song.setTitle(rs.getString("title"));
                song.setArtist(rs.getString("artist"));
                song.setAlbum(rs.getString("album"));
                song.setGenre(rs.getString("genre"));
                song.setFilePath(rs.getString("file_path"));
                song.setDuration(rs.getDouble("duration"));
                song.setAlbumArt(rs.getBytes("album_art"));

                songs.add(song);
            }

            System.out.println("Search Results : " + songs.size());

        } catch (Exception e) {
            e.printStackTrace();
        }

        return songs;
    }

    public Song findById(int id) {

        String sql = "SELECT * FROM songs WHERE id = ?";

        try (Connection con = Database.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Song song = new Song();

                song.setId(rs.getInt("id"));
                song.setTitle(rs.getString("title"));
                song.setArtist(rs.getString("artist"));
                song.setAlbum(rs.getString("album"));
                song.setGenre(rs.getString("genre"));
                song.setFilePath(rs.getString("file_path"));
                song.setDuration(rs.getDouble("duration"));
                song.setAlbumArt(rs.getBytes("album_art"));

                return song;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public void delete(int id) {

        String sql = "DELETE FROM songs WHERE id=?";

        try (Connection con = Database.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}