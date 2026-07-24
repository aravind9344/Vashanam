package com.vashanam.repository;

import com.vashanam.database.Database;
import com.vashanam.model.FavoriteSlot;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class FavoriteRepository {

    public void save(FavoriteSlot slot) {

        String sql = """
                INSERT OR REPLACE INTO favorite_slots
                (slot_number, song_id)
                VALUES (?, ?)
                """;

        try (Connection con = Database.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, slot.getSlotNumber());
            ps.setInt(2, slot.getSongId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public FavoriteSlot findBySlot(int slotNumber) {

        String sql = """
                SELECT * FROM favorite_slots
                WHERE slot_number = ?
                """;

        try (Connection con = Database.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, slotNumber);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                FavoriteSlot slot = new FavoriteSlot();

                slot.setSlotNumber(rs.getInt("slot_number"));
                slot.setSongId(rs.getInt("song_id"));

                return slot;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
    public void delete(int slotNumber) {

        String sql = "DELETE FROM favorite_slots WHERE slot_number = ?";

        try (Connection con = Database.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, slotNumber);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}