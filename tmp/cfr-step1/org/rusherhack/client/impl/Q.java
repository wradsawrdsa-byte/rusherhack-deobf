/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.ColorSetting$RainbowMode;
import org.rusherhack.client.api.ui.panel.IPanelItem;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.Z;
import org.rusherhack.client.impl.Ç;
import org.rusherhack.client.impl.Ĩ;
import org.rusherhack.client.impl.ŝ_0;
import org.rusherhack.client.impl.ȵ;
import org.rusherhack.client.impl.ɚ;
import org.rusherhack.client.impl.ӵ_0;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;

public final class Q
extends Z {
    private final ColorSetting ƽ;
    private static final long h = 117860287863495L;
    private static final Map l = new HashMap(13);
    private static final long m;

    @Override
    public boolean isVisible() {
        boolean bl = Ĩ.ĕ();
        ColorSetting colorSetting = this.ƽ;
        if (!ColorSetting.isThemeSync()) {
            return (3 & 5) != 0;
        }
        return false;
    }

    @Override
    public boolean mouseClicked(double d2, double d3, int n) {
        Q q;
        boolean bl = Ĩ.ĕ();
        int n2 = n;
        Q q2 = q = this;
        if (ŝ_0.ͷ(d2, d3) && n2 == 0) {
            Q q3 = q;
            ColorSetting colorSetting = q3.ƽ;
            ColorSetting colorSetting2 = q3.ƽ;
            ColorSetting.setRainbow(!ColorSetting.isRainbow() ? 3 >> 1 : false);
            return 5 >> 2;
        }
        return super.mouseClicked(d2, d3, n2);
    }

    @Override
    public String Қ() {
        return ContextAction.$("#HGF");
    }

    @Override
    public boolean ф() {
        ColorSetting colorSetting = this.ƽ;
        return ColorSetting.isRainbow();
    }

    public Q(PanelBase<?> panelBase, ŝ_0 object, ColorSetting object2) {
        Q q = object3;
        Object object3 = object2;
        Object object4 = object2 = q;
        ((Z)object4)(panelBase, (ŝ_0)object);
        ((Q)object4).ƽ = object3;
        object = new ɚ((Q)object2, ContextAction.$("fL[M"), ColorSetting$RainbowMode.DEFAULT, (ColorSetting)object3);
        object3 = new ȵ((Q)object2, Scrollbar.$("Z(O+H"), 3 ^ 3, 5 >> 3, (int)m, (ColorSetting)object3);
        Object object5 = object4;
        Object object6 = object2;
        PanelItemBase.addSubItem((IPanelItem)new ӵ_0(panelBase, (ŝ_0)object2, (EnumSetting<?>)object));
        Object object7 = object2;
        PanelItemBase.addSubItem((IPanelItem)new Ç(panelBase, (ŝ_0)object2, (NumberSetting<?>)object3));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = h ^ 0x15688ADD9D77L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -1959927424653050105L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                m = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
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

