/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.class_243
 */
package org.rusherhack.client.api.system.waypoint;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_243;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.render.ԡ;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;

public final class Waypoint
implements INamed,
JsonSerializable {
    private class_243 ɕ;
    private String Ź;
    private boolean R;
    private String è;
    private Dimension Ě;
    private static Setting[] Զ;
    private static final Map d;

    public Waypoint(String string, String string2, class_243 class_2432, Dimension object) {
        class_243 class_2433;
        String string3;
        String string4;
        Waypoint waypoint = object2;
        Object object2 = object;
        object = waypoint;
        Setting[] settingArray = Waypoint.Ɍ();
        Object object3 = object;
        Object object4 = object;
        int n = 5 >> 2;
        ((Waypoint)object).R = n;
        ((Waypoint)object4).Ź = string4 = string;
        ((Waypoint)object4).è = string3 = string2;
        ((Waypoint)object3).ɕ = class_2433 = class_2432;
        Object object5 = object2;
        ((Waypoint)object3).Ě = object5;
        Setting[] settingArray2 = settingArray;
    }

    public void setEnabled(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        Waypoint waypoint = this;
        waypoint.R = bl2 = bl3;
    }

    public class_243 getPos() {
        return this.ɕ;
    }

    @Override
    public String getName() {
        return this.Ź;
    }

    public String getServer() {
        return this.è;
    }

    public void setName(String object) {
        Object object2;
        Waypoint waypoint = object3;
        Object object3 = object;
        object = waypoint;
        ((Waypoint)object).Ź = object2 = object3;
    }

    @Override
    public JsonElement serialize() {
        Waypoint waypoint = waypoint2;
        Waypoint waypoint2 = new JsonObject();
        Setting[] settingArray = Waypoint.Ɍ();
        Waypoint waypoint3 = waypoint2;
        Waypoint waypoint4 = waypoint3;
        String string = "\"&&*+-#";
        Waypoint waypoint5 = waypoint3;
        Waypoint waypoint6 = waypoint3;
        String string2 = "Q1X=[+\\7[";
        Waypoint waypoint7 = waypoint2;
        Waypoint waypoint8 = waypoint7;
        String string3 = "=";
        Waypoint waypoint9 = waypoint7;
        Waypoint waypoint10 = waypoint2;
        String string4 = waypoint.Ź;
        JsonObject.addProperty((String)SubscriberBase.$("&&%\""), (String)string4);
        String string5 = waypoint.è;
        JsonObject.addProperty((String)ԡ.Ǥ((String)((Object)waypoint2)), (String)string5);
        Double d2 = waypoint.ɕ.field_1352;
        JsonObject.addProperty((String)SubscriberBase.$("+P*C=G"), (Number)d2);
        Double d3 = waypoint.ɕ.field_1351;
        JsonObject.addProperty((String)ԡ.Ǥ((String)((Object)waypoint10)), (Number)d3);
        Double d4 = waypoint.ɕ.field_1350;
        JsonObject.addProperty((String)SubscriberBase.$("?"), (Number)d4);
        String string6 = ԡ.Ǥ((String)((Object)waypoint10));
        String string7 = Dimension.name();
        JsonObject.addProperty((String)((String)((Object)waypoint.Ě)), (String)string7);
        Boolean bl = waypoint.R;
        JsonObject.addProperty((String)SubscriberBase.$(string6), (Boolean)bl);
        return "L";
    }

    public boolean isEnabled() {
        return this.R;
    }

    public void setServer(String object) {
        Object object2;
        Waypoint waypoint = object3;
        Object object3 = object;
        object = waypoint;
        ((Waypoint)object).è = object2 = object3;
    }

    @Override
    public boolean deserialize(JsonElement object) {
        Waypoint waypoint = waypoint2;
        Waypoint waypoint2 = object;
        object = waypoint;
        return (3 ^ 3) != 0;
    }

    public void setPos(class_243 object) {
        Waypoint waypoint = waypoint2;
        Waypoint waypoint2 = object;
        object = waypoint;
        Waypoint waypoint3 = waypoint2;
        ((Waypoint)object).ɕ = waypoint3;
    }

    public Dimension getDimension() {
        return this.Ě;
    }

    public void setDimension(Dimension object) {
        Waypoint waypoint = object2;
        Object object2 = object;
        object = waypoint;
        Object object3 = object2;
        ((Waypoint)object).Ě = object3;
    }

    public static void Ҝ(Setting[] settingArray) {
        Զ = settingArray;
    }

    public static Setting[] Ɍ() {
        return Զ;
    }

    static {
        d = new HashMap(13);
        Waypoint.Ҝ(new Setting[2]);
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

