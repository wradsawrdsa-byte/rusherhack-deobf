/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.τ;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class Ք
extends Module {
    public final BooleanSetting ȿ;
    public static Ք Έ;
    public final BooleanSetting ү;
    private float կ;
    private float ɡ;
    private static final Map e;

    public Ք() {
        float f;
        float f2;
        Ք ք = this;
        Ք ք2 = ք;
        Ք ք3 = this;
        super(τ.ˤ("OZiTi\\r[n"), SubscriberBase.$("(&3:($g/+'%)+h5'3)3!(&g;\"<3!)/4"), ModuleCategory.CLIENT);
        Ք ք4 = this;
        ք3.ү = new BooleanSetting(τ.ˤ("PZkP[\\e"), SubscriberBase.$("!?h5'3)3!(&4h(&g;3:.+3h4-5>\":4h+!,-gz%z3"), (4 ^ 5) != 0);
        Ք ք5 = this;
        ք3.ȿ = new BooleanSetting(τ.ˤ("eqT~P[\\e"), SubscriberBase.$("!?h%$(+,h7$&+\"%\"&3;g?/!+-g1(=5h5'3)3!(&4h&:\"h%-.& h48('!-#"), 3 >> 2);
        ք3.կ = f2 = -999.0f;
        ք.ɡ = f = -999.0f;
        Έ = ք;
        Setting[] settingArray = new Setting[4 ^ 5];
        settingArray[5 >> 3] = this.ү;
        Module.registerSettings(settingArray);
    }

    static {
        e = new HashMap(13);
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

