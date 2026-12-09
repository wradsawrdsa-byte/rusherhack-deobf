/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1041
 *  net.minecraft.class_310
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1041;
import net.minecraft.class_310;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.Έ;
import org.rusherhack.client.impl.ф_0;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;

public final class Θ
extends ф_0 {
    private final ColorSetting û;
    private final ColorSetting Ƥ;
    private static final long a = 26516948002706L;
    private static final Map j = new HashMap(13);
    private static final long k;

    public Θ() {
        Θ θ = this;
        super(Έ.p("\r0+&#'$6"));
        Θ θ2 = this;
        int n = 3 ^ 3;
        this.û = new ColorSetting(BindManagerBase.$("/-"), ColorUtils.transparency(Color.WHITE, n));
        Θ θ3 = this;
        int n2 = (int)k;
        this.Ƥ = new ColorSetting(Έ.p("\b->6%/"), ColorUtils.transparency(Color.CYAN, n2));
        Setting[] settingArray = new Setting[2];
        settingArray[5 >> 3] = this.û;
        settingArray[3 & 5] = this.Ƥ;
        ф_0.Ȩ(settingArray);
    }

    @Override
    public void Ή(int n, int n2, RenderContext renderContext, IRenderer2D iRenderer2D) {
        int n3 = n2;
        Θ θ = this;
        class_310 class_3102 = Globals.mc;
        class_1041 class_10412 = class_310.method_22683();
        class_1041 class_10413 = class_10412;
        class_1041 class_10414 = class_10412;
        n = class_1041.method_4486();
        n3 = class_1041.method_4502();
        IRenderer2D iRenderer2D2 = iRenderer2D;
        IRenderer2D iRenderer2D3 = iRenderer2D2;
        IRenderer2D iRenderer2D4 = iRenderer2D2;
        double d2 = 0.0;
        IRenderer2D iRenderer2D5 = iRenderer2D2;
        RenderContext renderContext2 = renderContext;
        IRenderer2D.begin(RenderContext.graphics());
        double d3 = 0.0;
        IRenderer2D.drawGradientRectangle(0.0, n3, n, n3, (double)θ.û, ColorSetting.getValueRGB(), (int)θ.Ƥ, ColorSetting.getValueRGB());
        IRenderer2D.end();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x1A16454ED1BBL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -400621370366584582L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                k = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String c(byte[] byArray) {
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

