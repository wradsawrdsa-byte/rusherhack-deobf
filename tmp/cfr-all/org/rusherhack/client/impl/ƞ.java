/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.class_1792
 *  net.minecraft.class_2960
 *  net.minecraft.class_7922
 *  net.minecraft.class_7923
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_1792;
import net.minecraft.class_2960;
import net.minecraft.class_7922;
import net.minecraft.class_7923;
import org.rusherhack.client.impl.render.ę;
import org.rusherhack.core.serialize.JsonSerializable;

public final class ƞ
extends Record
implements JsonSerializable {
    public final class_1792 ո;

    public JsonElement Ԓ() {
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = jsonObject;
        JsonObject jsonObject3 = jsonObject;
        String string = ę.ӭ("lu");
        String string2 = class_2960.toString();
        JsonObject.addProperty((String)((String)class_7922.method_10221((Object)this.ո)), (String)string2);
        return class_7923.field_41178;
    }

    public boolean ё(JsonElement object) {
        ƞ ƞ2 = ƞ3;
        ƞ ƞ3 = object;
        object = ƞ2;
        return 5 >> 3;
    }

    public class_1792 ɗ() {
        return this.ո;
    }

    @Override
    public final boolean equals(Object object) {
        ƞ ƞ2 = object2;
        Object object2 = object;
        object = ƞ2;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ƞ.class, "ո", "ո"}, object, object2);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ƞ.class, "ո", "ո"}, this);
    }

    public ƞ(class_1792 object) {
        ƞ ƞ2 = ƞ3;
        ƞ ƞ3 = object;
        object = ƞ2;
        object.ո = ƞ3;
    }

    @Override
    public Object serialize() {
        ƞ ƞ2 = this;
        return ƞ.Ԓ();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ƞ.class, "ո", "ո"}, this);
    }

    @Override
    public boolean deserialize(Object object) {
        ƞ ƞ2 = object2;
        Object object2 = object;
        Object object3 = object = ƞ2;
        return ƞ.ё((JsonElement)object2);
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

