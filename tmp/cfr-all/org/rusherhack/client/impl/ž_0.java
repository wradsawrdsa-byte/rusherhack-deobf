/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.class_1299
 *  net.minecraft.class_2960
 *  net.minecraft.class_7922
 *  net.minecraft.class_7923
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_1299;
import net.minecraft.class_2960;
import net.minecraft.class_7922;
import net.minecraft.class_7923;
import org.rusherhack.client.τ;
import org.rusherhack.core.serialize.JsonSerializable;

/*
 * Renamed from org.rusherhack.client.impl.ž
 */
public final class ž_0
extends Record
implements JsonSerializable {
    public final class_1299<?> ӎ;

    @Override
    public boolean deserialize(Object object) {
        ž_0 ž_02 = object2;
        Object object2 = object;
        Object object3 = object = ž_02;
        return ž_0.ղ((JsonElement)object2);
    }

    public ž_0(class_1299<?> class_12992) {
        class_1299<?> class_12993 = class_12994;
        class_1299<?> class_12994 = class_12992;
        class_12992 = class_12993;
        class_12992.ӎ = class_12994;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ž_0.class, "ӎ", "ӎ"}, this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ž_0.class, "ӎ", "ӎ"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        ž_0 ž_02 = object2;
        Object object2 = object;
        object = ž_02;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ž_0.class, "ӎ", "ӎ"}, object, object2);
    }

    public boolean ղ(JsonElement object) {
        ž_0 ž_02 = ž_03;
        ž_0 ž_03 = object;
        object = ž_02;
        return (3 ^ 3) != 0;
    }

    public JsonElement Ъ() {
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = jsonObject;
        JsonObject jsonObject3 = jsonObject;
        String string = τ.ˤ("PsAtAdadEx");
        String string2 = class_2960.toString();
        JsonObject.addProperty((String)((String)class_7922.method_10221(this.ӎ)), (String)string2);
        return class_7923.field_41177;
    }

    @Override
    public Object serialize() {
        ž_0 ž_02 = this;
        return ž_0.Ъ();
    }

    public class_1299<?> Ҧ() {
        return this.ӎ;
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

