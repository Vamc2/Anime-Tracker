package com.codegnan.service;

import java.util.List;

import com.codegnan.exceptions.animeNotFoundException;
import com.codegnan.model.AnimeTracker;

public interface AnimeTrackerService {

    void AnimeTrackerAddanime(AnimeTracker AnimeTracker);

    List<AnimeTracker> AnimeTrackerViewAllanimes();

    AnimeTracker AnimeTrackerFindMaxepWatched();

    AnimeTracker AnimeTrackerepWatchedongByName(String AnimeName) throws animeNotFoundException;

    void AnimeTrackerUpdate(AnimeTracker AnimeTracker) throws animeNotFoundException;

    void AnimeTrackerDeleteByAnimeName(String AnimeName) throws animeNotFoundException;

}
