package com.codegnan.dao;

import java.util.List;

import com.codegnan.exceptions.animeNotFoundException;
import com.codegnan.model.AnimeTracker;

public interface AnimeTrackerDao {

    void addanime(AnimeTracker AnimeTracker);

    List<AnimeTracker> viewAllanimes();

    AnimeTracker findMaxepWatched();

    AnimeTracker epWatchedongByName(String AnimeName) throws animeNotFoundException;

    void update(AnimeTracker AnimeTracker) throws animeNotFoundException;

    void deleteByAnimeName(String AnimeName) throws animeNotFoundException;

}
