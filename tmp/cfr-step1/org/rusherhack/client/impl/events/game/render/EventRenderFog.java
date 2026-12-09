/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_758$class_4596
 */
package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_758;
import org.rusherhack.client.impl.events.game.render.ɶ;
import org.rusherhack.core.event.type.Event;

public final class EventRenderFog
extends Event {
    private float ɟ;
    private float ý;
    private float ϩ;
    private float Я;
    private float ѥ;
    private float щ;
    private float Ǌ;
    private float ʒ;
    private float ŧ;
    private float ʞ;
    private final class_758.class_4596 ϓ;

    public float getSkyEnd() {
        return this.ŧ;
    }

    public float getEnvironmentalStart() {
        return this.щ;
    }

    public float getRed() {
        return this.Я;
    }

    public float getRenderDistanceStart() {
        return this.ʞ;
    }

    public float ԝ() {
        return this.щ;
    }

    public void ɧ(float f) {
        float f2;
        float f3 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.ŧ = f2 = f3;
    }

    public float getGreen() {
        return this.ϩ;
    }

    public float getAlpha() {
        return this.ý;
    }

    public void Ѝ(float f) {
        float f2;
        float f3 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.ý = f2 = f3;
    }

    public void Ǐ(float f) {
        float f2;
        float f3 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.Я = f2 = f3;
    }

    public class_758.class_4596 u() {
        return this.ϓ;
    }

    public void Ĕ(float f) {
        float f2;
        float f3 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.ϩ = f2 = f3;
    }

    public void Ӎ(float f) {
        float f2;
        float f3;
        float f4;
        float f5;
        EventRenderFog eventRenderFog;
        float f6 = f;
        EventRenderFog eventRenderFog2 = eventRenderFog = this;
        eventRenderFog.Ǌ = f5 = f6;
        eventRenderFog.ѥ = f4 = f6;
        eventRenderFog2.ŧ = f3 = f4;
        eventRenderFog2.ɟ = f2 = f6;
    }

    public void Ķ(float f) {
        float f2;
        float f3 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.Ǌ = f2 = f3;
    }

    public float getRenderDistanceEnd() {
        return this.ѥ;
    }

    public void Ł(float f) {
        float f2;
        float f3 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.ѥ = f2 = f3;
    }

    public float getBlue() {
        return this.ʒ;
    }

    public float ή() {
        return this.Ǌ;
    }

    public void ś(float f) {
        float f2;
        float f3 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.ʒ = f2 = f3;
    }

    public float getEnvironmentalEnd() {
        return this.Ǌ;
    }

    public float getCloudEnd() {
        return this.ɟ;
    }

    public EventRenderFog(class_758.class_4596 class_45962, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21 = f10;
        EventRenderFog eventRenderFog = this;
        String[] stringArray = ɶ.Ü();
        EventRenderFog eventRenderFog2 = eventRenderFog;
        EventRenderFog eventRenderFog3 = eventRenderFog;
        EventRenderFog eventRenderFog4 = eventRenderFog;
        EventRenderFog eventRenderFog5 = eventRenderFog;
        EventRenderFog eventRenderFog6 = eventRenderFog;
        eventRenderFog.ϓ = class_45962;
        eventRenderFog6.щ = f20 = f;
        eventRenderFog6.Ǌ = f19 = f2;
        eventRenderFog5.ʞ = f18 = f3;
        eventRenderFog5.ѥ = f17 = f4;
        eventRenderFog4.ŧ = f16 = f5;
        eventRenderFog4.ɟ = f15 = f6;
        eventRenderFog3.Я = f14 = f7;
        eventRenderFog3.ϩ = f13 = f8;
        eventRenderFog2.ʒ = f12 = f9;
        eventRenderFog2.ý = f11 = f21;
        String[] stringArray2 = stringArray;
    }

    public void ǡ(float f) {
        float f2;
        float f3 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.ʞ = f2 = f3;
    }

    public void ϒ(float f) {
        float f2;
        float f3 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.ɟ = f2 = f3;
    }

    public void ԓ(float f) {
        float f2;
        float f3 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.щ = f2 = f3;
    }

    public void ѭ(float f) {
        float f2;
        float f3;
        EventRenderFog eventRenderFog;
        float f4 = f;
        EventRenderFog eventRenderFog2 = eventRenderFog = this;
        eventRenderFog2.щ = f3 = f4;
        eventRenderFog2.ʞ = f2 = f4;
    }
}

