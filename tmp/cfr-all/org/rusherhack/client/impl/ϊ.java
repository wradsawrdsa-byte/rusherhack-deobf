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
import net.minecraft.class_2248;
import net.minecraft.class_2960;
import net.minecraft.class_7922;
import net.minecraft.class_7923;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.serialize.JsonSerializable;

public final class ϊ
extends Record
implements JsonSerializable {
    public final class_2248 ɚ;
    private static String[] Յ;

    public ϊ(class_2248 object) {
        ϊ ϊ2 = ϊ3;
        ϊ ϊ3 = object;
        object = ϊ2;
        object.ɚ = ϊ3;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ϊ.class, "ɚ", "ɚ"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ϊ.class, "ɚ", "ɚ"}, this);
    }

    public JsonElement Ö() {
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = jsonObject;
        JsonObject jsonObject3 = jsonObject;
        String string = Animation.$("rv");
        String string2 = class_2960.toString();
        JsonObject.addProperty((String)((String)class_7922.method_10221((Object)this.ɚ)), (String)string2);
        return class_7923.field_41175;
    }

    public boolean х(JsonElement object) {
        ϊ ϊ2 = ϊ3;
        ϊ ϊ3 = object;
        object = ϊ2;
        return 5 >> 3;
    }

    public class_2248 Ҟ() {
        return this.ɚ;
    }

    @Override
    public boolean deserialize(Object object) {
        ϊ ϊ2 = object2;
        Object object2 = object;
        Object object3 = object = ϊ2;
        return ϊ.х((JsonElement)object2);
    }

    @Override
    public Object serialize() {
        ϊ ϊ2 = this;
        return ϊ.Ö();
    }

    @Override
    public final boolean equals(Object object) {
        ϊ ϊ2 = object2;
        Object object2 = object;
        object = ϊ2;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ϊ.class, "ɚ", "ɚ"}, object, object2);
    }

    public static void Ϋ(String[] stringArray) {
        Յ = stringArray;
    }

    public static String[] Ղ() {
        return Յ;
    }

    static {
        if (ϊ.Ղ() == null) {
            ϊ.Ϋ(new String[2]);
        }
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

