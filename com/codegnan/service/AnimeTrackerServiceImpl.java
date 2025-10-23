package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.*;
import com.codegnan.exceptions.animeNotFoundException;
import com.codegnan.model.AnimeTracker;

public class AnimeTrackerServiceImpl implements AnimeTrackerService {

    AnimeTrackerDao sp = new AnimeTrackerDaoImpl();

    @Override
    public void AnimeTrackerAddanime(AnimeTracker AnimeTracker) {
        sp.addanime(AnimeTracker);
    }

    @Override
    public List<AnimeTracker> AnimeTrackerViewAllanimes() {
        return sp.viewAllanimes();
    }

    @Override
    public AnimeTracker AnimeTrackerFindMaxepWatched() {
        return sp.findMaxepWatched();
    }

    @Override
    public AnimeTracker AnimeTrackerepWatchedongByName(String AnimeName) throws animeNotFoundException {
        return sp.epWatchedongByName(AnimeName);
    }

    @Override
    public void AnimeTrackerUpdate(AnimeTracker AnimeTracker) throws animeNotFoundException {
        sp.update(AnimeTracker);
    }

    @Override
    public void AnimeTrackerDeleteByAnimeName(String AnimeName) throws animeNotFoundException {
        sp.deleteByAnimeName(AnimeName);
    }

}
