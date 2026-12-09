/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_243
 *  net.minecraft.class_746
 */
package org.rusherhack.client.api.events.player;

import net.minecraft.class_243;
import net.minecraft.class_746;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;

public final class EventPlayerUpdate
extends EventCancellable {
    private double ͷ;
    private float ϣ;
    private double Ϟ;
    private boolean Ҩ;
    private final class_746 ȇ;
    private float ӳ;
    private boolean Ј;
    private double з;

    public double getZ() {
        return this.Ϟ;
    }

    public void setOnGround(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        EventPlayerUpdate eventPlayerUpdate = this;
        eventPlayerUpdate.Ј = bl2 = bl3;
    }

    public void setZ(double d2) {
        double d3;
        this.Ϟ = d3 = d2;
    }

    public void setHorizontalCollision(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        EventPlayerUpdate eventPlayerUpdate = this;
        eventPlayerUpdate.Ҩ = bl2 = bl3;
    }

    public float getPitch() {
        return this.ӳ;
    }

    public void setYaw(float f) {
        float f2;
        float f3 = f;
        EventPlayerUpdate eventPlayerUpdate = this;
        eventPlayerUpdate.ϣ = f2 = f3;
    }

    public void setY(double d2) {
        double d3;
        this.з = d3 = d2;
    }

    public float getYaw() {
        return this.ϣ;
    }

    public double getX() {
        return this.ͷ;
    }

    public void setPitch(float f) {
        float f2;
        float f3 = f;
        EventPlayerUpdate eventPlayerUpdate = this;
        eventPlayerUpdate.ӳ = f2 = f3;
    }

    public EventPlayerUpdate(class_746 object) {
        boolean bl;
        boolean bl2;
        double d2;
        double d3;
        double d4;
        float f;
        float f2;
        EventPlayerUpdate eventPlayerUpdate = eventPlayerUpdate2;
        EventPlayerUpdate eventPlayerUpdate2 = object;
        object = eventPlayerUpdate;
        String string = EventMove.Ý();
        Object object2 = object;
        Object object3 = object2;
        Object object4 = object2;
        Object object5 = object2;
        EventPlayerUpdate eventPlayerUpdate3 = eventPlayerUpdate2;
        Object object6 = object;
        object6.ȇ = eventPlayerUpdate2;
        class_243 class_2432 = class_746.method_73189();
        eventPlayerUpdate3.ϣ = f2 = class_746.method_36454();
        eventPlayerUpdate2.ӳ = f = class_746.method_36455();
        eventPlayerUpdate3.ͷ = d4 = class_2432.field_1352;
        ((EventPlayerUpdate)object6).з = d3 = class_2432.field_1351;
        ((EventPlayerUpdate)object2).Ϟ = d2 = class_2432.field_1350;
        eventPlayerUpdate2.Ј = bl2 = class_746.method_24828();
        ((EventPlayerUpdate)object2).Ҩ = bl = ((class_746)eventPlayerUpdate2).field_5976;
        Object object7 = object2;
        if (object7 != null) {
            Setting.Ǭ(true);
        }
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public boolean isOnGround() {
        return this.Ј;
    }

    @Override
    public Stage getPreferredStage() {
        return Stage.PRE;
    }

    public class_746 getPlayer() {
        return this.ȇ;
    }

    public void setX(double d2) {
        double d3;
        this.ͷ = d3 = d2;
    }

    public double getY() {
        return this.з;
    }

    public boolean getHorizontalCollision() {
        return this.Ҩ;
    }
}

