/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.core.setting.Setting;

/*
 * Renamed from org.rusherhack.client.impl.ə
 */
public abstract class ə_0 {
    public final String ӊ;
    private static Setting[] ș;

    public ə_0(String object) {
        ə_0 ə_02 = object2;
        Object object2 = object;
        object = ə_02;
        object();
        ((ə_0)object).ӊ = object2;
    }

    public String Ȅ() {
        return "%" + this.ӊ + "%";
    }

    public abstract String ə();

    public static void ƭ(Setting[] settingArray) {
        ș = settingArray;
    }

    public static Setting[] ʋ() {
        return ș;
    }

    static {
        if (ə_0.ʋ() == null) {
            ə_0.ƭ(new Setting[3]);
        }
    }
}

