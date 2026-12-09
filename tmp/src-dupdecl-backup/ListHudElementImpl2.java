/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1293;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_5244;
import net.minecraft.class_5250;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.ResizeableHudElementImpl3;
import org.rusherhack.client.impl.ListHudElement$ListItem$3;
import org.rusherhack.client.impl.ColorSetting$8;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ListHudElementImpl2
extends ListHudElement {
    public final ColorSetting field396;
    private final BooleanSetting invoke43;
    private final BooleanSetting string49;
    private final BooleanSetting invoke41;
    private static final long e;
    private static final String[] f;
    private static final String[] o;
    private static final Map p;
    private static final long[] q;
    private static final Integer[] u;
    private static final Map v;
    private static final Object[] w;
    private static final String[] J;

    private static class_5250 field99(class_1293 object) {
        block9: {
            Object object2;
            int n;
            class_1293 class_12932;
            long l;
            block8: {
                l = e ^ 0x3F234D98F3B8L;
                class_12932 = object;
                object = class_12932.method_5579().comp_349().method_5560().method_27661();
                Setting[] settingArray = ResizeableHudElementImpl3.invoke62();
                try {
                    try {
                        n = class_12932.method_5578();
                        object2 = 5 >> 2;
                        if (settingArray != null) break block8;
                        if (n >= object2) {
                        }
                        break block9;
                    }
                    catch (class_151 class_1512) {
                        throw ListHudElementImpl2.a(class_1512);
                    }
                    n = class_12932.method_5578();
                    object2 = 9;
                }
                catch (class_151 class_1513) {
                    throw ListHudElementImpl2.a(class_1513);
                }
            }
            try {
                if (n <= object2) {
                    long unused0 = 0x23BA99EE40465854L ^ l;
                    ((class_5250)object).method_10852(class_5244.field_41874).method_10852(class_2561.method_43471("enchantment.level." + (class_12932.method_5578() + (5 >> 2))));
                }
            }
            catch (class_151 class_1514) {
                throw ListHudElementImpl2.a(class_1514);
            }
        }
        return object;
    }

    public ListHudElementImpl2() {
        super("PotionEffects");
        long l = e ^ 0x710B1CD2E146L;
        long unused0 = 0x54B99AC8E81FF88CL ^ l;
        ListHudElementImpl2 c_87C01E = this;
        long unused1 = 0x453175995B4CFB64L ^ l;
        this.string49 = new BooleanSetting("Icons", 3 >> 1);
        ListHudElementImpl2 c_87C01E2 = this;
        long unused2 = 0x67C09100F5B51D7CL ^ l;
        c_87C01E.invoke43 = new BooleanSetting("Duration", (3 & 5) != 0);
        ListHudElementImpl2 c_87C01E3 = this;
        long unused3 = 0x2656AD906530E955L ^ l;
        this.invoke41 = new BooleanSetting("Parentheses", (3 & 5) != 0);
        ListHudElementImpl2 c_87C01E4 = this;
        long unused4 = 0x2395EA9FD037C815L ^ l;
        CallSite callSite = 255;
        this.field396 = ((ColorSetting)new ColorSetting$8(this, "I*f*x", new Color((int)callSite, (int)255, (int)callSite)).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    long l = e ^ 0x4D68095D95BCL;
                    Setting[] settingArray = ResizeableHudElementImpl3.invoke62();
                    try {
                        try {
                            bl = RusherHackAPI.getHudManager().isThemeColorSynced();
                            if (settingArray != null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw ListHudElementImpl2.a(class_1512);
                        }
                        return (5 >> 2) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw ListHudElementImpl2.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        })).setAlphaAllowed((3 ^ 3) != 0);
        ListHudElementImpl2 c_87C01E5 = this;
        long unused5 = 0xE7B06A24998B79CL ^ l;
        c_87C01E5.setDescription("Lists the potion effects currently applied to the player");
        c_87C01E5.colorMode.setVisibility(() -> (4 ^ 5) != 0);
        Setting[] settingArray = new Setting[2];
        settingArray[3 & 4] = this.invoke41;
        settingArray[5 >> 2] = this.field396;
        this.invoke43.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[2 & 5] = this.string49;
        settingArray2[2 ^ 3] = this.invoke43;
        ListHudElementImpl2.q("Z", (Object)this, (Object)settingArray2, (long)8229614058605323121L, (long)l);
    }

    public static /* synthetic */ EnumSetting field181(ListHudElementImpl2 c_87C01E) {
        long l = e ^ 0x146DFACB1BD1L;
        return c_87C01E.colorMode;
    }

    @Override
    public void renderContent(RenderContext object, double d, double d2) {
        ListHudElementImpl2 c_87C01E = object2;
        Object object2 = object;
        object = c_87C01E;
        super.renderContent((RenderContext)object2, d, d2);
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public void tick() {

    }
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ListHudElementImpl2.e = RusherhackImpl47.a(1670927960677086166L, -1253437266311987353L, MethodHandles.lookup().lookupClass()).a(153708381971777L);
                        ListHudElementImpl2.w = new Object[75];
                        ListHudElementImpl2.J = new String[75];
                        ListHudElementImpl2.l();
                        ListHudElementImpl2.p = new HashMap<K, V>(13);
                        var11 = ListHudElementImpl2.e ^ 136740713776709L;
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
                        var20_3 = new String[7];
                        var18_4 = 0;
                        var17_5 = "\u00efR\u00e25\u00ab-(\u00f0\u00e4\u00b4\u0099\u00d4\u0000p\u00a2?(\\.\u0085\u00d9,V&s\u00e6\fC\u00f3$\u00ac\u00a3h\u00f7\u00e6\u001d=\u00e4wK~\u0087.\u00c1}\u0003\u0003l\fr-m\u00a9\u00e9\u0099\u00b9\u0012\u00ff\u0012\u00898\u008ae\u00c3\u0012czj\u00fcp\u0088\u00cb\u00948\u00aaNA\u00af\\\u00b0L\u001a\u0012kB\u0088t`?\u00a5\u0013M+\r'{\u00d8\u008aW\f\u00c3V\u00ca\u0092\u00bd\u00dd?\u0087\u008d\u0086\u0095\u0010\u0089$\u000e\u00b7\u0011Gf\u00d8\u001c0K\u0090\u00fa\u00b2!\u00c3\u00039\u00d6\u00e2Y\u00a1\u00b9\u001d\u0007\u0010\u00de!\u00c4+\u00ef\u00d5\u0000\u0019T:\u001f\u000fP\f\u00c1: \u0014\u001eW\u0098\u00c1H\u00d7\u001cFN\u00b0KSYg\u00f1\u0095Et\u0091\u0017X\u00a6\u00cb\u00b6\u00e3\u00a0\u00fa\u00a0\u0092\u00aa\u00ce\u0018\u00b8\u0018N\u0019\u0094R\u0088\u00fdh\u00a0\u00b0\u008f\u0011\u00ba\u009b\u00c8\u00db\u0017\u00f4\u00df:_\u00a54";
                        var19_6 = "\u00efR\u00e25\u00ab-(\u00f0\u00e4\u00b4\u0099\u00d4\u0000p\u00a2?(\\.\u0085\u00d9,V&s\u00e6\fC\u00f3$\u00ac\u00a3h\u00f7\u00e6\u001d=\u00e4wK~\u0087.\u00c1}\u0003\u0003l\fr-m\u00a9\u00e9\u0099\u00b9\u0012\u00ff\u0012\u00898\u008ae\u00c3\u0012czj\u00fcp\u0088\u00cb\u00948\u00aaNA\u00af\\\u00b0L\u001a\u0012kB\u0088t`?\u00a5\u0013M+\r'{\u00d8\u008aW\f\u00c3V\u00ca\u0092\u00bd\u00dd?\u0087\u008d\u0086\u0095\u0010\u0089$\u000e\u00b7\u0011Gf\u00d8\u001c0K\u0090\u00fa\u00b2!\u00c3\u00039\u00d6\u00e2Y\u00a1\u00b9\u001d\u0007\u0010\u00de!\u00c4+\u00ef\u00d5\u0000\u0019T:\u001f\u000fP\f\u00c1: \u0014\u001eW\u0098\u00c1H\u00d7\u001cFN\u00b0KSYg\u00f1\u0095Et\u0091\u0017X\u00a6\u00cb\u00b6\u00e3\u00a0\u00fa\u00a0\u0092\u00aa\u00ce\u0018\u00b8\u0018N\u0019\u0094R\u0088\u00fdh\u00a0\u00b0\u008f\u0011\u00ba\u009b\u00c8\u00db\u0017\u00f4\u00df:_\u00a54".length();
                        var16_7 = 32;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ListHudElementImpl2.e(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                continue;
                            }
                            var17_5 = "\u0010\u00b1\u00a9\u00e5\u009b!\u009b\u001fg\u008e\u0007LT\u00adS%(\u009em\u00a9\u00ea\u00d9V7\u0015\u00f0y]M\u00d1\u0001\u00fb\u00a1e\u00fa+\u00c3\t=\u0097\u0016\n\u001c\u00ed/\u0089\u009e\u00bb\u00b7y\u00d5\u0084\u00f3\u00df\u00eao\u0088";
                            var19_6 = "\u0010\u00b1\u00a9\u00e5\u009b!\u009b\u001fg\u008e\u0007LT\u00adS%(\u009em\u00a9\u00ea\u00d9V7\u0015\u00f0y]M\u00d1\u0001\u00fb\u00a1e\u00fa+\u00c3\t=\u0097\u0016\n\u001c\u00ed/\u0089\u009e\u00bb\u00b7y\u00d5\u0084\u00f3\u00df\u00eao\u0088".length();
                            var16_7 = 16;
                            var15_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ListHudElementImpl2.e(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                continue;
                            }
                            break block14;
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
                ListHudElementImpl2.f = var20_3;
                ListHudElementImpl2.o = new String[7];
                ListHudElementImpl2.v = new HashMap<K, V>(13);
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
                var6_12 = new long[3];
                var3_13 = 0;
                var4_14 = "\u00bf8\u0091\u00edE\u0007\u00b0SR\u001b\u0005|8\u00890\u00b1`\u00a7Y\u0083D\u00e7\u00e2B";
                var5_15 = "\u00bf8\u0091\u00edE\u0007\u00b0SR\u001b\u0005|8\u00890\u00b1`\u00a7Y\u0083D\u00e7\u00e2B".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl76:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            while (true) { break; }
        }
        ListHudElementImpl2.q = var6_12;
        ListHudElementImpl2.u = new Integer[3];
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String e(byte[] byArray) {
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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x8B4;
        if (o[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])p.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    p.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ListHudElementImpl2", exception);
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
            ListHudElementImpl2.o[n2] = ListHudElementImpl2.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListHudElementImpl2.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListHudElementImpl2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x23F;
        if (u[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = q[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])v.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    v.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ListHudElementImpl2", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ListHudElementImpl2.u[n2] = n3;
        }
        return u[n2];
    }

    private static int e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ListHudElementImpl2.e(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListHudElementImpl2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int S(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (J[n3] != null) {
            return n3;
        }
        Object object = w[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 23;
            case 1 -> 58;
            case 2 -> 24;
            case 3 -> 56;
            case 4 -> 7;
            case 5 -> 46;
            case 6 -> 12;
            case 7 -> 26;
            case 8 -> 38;
            case 9 -> 51;
            case 10 -> 0;
            case 11 -> 47;
            case 12 -> 30;
            case 13 -> 4;
            case 14 -> 27;
            case 15 -> 2;
            case 16 -> 57;
            case 17 -> 15;
            case 18 -> 31;
            case 19 -> 28;
            case 20 -> 29;
            case 21 -> 37;
            case 22 -> 48;
            case 23 -> 63;
            case 24 -> 44;
            case 25 -> 36;
            case 26 -> 25;
            case 27 -> 22;
            case 28 -> 52;
            case 29 -> 6;
            case 30 -> 42;
            case 31 -> 45;
            case 32 -> 43;
            case 33 -> 18;
            case 34 -> 40;
            case 35 -> 10;
            case 36 -> 41;
            case 37 -> 53;
            case 38 -> 55;
            case 39 -> 39;
            case 40 -> 21;
            case 41 -> 19;
            case 42 -> 61;
            case 43 -> 5;
            case 44 -> 62;
            case 45 -> 54;
            case 46 -> 20;
            case 47 -> 33;
            case 48 -> 8;
            case 49 -> 60;
            case 50 -> 1;
            case 51 -> 11;
            case 52 -> 34;
            case 53 -> 32;
            case 54 -> 17;
            case 55 -> 35;
            case 56 -> 16;
            case 57 -> 9;
            case 58 -> 14;
            case 59 -> 59;
            case 60 -> 49;
            case 61 -> 13;
            case 62 -> 3;
            default -> 50;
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
        ListHudElementImpl2.J[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = w;
        w[0] = "sO\u0015vn1oU\u0017*t%\u007fV\\;p-yS\u0006v}4u\u0013 -o,yO:9\u007f/]m;";
        objectArray[1] = "4M\u0002S'r(W\u0000\u000f=f8TK\u001e9n>Q\u0011S4w2\u0011\u0016\u0004&s>RK4\u001dr?r\u0004\u00134`>M";
        objectArray[2] = "gztly\u0010{`v0c\u0004kc=!g\fmfglb\bxd=\u0459";
        objectArray[3] = "\b\bj#IM\b\b}\u007fEB\u0012C}aEW\u00152/8\u0015";
        objectArray[4] = Boolean.TYPE;
        ListHudElementImpl2.J[4] = "java/lang/Boolean";
        objectArray[5] = ";\u000e{q\u0000g'\u0014y-\u001as7\u00172<\u001e{1\u0012hq\u001b\u007f$\u00102\u047a";
        objectArray[6] = "j\u0000ue4]C9i\u007f6\u0001Y-y|}\u0010^>\u007f9 \u0016E8sy4]b)nc:\u001dVw";
        objectArray[7] = "\u001f4\u001fq)\u0004\u0003.\u001d-3\u0010\u0013-V<7\u0018\u0015(\fq:\u0001\u0019h\u001e::\u0005\u00054\u001dq3\u0004\u0014h46(\u000583\u001c\u001a7\u0014\u001d#\u0016+";
        objectArray[8] = "\u0019g\u001dy\u001e'\u0005}\u001f%\u00043\u0015~T4\u0000;\u0013{\u000ey\r\"\u001f;\u001c2\r&\u0003g\u001fy\u0004'\u0012;6>\u001f&>`\u001e\u0012\u00007\u001bp\u0014#H\u001e\u001ff\u000e\u001e\u00187\u001b";
        objectArray[9] = Void.TYPE;
        ListHudElementImpl2.J[9] = "java/lang/Void";
        objectArray[10] = "\u000e!\u0017@p\u001c\u0012;\u0015\u001cj\b\u00028^\rn\u0000\u0004=\u0004@k\u0004\u0011?^\u01ff";
        objectArray[11] = "d!\u000b\bCqd!\u001cTO~~j\u001cJOky\u001bN\u0014\u0017+";
        objectArray[12] = "\u001fc-N\u0007\u0015\u001fc:\u0012\u000b\u001a\u0005(:\f\u000b\u000f\u0002YnT\\";
        objectArray[13] = "?95Dk[!1/\u000b\u0006A94&F1G:6";
        objectArray[14] = "z\u001c1F\u007f?z\u001c&\u001as0`W&\u0004s%g&vY\"";
        objectArray[15] = "S\u0003\u0013\u001f\f\u0016M\u000b\tPk\u0017\\\u0010\u0004\nM\u0011";
        objectArray[16] = "/kX\u0016m%$dIY\f+/oM\u0003";
        objectArray[17] = "a\u0010A1X<a\u0010VmT3{[VsT&|*\u0003'\re";
        objectArray[18] = "\"\b&qSr<\u0000<>1n;\u001d";
        objectArray[19] = "}l\u0013$\u0004\nav\u0011x\u001e\u001equZi\u001a\u0016wp\u0000$\u0017\u000f{03f\u0019\u001dsr\u0007";
        objectArray[20] = ">1\u0015n\u0014\u0005\"+\u00172\u000e\u00112(\\#\t\u00024m\u0001%\u0012\u00048-\u0015n5\u0015%7\u001b.\u0001";
        objectArray[21] = "\u001f\u0004_\u0011e<6=C\u000bg`,)S\b,q+:UMqw0<Y\re<\u0017-D\u0017k|#s";
        objectArray[22] = "xT\u001a2\u0006\u001fdN\u0018n\u001c\u000btMS\u007f\u0018\u0003rH\t2\u0015\u001a~\b\u000fy\u001a\u000erTSN\u0011\u0004sC\u000f_\u001b\u0004cC\u0005h";
        objectArray[23] = "~`A\u0018\u0016TuoPWkLfhY\u001e";
        objectArray[24] = "Y\u0010)(>\u001bE\n+t$\u000fU\t`e \u0007S\f:(-\u001e_L=c8\u001a_\f)(\u000f\u0001Z\r<U)\u001aB\u000b a";
        objectArray[25] = "(\n=v+i4\u0010?*1}$\u0013t;6n\"V)=-h.\u0016=v\u001bs(\u0014?97O\"\f.17{";
        objectArray[26] = ">\u001c])YF5\u0013Lf5E;\u0011N)\u0019";
        objectArray[27] = "3\u000e,|\u001aF-\u000663RF7\f.t[]w-5rXV8\u0001\thDC5\u0006?o";
        objectArray[28] = "*l\u001d'Ig6v\u001f{Ss&uTjW{ p\u000e'Zb,0\u001clZf0l\u001f'Sg!02|_W){\u0017lUf";
        objectArray[29] = "PVbuO8LL`)U,\\O+8R?Z\nv>I9VJbux#JIV>I9VJb";
        objectArray[30] = "EmxWi(Ywz\u000bs<It1\u001at/O1y\u001cz)_mzWR\u001bO~k\fi8ipq\u001fr:_m~\u001bw8";
        objectArray[31] = "ia\u0003c2,@X\u001fy0pZL\u000fz{a]_\t?&gFY\u0005\u007f2,aH\u0018e<lU\u0016";
        objectArray[32] = "\u0016\u0006yD_\u007f\n\u001c{\u0018Ek\u001a\u001f0\tAc\u001c\u001ajDLz\u0010Zx\u000fL~\f\u0006{DNe\u0014\u0019\u007f\u0004I$\u0018\u0006yD}f\u0018\r{\u0018\u007fo\u001f\u0011l\u000fCi\u001c";
        objectArray[33] = "*g#61+*g4j=$0,4t=17]b*ir";
        objectArray[34] = "t xKcot o\u0017o`nko\toui\u001a>P87";
        objectArray[35] = "`]4DF\r`]#\u0018J\u0002z\u0016#\u0006J\u0017}gqX\u0012U";
        objectArray[36] = Integer.TYPE;
        ListHudElementImpl2.J[36] = "java/lang/Integer";
        objectArray[37] = "]\u0011\t]qz]\u0011\u001e\u0001}uGZ\u001e\u001f}`@+HA('";
        objectArray[38] = "L(F']PF;\u001602\u0004A=\u000e\u000b\tS\u0017X\u001cb\r\f[9\u0017c\u000eT&";
        objectArray[39] = "\u0011,YOw,\u001e&^]\u0015}\u0010!:N\u007fO\u00111\u001dRs{\u0007M\u0004\u000ek(\u00161[\ti,|s\u001e\u0002zw\u001b(\u0010At\u0014";
        objectArray[40] = "0;kp~@f'k0\u0011\u0192\u000fhc)lH0fv<!";
        objectArray[41] = "$\u001afF69,\u0005tVWgJ\ra\u0007i;t\u001cs\r+K%\t1\u0002'u4\u001b;@W";
        objectArray[42] = "]?WMr\u0010\u0006\"\u0004I\u0010\u03add:\u0007@u@T+\u0006\u0013o";
        objectArray[43] = "l<51A~7!f5#\u01f0U9\" Ny?2&!D";
        objectArray[44] = "\u0002^P1g(\u0005_JN0<\u001dxP\"\u001a8\u0007QB#%QXQP~/:\u001dHJw_";
        objectArray[45] = "-`\u000b\u001f%\u001f44\u0012\u0012JH%6\u0017\u000e\u001d\u001f{aObz]:d\fYvD\u007f5";
        objectArray[46] = "S\u0006tP\u0017=B\u0007'J*v^DQQRmZq|QMr^T\u0018\u000fQn\rWzM\u0015cU8x\u000bFh\u000e\bi\n\u0015r3";
        objectArray[47] = "\u0011QuyS^JL&}1\u0228(Tbh\\YB_fiV";
        objectArray[48] = "\fkF!\u0003\u001f\u001dj\u0015;>T\u0001)t%EN\u00064N%B^l7\u0011tYB\u0014;R6\u0001/\fkF!\u0003\u001f\u001dj\u0015;>";
        objectArray[49] = "w\u0013L\u000f\r\",\u000e\u001f\u000bo&NLC^T *\u0006G\u0015\u0013Ot\u0017\u0012U\u0000+>\u0013Y\u0012o";
        objectArray[50] = "*69*\u000b0=$!`a5.=7X\u000bm|.69\u0000l\u007fvK";
        objectArray[51] = "L[C/\u0015fN[\u001d=p'B\u0018x3\u000b=E\u0005B3\f-/\u0006\u001db\u00171W\n^ O\\L[C/\u0015fN[\u001d=p";
        objectArray[52] = "\u0011~Ai\u0016\u0004F.\u001f=i\r\u001b2\u001e4\u0005?Lq@mPh\u00131\u0019j\u0017\u0010\u00164\u001a5i";
        objectArray[53] = "W$T\rMq\u00018TM\"\u022bh\"I\u0000Y.W(ZPN";
        objectArray[54] = "ue\u0007_dcgu^\bUxbu\u0019Q)~d\u0018\nC'kt{\u001dQ?!\u001e";
        objectArray[55] = "['\u001fq@\u0012RxL*{\u001e\u0016*Zx\u0007\u0018\u0010GIj\t\r\u0000$^x\u0011Gj";
        objectArray[56] = "M]*)\u0000jX\u0007f7{iD\u000bz5\u0007~S?v2\u0007rO\u000b`N\u001e.WXq2A)U\\\u001bp\u0004\"F\u0007|+\naHd";
        objectArray[57] = "\u001c#]jCb\u0010<Uo%lF(Wp``M!0i\u001ab\\)\nk\u001a<N";
        objectArray[58] = "z4)}\u001c\r?-3tl\u00078\u00014 \t\u000b\b:0*\u0016=2;? \u0000fy&7s\u0003\u0004;b:+l";
        objectArray[59] = "Q\rog|~F\u001fw-\u0016}Q\r[xfa8Lfv(rZ\u000e\"{p\u001d";
        objectArray[60] = "z\u0011k\u0013w:t\u0004~^O`(\bo\t#RxI0_Oo5Dt\u0001pe&\u0014cn";
        objectArray[61] = "=8g$%r1'o!C~l;\ny'o?52>(}8W4;rxc0o51v\u0000";
        objectArray[62] = "n\u0007_R'}b\u001e\u001a\u0003X#3\u0000A\n4\u0011`D\u001bSXw>CAV5~a\u0010\u001am";
        objectArray[63] = "]n|]\u0013kL -H~iU:hW9y<dnY@x^&*T\u0018\u0017]n|]\u0013kL -H~";
        objectArray[64] = "KP\u007f9:LYE{(^\rDW\f>%\u001dSJ8/?\u0011O+/8eHY\u0015>*o\n)\u0015?b1\u0015NN1!?v";
        objectArray[65] = "&$Z]\u000e~#!Y\u0002pc.']\u0003\u001cQzc\rYJ\u0006$k\u0002^\u000fjs;\\\npc<<\u0004\u001a\bf9?[d";
        objectArray[66] = "M\u0019\u000fOPI\u0016\u0004\\K2\u0234t\u001c\u0018^_N\u001e\u0017\u001c_U";
        objectArray[67] = "D\u0014$\u001f84D\u001e2K\u0005=N\u0003/@i\u000f\u001eBq\u001f\u0005?\u0013@uXihC\u001e!'";
        objectArray[68] = "k~?\u0014o\"ek*YWx9g;\u000e;Ji&dYWeh\"0\u00111~,c`i";
        objectArray[69] = "^it\u000f\u00004A}4H\u007f=G~)](o\u001f#r\r\u007f4\u0016,wN\u0013cFr#";
        objectArray[70] = " JqrA\u001b,\u0011&?*\u001f't(;R\u0007#M1oK\n";
        objectArray[71] = "\u000bSDYh\t]SV\n\u0001\u02e00T\u0019I=\bL\u000b\u001eK9b";
        objectArray[72] = "|SEQK\u0019pLMT-\u0013,@m\\H\u0016,FS1F\u0001%[\u0019KT\u0011|\f(";
        objectArray[73] = "f3Yv\u0015\u001frp_w+\n\u0003\"\t|\u0015V=3\u001bvW&l&Yy[\u0018}4S;+";
        Object[] objectArray2 = objectArray;
        objectArray[74] = "\u0019T?p:0N\u0004a$E9\u0013\u0018`-)\u000bB_<u|\\\u0011\u000f;t5b\u0000\u001d16E9\u0001\u000394=<\u0004\u0000fJ";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListHudElementImpl2.S(l, l2);
            object = w[n];
            try {
                if (!(object instanceof String)) break block2;
                ListHudElementImpl2.w[n] = clazz = Class.forName(J[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field w(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field x(Class clazz, String string, Class clazz2) {
        Field field = ListHudElementImpl2.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListHudElementImpl2.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = ListHudElementImpl2.S(l, l2);
        Object object = w[n];
        if (object instanceof String) {
            String string = J[n];
            int n2 = string.indexOf(8);
            Class clazz = ListHudElementImpl2.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListHudElementImpl2.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListHudElementImpl2.w(clazz3, string2, clazz2)) != null) {
                    ListHudElementImpl2.w[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListHudElementImpl2.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListHudElementImpl2.w[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListHudElementImpl2.T(1134680112660099L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method w(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method x(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ListHudElementImpl2.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListHudElementImpl2.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = ListHudElementImpl2.S(l, l2);
        Object object = w[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = J[n];
                int n3 = string2.indexOf(8);
                clazz3 = ListHudElementImpl2.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListHudElementImpl2.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListHudElementImpl2.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListHudElementImpl2.w[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListHudElementImpl2.T(1134680112660099L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListHudElementImpl2.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListHudElementImpl2.w[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListHudElementImpl2.T(1134680112660099L, 0L);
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

    private static MethodHandle l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'S' || c == 'P' || c == 'Y' || c == '\u00c4') {
                field = ListHudElementImpl2.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'S' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'P' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'Y' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListHudElementImpl2.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListHudElementImpl2.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite q(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListHudElementImpl2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListHudElementImpl2.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ListHudElementImpl2.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ListHudElementImpl2.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T l(Object... args) { return null; }
    static <T> T q(Object... args) { return null; }
}

