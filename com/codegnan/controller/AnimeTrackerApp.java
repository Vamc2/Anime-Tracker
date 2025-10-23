package com.codegnan.controller;

import java.util.ArrayList;
import java.util.List;

import com.codegnan.exceptions.animeNotFoundException;
import com.codegnan.model.AnimeTracker;
import com.codegnan.service.AnimeTrackerService;
import com.codegnan.service.AnimeTrackerServiceImpl;

public class AnimeTrackerApp {
    public static void main(String[] args) {

        AnimeTrackerService sp = new AnimeTrackerServiceImpl();

        // add
        sp.AnimeTrackerAddanime(new AnimeTracker("FMA B1", "Great pacing", 64, 10));
        sp.AnimeTrackerAddanime(new AnimeTracker("AOT1", "Thriller with good twists", 94, 10));
        sp.AnimeTrackerAddanime(new AnimeTracker("Mushishi1", "Asthetic atmosphere", 25, 10));
        sp.AnimeTrackerAddanime(new AnimeTracker("Charlotte1", "Ep 7 is best of all time", 12, 10));

        // select all
        List<AnimeTracker> list = new ArrayList<>(sp.AnimeTrackerViewAllanimes());
        for (AnimeTracker a : list) {
            System.out.println(
                    a.getAnimeName() + "\t" + a.getcomments() + "\t" + a.getepWatched() + "\t" + a.getrating());
        }

        // select with name aot
        try {
            System.out.println(sp.AnimeTrackerepWatchedongByName("AOT"));
        } catch (animeNotFoundException e) {
            e.printStackTrace();
        }

        // find most watched anime
        System.out.println(sp.AnimeTrackerFindMaxepWatched());

        // update aot to
        try {
            sp.AnimeTrackerUpdate(new AnimeTracker("AOT", "Astonishing", 95, 9));

        } catch (animeNotFoundException e) {
            e.printStackTrace();
        }

        // delete charlotte
        try {
            sp.AnimeTrackerDeleteByAnimeName("Charlotte1");
        } catch (animeNotFoundException e) {
            e.printStackTrace();
        }

    }

}
