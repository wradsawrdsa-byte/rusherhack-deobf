/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.client.api.utils.objects.PlayerRelation$State;
import org.rusherhack.client.impl.Ƽ;
import org.rusherhack.client.impl.ʀ;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;

/*
 * Renamed from org.rusherhack.client.impl.ο
 */
public final class ο_0
extends ʀ {
    private static final Map p = new HashMap(13);

    @Override
    public JsonSerializable ƀ(JsonElement object) {
        ο_0 ο_02 = ο_03;
        ο_0 ο_03 = object;
        Object object2 = object = ο_02;
        return ο_0.ę((JsonElement)ο_03);
    }

    public ο_0() {
        super(PlayerInput.$("OQIRN"));
    }

    public PlayerRelation ę(JsonElement object) {
        ο_0 ο_02 = object2;
        Object object2 = object;
        object = ο_02;
        String string = Ƽ.Β();
        ο_0 ο_03 = object2;
        JsonObject jsonObject = JsonElement.getAsJsonObject();
        JsonObject jsonObject2 = jsonObject;
        JsonObject jsonObject3 = jsonObject;
        JsonObject jsonObject4 = jsonObject;
        JsonElement jsonElement = JsonObject.get((String)EnchantReference.$("D1T0_#\\'"));
        object2 = JsonElement.getAsString();
        JsonElement jsonElement2 = JsonObject.get((String)PlayerInput.$("\\TN"));
        String string2 = JsonElement.getAsString();
        PlayerRelation$State playerRelation$State = PlayerRelation$State.valueOf(JsonElement.getAsString());
        JsonElement jsonElement3 = JsonObject.get((String)EnchantReference.$("1E#E'"));
        PlayerRelation playerRelation = new PlayerRelation((String)object2, string2, playerRelation$State);
        if (jsonElement3 != null) {
            Setting.Ǭ(false);
        }
        return playerRelation;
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

