/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.core.notification;

import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;

public final class NotificationType
extends Enum<NotificationType> {
    public static final /* enum */ NotificationType WARNING;
    private static final /* synthetic */ NotificationType[] W;
    private final int Œ;
    private final long Ǿ;
    public static final /* enum */ NotificationType DEBUG;
    public static final /* enum */ NotificationType INFO;
    public static final /* enum */ NotificationType HINT;
    public static final /* enum */ NotificationType ERROR;
    private static String[] Ǳ;
    private static final long a;

    public long getLifeSpan() {
        return this.Ǿ;
    }

    private static NotificationType[] ӽ() {
        NotificationType[] notificationTypeArray = new NotificationType[5];
        notificationTypeArray[3 ^ 3] = INFO;
        notificationTypeArray[3 & 5] = WARNING;
        notificationTypeArray[2] = ERROR;
        notificationTypeArray[3] = HINT;
        notificationTypeArray[4] = DEBUG;
        return notificationTypeArray;
    }

    public static NotificationType[] values() {
        return (NotificationType[])W.clone();
    }

    private NotificationType(int n2, long l) {
        NotificationType notificationType;
        int n3 = n2;
        NotificationType notificationType2 = notificationType = this;
        notificationType2.Œ = n3;
        notificationType2.Ǿ = l;
    }

    /*
     * Exception decompiling
     */
    public static NotificationType fromTypeID(int var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl18 : ILOAD - null : trying to set 2 previously set to 1
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    static {
        block12: {
            block11: {
                block13: {
                    NotificationType.a = 119730130963583L;
                    var27 = NotificationType.a ^ 137743946473540L;
                    if (NotificationType.Ɓ() == null) {
                        NotificationType.Լ(new String[5]);
                    }
                    var13_1 = Cipher.getInstance("DES/CBC/NoPadding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var27 >>> 56);
                    for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                        v2 = v2;
                        v2[var14_2] = (byte)(var27 << var14_2 * 8 >>> 56);
                    }
                    break block13;
lbl15:
                    // 1 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
                var13_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var15_5 = 5206615329504714869L;
                var17_3 = var13_1.doFinal(new byte[]{(byte)(var15_5 >>> 56), (byte)(var15_5 >>> 48), (byte)(var15_5 >>> 40), (byte)(var15_5 >>> 32), (byte)(var15_5 >>> 24), (byte)(var15_5 >>> 16), (byte)(var15_5 >>> 8), (byte)var15_5});
                ** while (true)
                var11_4 = ((long)var17_3[0] & 255L) << 56 | ((long)var17_3[1] & 255L) << 48 | ((long)var17_3[2] & 255L) << 40 | ((long)var17_3[3] & 255L) << 32 | ((long)var17_3[4] & 255L) << 24 | ((long)var17_3[5] & 255L) << 16 | ((long)var17_3[6] & 255L) << 8 | (long)var17_3[7] & 255L;
                var1_6 = Cipher.getInstance("DES/CBC/NoPadding");
                v3 = SecretKeyFactory.getInstance("DES");
                v4 = new byte[8];
                v5 = v4;
                v4[0] = (byte)(var27 >>> 56);
                for (var2_7 = 1; var2_7 < 8; ++var2_7) {
                    v5 = v5;
                    v5[var2_7] = (byte)(var27 << var2_7 * 8 >>> 56);
                }
                var1_6.init(2, (Key)v3.generateSecret(new DESKeySpec(v5)), new IvParameterSpec(new byte[8]));
                var0_8 = new long[4];
                var4_9 = 0;
                var5_10 = "y*}Ù>,Ùy*}Ù>,Ù";
                var6_11 = "y*}Ù>,Ùy*}Ù>,Ù".length();
                var3_12 = 0;
                while (true) {
                    var7_13 = var5_10.substring(var3_12, var3_12 += 8).getBytes("ISO-8859-1");
                    v6 = var0_8;
                    v7 = var4_9++;
                    v8 = ((long)var7_13[0] & 255L) << 56 | ((long)var7_13[1] & 255L) << 48 | ((long)var7_13[2] & 255L) << 40 | ((long)var7_13[3] & 255L) << 32 | ((long)var7_13[4] & 255L) << 24 | ((long)var7_13[5] & 255L) << 16 | ((long)var7_13[6] & 255L) << 8 | (long)var7_13[7] & 255L;
                    v9 = -1;
                    break block11;
                    break;
                }
lbl48:
                // 1 sources

                while (true) {
                    v6[v7] = v10;
                    if (var3_12 < var6_11) ** continue;
                    var5_10 = "Û¢5nÉÚ»L³3";
                    var6_11 = "Û¢5nÉÚ»L³3".length();
                    var3_12 = 0;
                    while (true) {
                        var7_13 = var5_10.substring(var3_12, var3_12 += 8).getBytes("ISO-8859-1");
                        v6 = var0_8;
                        v7 = var4_9++;
                        v8 = ((long)var7_13[0] & 255L) << 56 | ((long)var7_13[1] & 255L) << 48 | ((long)var7_13[2] & 255L) << 40 | ((long)var7_13[3] & 255L) << 32 | ((long)var7_13[4] & 255L) << 24 | ((long)var7_13[5] & 255L) << 16 | ((long)var7_13[6] & 255L) << 8 | (long)var7_13[7] & 255L;
                        v9 = 0;
                        break block11;
                        break;
                    }
                    break;
                }
lbl61:
                // 1 sources

                while (true) {
                    v6[v7] = v10;
                    if (var3_12 < var6_11) ** continue;
                    break block12;
                    break;
                }
            }
            var8_14 = v8;
            var10_15 = var1_6.doFinal(new byte[]{(byte)(var8_14 >>> 56), (byte)(var8_14 >>> 48), (byte)(var8_14 >>> 40), (byte)(var8_14 >>> 32), (byte)(var8_14 >>> 24), (byte)(var8_14 >>> 16), (byte)(var8_14 >>> 8), (byte)var8_14});
            v10 = ((long)var10_15[0] & 255L) << 56 | ((long)var10_15[1] & 255L) << 48 | ((long)var10_15[2] & 255L) << 40 | ((long)var10_15[3] & 255L) << 32 | ((long)var10_15[4] & 255L) << 24 | ((long)var10_15[5] & 255L) << 16 | ((long)var10_15[6] & 255L) << 8 | (long)var10_15[7] & 255L;
            switch (v9) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl74:
                // 1 sources

                ** continue;
            }
        }
        NotificationType.INFO = new NotificationType(4 ^ 5, var0_8[0]);
        NotificationType.WARNING = new NotificationType(2, var0_8[2]);
        NotificationType.ERROR = new NotificationType(3, var0_8[3]);
        NotificationType.HINT = new NotificationType(4, var0_8[1]);
        NotificationType.DEBUG = new NotificationType((int)var11_4, var0_8[1]);
        NotificationType.W = NotificationType.ӽ();
    }

    public int getTypeID() {
        return this.Œ;
    }

    public static NotificationType valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(NotificationType.class, string2);
    }

    public static void Լ(String[] stringArray) {
        Ǳ = stringArray;
    }

    public static String[] Ɓ() {
        return Ǳ;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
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

