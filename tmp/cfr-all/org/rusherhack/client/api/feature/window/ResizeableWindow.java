/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.api.feature.window;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.window.PinnableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.impl.Á;
import org.rusherhack.client.τ;
import org.rusherhack.core.setting.Setting;

public abstract class ResizeableWindow
extends PinnableWindow {
    public double maxHeight;
    public double maxWidth;
    private double Ȇ;
    public double minHeight;
    public double minWidth;
    public boolean resizing;
    private double ɻ;
    private static String õ;
    private static final Map o;

    public void setMaxHeight(double d2) {
        double d3;
        this.maxHeight = d3 = d2;
    }

    @Override
    public boolean deserialize(JsonElement object) {
        Setting[] settingArray = Window.ʧ();
        object = resizeableWindow2;
        if (super.deserialize((JsonElement)(resizeableWindow2 = object))) {
            double d2;
            double d3;
            ResizeableWindow resizeableWindow = resizeableWindow2;
            ResizeableWindow resizeableWindow2 = JsonElement.getAsJsonObject();
            int n = 5 >> 2;
            Object object2 = object;
            String string = "]x\\z]i";
            ResizeableWindow resizeableWindow3 = resizeableWindow2;
            Object object3 = object2;
            ((Window)JsonObject.get((String)Á.Ӿ((String)" .33?"))).width = d3 = JsonElement.getAsDouble();
            ((Window)JsonObject.get((String)τ.ˤ((String)((String)((Object)resizeableWindow2))))).height = d2 = JsonElement.getAsDouble();
            return (boolean)object2;
        }
        return false;
    }

    public boolean isResizing() {
        return this.resizing;
    }

    @Override
    public void mouseReleased(double d2, double d3, int n) {
        int n2 = n;
        ResizeableWindow resizeableWindow = this;
        int n3 = 3 >> 2;
        resizeableWindow.resizing = n3;
        super.mouseReleased(d2, d3, n2);
    }

    public void setResizing(boolean bl, double d2, double d3) {
        double d4;
        double d5;
        boolean bl2;
        ResizeableWindow resizeableWindow;
        boolean bl3 = bl;
        ResizeableWindow resizeableWindow2 = resizeableWindow = this;
        resizeableWindow.resizing = bl2 = bl3;
        resizeableWindow2.ɻ = d5 = d2;
        resizeableWindow2.Ȇ = d4 = d3;
    }

    public void setMaxWidth(double d2) {
        double d3;
        this.maxWidth = d3 = d2;
    }

    public void setMinHeight(double d2) {
        double d3;
        this.minHeight = d3 = d2;
    }

    public void setMinWidth(double d2) {
        double d3;
        this.minWidth = d3 = d2;
    }

    public ResizeableWindow(String object, double d2, double d3) {
        double d4;
        double d5;
        double d6;
        double d7;
        ResizeableWindow resizeableWindow = object2;
        Object object2 = object;
        Object object3 = object = resizeableWindow;
        Object object4 = object;
        ((PinnableWindow)object)((String)object2, d2, d3);
        ((ResizeableWindow)object).minWidth = d7 = 100.0;
        ((ResizeableWindow)object4).minHeight = d6 = 50.0;
        ((ResizeableWindow)object4).maxWidth = d5 = -1.0;
        ((ResizeableWindow)object3).maxHeight = d4 = -1.0;
        int n = 2 & 5;
        ((ResizeableWindow)object3).resizing = n;
    }

    @Override
    public void mouseMoved(double d2, double d3) {
        Setting[] settingArray = Window.ʧ();
        if (this.resizing) {
            ResizeableWindow resizeableWindow;
            double d4;
            double d5;
            ((Window)this).width = d5 = d2 - this.ɻ;
            ((Window)this).height = d4 = d3 - this.Ȇ;
            if (resizeableWindow.minWidth > 0.0 && ((Window)this).width < this.minWidth) {
                double d6;
                ((Window)this).width = d6 = this.minWidth;
            }
            if (this.minHeight > 0.0 && ((Window)this).height < this.minHeight) {
                double d7;
                ((Window)this).height = d7 = this.minHeight;
            }
            if (this.maxWidth > 0.0 && ((Window)this).width > this.maxWidth) {
                double d8;
                ((Window)this).width = d8 = this.maxWidth;
            }
            if (this.maxHeight > 0.0 && ((Window)this).height > this.maxHeight) {
                double d9;
                ((Window)this).height = d9 = this.maxHeight;
            }
        }
        super.mouseMoved(d2, d3);
    }

    @Override
    public JsonElement serialize() {
        ResizeableWindow resizeableWindow = this;
        JsonElement jsonElement = super.serialize();
        ResizeableWindow resizeableWindow2 = this = JsonElement.getAsJsonObject();
        ResizeableWindow resizeableWindow3 = resizeableWindow2;
        ResizeableWindow resizeableWindow4 = resizeableWindow2;
        Double d2 = ((Window)resizeableWindow).width;
        JsonObject.addProperty((String)Á.Ӿ(" .33?"), (Number)d2);
        Double d3 = ((Window)resizeableWindow).height;
        JsonObject.addProperty((String)τ.ˤ((String)((Object)resizeableWindow2)), (Number)d3);
        return "]x\\z]i";
    }

    public ResizeableWindow(String object, double d2, double d3, double d4, double d5) {
        double d6;
        double d7;
        double d8;
        double d9;
        ResizeableWindow resizeableWindow = object2;
        Object object2 = object;
        Object object3 = object = resizeableWindow;
        Object object4 = object;
        ((PinnableWindow)object)((String)object2, d2, d3, d4, d5);
        ((ResizeableWindow)object).minWidth = d9 = 100.0;
        ((ResizeableWindow)object4).minHeight = d8 = 50.0;
        ((ResizeableWindow)object4).maxWidth = d7 = -1.0;
        ((ResizeableWindow)object3).maxHeight = d6 = -1.0;
        int n = 2 & 5;
        ((ResizeableWindow)object3).resizing = n;
    }

    @Override
    public boolean mouseClicked(double d2, double d3, int n) {
        int n2 = n;
        ResizeableWindow resizeableWindow = this;
        return super.mouseClicked(d2, d3, n2);
    }

    public static void վ(String string) {
        õ = string;
    }

    public static String ǩ() {
        return õ;
    }

    static {
        o = new HashMap(13);
        ResizeableWindow.վ(null);
    }

    private static String e(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c2;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c2 = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c2 = (char)(c2 | (char)(n3 & 0x3F));
                cArray[n++] = c2;
                continue;
            }
            if (i >= n2 - 2) continue;
            c2 = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F));
            cArray[n++] = c2;
        }
        return new String(cArray, 0, n);
    }
}

