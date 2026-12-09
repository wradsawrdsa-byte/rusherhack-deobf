/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.api.utils.objects;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.utils.objects.PlayerRelation$State;
import org.rusherhack.client.impl.Ω;
import org.rusherhack.core.serialize.JsonSerializable;

public final class PlayerRelation
extends Record
implements JsonSerializable {
    private final String Ѿ;
    private final PlayerRelation$State Ο;
    private final String Ӈ;
    private static final Map d = new HashMap(13);

    public PlayerRelation$State state() {
        return this.Ο;
    }

    public String alias() {
        return this.Ӈ;
    }

    @Override
    public final boolean equals(Object object) {
        PlayerRelation playerRelation = object2;
        Object object2 = object;
        object = playerRelation;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{PlayerRelation.class, "Ѿ;Ӈ;Ο", "Ѿ", "Ӈ", "Ο"}, object, object2);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{PlayerRelation.class, "Ѿ;Ӈ;Ο", "Ѿ", "Ӈ", "Ο"}, this);
    }

    public String username() {
        return this.Ѿ;
    }

    public PlayerRelation(String string, String string2, PlayerRelation$State object) {
        PlayerRelation playerRelation = object2;
        Object object2 = object;
        Object object3 = object = playerRelation;
        ((PlayerRelation)object).Ѿ = string;
        ((PlayerRelation)object3).Ӈ = string2;
        ((PlayerRelation)object3).Ο = object2;
    }

    @Override
    public JsonElement serialize() {
        PlayerRelation playerRelation = this;
        PlayerRelation playerRelation2 = this = new JsonObject();
        PlayerRelation playerRelation3 = playerRelation2;
        String string = "1E#E'";
        PlayerRelation playerRelation4 = playerRelation2;
        PlayerRelation playerRelation5 = playerRelation2;
        String string2 = playerRelation.Ѿ;
        JsonObject.addProperty((String)EnchantReference.$("D1T0_#\\'"), (String)string2);
        String string3 = playerRelation.Ӈ;
        JsonObject.addProperty((String)Ω.U((String)((Object)this)), (String)string3);
        String string4 = EnchantReference.$("GsO~U");
        String string5 = PlayerRelation$State.name();
        JsonObject.addProperty((String)((String)((Object)playerRelation.Ο)), (String)string5);
        return string4;
    }

    @Override
    public boolean deserialize(JsonElement object) {
        PlayerRelation playerRelation = playerRelation2;
        PlayerRelation playerRelation2 = object;
        object = playerRelation;
        return 5 >> 3;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{PlayerRelation.class, "Ѿ;Ӈ;Ο", "Ѿ", "Ӈ", "Ο"}, this);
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

