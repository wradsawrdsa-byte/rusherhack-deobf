/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_10185
 *  net.minecraft.class_640
 */
package org.rusherhack.client.api.system;

import java.util.Collection;
import net.minecraft.class_10185;
import net.minecraft.class_640;

public interface IServerState {
    public float getPing();

    public int getPlayerSlot();

    default public float getTPS() {
        IServerState iServerState = this;
        return IServerState.getTPS(3 >> 1);
    }

    public float getPlayerPitch();

    public float getPlayerYaw();

    public Collection<class_640> getOnlinePlayers();

    public long getLastUpdate();

    public float getTPS(boolean var1);

    public double getPlayerY();

    public class_10185 getInput();

    public boolean isPlayerSprinting();

    public double getPlayerX();

    public double getPlayerZ();

    public String getServerIP();

    public boolean isPlayerSneaking();
}

