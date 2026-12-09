/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10090;
import net.minecraft.class_10093;
import net.minecraft.class_1043;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_9209;
import net.minecraft.class_9334;
import org.rusherhack.client.AutoCloseableImpl;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ExtraTooltips;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$62
extends AutoCloseableImpl {
    private final class_1799 string20;
    private static final WeakHashMap<String, Long> method26;
    private boolean field327;
    public final /* synthetic */ ExtraTooltips decode4;
    private static final class_10090 field403;
    private long method11;
    private static final long a;
    private static final String[] f;
    private static final String[] g;
    private static final Map h;
    private static final long[] i;
    private static final Integer[] j;
    private static final Map k;
    private static final Object[] n;
    private static final String[] o;

    public void string25(class_10093.class_331 class_3312) {
        block19: {
            int n;
            Rusherhack$62 c_5A7934;
            CallSite callSite;
            long l;
            block17: {
                block18: {
                    Rusherhack$62 c_5A79342;
                    block15: {
                        block16: {
                            l = a ^ 0x4ED65936FF9AL;
                            callSite = Rusherhack$62.e("n", (long)-4932401397671608302L, (long)l);
                            c_5A7934 = string;
                            try {
                                try {
                                    c_5A79342 = c_5A7934;
                                    if (callSite != false) break block15;
                                    if (Rusherhack$62.e("A", (Object)c_5A79342, (long)-4922354218786468043L, (long)l) == null) break block16;
                                }
                                catch (class_151 class_1512) {
                                    throw Rusherhack$62.e("n", (Object)class_1512, (long)-4931790905420740407L, (long)l);
                                }
                                Rusherhack$62.e("K", (Object)Rusherhack$62.e("A", (Object)c_5A7934, (long)-4922354218786468043L, (long)l), (long)-4933304099533965290L, (long)l);
                            }
                            catch (class_151 class_1513) {
                                throw Rusherhack$62.e("n", (Object)class_1513, (long)-4931790905420740407L, (long)l);
                            }
                        }
                        c_5A79342 = c_5A7934;
                    }
                    try {
                        try {
                            Rusherhack$62 c_5A79343 = c_5A7934;
                            int n2 = 3 ^ 3;
                            Rusherhack$62.e("g", (Object)c_5A7934, null, (long)-4920780324448951918L, (long)l);
                            Rusherhack$62.e("g", (Object)c_5A79343, null, (long)-4922354218786468043L, (long)l);
                            Rusherhack$62.e("g", (Object)c_5A79343, (int)n2, (long)-4918087450993397904L, (long)l);
                            Rusherhack$62.e("g", (Object)c_5A79342, (int)n2, (long)-4918924968649762906L, (long)l);
                            if (callSite != false) break block17;
                            if (class_3312 != null) break block18;
                        }
                        catch (class_151 class_1514) {
                            throw Rusherhack$62.e("n", (Object)class_1514, (long)-4931790905420740407L, (long)l);
                        }
                        return;
                    }
                    catch (class_151 class_1515) {
                        throw Rusherhack$62.e("n", (Object)class_1515, (long)-4931790905420740407L, (long)l);
                    }
                }
                CallSite callSite2 = 128;
                Rusherhack$62.e("g", (Object)c_5A7934, (int)callSite2, (long)-4918924968649762906L, (long)l);
                Rusherhack$62.e("g", (Object)c_5A7934, (int)callSite2, (long)-4918087450993397904L, (long)l);
            }
            CallSite callSite3 = Rusherhack$62.e("y", (long)-4931959094272285126L, (long)l);
            Rusherhack$62.e("C", (int)(callSite3 + (3 & 5)), (long)-4931959094272285126L, (long)l);
            long unused0 = 0x5526F447BCC4C915L ^ l;
            String string = "rusherhack-dynamic-texture/" + (int)callSite3;
            long unused1 = 0x452254FB66AE99EL ^ l;
            Rusherhack$62 c_5A79344 = c_5A7934;
            Rusherhack$62 c_5A79345 = c_5A7934;
            Rusherhack$62 c_5A79346 = c_5A7934;
            Rusherhack$62.e("g", (Object)c_5A79344, (class_1043)new class_1043(string, (int)Rusherhack$62.e("A", (Object)c_5A79346, (long)-4918924968649762906L, (long)l), (int)Rusherhack$62.e("A", (Object)c_5A79346, (long)-4918087450993397904L, (long)l), (3 & 5) != 0), (long)-4922354218786468043L, (long)l);
            Rusherhack$62.e("g", (Object)c_5A79344, (class_2960)((Object)Rusherhack$62.e("n", "rusherhack", (Object)string, (long)-4935616553690046980L, (long)l)), (long)-4920780324448951918L, (long)l);
            Rusherhack$62 c_5A79347 = c_5A7934;
            Rusherhack$62.e("K", (Object)Rusherhack$62.e("K", (Object)Rusherhack$62.e("y", (long)-4918010601400603681L, (long)l), (long)-4935537215614478513L, (long)l), (Object)Rusherhack$62.e("A", (Object)c_5A79347, (long)-4920780324448951918L, (long)l), (Object)Rusherhack$62.e("A", (Object)c_5A79347, (long)-4922354218786468043L, (long)l), (long)-4935745836377252355L, (long)l);
            int n3 = n = 3 ^ 3;
            block12: while (true) {
                try {
                    if (n3 >= 128) break;
                    if (callSite == false) {
                    }
                    break block19;
                }
                catch (class_151 class_1516) {
                    throw Rusherhack$62.e("n", (Object)class_1516, (long)-4931790905420740407L, (long)l);
                }
                int n4 = 2 & 5;
                while (true) {
                    int n5;
                    if (n4 >= 128) break;
                    int n6 = n5 + n * 128;
                    try {
                        Rusherhack$62.e("K", (Object)Rusherhack$62.e("K", (Object)Rusherhack$62.e("A", (Object)c_5A7934, (long)-4922354218786468043L, (long)l), (long)-4920476169509273100L, (long)l), (int)n5++, (int)n, (int)Rusherhack$62.e("n", (int)Rusherhack$62.e("A", (Object)Rusherhack$62.e("A", (Object)class_3312, (long)-4935498973934442318L, (long)l), (long)-4921906646467379835L, (long)l)[n6], (long)-4921178985774403810L, (long)l), (long)-4931886565729042540L, (long)l);
                        n3 = n5;
                        if (callSite != false) continue block12;
                    }
                    catch (class_151 class_1517) {
                        throw Rusherhack$62.e("n", (Object)class_1517, (long)-4931790905420740407L, (long)l);
                    }
                }
                n3 = ++n;
            }
            Rusherhack$62.e("K", (Object)Rusherhack$62.e("A", (Object)c_5A7934, (long)-4922354218786468043L, (long)l), (long)-4932928438847306483L, (long)l);
            Rusherhack$62.e("g", (Object)c_5A7934, (boolean)(5 >> 2), (long)-4922089005404468596L, (long)l);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    private File field43() {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        Rusherhack$62.a = RusherhackImpl47.a(4220480202977200058L, 5914071297851178948L, MethodHandles.lookup().lookupClass()).a(158735850187307L);
                        Rusherhack$62.n = new Object[172];
                        Rusherhack$62.o = new String[172];
                        Rusherhack$62.b();
                        Rusherhack$62.h = new HashMap<K, V>(13);
                        var11 = Rusherhack$62.a ^ 119838137640943L;
                        var13_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            v2 = v2;
                            v2[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[10];
                        var18_4 = 0;
                        var17_5 = "`\u001e;\u00d8\u00a1\u00d01\u0094\u00ab'X\u009e +\u0019\u000fN\u00c4\u008e\u0001\u00f8\u00ad\u0006\u00ef9\u0012\u00aa#U\u00f1\u00d7\u001e\u00ba\u0089,W\u0013\u0002\u00f0\u00a9\u0010o?TsN\u00e2\u00a9\u001e1vY\u00c7\u00ca\u00af|\u00f28\u00a9\u00a3L\u001a\u0000:\u007f\u00dd\u0010\u00f5\u00ee\u00ec&\u00aa\u00a5Nz\u00fbk\u00d0\u00cb\u000b1\u00e5\u00c6\u0015\u00b4Z\u00ffT\u000e\u00e7\u00feA\u00dbX`\u0096\u007f!\u00de(\u0086\u00e0\u00ec'\u000b\u00bc\u00a8\u00c8\u00a9\u00f2\u00c8^\u00e1\u008a\u0010\u00cb\u00f5\u0017\u0002#\u00e9\u00fa\u00d9Fs\u00bc\u00aeI\u00f8\u00ad\u00c78\u00be\u000eB\u00fas/\u00f8l\u00af0\u0083\u0094\u0013L\u001c\u0081\u00a2Q0\u00a5y\u0003\u00e2\u00d1\u0003{\u00a5\u0091P\bo\u00d0s_<\u00f2\u00c9q\u00db|\u000e\u00c7h|#iz\u008bJ\u00f0\u00d2\u0002/]\u0092}\u0010\u009d\u00ff\u00f0\u00b0\u00d9\u00819\u009cb]\u0099(\u0091>j\u0080 P\u007f\u00a6\u00c2\u00e1e\u0084\u009e\u00bcYa\u00bc\u00ddp\u00c2\u00f7\u0016\u0000C$\u00fb\u0090\u009c\u000e\u0019x\b\u0090\u00e1\u0089\u0016\u00f8H\u00d0\\\u00cbtD\u00e3\u00cb\u00ab\u00a4\u00af\u000b8\u0082\u00ca\u00d2\u00c1\u00dc\u008f]<T|?\u00e1\u00ac\u0001\n\u008a\u0095\u0006\r\u009bgx\u001aOXY\u0098\u00d9QK\u00b5\u0015\u0091\u000f\u009a\u00c3\u00ee9\u00f8\u00c3\u00e0\rJj\u00f7\u0082\\\u009fW9\u00bb\u00f8\u001a\u0005\u0091r#xv\u0085";
                        var19_6 = "`\u001e;\u00d8\u00a1\u00d01\u0094\u00ab'X\u009e +\u0019\u000fN\u00c4\u008e\u0001\u00f8\u00ad\u0006\u00ef9\u0012\u00aa#U\u00f1\u00d7\u001e\u00ba\u0089,W\u0013\u0002\u00f0\u00a9\u0010o?TsN\u00e2\u00a9\u001e1vY\u00c7\u00ca\u00af|\u00f28\u00a9\u00a3L\u001a\u0000:\u007f\u00dd\u0010\u00f5\u00ee\u00ec&\u00aa\u00a5Nz\u00fbk\u00d0\u00cb\u000b1\u00e5\u00c6\u0015\u00b4Z\u00ffT\u000e\u00e7\u00feA\u00dbX`\u0096\u007f!\u00de(\u0086\u00e0\u00ec'\u000b\u00bc\u00a8\u00c8\u00a9\u00f2\u00c8^\u00e1\u008a\u0010\u00cb\u00f5\u0017\u0002#\u00e9\u00fa\u00d9Fs\u00bc\u00aeI\u00f8\u00ad\u00c78\u00be\u000eB\u00fas/\u00f8l\u00af0\u0083\u0094\u0013L\u001c\u0081\u00a2Q0\u00a5y\u0003\u00e2\u00d1\u0003{\u00a5\u0091P\bo\u00d0s_<\u00f2\u00c9q\u00db|\u000e\u00c7h|#iz\u008bJ\u00f0\u00d2\u0002/]\u0092}\u0010\u009d\u00ff\u00f0\u00b0\u00d9\u00819\u009cb]\u0099(\u0091>j\u0080 P\u007f\u00a6\u00c2\u00e1e\u0084\u009e\u00bcYa\u00bc\u00ddp\u00c2\u00f7\u0016\u0000C$\u00fb\u0090\u009c\u000e\u0019x\b\u0090\u00e1\u0089\u0016\u00f8H\u00d0\\\u00cbtD\u00e3\u00cb\u00ab\u00a4\u00af\u000b8\u0082\u00ca\u00d2\u00c1\u00dc\u008f]<T|?\u00e1\u00ac\u0001\n\u008a\u0095\u0006\r\u009bgx\u001aOXY\u0098\u00d9QK\u00b5\u0015\u0091\u000f\u009a\u00c3\u00ee9\u00f8\u00c3\u00e0\rJj\u00f7\u0082\\\u009fW9\u00bb\u00f8\u001a\u0005\u0091r#xv\u0085".length();
                        var16_7 = 40;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = Rusherhack$62.b(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                continue;
                            }
                            var17_5 = "\u00a6\u00eb\u00b7\u00c4\u00bd\u0088N\u00e8&\u00c2b*Vx\u00fa7\u0010\u00fe&\u0096\u00c4\u00eaOk\u00c0\u00d7\u00da\u00e1O\u00c0\u009c<Z";
                            var19_6 = "\u00a6\u00eb\u00b7\u00c4\u00bd\u0088N\u00e8&\u00c2b*Vx\u00fa7\u0010\u00fe&\u0096\u00c4\u00eaOk\u00c0\u00d7\u00da\u00e1O\u00c0\u009c<Z".length();
                            var16_7 = 16;
                            var15_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = Rusherhack$62.b(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var21_9 = var13_1.doFinal(v4.getBytes("ISO-8859-1"));
                    switch (v5) {
                        default: {
                            break;                        }
                        case 0:
lbl54:
                        // 1 sources

                        break;                    }
                }
                Rusherhack$62.f = var20_3;
                Rusherhack$62.g = new String[10];
                Rusherhack$62.k = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "(\u00ccL.\u009e\u00b1\u00d2\u0000d},\u0087!\u00d9\u00e5\u00e9";
                var5_15 = "(\u00ccL.\u009e\u00b1\u00d2\u0000d},\u0087!\u00d9\u00e5\u00e9".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) continue;
                    var4_14 = "\nzG#\u00954\u0097\u00f1\u00d9\u00d9Y\u00d0 \u00bf\u009d\u00b2";
                    var5_15 = "\nzG#\u00954\u0097\u00f1\u00d9\u00d9Y\u00d0 \u00bf\u009d\u00b2".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    break;                }
                case 0:
lbl107:
                // 1 sources

                break;            }
        }
        Rusherhack$62.i = var6_12;
        Rusherhack$62.j = new Integer[4];
        Rusherhack$62.method26 = new WeakHashMap<K, V>();
        Rusherhack$62.field403 = new class_10090();
    }

    private boolean field566() {
        long l = a ^ 0x2882C9ABB6D0L;
        return this.string20.method_57826(class_9334.field_49631);
    }

    public boolean field356(boolean bl) {
        long l = a ^ 0x4951A90A5B3BL;
        boolean bl2 = bl;
        Rusherhack$62 c_5A7934 = this;
        try {
            if (c_5A7934.string36(bl2) != null) {
                return (2 ^ 3) != 0;
            }
        }
        catch (class_151 class_1512) {
            throw Rusherhack$62.a(class_1512);
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    public class_1043 string36(boolean var1_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: non catch before exception catch block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2354)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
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

    public void invoke58(class_332 class_3322, double d, double d2) {
        Rusherhack$62 c_5A7934;
        long l;
        block14: {
            block13: {
                Rusherhack$62 c_5A79342;
                CallSite callSite;
                block11: {
                    block12: {
                        l = a ^ 0x40481828FBF3L;
                        callSite = Rusherhack$62.e("n", (long)-4619116992279165829L, (long)l);
                        c_5A7934 = callSite3;
                        try {
                            try {
                                c_5A79342 = c_5A7934;
                                if (callSite != false) break block11;
                                if (Rusherhack$62.e("K", (Object)c_5A79342, (long)-4623502392872950290L, (long)l) != false) break block12;
                            }
                            catch (class_151 class_1512) {
                                throw Rusherhack$62.e("n", (Object)class_1512, (long)-4618497684641477472L, (long)l);
                            }
                            return;
                        }
                        catch (class_151 class_1513) {
                            throw Rusherhack$62.e("n", (Object)class_1513, (long)-4618497684641477472L, (long)l);
                        }
                    }
                    c_5A79342 = c_5A7934;
                }
                CallSite callSite2 = Rusherhack$62.e("n", (Object)Rusherhack$62.e("A", (Object)c_5A79342, (long)-4619920347685532791L, (long)l), (Object)Rusherhack$62.e("A", (Object)Rusherhack$62.e("y", (long)-4623303507997921354L, (long)l), (long)-4621258946665395973L, (long)l), (long)-4619182281280978522L, (long)l);
                CallSite callSite3 = Rusherhack$62.e("K", (Object)class_3322, (long)-4623561001175402749L, (long)l);
                try {
                    try {
                        if (callSite != false) break block13;
                        if (callSite2 == null) break block14;
                    }
                    catch (class_151 class_1514) {
                        throw Rusherhack$62.e("n", (Object)class_1514, (long)-4618497684641477472L, (long)l);
                    }
                    Rusherhack$62.e("K", (Object)callSite3, (long)-4622325720353371752L, (long)l);
                    Rusherhack$62.e("K", (Object)callSite3, (float)((float)d), (float)((float)d2), (long)-4622489087470090514L, (long)l);
                    Rusherhack$62.e("K", (Object)Rusherhack$62.e("K", (Object)Rusherhack$62.e("y", (long)-4623303507997921354L, (long)l), (long)-4619864835639435047L, (long)l), (Object)((class_9209)((Object)Rusherhack$62.e("K", (Object)Rusherhack$62.e("A", (Object)c_5A7934, (long)-4619920347685532791L, (long)l), (Object)Rusherhack$62.e("y", (long)-4621499861106430224L, (long)l), (long)-4619567879430296404L, (long)l))), (Object)callSite2, (Object)Rusherhack$62.e("y", (long)-4619790899023621554L, (long)l), (long)-4621955569493944705L, (long)l);
                    Rusherhack$62.e("K", (Object)class_3322, (Object)Rusherhack$62.e("y", (long)-4619790899023621554L, (long)l), (long)-4623240224119294424L, (long)l);
                    Rusherhack$62.e("K", (Object)callSite3, (long)-4619285115090783869L, (long)l);
                    Rusherhack$62.e("g", (Object)c_5A7934, (long)Rusherhack$62.e("n", (long)-4623835849100931646L, (long)l), (long)-4620929849539532225L, (long)l);
                }
                catch (class_151 class_1515) {
                    throw Rusherhack$62.e("n", (Object)class_1515, (long)-4618497684641477472L, (long)l);
                }
            }
            return;
        }
        try {
            if (Rusherhack$62.e("K", (Object)c_5A7934, (boolean)(3 >> 1), (long)-4620675985165406887L, (long)l) == null) {
                return;
            }
        }
        catch (class_151 class_1516) {
            throw Rusherhack$62.e("n", (Object)class_1516, (long)-4618497684641477472L, (long)l);
        }
        Rusherhack$62.e("K", (Object)callSite3, (long)-4622325720353371752L, (long)l);
        Rusherhack$62.e("K", (Object)callSite3, (float)((float)d), (float)((float)d2), (long)-4622489087470090514L, (long)l);
        CallSite callSite = 128;
        Rusherhack$62.e("K", (Object)class_3322, (Object)Rusherhack$62.e("y", (long)-4620526420153556844L, (long)l), (Object)Rusherhack$62.e("K", (Object)c_5A7934, (long)-4621348082581155210L, (long)l), (int)(2 & 5), (int)(3 & 4), (float)0.0f, (float)0.0f, (int)callSite, (int)callSite, (int)128, (int)callSite, (long)-4618900836764880316L, (long)l);
        Rusherhack$62.e("K", (Object)callSite3, (long)-4619285115090783869L, (long)l);
        Rusherhack$62.e("g", (Object)c_5A7934, (long)Rusherhack$62.e("n", (long)-4623835849100931646L, (long)l), (long)-4620929849539532225L, (long)l);
    }

    /*
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean decode9() {
        long l;
        class_1043 class_10432;
        Rusherhack$62 c_5A7934;
        long l2;
        block31: {
            Rusherhack$62 c_5A79342;
            int n;
            block29: {
                block30: {
                    Rusherhack$62 c_5A79343;
                    block27: {
                        block28: {
                            block33: {
                                boolean bl;
                                block32: {
                                    block25: {
                                        block26: {
                                            l2 = a ^ 0x249DE53D2606L;
                                            n = RusherhackImpl33.field192();
                                            c_5A7934 = file;
                                            bl = (Boolean)c_5A7934.decode4.field42.getValue();
                                            if (n != 0) break block25;
                                            try {
                                                if (bl) break block26;
                                                return 5 >> 3 != 0;
                                                try {} catch (Exception exception) {
                                                    throw Rusherhack$62.a(exception);
                                                }
                                            }
                                            catch (Exception exception) {
                                                throw Rusherhack$62.a(exception);
                                            }
                                        }
                                        bl = c_5A7934.field49();
                                    }
                                    if (n != 0) return bl;
                                    break block32;
                                    try {} catch (Exception exception) {
                                        throw Rusherhack$62.a(exception);
                                    }
                                }
                                if (!bl) return false;
                                c_5A79343 = c_5A7934;
                                if (n != 0) break block27;
                                break block33;
                                try {} catch (Exception exception) {
                                    throw Rusherhack$62.a(exception);
                                }
                            }
                            try {
                                if (c_5A79343.string20.method_57826(class_9334.field_49631)) break block28;
                                return false;
                                try {} catch (Exception exception) {
                                    throw Rusherhack$62.a(exception);
                                }
                            }
                            catch (Exception exception) {
                                throw Rusherhack$62.a(exception);
                            }
                        }
                        c_5A79343 = c_5A7934;
                    }
                    class_10432 = c_5A79343.string36((4 ^ 5) != 0);
                    try {
                        if (class_10432 == null) {
                            return (3 ^ 3) != 0;
                        }
                    }
                    catch (Exception exception) {
                        throw Rusherhack$62.a(exception);
                    }
                    c_5A79342 = c_5A7934;
                    if (n != 0) break block29;
                    try {
                        if (c_5A79342.field327) break block30;
                        return (3 ^ 3) != 0;
                        try {} catch (Exception exception) {
                            throw Rusherhack$62.a(exception);
                        }
                    }
                    catch (Exception exception) {
                        throw Rusherhack$62.a(exception);
                    }
                }
                c_5A79342 = c_5A7934;
            }
            File file = c_5A79342.field43();
            long l3 = method26.getOrDefault(file.getName(), 0L) - (System.currentTimeMillis() - TimeUnit.MINUTES.toMillis(1L));
            l = l3 == 0L ? 0 : (l3 < 0L ? -1 : 1);
            if (n != 0) return (boolean)l;
            try {
                if (l < 0) break block31;
                return (2 & 5) != 0;
                try {} catch (Exception exception) {
                    throw Rusherhack$62.a(exception);
                }
            }
            catch (Exception exception) {
                throw Rusherhack$62.a(exception);
            }
        }
        try {
            class_10432.method_4525().method_4325(file);
            method26.put(file.getName(), System.currentTimeMillis());
            l = 1;
        }
        catch (Exception exception) {
            long unused1 = 0x3CE5C8542AFFE122L ^ l2;
            Object[] objectArray = new Object[3 & 5];
            objectArray[2 & 5] = exception;
            Rusherhack$62.e("K", (Object)c_5A7934.decode4.getLogger(), (Object)("Unable to save map: " + c_5A7934.string20.method_7964().getString()), (Object)objectArray, (long)7069996587782919084L, (long)l2);
            return (2 & 5) != 0;
        }
        return (boolean)l;
    }

    public Rusherhack$62(ExtraTooltips module_1A2A56, class_1799 object) {
        long l = a ^ 0x21DA1233BBDAL;
        Rusherhack$62 c_5A7934 = object2;
        Object object2 = object;
        Object object3 = object = c_5A7934;
        ((Rusherhack$62)object).decode4 = module_1A2A56;
        ((Rusherhack$62)object).method11 = System.currentTimeMillis();
        ((Rusherhack$62)object3).field327 = 3 ^ 3;
        ((Rusherhack$62)object3).string20 = object2;
    }

    public boolean field49() {
        boolean bl;
        block12: {
            block11: {
                class_1799 class_17992;
                int n;
                block10: {
                    long l = a ^ 0x7AB019779526L;
                    n = RusherhackImpl33.field192();
                    try {
                        try {
                            class_17992 = this.string20;
                            if (n != 0) break block10;
                            if (class_17992 != null) {
                            }
                            break block11;
                        }
                        catch (class_151 class_1512) {
                            throw Rusherhack$62.a(class_1512);
                        }
                        class_17992 = this.string20;
                    }
                    catch (class_151 class_1513) {
                        throw Rusherhack$62.a(class_1513);
                    }
                }
                try {
                    try {
                        bl = class_17992.method_31574(class_1802.field_8204);
                        if (n != 0) break block12;
                        if (bl) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw Rusherhack$62.a(class_1514);
                    }
                    return 5 >> 2;
                }
                catch (class_151 class_1515) {
                    throw Rusherhack$62.a(class_1515);
                }
            }
            bl = false;
        }
        return bl;
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
    }

    private static String b(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2F60;
        if (g[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])h.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$62", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = f[n2].getBytes("ISO-8859-1");
            Rusherhack$62.g[n2] = Rusherhack$62.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return g[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$62.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$62" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x25E6;
        if (j[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = i[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$62", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Rusherhack$62.j[n2] = n3;
        }
        return j[n2];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Rusherhack$62.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$62" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (o[n3] != null) {
            return n3;
        }
        Object object = Rusherhack$62.n[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 52;
            case 1 -> 16;
            case 2 -> 38;
            case 3 -> 32;
            case 4 -> 10;
            case 5 -> 8;
            case 6 -> 23;
            case 7 -> 60;
            case 8 -> 33;
            case 9 -> 56;
            case 10 -> 50;
            case 11 -> 22;
            case 12 -> 25;
            case 13 -> 63;
            case 14 -> 54;
            case 15 -> 1;
            case 16 -> 30;
            case 17 -> 26;
            case 18 -> 13;
            case 19 -> 44;
            case 20 -> 12;
            case 21 -> 51;
            case 22 -> 15;
            case 23 -> 18;
            case 24 -> 4;
            case 25 -> 3;
            case 26 -> 47;
            case 27 -> 29;
            case 28 -> 37;
            case 29 -> 27;
            case 30 -> 49;
            case 31 -> 46;
            case 32 -> 7;
            case 33 -> 42;
            case 34 -> 35;
            case 35 -> 40;
            case 36 -> 9;
            case 37 -> 59;
            case 38 -> 17;
            case 39 -> 2;
            case 40 -> 55;
            case 41 -> 36;
            case 42 -> 14;
            case 43 -> 58;
            case 44 -> 20;
            case 45 -> 6;
            case 46 -> 28;
            case 47 -> 61;
            case 48 -> 53;
            case 49 -> 43;
            case 50 -> 48;
            case 51 -> 31;
            case 52 -> 24;
            case 53 -> 39;
            case 54 -> 57;
            case 55 -> 0;
            case 56 -> 5;
            case 57 -> 19;
            case 58 -> 21;
            case 59 -> 45;
            case 60 -> 41;
            case 61 -> 34;
            case 62 -> 11;
            default -> 62;
        };
        int[] nArray = new int[6];
        int n5 = 0;
        while (n5 < 6) {
            n2 = 7 * (5 - n5);
            n = (int)(l >>> n2 & 0x7FL);
            if ((n -= n4) < 0) {
                n += 128;
            }
            nArray[n5] = n;
            ++n5;
        }
        char[] cArray = ((String)object).toCharArray();
        n2 = 0;
        while (n2 < cArray.length) {
            n = nArray[n2 % nArray.length];
            if (n == 0) break;
            cArray[n2] = (char)(cArray[n2] ^ n);
            ++n2;
        }
        Rusherhack$62.o[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = n;
        n[0] = "]w%?gnX8\u00157%b";
        objectArray[1] = "\u0014\fAn\u0012\u0006\u001f\u0003P!o\u001e\f\u0004Yh";
        objectArray[2] = "\u0006#X!a\f\u001a9Z}{\u0018\n:\u0011l|\u000b\f\u007fLjg\r\u0000?X!@\u001c\u001d%Vat";
        objectArray[3] = "\\sFq+^W|W>JP\\wSd";
        objectArray[4] = "npoIBBrjm\u0015XVbi&\u0004\\^dl|IQGh,n\u0002QCtpmI]Xewd\u0002\u001eznf}\u000bU";
        objectArray[5] = "e\u0004\tI;9y\u001e\u000b\u0015!-i\u001d@\u0004&>oX\u0002\b.+c\u0018\tI\u0000\u0000e\u0011\t\u0002;";
        objectArray[6] = "\u0002\u0016\u0016h\t\u001a\u001e\f\u00144\u0013\u000e\u000e\u000f_%\u0017\u0006\b\n\u0005h\u0012\u0002\u001d\b_\u033a";
        objectArray[7] = Integer.TYPE;
        Rusherhack$62.o[7] = "java/lang/Integer";
        objectArray[8] = "1\"8\u001e\u001fA-8:B\u0005U=;qS\u0001];>+\u001e\u0004Y.<q\u04dd";
        objectArray[9] = "H$2M\r;T>0\u0011\u0017/D={\u0000\u0010<Bx&\u0006\u000b:N82M=!H:0\u0002\u0011\u001dB\"!\n\u0011)";
        objectArray[10] = "\u0000u.yu\u000f\u000bz?6\u0019\f\u0005x=y5";
        objectArray[11] = Boolean.TYPE;
        Rusherhack$62.o[11] = "java/lang/Boolean";
        objectArray[12] = "\u0013\u0016\u0019-q\u0002\r\u001e\u0003b<\u0018\u0017\u0014\u001a>-\u0012\u0017\u0003A\u00186\u001a\u001c\"\u0001%+";
        objectArray[13] = Long.TYPE;
        Rusherhack$62.o[13] = "java/lang/Long";
        objectArray[14] = "|&{okP`<y3qDp?2\"uLv:hopHc82\u01bb";
        objectArray[15] = "\u0019\u000es\u0018~s\u0005\u0014qDdg\u0015\u0017:Uct\u0013RxYka\u001f\u0012s\u0018EJ\u0019\u001b";
        objectArray[16] = "O%QZ?\\:\u0005ZU.\u0013[\u000bQ^*I/";
        objectArray[17] = Void.TYPE;
        Rusherhack$62.o[17] = "java/lang/Void";
        objectArray[18] = "C\u0013`Q_\u000f]\u001bz\u001e&\u001fH\u0019^Q\u0002\u0012d\u0013f";
        objectArray[19] = "J!Y\u0003?\u0016A.HL]\u0015N'";
        objectArray[20] = "-\u0019\"xHC-\u00195$DL7R5:DY0#ga\u001c\u0013";
        objectArray[21] = "@o/b'`@o8>+oZ$8 +z]Ub\u007fy8";
        objectArray[22] = "##c\u0015\"t##tI.{9htW.n>\u0019&\u000b{.";
        objectArray[23] = "=P;M#?=P,\u0011/0'\u001b,\u000f/% j~S\u007fg";
        objectArray[24] = "\u0007`|T4v\fom\u001bIc\u001euoX";
        objectArray[25] = "\u0005T}SH>\u000e[l\u001c2:\u001dZ|S\u0004>\n";
        objectArray[26] = "i&xJl'i&o\u0016`(smo\b`=t\u001c5W2z";
        objectArray[27] = "<9\f|4:<9\u001b 85&r\u001b>8 !\u0003Jgob";
        objectArray[28] = "\"\u0014f\u0018*Z\"\u0014qD&U8_qZ&@?.#\u0006w\n\u007fUqZ&@?.!\u0005v";
        objectArray[29] = ",i\u00153cP0s\u0017oyD p\\~}L&u\u00063pU*5\u0013~r@0h\u001dob\u000b1~\u001cytWmR?tiL-V\u0013mE@;o\u0007oth\"u\u0013ztW";
        objectArray[30] = "soA\u0011G*wrA\u0000Z*4}\u000e\u0017]6nr\u0003J@-nhA-G7(T\r\u000eL nV\u000e\u0014";
        objectArray[31] = "\tLH?F`\tL_cJo\u0013\u0007_}Jz\u0014v\u0005#\u001b0";
        objectArray[32] = "\u0011HS\u0016\u0003q\u0012F\u000b\u0011Ds\u001e\u0007c\u001eAz\b";
        objectArray[33] = "np\u001f\u0012\u0015lm~G\u0015Rna?9\u0012Oj";
        objectArray[34] = "t\f0\fE\u000b\u0001.3\u0002\u001d\fF,?C|\u001aJ.\u0015\u001dG\u0003@.a";
        objectArray[35] = "\u0017{R\bH\u0018\u00124m\u0007\u0016\u0004\tIP\u001b\u0003\u0010\u0010";
        objectArray[36] = "cN'<1\u0019cN0`=\u0016y\u00050~=\u0003~tb*lF";
        objectArray[37] = "\u0011'\u0014\u0012\u0019Y\u0011'\u0003N\u0015V\u000bl\u0003P\u0015C\f\u001dQ\u0005G\u0007";
        objectArray[38] = "Q \u0015\u0002\u0011\fQ \u0002^\u001d\u0003Kk\u0002@\u001d\u0016L\u001aS\u001e";
        objectArray[39] = "t==\u007f\u0011\u0015t=*#\u001d\u001anv*=\u001d\u000fi\u0007z`L";
        objectArray[40] = "on74-Gon h!Hu% v!]rTu)x";
        objectArray[41] = "o\\Vd\tRo\\A8\u0005]u\u0017A&\u0005Hrf\u0013zT\u00022";
        objectArray[42] = "UN^f!xIT\\:;lYW\u0017+?d_RMf\u0248";
        objectArray[43] = "\u001cb6g\u0019f\u0000x4;\u0003r\u0010{\u007f*\u0007z\u0016~%g\nc\u001a>7,\ng\u0006b4g\b|\u001e}0'\u000f=\u0012b6g\"g\u0016}\u0003,\rv\u0001u?*\u000e";
        objectArray[44] = "\u0000#zQBn\u001c9x\rXz\f:3\u001c\\r\n?iQQk\u0006\u007fZ\u0013_y\u000e=n";
        objectArray[45] = "+\u0000|\u00057T+\u0000kY;[1KkG;N6:;\u0018j";
        objectArray[46] = "[a\u0005N77Y\u007fL-<,Fz\u001aS%jR@\u0016\u0001>3";
        objectArray[47] = ")fY\u001b b)fNG,m3-NY,x4\\\u001c\u0005}2w";
        objectArray[48] = "sP\u0014Y':sP\u0003\u0005+5i\u001b\u0003\u001b+ njQG}j$";
        objectArray[49] = "g!\u0017@b5n/\u0014\t!8h/\u0000\u000b<>*>\u0013\u001ej6m \u001f@]?j*\u001f\u001c_3t+\u0016\u0007a?";
        objectArray[50] = "\u0007uKRR>\u0007u\\\u000e^1\u001d>\\\u0010^$\u001aO\rE\tg";
        objectArray[51] = "B47te\u001aB4 (i\u0015X\u007f 6i\u0000_\u000epi:";
        objectArray[52] = Float.TYPE;
        Rusherhack$62.o[52] = "java/lang/Float";
        objectArray[53] = "3\u0017:LO\u001a1\ts/D\u0001.\f%Q]G:";
        objectArray[54] = "\u0017/";
        objectArray[55] = "\u0004\"\n\u0017JL\u0004\"\u001dKFC\u001ei\u001dUFV\u0019\u0018M\u000f\u0015\u0015";
        objectArray[56] = "R\u0011YR\u001dbR\u0011N\u000e\u0011mHZN\u0010\u0011xO+\u001cLF;";
        objectArray[57] = "X\u0000[hN\u0013X\u0000L4B\u001cBKL*B\tE:\u001ev\u0017N";
        objectArray[58] = "-N\u001a\rJ!1T\u0018QP5!WS@T='R\t\rY$+\u0012\bWQ81\u00124W]9\u0017H\u0014OK";
        objectArray[59] = "Fzm\u0001BQMu|N.DX~";
        objectArray[60] = Byte.TYPE;
        Rusherhack$62.o[60] = "java/lang/Byte";
        objectArray[61] = "rQ\u0004U(%y^\u0015\u001aE!yB!Qw<}^\u0011Q";
        objectArray[62] = "\u0001\b\u0014dDi\u001d\u0012\u00168^}\r\u0011])Zu\u000b\u0014\u0007d_q\u001e\u0016]\u0275";
        objectArray[63] = "~i{0#\u0006q|#\u0004_$Qfn>i\rf";
        objectArray[64] = ";\u0007\u0017>/\f8\tO<i\u0003#\u0015\u0004+/!9\u0007\u0013,d\u0016";
        objectArray[65] = "\u007f\u0006";
        objectArray[66] = "*X\r$z\u0018%Z\u000e7=\u001f9\u00176 '\u0018!^\u001e\u0001=\f%J\u000f";
        objectArray[67] = ":\u000e";
        objectArray[68] = "-p";
        objectArray[69] = "\u0014=\nq\u001a\u000e\u001f2\u001b>g\u0016\f5\u0012wv\u0017\u00170\u0018uF";
        objectArray[70] = "!7PY\u001b!\"9\b[].9%CL\u001b\u001c?7H\\T=/\u0015NYG<.\"U";
        objectArray[71] = "6.\u0007\u0006\t@C\u000e\f\t\u0018\u000f\"\u0000\u0007\u0002\u001cUV";
        objectArray[72] = "C1{k@+C1l7L$Yzl)L1^\u000b>}\u001dp";
        objectArray[73] = "\f)\flZ{\f)\u001b0Vt\u0016b\u001b.Va\u0011\u0013Iu\u000e ";
        objectArray[74] = "OnkYM0Ilx@\u0010L\u0018bgO\u001b\u001bF92\u0017wu\u00188mW\u001b!\u0012:pQ";
        objectArray[75] = "\u000b\u001bT{m7V\u001eRc\u0015;\b\u0001VS/kVY.9|1W\t\u0010:/2Rd";
        objectArray[76] = "tNi[H0|\u0005,\\t.|\u0000Q\u0007\f5m$l\u001b\u0019!t\u007fvPE!q\u0011p\u000eI(\u0011\u0018(\u000fE%,\u001fp\u0018LHv\u001bq\u0010\u001e3k\u0016q\ft";
        objectArray[77] = "\u001a=$\u001d/\u007f\u00109c\u0007F|L/^\u001f)|L)\u001aD\u007f}X0*@!-OS";
        objectArray[78] = "js\u0002\u0019K\u001d6 Q\u0000Pg-'\t\u001bO =NT[^\u0004kt\fVMW=NT[M\u0018:4\b\b\u001e\u0001!N";
        objectArray[79] = "^?l\t|TP#t\u0002\u0017R\u00065h\u0003~^?;h\u0013z8Q80\u0016*\\\u00116sV\u0017";
        objectArray[80] = "^\u0005lV|TG\u0003v[L\fAEvP >\u0012\u0001(\nqiQ\u0005kZp\u0018N^(71UQT*F.\u000e\u00129d\u000b6\b\u001c\u0004}\r,\u0005,";
        objectArray[81] = "\u0017B\u001c6\u0014[]\u001b\u0002-%C\u0000\u0002\u00005IqTC[k%\u001fVCPjBZ\u0016\u0004\n8%";
        objectArray[82] = "Ve]BooX`^\u0012\u0010\u007fUsX\u0010G+\f\"\u0002|ik\u000fd@\u0000-zPz";
        objectArray[83] = "M7,:nw\u001f4\u007fdPmM6#]-.Y!y,2u\u001aL|1-{B(,%j/CL/\"=q\u001e6yf3~$";
        objectArray[84] = "\u0001HvK)l]\u0018hG8TU\u0011zG(98\n-])hI\u0015v\u001eDm\b\u0019,\u001f.=\t\u0017nQD)\u0004\n|\u001c56_I\u0011";
        objectArray[85] = "'bt&2Ov}{ X^1{\u0012sd\u001bv`{,(Es\u0007(ue\u001c+nw9;\u0019L=.tbA%bb*g&";
        objectArray[86] = "\u0006`\b2\u0019*C OhKMZ6IbF!hg\u000b;\u001fMMgOc\u0011pTaUn!t\u0004&G>L5\u00024Wc!'@6V8[q\u00048Y\u0002";
        objectArray[87] = "fK!Bu\u001boHx]\u001a\u000ffUzDv=6\u0016*\u0019$jfO|G'\u00056PjB\u001aZa\u0015b\u001e~\u001aoV\"#";
        objectArray[88] = "\u0004Gcx\u0016.\u0011Yq>.+\u0006_i&B\u0019W\u00181p.)\u000fBx+U4\u0002BdAA*\u0001\u001a1!T4\u0013\\\t";
        objectArray[89] = "=j_\u0007a<mt\bwqf_mO\u0017\rg65Z\u0017cah9Sw";
        objectArray[90] = "B%</;.\u001a&w5&@&\u0015I\u0012f@Byixi*\u0012xg:'";
        objectArray[91] = "4K`u?H+\u0010#\u0018\u007fC(\u0012\u001de?D$Klzd\u0007I";
        objectArray[92] = "'m\u0013I\u0012s86P$To\"5\u0007OCK>5nY\u0012\u007f7m\u001fFI<Z,RYC>+3\t\u001a.\u007ff,\u0003\u0018_`=on";
        objectArray[93] = "^`WsL|@jOlpp^hHy'\"\u000e;\u0017,psYcH(\u001f#FuM";
        objectArray[94] = "_\u0003'FQ]TOyP)\u0216n\u001azOFE\u0007Ke@@";
        objectArray[95] = "Wvk}\u007fF^u2b\u0010RWh0{|`\u0005%n \u0010VDv2llO[o!\u001c";
        objectArray[96] = "0+\u000e\u0010\u001d=/pM}E!+x\u000f\u001d!q$vK\u0010\u001frwuN}";
        objectArray[97] = "ni:G#\u0016(gpEHP\u0013$7_%@b;l\u001cH\u0001/$f\u001e9\u001etg\u000b";
        objectArray[98] = "\u000edJf&\u001a\u00144M|H\u01d5r7@mqO\u0012\"^\u007f7w\u0018'Idr\rNcGkH";
        objectArray[99] = "6\u001dN\u0000-\u0002)F\rm\u007f\u00141DZ\u0011\u0011\u000ew\\^Q`\u0011,\u001f3T}\u000e\"GW\u0004iIvF3\u0010-\u000e&\u001dB\u000fvMK";
        objectArray[100] = "jY\u001871\u0010,\u0005\u001e6\u000b\u0016r\u001b0fw\u0014t\u0013up1\u0003-Y\u000b6m\u0005,c";
        objectArray[101] = "8\u001b.U9X:\u000bs\bWP-\rv^;bpI.\u0000WX\"JwV&Q!\u0013h9/N|\u0010g\u0004=\u0004\u007f\u001e\u0016@-\u000e:\rj\u0004<Q$q";
        objectArray[102] = "7\u001c\u0007PY\u0013hK\u0006Aa\u01a1\u000bH\n^Y\u001c5KY]\\q";
        objectArray[103] = "=p\u0014R!X\"+W?gD8(\u0000Tp)yr\u0000\u000f#\u001906UAw)yr\u0000\u000f#\u001906UAw)=p\u0014R!X\"+W?";
        objectArray[104] = "G2\u001a`2^L~DvJ\u00c3vzLc:@K*R4J";
        objectArray[105] = "3\u0012\u0017[\f.8\u0013\f\u0000vv,\u0010\t[\u001aD{QS\rN\u00130\f\u0006R\u001ah#\t\u0017\u0007va}\u0016\b\fKx{\f\u0005<Kz T\u0004\u0002H)#Qi\u0001\u001fry\u0001W\u0002Lq|lP\u0004\u0018(q\u0015XM\u0015r<lP\u0004\u0018(q\u0015XM\u0015r<lTU\u0017+,RW\u0006\u0014.AQ\u0000]N~\u007fRS^K\u0013|\u0005\b\u0004\u001b-\u007fV\u000b\u0001v.(\rQQH-{\u000eT<\u001cl,\u000fSFJ(\"\u0000i";
        objectArray[106] = "thd\\ti>1zGEqc(x_)C0m)\u0006~\u0014rm$D +m?vWE";
        objectArray[107] = "\nJW\u000b\"e\u0015\u0011\u0014fqy\u000b<[\u001asowO@\nyl\f\u001a\u0016Yy{w";
        objectArray[108] = "&\u0013OUUB<CHO;\u038cZ\u0012HU\u0003Bd\u0011\u001bV\u0006";
        objectArray[109] = "\u0001\u0012\f[e&\u0014\f\u001e\u001d]#\u0003\n\u0006\u00051\u0011POW^dFS\u001f\u0007Z0xPL\u0004_]{\u0007\u0017^\u000fcxT\u0014[b`/\u000fN\u000b\\c|\fKf\b\"+\rL\u001c^f%\u0002v";
        objectArray[110] = "x9& Km><d5\b\u0007-1w1J{Air0V\u007f:<$cVhA";
        objectArray[111] = "B\u0013icXdI_7u \u007fs\u00014m\\v\u0019\u0018,hO\u0016\u0013\u00040p@|\n\u001c5c ";
        objectArray[112] = "l/_`T^gc\u0001v,\u0182]m\r3T\u00119-\u0003p\u0014,3\"VkPJ'l\u0015r,";
        objectArray[113] = "y\u0005\u0011>\u0001\u001fmKR'}\u0012s\u001d[7}\u0013h\u0017C`\u0007E,\u0019LZ";
        objectArray[114] = "If6 y6W32.\u0012\"Xb;,Eq\u0007?o{\u0012=Y`1,i.\\qd";
        objectArray[115] = "x4c?\u001ej\u007f';e\u0018U('{kF9A\"?{Mi0=d8 l*?:8\u001fk9g`> ";
        objectArray[116] = "\u0006UC00BWJL6ZD\u0000Lb%\u0016F\u0003YX;&+W\f\u0018e=B\b@F`Z\u0011Q\r\u001f83N\u001dS\u001a_`\u0017P\nB6?[\u000e\u000f%";
        objectArray[117] = "3Hj7n6uM(\"-\\eL(\nr'vH2 y\\w\u001d)&(-hFjK-54].!k0vHmK";
        objectArray[118] = ">K\u007f<\u0005vnU(L\u0006&xly7\u000e/yY~\u0014\u00007d%np\u0014&8Tq+WK";
        objectArray[119] = "3\u001b\u000bN\"\u0015~ML\u0015HoB:j.\u0005q\u0003LPNt@<\u0001\u0006\t/";
        objectArray[120] = "M\u0002\u0004x\u0002c\nW\t~\u0011\u001e\u001bP\u001bL\u0003d\nP\u001dV6\u001e\t\u0001\u001azRo\u0016ZY\u0017";
        objectArray[121] = "3\u0010C;_\u0010`\u001cI)o\u00046\u0014\u000e5(\u0014_A\u0018eW\u0015`\u0002\u001f3\u0000z3\u0010C;_\u0010`\u001cI)o";
        objectArray[122] = "o}tz07d1*lH\u0179^b..)*/k-w6";
        objectArray[123] = "+P\u0002k0\u0005a\t\u001cp\u0001\u001d<\u0010\u001ehm/oUO1<x/\n\u0011r|\u001e5T\u001c7\u0001";
        objectArray[124] = "\u001e.8,;X\u0015bf:C\u03c1/#g3sJP0f1=";
        objectArray[125] = "\r\u001fm0!F]\u0001:@(\u0018[\u0010{;MK]My})\u000bS\u000e9@";
        objectArray[126] = "\u00029\\1.\u001b\u0016w\u001f(R\u0018\u0001:\r2>*P{WiR\u0017\u0013+\u000eo(AW%\u0001U";
        objectArray[127] = "HH$d`HAK}{\u000f\\HV\u007fbcn\u0018\u001a!439HLya2V\u0018Sod\u000f\u0003\u0019\u0017%bf\\UI \u0005";
        objectArray[128] = "(Z\n\fZVxD]|Y\u0006nr\u000f\u0019[ko\b\u001b\u0011\n\u001apSX|";
        objectArray[129] = "V<WWo\u0013\u001e>NZcrC\u0000T\f#\u001fSqKW`r\u0012<T]b\u0003\rg\u00170";
        objectArray[130] = "4,JC9Zm%\u0014\u0010AW`>%A%E`BA\u0014|\u0002j+\u001eX\"\u0007\r";
        objectArray[131] = "\u000f\u001e5KRb\u0015N2Q<\u0473sPgP]?NIaJP";
        objectArray[132] = "7\",Y,h)(4F\u0010d7*3SG6gyk\u0001\u0010g0!3\u0002\u007f7/76";
        objectArray[133] = "\rj+0q\u0013Y:q?wvQ=5?s\u001ackyc$N4m >,\u001b\nns=)v\t9(gyH\nj+b\u0014";
        objectArray[134] = "YV\u0016\u0000?mC\u0006\u0011\u001aQ\u0430%\u0018D\u001b00\u0018\u0001B\u0001=\u0000";
        objectArray[135] = "\u001fJ\\\u0006v\u001dU\u0013B\u001dG\u000e\u0004\u001bD\u000e\u0010Y[F\u001fb<\u000bU\tC\u000e|]\n\u0015";
        objectArray[136] = "\u001ff\t\u0013KNSy\u001d\u00150\u00dc\"*\u000bVI@\u001c%\u000bPW";
        objectArray[137] = "f\bAx_{+^\u0006#581*\u001c Q%-oL/\b|9P\u000f(^+V^\u0016y\r+i\u001d\u0011/ZD";
        objectArray[138] = "5\f\u00024K_>@\\\"3\u01a1\u0004CH0\u000bV{\u000fW$\r";
        objectArray[139] = "+<\u0004e\u007f\u0015 pZs\u0007\u049a\u001a~V6\u007fZ~>Xu?g";
        objectArray[140] = "\u001ar*7dV\u0011>t!\u001c\u0167+1ye$K\u0014r~3s";
        objectArray[141] = "'W<}U\u001dt[6oe\u0013,Qc@\f\u00136Z\f/\u000eJsX3l\t\u001c$7";
        objectArray[142] = ":hU:\u0011Z|m\u0017/R0~y\u0007/\u0017]\u00038\u0001*\fHxmWy\f_\u0003k\u0014+\b\ny=P%\u00070";
        objectArray[143] = "Y\u0014TJ0_MZ\u0017SL\\Z\u0017\u0005I n\u000bV_\u0013LVS\u0001\\\u0016,CM\u0013\u001a.";
        objectArray[144] = "\u001d\u0010h*\"s\u0016\\6<Z\u02a6,R:y\"<H\u00124:b";
        objectArray[145] = "\u00045/a\u0004#\u0011+='<&\u0006-%?P\u0014Wj\u007fe<y\u0005=54\u0001)\u001bjE2C.\bk?d\u0007 \u0007Q";
        objectArray[146] = ";\u000fZ\u0003\u000bPk\u0011\rs\n\u001d`\u001aJ\bg]k]NN\u0003\u001de\u001e\u000es";
        objectArray[147] = "{N#,s\u007f?_|2\u000fmcY|:X:8\u000e\u0018oeoeLc:3<e[";
        objectArray[148] = "##a= +6=s{\u0018 ( pi\u0018!3*h>bww$g\u0004";
        objectArray[149] = "&\n\u0007\u001d(`<Z\u0000\u0007F\u0450ZX\u0016M\"q<LX\u000e;";
        objectArray[150] = "KI\u001a?\n.\r\u0015\u001c>0,N\u001a\u0011|T9H\u001ew>\b>\u000fC\u000e6A3U\u000ew>\b>\u000fC\u000e6A3U\u000ew>\b*T\u0002\u000bf\toX\u001dw";
        objectArray[151] = "I\f\u001c.\u001a%P\u0014\u0019=z&E\u0005&/\u00027S\u0004\u0006)\u0017#)\t\u00183\u0006/C\u0010\u00006\u0015OC\u0016\u00101@5\u0015R\u001e>z";
        objectArray[152] = "g\u0001\u0018l\nF!]\u001em0@e@\u0015\u0011YDbZ\u0005TO\u0002u\u0003O*\t^s\u0002u";
        objectArray[153] = "\u000f3\\\u0017\u001a7\u0016,E\u0004j$\u00031e\t\u0010*\b\">\bV6\u0003qO\u0017\run";
        objectArray[154] = "\u0007{od\u0012n\t~l4m~\u0004mj6:*]<>Z\u0003oTdr<\u0017!\u0017}";
        objectArray[155] = "\u00179\u0010\u0007j@\u0014&JC\u0015H\u0019>i\u0015m\\t!W\u0004mZ\u0019-RMp'";
        objectArray[156] = "4`Yv.Px\u007fMpU\u03ab\t(\\\"%C4xBu";
        objectArray[157] = "{V\u001an;\u0014p\u001aDxC\u013cJFY`}\u00194H\\c-f [Oby\u001cv\u001fAmC";
        objectArray[158] = "=U6|J\u0001'\u000b;97\u0002.O9f[0}\tc:\u000fg'L#~O\u0000zI%f7\u001e9\b#}KZ(W=\u0001H\u00003\u00039~[\u00011MYkH\n \t#=\f\u0004/3";
        objectArray[159] = "\u0007`4~\u0012\b@59x\u0001u\u0455_n.\u001d\u001aR\"){\u0010\u001cA";
        objectArray[160] = "\u0012Zs\u0016,\u0016\u001bY*\tC\u0002\u0012D(\u0010/0D\u0001uH\u007fgFVs\u0010?\u000b\u0012\\q\r9gORt\u000f~\u0003\u000f\\7OC";
        objectArray[161] = "xat2=]td=/@_vf\fw)Q#w2tzR&\u001a6v}\n|si:#\u000f\u001b";
        objectArray[162] = "\u0005*-<i>Z},-Q\u04919~ 2i1\u0007}s1l\\";
        objectArray[163] = "`bI(;\u00186u\u00165YHrbS%?_SyL%\u001cBk|H3Y\u0012d%\u0011'fQcsFH";
        objectArray[164] = "BgT\u001e\r0Et\fD\u000b\u000f\u0007ko[In\u001dc4Z\u000fr\u00160EET1{";
        objectArray[165] = "\b 7\u0011-C\u0012p0\u000bC\u020dt!0\u0011{CJ\"c\u0012~";
        objectArray[166] = "\fbUF4\u000f\u0000g\u001c[I\t\b\u007fQW(\u0004\u0014Z@OI_\u0006x\u0015Sw\\U{\u0010>y\bSa\u0010Z9\u0006\u0010!-";
        objectArray[167] = "gc([!tlb3\u0000[,xa6[7\u001e($j\u0000kIj';\u0004a7,{=\u0005[";
        objectArray[168] = "{7f\u0006\u0005)p{8\u0010}\u00beJu4U\u0005f.5:\u0016E[";
        objectArray[169] = "`M3f\u001b\\z\u001d4|u\u0261\u001cL4fM\\\"OgeH";
        objectArray[170] = "\u000f\\\u0001bOS\u0002U\t:uJ\u00199\u0016d\tKCD\\=\u0017P";
        Object[] objectArray2 = objectArray;
        objectArray[171] = "d|\r],*o}\u0016\u0006Vr{~\u0013]:@):C\u0007i\u0017ie\u0003\n6hzd\u0001DV}io\u0010\u0000,+-a\u001f:";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$62.e(l, l2);
            object = Rusherhack$62.n[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$62.n[n] = clazz = Class.forName(o[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = Rusherhack$62.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$62.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Rusherhack$62.e(l, l2);
        Object object = Rusherhack$62.n[n];
        if (object instanceof String) {
            String string = o[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$62.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$62.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$62.c(clazz3, string2, clazz2)) != null) {
                    Rusherhack$62.n[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$62.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$62.n[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$62.f(214801996406119L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        block0: for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray2;
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || (classArray2 = method.getParameterTypes()).length != n) continue;
            for (int i = 0; i < n; ++i) {
                if (classArray2[i] != classArray[i]) continue block0;
            }
            return method;
        }
        return null;
    }

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Rusherhack$62.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$62.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Rusherhack$62.e(l, l2);
        Object object = Rusherhack$62.n[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = o[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$62.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
                int n4 = string2.indexOf(8, ++n3);
                string = string2.substring(n3, n4);
                int n5 = -1;
                int n6 = n4;
                do {
                    ++n5;
                    ++n6;
                } while ((n6 = string2.indexOf(8, n6)) > -1);
                n2 = n5 - 1;
                classArray2 = new Class[n2];
                clazz2 = null;
                n6 = n4 + 1;
                for (int i = 0; i < n5; ++i) {
                    int n7 = string2.indexOf(8, n6);
                    clazz2 = Rusherhack$62.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$62.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$62.n[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$62.f(214801996406119L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$62.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$62.n[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$62.f(214801996406119L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchMethodException in ").append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append(", ");
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'A' || c == 'g' || c == 'y' || c == 'C') {
                field = Rusherhack$62.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'A' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'g' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'y' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$62.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'K' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'n' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Rusherhack$62.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$62" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$62.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle1() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$62.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle2() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$62.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

