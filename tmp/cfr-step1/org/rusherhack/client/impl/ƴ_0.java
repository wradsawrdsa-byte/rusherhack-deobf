/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.class_1792
 *  net.minecraft.class_2960
 *  net.minecraft.class_6880$class_6883
 *  net.minecraft.class_7922
 *  net.minecraft.class_7923
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.class_1792;
import net.minecraft.class_2960;
import net.minecraft.class_6880;
import net.minecraft.class_7922;
import net.minecraft.class_7923;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.impl.l_0;
import org.rusherhack.client.impl.ʀ;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.serialize.JsonSerializable;

/*
 * Renamed from org.rusherhack.client.impl.ƴ
 */
@Deprecated
public final class ƴ_0
extends ʀ {
    private static final Map p = new HashMap(13);

    @Override
    public JsonSerializable ƀ(JsonElement object) {
        ƴ_0 ƴ_02 = ƴ_03;
        ƴ_0 ƴ_03 = object;
        Object object2 = object = ƴ_02;
        return ƴ_0.к((JsonElement)ƴ_03);
    }

    public l_0 к(JsonElement object) {
        ƴ_0 ƴ_02 = ƴ_03;
        ƴ_0 ƴ_03 = object;
        object = ƴ_02;
        ƴ_0 ƴ_04 = ƴ_03;
        ƴ_03 = JsonElement.getAsJsonObject();
        class_7922 class_79222 = class_7923.field_41178;
        ƴ_0 ƴ_05 = ƴ_03;
        JsonElement jsonElement = JsonObject.get((String)StringCapture.$("&;*\""));
        Optional optional = class_7922.method_10223((class_2960)class_2960.method_12829((String)JsonElement.getAsString()));
        class_6880.class_6883 class_68832 = (class_6880.class_6883)Optional.get();
        class_1792 class_17922 = (class_1792)class_6880.class_6883.comp_349();
        ƴ_0 ƴ_06 = ƴ_03;
        JsonElement jsonElement2 = JsonObject.get((String)WindowContentHandlerBase.$("**\b"));
        int n = JsonElement.getAsInt();
        return new l_0(class_17922, n);
    }

    public ƴ_0() {
        super(StringCapture.$("<*.=,'"), WindowContentHandlerBase.$("1(\t"));
    }

    private static String d(byte[] byArray) {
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

