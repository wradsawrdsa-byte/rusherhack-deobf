/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_332
 *  net.minecraft.class_437
 *  org.joml.Matrix3x2fStack
 */
package org.rusherhack.client.api.events.render;

import net.minecraft.class_332;
import net.minecraft.class_437;
import org.joml.Matrix3x2fStack;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventRenderScreen
extends EventCancellable {
    private final class_437 Ϙ;
    private int ϕ;
    private final class_332 ϩ;
    private int Ȟ;
    private final float ɲ;

    public int getMouseX() {
        return this.ϕ;
    }

    public class_437 getScreen() {
        return this.Ϙ;
    }

    public int getMouseY() {
        return this.Ȟ;
    }

    @Override
    public Stage getPreferredStage() {
        return Stage.POST;
    }

    public void setMouseX(int n) {
        int n2;
        int n3 = n;
        EventRenderScreen eventRenderScreen = this;
        eventRenderScreen.ϕ = n2 = n3;
    }

    public class_332 getGraphics() {
        return this.ϩ;
    }

    public Matrix3x2fStack getMatrixStack() {
        class_332 class_3322 = this.ϩ;
        return class_332.method_51448();
    }

    public void setMouseY(int n) {
        int n2;
        int n3 = n;
        EventRenderScreen eventRenderScreen = this;
        eventRenderScreen.Ȟ = n2 = n3;
    }

    public EventRenderScreen(class_437 class_4372, class_332 class_3322, int n, int n2, float f) {
        int n3;
        int n4;
        EventRenderScreen eventRenderScreen;
        float f2 = f;
        EventRenderScreen eventRenderScreen2 = eventRenderScreen = this;
        EventRenderScreen eventRenderScreen3 = eventRenderScreen;
        eventRenderScreen.Ϙ = class_4372;
        eventRenderScreen3.ϩ = class_3322;
        eventRenderScreen3.ϕ = n4 = n;
        eventRenderScreen2.Ȟ = n3 = n2;
        eventRenderScreen2.ɲ = f2;
    }

    public float getPartialTick() {
        return this.ɲ;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }
}

