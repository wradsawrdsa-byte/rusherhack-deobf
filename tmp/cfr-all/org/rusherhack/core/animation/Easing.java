/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.animation;

import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public final class Easing
extends Enum<Easing>
implements Function<Double, Double> {
    private static final /* synthetic */ Easing[] ȕ;
    public static final /* enum */ Easing BEZIER_CURVE;
    public static final /* enum */ Easing SINE_PULSE;
    public static final /* enum */ Easing EASE_IN_OUT;
    private final Function<Double, Double> Ә;
    public static final /* enum */ Easing LINEAR;
    public static final /* enum */ Easing EASE_IN;
    public static final /* enum */ Easing EASE_OUT;
    private static final long a;
    private static final long b;

    public static Easing[] values() {
        return (Easing[])ȕ.clone();
    }

    private static Easing[] Б() {
        Easing[] easingArray = new Easing[(int)b];
        easingArray[3 >> 2] = LINEAR;
        easingArray[4 ^ 5] = EASE_IN;
        easingArray[2] = EASE_OUT;
        easingArray[3] = EASE_IN_OUT;
        easingArray[4] = BEZIER_CURVE;
        easingArray[5] = SINE_PULSE;
        return easingArray;
    }

    public static Easing valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Easing.class, string2);
    }

    private Easing(Function<Double, Double> easing) {
        Easing easing2 = easing3;
        Easing easing3 = easing;
        easing = easing2;
        easing.Ә = easing3;
    }

    @Override
    public Double apply(Double object) {
        Easing easing = object2;
        Object object2 = object;
        object = easing;
        Function<Double, Double> function = ((Easing)object).Ә;
        return (Double)Function.apply(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = 107878523831201L;
        long l = a ^ 0x58EDCDB04BAAL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -2321953201489981344L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                LINEAR = new Easing((Function<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$static$0(java.lang.Double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
                EASE_IN = new Easing(d2 -> {
                    double d3 = 1.0;
                    return (double)(d2 - Math.cos(Double.doubleValue() * Math.PI / 2.0));
                });
                EASE_OUT = new Easing(d2 -> {
                    Double d3 = d2;
                    return Math.sin(Double.doubleValue() * Math.PI / 2.0);
                });
                EASE_IN_OUT = new Easing(d2 -> {
                    double d3 = Math.PI;
                    return -(Math.cos((double)(d2 * Double.doubleValue())) - 1.0) / 2.0;
                });
                BEZIER_CURVE = new Easing(d2 -> {
                    double d3 = -1.0;
                    reference v1 = d2 + Math.sqrt(-Double.doubleValue() + 1.0);
                    return (double)(v1 * v1);
                });
                SINE_PULSE = new Easing(d2 -> {
                    Double d3 = d2;
                    return (Math.sin((Double.doubleValue() - 0.5) * Math.PI * 3.0) + 1.0) / 2.0;
                });
                ȕ = Easing.Б();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

