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
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1299;
import net.minecraft.class_2960;
import net.minecraft.class_7922;
import net.minecraft.class_7923;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.serialize.JsonSerializable;

@Deprecated
public final class Ѭ
extends Record
implements JsonSerializable {
    public final int ӡ;
    public final class_1299<?> Ԝ;
    private static final Map d = new HashMap(13);

    public boolean Ű(JsonElement object) {
        Ѭ ѭ = ѭ2;
        Ѭ ѭ2 = object;
        object = ѭ;
        return (3 ^ 3) != 0;
    }

    @Override
    public Object serialize() {
        Ѭ ѭ = this;
        return Ѭ.ķ();
    }

    public JsonElement ķ() {
        Ѭ ѭ = this;
        Ѭ ѭ2 = this = new JsonObject();
        Ѭ ѭ3 = ѭ2;
        String string = "i*f*x";
        Ѭ ѭ4 = ѭ2;
        Ѭ ѭ5 = ѭ2;
        String string2 = Scrollbar.$("+R:U:EE>Y");
        String string3 = class_2960.toString();
        JsonObject.addProperty((String)((String)class_7922.method_10221(ѭ.Ԝ)), (String)string3);
        Integer n = ѭ.ӡ;
        JsonObject.addProperty((String)RenderContext.$((String)class_7923.field_41177), (Number)n);
        return string2;
    }

    public class_1299<?> ï() {
        return this.Ԝ;
    }

    public int Ŝ() {
        return this.ӡ;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{Ѭ.class, "Ԝ;ӡ", "Ԝ", "ӡ"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        Ѭ ѭ = object2;
        Object object2 = object;
        object = ѭ;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{Ѭ.class, "Ԝ;ӡ", "Ԝ", "ӡ"}, object, object2);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{Ѭ.class, "Ԝ;ӡ", "Ԝ", "ӡ"}, this);
    }

    public Ѭ(class_1299<?> class_12992, int n) {
        Ѭ ѭ;
        int n2 = n;
        Ѭ ѭ2 = ѭ = this;
        ѭ2.Ԝ = class_12992;
        ѭ2.ӡ = n2;
    }

    @Override
    public boolean deserialize(Object object) {
        Ѭ ѭ = object2;
        Object object2 = object;
        Object object3 = object = ѭ;
        return Ѭ.Ű((JsonElement)object2);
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

