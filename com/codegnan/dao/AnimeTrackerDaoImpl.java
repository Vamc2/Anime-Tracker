package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.exceptions.animeNotFoundException;
import com.codegnan.model.AnimeTracker;
import com.codegnan.util.dbConnection;

public class AnimeTrackerDaoImpl implements AnimeTrackerDao {

    @Override
    public void addanime(AnimeTracker AnimeTracker) {
        String sql = "insert into AnimeTracker values (?,?,?,?)";
        try (Connection con = dbConnection.getConnection();
                PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, AnimeTracker.getAnimeName());
            pst.setString(2, AnimeTracker.getcomments());
            pst.setInt(3, AnimeTracker.getepWatched());
            pst.setInt(4, AnimeTracker.getrating());
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<AnimeTracker> viewAllanimes() {
        String sql = "select * from AnimeTracker";
        List<AnimeTracker> AnimeTrackerList = new ArrayList<>();
        try (Connection con = dbConnection.getConnection();
                PreparedStatement pst = con.prepareStatement(sql)) {
            ResultSet res = pst.executeQuery();
            while (res.next()) {
                AnimeTracker sp = new AnimeTracker(res.getString(1), res.getString(2), res.getInt(3), res.getInt(4));

                AnimeTrackerList.add(sp);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return AnimeTrackerList;
    }

    @Override
    public AnimeTracker findMaxepWatched() {
        String sql = "select * from AnimeTracker where epWatched=(select max(epWatched) from AnimeTracker)";
        AnimeTracker sp = new AnimeTracker();
        try (Connection con = dbConnection.getConnection();
                PreparedStatement pst = con.prepareStatement(sql)) {
            ResultSet res = pst.executeQuery();
            if (res.next()) {
                sp.setAnimeName(res.getString(1));
                sp.setcomments(res.getString(2));
                sp.setepWatched(res.getInt(3));
                sp.setrating(res.getInt(4));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return sp;
    }

    @Override
    public AnimeTracker epWatchedongByName(String AnimeName) throws animeNotFoundException {
        String sql = "select * from AnimeTracker where AnimeName=?";
        AnimeTracker sp = new AnimeTracker();
        try (Connection con = dbConnection.getConnection();
                PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, AnimeName);
            ResultSet res = pst.executeQuery();
            if (res.next()) {
                sp.setAnimeName(res.getString(1));
                sp.setcomments(res.getString(2));
                sp.setepWatched(res.getInt(3));
                sp.setrating(res.getInt(4));
            } else {
                throw new animeNotFoundException("cannot find anime with name: " + AnimeName);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return sp;

    }

    @Override
    public void update(AnimeTracker AnimeTracker) throws animeNotFoundException {
        String sql = "update AnimeTracker set comments=?,epWatched=?,rating=? where AnimeName=?";
        try (Connection con = dbConnection.getConnection();
                PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, AnimeTracker.getcomments());
            pst.setInt(2, AnimeTracker.getepWatched());
            pst.setInt(3, AnimeTracker.getrating());
            pst.setString(4, AnimeTracker.getAnimeName());

            int rowsAffected = pst.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("upadted successfully" + AnimeTracker);
            } else {
                throw new animeNotFoundException("anime with name - " + AnimeTracker.getAnimeName() + " not found");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    @Override
    public void deleteByAnimeName(String AnimeName) throws animeNotFoundException {
        String sql = "delete from AnimeTracker where AnimeName=?";
        try (Connection con = dbConnection.getConnection();
                PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, AnimeName);
            int rowsAffected = pst.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("anime with name - " + AnimeName + " successfully deleted");
            } else {
                throw new animeNotFoundException("anime with name - " + AnimeName + " not found");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
