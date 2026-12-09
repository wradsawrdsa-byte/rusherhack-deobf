/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_241
 */
package org.rusherhack.client.impl;

import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_241;
import org.rusherhack.client.impl.ə_0;
import org.rusherhack.core.setting.Setting;

public final class դ {
    public double ɶ;
    public double Ҟ;
    private static final long a = 119529377378268L;
    private static final Map d = new HashMap(13);
    private static final long e;
    private static final long[] f;
    private static final Long[] g;
    private static final Map h;

    public void Ŀ(դ դ2) {
        double d2;
        double d3;
        դ դ3 = դ4;
        դ դ4 = դ2;
        դ դ5 = դ2 = դ3;
        դ5.Ҟ = d3 = դ4.Ҟ;
        դ5.ɶ = d2 = դ4.ɶ;
    }

    public String toString() {
        double d2 = this.ɶ;
        double d3 = this.Ҟ;
        return "Vec2d[" + d3 + ", " + d2 + "]";
    }

    public դ(դ դ2) {
        դ դ3 = դ4;
        դ դ4 = դ2;
        դ դ5 = դ2 = դ3;
        դ դ6 = դ5;
        դ.Ŀ(դ4);
    }

    public դ() {
    }

    public դ բ(դ դ2) {
        դ դ3 = դ4;
        դ դ4 = դ2;
        դ2 = դ3;
        return new դ(դ2.Ҟ * դ4.Ҟ, դ2.ɶ * դ4.ɶ);
    }

    public void ʆ(class_241 object) {
        double d2;
        double d3;
        դ դ2 = դ3;
        դ դ3 = object;
        Object object2 = object = դ2;
        ((դ)object2).Ҟ = d3 = (double)((class_241)դ3).field_1343;
        ((դ)object2).ɶ = d2 = (double)((class_241)դ3).field_1342;
    }

    public դ N(դ դ2) {
        դ դ3 = դ4;
        դ դ4 = դ2;
        դ2 = դ3;
        return new դ(դ2.Ҟ + դ4.Ҟ, դ2.ɶ + դ4.ɶ);
    }

    public double Ո(դ դ2) {
        դ դ3 = դ4;
        դ դ4 = դ2;
        դ2 = դ3;
        դ դ5 = դ4;
        double d2 = դ5.Ҟ - դ2.Ҟ;
        double d3 = դ5.ɶ - դ2.ɶ;
        double d4 = d2;
        double d5 = d3;
        return Math.sqrt(d4 * d4 + d5 * d5);
    }

    public boolean equals(Object object) {
        Setting[] settingArray = ə_0.ʋ();
        Object object2 = object;
        if (object2 == (object = object2)) {
            return (3 & 5) != 0;
        }
        if (object2 instanceof դ) {
            object2 = (դ)object2;
            if (((դ)object).Ҟ == ((դ)object2).Ҟ && ((դ)object).ɶ == ((դ)object2).ɶ) {
                return 3 >> 1;
            }
            return false;
        }
        return false;
    }

    public դ ʕ(double d2) {
        դ դ2 = this;
        double d3 = d2;
        return դ.П(new դ(d3, d3));
    }

    public double Ē(դ դ2) {
        դ դ3 = դ4;
        դ դ4 = դ2;
        դ2 = դ3;
        դ դ5 = դ4;
        double d2 = դ5.Ҟ - դ2.Ҟ;
        double d3 = դ5.ɶ - դ2.ɶ;
        double d4 = d2;
        double d5 = d3;
        return d4 * d4 + d5 * d5;
    }

    public double ё(double d2, double d3) {
        double d4 = d2 -= this.Ҟ;
        double d5 = d3 -= this.ɶ;
        return Math.sqrt(d4 * d4 + d5 * d5);
    }

    public static double ӆ(double d2, double d3, double d4, double d5) {
        double d6 = d2 -= d4;
        double d7 = d3 -= d5;
        return d6 * d6 + d7 * d7;
    }

    public int hashCode() {
        long l = 7L;
        l = 31L * l + Double.doubleToLongBits(this.Ҟ);
        l = 31L * l + Double.doubleToLongBits(this.ɶ);
        return (int)(l ^ l >> (int)e);
    }

    public դ ʛ(double d2, double d3) {
        դ դ2 = this;
        return դ.N(new դ(d2, d3));
    }

    public static double Ŀ(double d2, double d3, double d4, double d5) {
        double d6 = d2 -= d4;
        double d7 = d3 -= d5;
        return Math.sqrt(d6 * d6 + d7 * d7);
    }

    public դ(double d2, double d3) {
        double d4;
        double d5;
        դ դ2 = this;
        դ2.Ҟ = d5 = d2;
        դ2.ɶ = d4 = d3;
    }

    public դ П(դ դ2) {
        դ դ3 = դ4;
        դ դ4 = դ2;
        դ2 = դ3;
        return new դ(դ2.Ҟ / դ4.Ҟ, դ2.ɶ / դ4.ɶ);
    }

    public դ ʋ(double d2) {
        դ դ2 = this;
        double d3 = d2;
        return դ.բ(new դ(d3, d3));
    }

    public double ȫ(double d2, double d3) {
        double d4 = d2 -= this.Ҟ;
        double d5 = d3 -= this.ɶ;
        return d4 * d4 + d5 * d5;
    }

    public void ϓ(double d2, double d3) {
        double d4;
        double d5;
        դ դ2 = this;
        դ2.Ҟ = d5 = d2;
        դ2.ɶ = d4 = d3;
    }

    public դ(class_241 object) {
        դ դ2 = դ3;
        դ դ3 = object;
        Object object2 = object = դ2;
        Object object3 = object2;
        դ.ʆ((class_241)դ3);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x777EBB8E73AEL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long l2 = -2270136219334017889L;
        byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
        e = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
        h = new HashMap(13);
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray5 = byArray5;
            byArray5[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[3];
        int n = 0;
        String string = "³®Ê¡èQ}®åÑèhbï";
        int n2 = "³®Ê¡èQ}®åÑèhbï".length();
        int n3 = 0;
        do {
            byte[] byArray6 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l3 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
            lArray[n4] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[2] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n3 < n2);
        f = lArray;
        g = new Long[3];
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

