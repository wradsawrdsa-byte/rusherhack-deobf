/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.system.waypoint;

import java.util.List;
import org.rusherhack.client.api.system.waypoint.Waypoint;

public interface IWaypointManager {
    public void addWaypoint(Waypoint var1);

    public List<Waypoint> getWaypoints();

    public Waypoint getWaypointForCurrentServer(String var1);

    public void removeWaypoint(Waypoint var1);

    public List<Waypoint> getWaypointsForServer(String var1);
}

