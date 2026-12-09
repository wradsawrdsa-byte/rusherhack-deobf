/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

/*
 * Renamed from org.rusherhack.client.impl.ǖ
 */
public final class ǖ_0
extends Enum<ǖ_0> {
    public final NumberSetting<Double> accelerationSpeed;
    public static final /* enum */ ǖ_0 FIREWORK;
    public final NumberSetting<Double> accelerationMaxSpeed;
    private static final /* synthetic */ ǖ_0[] ǝ;
    public static final /* enum */ ǖ_0 BOOST;
    public static final /* enum */ ǖ_0 PACKET;
    public static final /* enum */ ǖ_0 CONTROL;
    public static final /* enum */ ǖ_0 PITCH_PILOT;
    public static final /* enum */ ǖ_0 OFF;
    public static final /* enum */ ǖ_0 BOUNCE;
    public final BooleanSetting acceleration;
    private static final Map d;

    private ǖ_0(double d2, double d3) {
        ǖ_0 ǖ_02;
        int n2 = n;
        ǖ_0 ǖ_03 = ǖ_02 = this;
        ǖ_0 ǖ_04 = ǖ_03;
        ǖ_0 ǖ_05 = ǖ_03;
        ǖ_03.acceleration = new BooleanSetting(Timer.$("[)]&]8Y>Q%V"), Notification.$("F,,LxBxK1D0F*+S=F<>B+W=Q"), (2 & 5) != 0);
        ǖ_0 ǖ_06 = ǖ_02;
        ((ǖ_0)((Object)new NumberSetting<Double>((String)Timer.$((String)"k:]/\\"), (String)Notification.$((String)"b;@=O=Q9W1L6>B;W7Q"), Double.valueOf((double)d2), Double.valueOf((double)0.01), Double.valueOf((double)1.0)))).accelerationSpeed = NumberSetting.incremental(0.1);
        ǖ_0 ǖ_07 = ǖ_02;
        ((ǖ_0)((Object)new NumberSetting<Double>((String)Timer.$((String)"Y2k:]/\\"), Double.valueOf((double)d3), Double.valueOf((double)1.0), Double.valueOf((double)10.0)))).accelerationMaxSpeed = NumberSetting.incremental(0.1);
        BooleanSetting booleanSetting = ǖ_02.acceleration;
        Setting[] settingArray = new Setting[2];
        settingArray[2 & 5] = ǖ_02.accelerationSpeed;
        settingArray[3 & 5] = ǖ_02.accelerationMaxSpeed;
        Setting.addSubSettings(settingArray);
    }

    static {
        d = new HashMap(13);
        CONTROL = new ǖ_0(0.5, 2.3);
        FIREWORK = new ǖ_0(0.1, 2.0);
        BOOST = new ǖ_0(0.1, 2.0);
        PACKET = new ǖ_0(1.0, 5.5);
        BOUNCE = new ǖ_0(0.1, 2.0);
        PITCH_PILOT = new ǖ_0(0.1, 2.0);
        OFF = new ǖ_0(0.0, 0.0);
        ǝ = ǖ_0.с();
    }

    public static ǖ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ǖ_0.class, string2);
    }

    public static ǖ_0[] values() {
        return (ǖ_0[])ǝ.clone();
    }

    private static ǖ_0[] с() {
        ǖ_0[] ǖ_0Array = new ǖ_0[7];
        ǖ_0Array[3 >> 2] = CONTROL;
        ǖ_0Array[3 >> 1] = FIREWORK;
        ǖ_0Array[2] = BOOST;
        ǖ_0Array[3] = PACKET;
        ǖ_0Array[4] = BOUNCE;
        ǖ_0Array[5] = PITCH_PILOT;
        ǖ_0Array[6] = OFF;
        return ǖ_0Array;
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

