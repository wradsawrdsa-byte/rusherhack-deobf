/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.class_2248
 *  net.minecraft.class_2960
 *  net.minecraft.class_7922
 *  net.minecraft.class_7923
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_2248;
import net.minecraft.class_2960;
import net.minecraft.class_7922;
import net.minecraft.class_7923;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.core.serialize.JsonSerializable;

@Deprecated
public final class Ѥ
extends Record
implements JsonSerializable {
    public final int ˣ;
    public final class_2248 ӟ;
    private static final Map d = new HashMap(13);

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{Ѥ.class, "ӟ;ˣ", "ӟ", "ˣ"}, this);
    }

    public boolean Е(JsonElement object) {
        Ѥ ѥ = ѥ2;
        Ѥ ѥ2 = object;
        object = ѥ;
        return (3 & 4) != 0;
    }

    public int Ơ() {
        return this.ˣ;
    }

    public class_2248 ҩ() {
        return this.ӟ;
    }

    @Override
    public boolean deserialize(Object object) {
        Ѥ ѥ = object2;
        Object object2 = object;
        Object object3 = object = ѥ;
        return Ѥ.Е((JsonElement)object2);
    }

    @Override
    public final boolean equals(Object object) {
        Ѥ ѥ = object2;
        Object object2 = object;
        object = ѥ;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{Ѥ.class, "ӟ;ˣ", "ӟ", "ˣ"}, object, object2);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{Ѥ.class, "ӟ;ˣ", "ӟ", "ˣ"}, this);
    }

    public Ѥ(class_2248 class_22482, int n) {
        Ѥ ѥ;
        int n2 = n;
        Ѥ ѥ2 = ѥ = this;
        ѥ2.ӟ = class_22482;
        ѥ2.ˣ = n2;
    }

    @Override
    public Object serialize() {
        Ѥ ѥ = this;
        return Ѥ.σ();
    }

    public JsonElement σ() {
        Ѥ ѥ = this;
        Ѥ ѥ2 = this = new JsonObject();
        Ѥ ѥ3 = ѥ2;
        String string = "w*x*f";
        Ѥ ѥ4 = ѥ2;
        Ѥ ѥ5 = ѥ2;
        String string2 = DrawMode.$("ehhgl");
        String string3 = class_2960.toString();
        JsonObject.addProperty((String)((String)class_7922.method_10221((Object)ѥ.ӟ)), (String)string3);
        Integer n = ѥ.ˣ;
        JsonObject.addProperty((String)ElementBase.$((String)class_7923.field_41175), (Number)n);
        return string2;
    }

    private static String a(byte[] byArray) {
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

