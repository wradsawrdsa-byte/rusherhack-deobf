/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.Collection;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.Z;
import org.rusherhack.client.impl.ŝ_0;
import org.rusherhack.client.impl.Ǳ;
import org.rusherhack.client.impl.ȣ_0;
import org.rusherhack.client.impl.ѯ_0;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.setting.ListSetting;

/*
 * Renamed from org.rusherhack.client.impl.g
 */
public final class g_0
extends Z {
    public final /* synthetic */ ѯ_0 ǆ;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public g_0(ѯ_0 ѯ_02, PanelBase panelBase, ŝ_0 ŝ_02) {
        g_0 g_02 = ŝ_03;
        ŝ_0 ŝ_03 = ŝ_02;
        ŝ_02 = g_02;
        ((g_0)ŝ_02).ǆ = ѯ_02;
        super(panelBase, ŝ_03);
    }

    @Override
    public boolean ф() {
        return (2 ^ 3) != 0;
    }

    @Override
    public String Қ() {
        String string = PlayerReference.$("/J*FBCO");
        Object[] objectArray = new Object[2 ^ 3];
        Object[] objectArray2 = objectArray;
        ((ListSetting)ѯ_0.Ř((ѯ_0)this.ǆ))[ListSetting.getList()] = Collection.size();
        int n = 3 >> 2;
        return String.format((String)objectArray, (Object[])n);
    }

    @Override
    public boolean mouseClicked(double d2, double d3, int n) {
        g_0 g_02;
        boolean bl = ȣ_0.İ();
        int n2 = n;
        g_0 g_03 = g_02 = this;
        if (ŝ_0.ͷ(d2, d3)) {
            џ_0 џ_02 = џ_0.π;
            Ǳ ǳ = џ_0.ę();
            Ǳ.popupWindow(new ȣ_0(g_02.ǆ));
            return (4 ^ 5) != 0;
        }
        return super.mouseClicked(d2, d3, n2);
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

