/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.event.stage;

import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public final class Stage
extends Enum<Stage> {
    public static final /* enum */ Stage ON;
    public static final /* enum */ Stage POST;
    public static final /* enum */ Stage ALL;
    private static final /* synthetic */ Stage[] ѻ;
    public static final /* enum */ Stage PRE;
    public static final /* enum */ Stage DEFAULT;
    private final int Ⱥ;
    private static final long a;

    public int getId() {
        return this.Ⱥ;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = 33960401919064L;
        long l = a ^ 0x6497411EDD26L;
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
        long[] lArray = new long[2];
        int n = 0;
        String string = "8ðZ}Ô²BôÈQÍ\b";
        int n2 = "8ðZ}Ô²BôÈQÍ\b".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        PRE = new Stage(-1);
        ON = new Stage(3 ^ 3);
        POST = new Stage(4 ^ 5);
        ALL = new Stage((int)lArray[1]);
        DEFAULT = new Stage((int)lArray[0]);
        ѻ = Stage.ù();
    }

    public static Stage[] values() {
        return (Stage[])ѻ.clone();
    }

    public static Stage valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Stage.class, string2);
    }

    private static Stage[] ù() {
        Stage[] stageArray = new Stage[5];
        stageArray[3 >> 2] = PRE;
        stageArray[5 >> 2] = ON;
        stageArray[2] = POST;
        stageArray[3] = ALL;
        stageArray[4] = DEFAULT;
        return stageArray;
    }

    private Stage(int n2) {
        int n3 = n2;
        Stage stage = this;
        stage.Ⱥ = n3;
    }

    public static Stage getStage(int n) {
        switch (n) {
            case -1: {
                return PRE;
            }
            case 0: {
                return ON;
            }
            case 1: {
                return POST;
            }
        }
        return null;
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

