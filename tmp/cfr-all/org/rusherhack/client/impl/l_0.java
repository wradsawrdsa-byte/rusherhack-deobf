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
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1792;
import net.minecraft.class_2960;
import net.minecraft.class_7922;
import net.minecraft.class_7923;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.serialize.JsonSerializable;

/*
 * Renamed from org.rusherhack.client.impl.l
 */
@Deprecated
public final class l_0
extends Record
implements JsonSerializable {
    public final int Ǧ;
    public final class_1792 Ҝ;
    private static final Map d = new HashMap(13);

    public l_0(class_1792 class_17922, int n) {
        l_0 l_02;
        int n2 = n;
        l_0 l_03 = l_02 = this;
        l_03.Ҝ = class_17922;
        l_03.Ǧ = n2;
    }

    public class_1792 է() {
        return this.Ҝ;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{l_0.class, "Ҝ;Ǧ", "Ҝ", "Ǧ"}, this);
    }

    @Override
    public Object serialize() {
        l_0 l_02 = this;
        return l_0.ɶ();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{l_0.class, "Ҝ;Ǧ", "Ҝ", "Ǧ"}, this);
    }

    public JsonElement ɶ() {
        l_0 l_02 = this;
        l_0 l_03 = this = new JsonObject();
        l_0 l_04 = l_03;
        String string = "FF";
        l_0 l_05 = l_03;
        l_0 l_06 = l_03;
        String string2 = ItemUtils.$("_S");
        String string3 = class_2960.toString();
        JsonObject.addProperty((String)((String)class_7922.method_10221((Object)l_02.Ҝ)), (String)string3);
        Integer n = l_02.Ǧ;
        JsonObject.addProperty((String)ContextAction.$((String)class_7923.field_41178), (Number)n);
        return string2;
    }

    public boolean ͺ(JsonElement object) {
        l_0 l_02 = l_03;
        l_0 l_03 = object;
        object = l_02;
        return (3 & 4) != 0;
    }

    public int ρ() {
        return this.Ǧ;
    }

    @Override
    public final boolean equals(Object object) {
        l_0 l_02 = object2;
        Object object2 = object;
        object = l_02;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{l_0.class, "Ҝ;Ǧ", "Ҝ", "Ǧ"}, object, object2);
    }

    @Override
    public boolean deserialize(Object object) {
        l_0 l_02 = object2;
        Object object2 = object;
        Object object3 = object = l_02;
        return l_0.ͺ((JsonElement)object2);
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

