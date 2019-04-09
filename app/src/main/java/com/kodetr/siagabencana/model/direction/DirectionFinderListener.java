package com.kodetr.siagabencana.model.direction;

import java.util.List;

/**
 * Created by kodetr on 01/04/19.
 */
public interface DirectionFinderListener {
    void onDirectionFinderStart();

    void onDirectionFinderSuccess(List<Route> route);
}
