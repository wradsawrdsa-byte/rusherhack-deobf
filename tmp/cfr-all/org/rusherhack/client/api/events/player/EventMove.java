/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_243
 */
package org.rusherhack.client.api.events.player;

import net.minecraft.class_243;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public class EventMove
extends EventCancellable {
    private double ʐ;
    private double ŝ;
    private double B;
    private static String ѿ;

    public double getX() {
        return this.ʐ;
    }

    public void setY(double d2) {
        double d3;
        this.B = d3 = d2;
    }

    public class_243 getMotion() {
        return new class_243(this.ʐ, this.B, this.ŝ);
    }

    public void setX(double d2) {
        double d3;
        this.ʐ = d3 = d2;
    }

    public void setMotion(class_243 object) {
        EventMove eventMove = eventMove2;
        EventMove eventMove2 = object;
        Object object2 = object = eventMove;
        EventMove.setMotion(((class_243)eventMove2).field_1352, ((class_243)eventMove2).field_1351, ((class_243)eventMove2).field_1350);
    }

    public EventMove(class_243 object) {
        EventMove eventMove = eventMove2;
        EventMove eventMove2 = object;
        Object object2 = object = eventMove;
        Object object3 = object2;
        EventMove.setMotion((class_243)eventMove2);
    }

    public double getZ() {
        return this.ŝ;
    }

    public void setMotion(double d2, double d3, double d4) {
        double d5;
        double d6;
        double d7;
        EventMove eventMove = this;
        this.ʐ = d7 = d2;
        eventMove.B = d6 = d3;
        eventMove.ŝ = d5 = d4;
    }

    public void setZ(double d2) {
        double d3;
        this.ŝ = d3 = d2;
    }

    public double getY() {
        return this.B;
    }

    @Override
    public Stage getPreferredStage() {
        return Stage.PRE;
    }

    public static void x(String string) {
        ѿ = string;
    }

    public static String Ý() {
        return ѿ;
    }

    static {
        if (EventMove.Ý() != null) {
            EventMove.x("LDlXFb");
        }
    }
}

