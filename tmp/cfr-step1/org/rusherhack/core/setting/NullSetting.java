/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package org.rusherhack.core.setting;

import com.google.gson.JsonElement;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public class NullSetting
extends Setting<Object> {
    private static int[] ɪ;

    public NullSetting(String setting) {
        NullSetting nullSetting = setting2;
        Setting<Object> setting2 = setting;
        setting = nullSetting;
        setting((String)((Object)setting2), null);
    }

    public NullSetting setVisibility(BooleanSupplier object) {
        NullSetting nullSetting = object2;
        Object object2 = object;
        object = nullSetting;
        return (NullSetting)super.setVisibility((BooleanSupplier)object2);
    }

    public NullSetting onChange(Consumer<Object> object) {
        NullSetting nullSetting = object2;
        Object object2 = object;
        object = nullSetting;
        return (NullSetting)super.onChange(object2);
    }

    @Override
    public String getDisplayValue() {
        return Timer.$("$M&T");
    }

    @Override
    public AbstractCommand createCommand(AbstractCommand iHideable) {
        NullSetting nullSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = nullSetting;
        return null;
    }

    @Override
    public boolean deserializeValue(JsonElement object) {
        NullSetting nullSetting = nullSetting2;
        NullSetting nullSetting2 = object;
        object = nullSetting;
        return (3 ^ 3) != 0;
    }

    public NullSetting onChange(Runnable object) {
        NullSetting nullSetting = object2;
        Object object2 = object;
        object = nullSetting;
        return (NullSetting)super.onChange((Runnable)object2);
    }

    public NullSetting setHidden(boolean bl) {
        boolean bl2 = bl;
        NullSetting nullSetting = this;
        return (NullSetting)super.setHidden(bl2);
    }

    @Override
    public JsonElement serializeValue() {
        return null;
    }

    public NullSetting setShouldSerialize(boolean bl) {
        boolean bl2 = bl;
        NullSetting nullSetting = this;
        return (NullSetting)super.setShouldSerialize(bl2);
    }

    @Override
    public Object parseValue(String string, boolean bl) {
        boolean bl2 = bl;
        NullSetting nullSetting = this;
        return null;
    }

    @Override
    public void setValue(Object object) {
        NullSetting nullSetting = object2;
        Object object2 = object;
        object = nullSetting;
    }

    public NullSetting setDescription(String object) {
        NullSetting nullSetting = object2;
        Object object2 = object;
        object = nullSetting;
        return (NullSetting)super.setDescription((String)object2);
    }

    public NullSetting(String string, String setting) {
        NullSetting nullSetting = setting2;
        Setting<Object> setting2 = setting;
        setting = nullSetting;
        setting(string, (String)((Object)setting2), null);
    }

    public static void Ԧ(int[] nArray) {
        ɪ = nArray;
    }

    public static int[] Ħ() {
        return ɪ;
    }

    static {
        if (NullSetting.Ħ() == null) {
            NullSetting.Ԧ(new int[4]);
        }
    }

    private static String b(byte[] byArray) {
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

