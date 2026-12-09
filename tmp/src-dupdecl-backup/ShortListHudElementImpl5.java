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
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.feature.hud.HudElement$SnapPoint;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.ColorSetting$2;
import org.rusherhack.client.impl.ResizeableHudElementImpl3;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$313;
import org.rusherhack.client.impl.render.RenderImpl3;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ShortListHudElementImpl5
extends ShortListHudElement {
    private final BooleanSetting string140;
    private final EnumSetting<Rusherhack$313> method22;
    private final BooleanSetting invoke92;
    private final BooleanSetting field288;
    public static ShortListHudElementImpl5 field212;
    private final DecimalFormat field169;
    private final DecimalFormat field247;
    private final DecimalFormat field178;
    private final DecimalFormat field550;
    private final BooleanSetting method13;
    private final ColorSetting field536;
    private final BooleanSetting invoke109;
    private static final long e;
    private static final String[] g;
    private static final String[] o;
    private static final Map p;
    private static final long[] q;
    private static final Integer[] u;
    private static final Map v;
    private static final Object[] w;
    private static final String[] J;

// [decompilation] body replaced: obfuscated control flow
    @Override
    public class_2561[] getComponents() {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public String field254() {
        StringJoiner stringJoiner;
        block4: {
            int n;
            long l = e ^ 0x599C646AFBDBL;
            ShortListHudElementImpl5 c_E8093B = this;
            long unused0 = 0x70FA524250D0A775L ^ l;
            StringJoiner stringJoiner2 = new StringJoiner(PlayerReference.$("FF"));
            class_2561[] class_2561Array = c_E8093B.getComponents();
            int n2 = class_2561Array.length;
            Setting[] settingArray = ResizeableHudElementImpl3.invoke62();
            int n3 = n = 3 & 4;
            while (n3 < n2) {
                class_2561 class_25612 = class_2561Array[n];
                try {
                    ++n;
                    stringJoiner = stringJoiner2.add(ChatUtils.stripFormatting(class_25612.getString()));
                    if (settingArray == null) {
                        n3 = n;
                        continue;
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw ShortListHudElementImpl5.a(class_1512);
                }
            }
            stringJoiner = stringJoiner2;
        }
        return stringJoiner.toString();
    }

    public ShortListHudElementImpl5() {
        super("Position");
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = e ^ 0x737D9824903L;
                    long unused0 = 0x48208D4B594F21B0L ^ l;
                    ShortListHudElementImpl5 c_E8093B = this;
                    long unused1 = 0x5510ACCA49EC1244L ^ l;
                    this.field550 = new DecimalFormat("ZHZV");
                    ShortListHudElementImpl5 c_E8093B2 = this;
                    long unused2 = 0x52C40E382D4728F5L ^ l;
                    c_E8093B.field169 = new DecimalFormat("Position");
                    ShortListHudElementImpl5 c_E8093B3 = this;
                    this.field178 = new DecimalFormat("E");
                    ShortListHudElementImpl5 c_E8093B4 = this;
                    long unused3 = 0x2BC1AA1228672F3DL ^ l;
                    this.field247 = new DecimalFormat(RenderImpl3.field201("<enc:5d3b2d9a>"));
                    ShortListHudElementImpl5 c_E8093B5 = this;
                    long unused4 = 0x2600A441C17B919FL ^ l;
                    this.method22 = new EnumSetting<Rusherhack$313>("Interdimensional", Rusherhack$313.SEPARATED);
                    ShortListHudElementImpl5 c_E8093B6 = this;
                    long unused5 = 0x1450107BC8D7396EL ^ l;
                    this.field288 = new BooleanSetting(RenderImpl3.field201("|6A=G<\\5P6F1Z6T4l"), 3 >> 2).setVisibility(() -> {
                        boolean bl;
                        block5: {
                            block6: {
                                long l = e ^ 0x33C98D205394L;
                                Setting[] settingArray = ResizeableHudElementImpl3.invoke62();
                                try {
                                    try {
                                        bl = ((Rusherhack$313)((Object)((Object)this.method22.getValue()))).equals((Object)Rusherhack$313.OFF);
                                        if (settingArray != null) break block5;
                                        if (!bl) {
                                        }
                                        break block6;
                                    }
                                    catch (class_151 class_1512) {
                                        throw ShortListHudElementImpl5.a(class_1512);
                                    }
                                    return 3 >> 1;
                                }
                                catch (class_151 class_1513) {
                                    throw ShortListHudElementImpl5.a(class_1513);
                                }
                            }
                            bl = false;
                        }
                        return bl;
                    });
                    ShortListHudElementImpl5 c_E8093B7 = this;
                    long unused6 = 0x3DE35CC685BDDC05L ^ l;
                    c_E8093B7.invoke109 = new BooleanSetting("Label", (4 ^ 5) != 0);
                    ShortListHudElementImpl5 c_E8093B8 = this;
                    long unused7 = 0x9BF235CB5DB8F9L ^ l;
                    c_E8093B7.string140 = new BooleanSetting(RenderImpl3.field201("v7Y7["), 5 >> 2);
                    ShortListHudElementImpl5 c_E8093B9 = this;
                    long unused8 = 0x2EB4831838D14C28L ^ l;
                    c_E8093B8.field536 = ((ColorSetting)new ColorSetting$2(this, "Color", new Color(3 & 4, (int)100, (int)255)).setVisibility(() -> {
                        boolean bl;
                        block5: {
                            block6: {
                                long l = e ^ 0x2BB2499CE71AL;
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
                                        throw ShortListHudElementImpl5.a(class_1512);
                                    }
                                    return (5 >> 2) != 0;
                                }
                                catch (class_151 class_1513) {
                                    throw ShortListHudElementImpl5.a(class_1513);
                                }
                            }
                            bl = false;
                        }
                        return bl;
                    })).setAlphaAllowed((3 & 4) != 0);
                    Setting[] settingArray = ResizeableHudElementImpl3.invoke62();
                    ShortListHudElementImpl5 c_E8093B10 = this;
                    long unused9 = 0x37AB8ADBF4AE69ABL ^ l;
                    ShortListHudElementImpl5 c_E8093B11 = this;
                    long unused10 = 0x79A8642FDEEDE4FDL ^ l;
                    this.invoke92 = new BooleanSetting(RenderImpl3.field201("v7X5T"), 5 >> 3);
                    ShortListHudElementImpl5 c_E8093B12 = this;
                    long unused11 = 0xBEF075BDDC86446L ^ l;
                    this.method13 = new BooleanSetting(PlayerReference.$("Decimals"), (4 ^ 5) != 0);
                    this.setDescription(RenderImpl3.field201("The player's current coordinates"));
                    field212 = this;
                    c_E8093B10.setToggled((3 >> 1) != 0);
                    field212.setSnapPoint(HudElement$SnapPoint.BOTTOM_LEFT);
                    Setting[] settingArray2 = new Setting[2];
                    settingArray2[3 ^ 3] = this.string140;
                    settingArray2[3 & 5] = this.field536;
                    c_E8093B10.invoke109.addSubSettings(settingArray2);
                    Setting[] settingArray3 = new Setting[5];
                    settingArray3[3 ^ 3] = this.method22;
                    settingArray3[3 >> 1] = this.field288;
                    settingArray3[2] = this.invoke109;
                    settingArray3[3] = this.invoke92;
                    settingArray3[4] = this.method13;
                    ShortListHudElementImpl5.q("j", (Object)this, (Object)settingArray3, (long)-7589831730288161731L, (long)l);
                    Setting[] settingArray4 = settingArray;
                    try {
                        try {
                            if (settingArray4 == null) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw ShortListHudElementImpl5.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw ShortListHudElementImpl5.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x163;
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
                throw new RuntimeException("org/rusherhack/client/impl/ShortListHudElementImpl5", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = g[n2].getBytes("ISO-8859-1");
            ShortListHudElementImpl5.o[n2] = ShortListHudElementImpl5.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ShortListHudElementImpl5.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ShortListHudElementImpl5" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7D54;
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
                throw new RuntimeException("org/rusherhack/client/impl/ShortListHudElementImpl5", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ShortListHudElementImpl5.u[n2] = n3;
        }
        return u[n2];
    }

    private static int e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ShortListHudElementImpl5.e(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ShortListHudElementImpl5" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 58;
            case 1 -> 26;
            case 2 -> 47;
            case 3 -> 12;
            case 4 -> 62;
            case 5 -> 28;
            case 6 -> 30;
            case 7 -> 22;
            case 8 -> 36;
            case 9 -> 20;
            case 10 -> 44;
            case 11 -> 4;
            case 12 -> 3;
            case 13 -> 31;
            case 14 -> 56;
            case 15 -> 15;
            case 16 -> 7;
            case 17 -> 11;
            case 18 -> 57;
            case 19 -> 17;
            case 20 -> 24;
            case 21 -> 39;
            case 22 -> 45;
            case 23 -> 49;
            case 24 -> 2;
            case 25 -> 41;
            case 26 -> 8;
            case 27 -> 33;
            case 28 -> 46;
            case 29 -> 9;
            case 30 -> 27;
            case 31 -> 1;
            case 32 -> 23;
            case 33 -> 59;
            case 34 -> 63;
            case 35 -> 53;
            case 36 -> 34;
            case 37 -> 25;
            case 38 -> 10;
            case 39 -> 42;
            case 40 -> 40;
            case 41 -> 6;
            case 42 -> 35;
            case 43 -> 43;
            case 44 -> 13;
            case 45 -> 50;
            case 46 -> 38;
            case 47 -> 61;
            case 48 -> 55;
            case 49 -> 48;
            case 50 -> 51;
            case 51 -> 14;
            case 52 -> 21;
            case 53 -> 52;
            case 54 -> 18;
            case 55 -> 32;
            case 56 -> 37;
            case 57 -> 19;
            case 58 -> 16;
            case 59 -> 54;
            case 60 -> 29;
            case 61 -> 60;
            case 62 -> 5;
            default -> 0;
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
        ShortListHudElementImpl5.J[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = w;
        w[0] = "\bt\u001ap\r\u0004\u0014n\u0018,\u0017\u0010\u0004mS=\u0010\u0003\u0002(\u000e;\u000b\u0005\u000eh\u001ap,\u0014\u0013r\u00140\u0018";
        objectArray[1] = "[\u0005A\u0014e*P\nP[\u0004$[\u0001T\u0001";
        objectArray[2] = "\u0001,\u001aE&y\u001d6\u0018\u0019<m\r5S\b8e\u000b0\tE=a\u001e2S\u01e6";
        objectArray[3] = "~\u0001q\u0006\\2b\u001bsZF&r\u00188KA5t]eMZ3x\u001dq\u0006k)d\u001eEMZ3x\u001dq";
        objectArray[4] = "Yx!f[@Yx6:WOC36$WZDBd}\u0007";
        objectArray[5] = "\u001f!~=*)\u0003;|a0=\u001387p45\u0015=m=11\u0000?7\u0510";
        objectArray[6] = Boolean.TYPE;
        ShortListHudElementImpl5.J[6] = "java/lang/Boolean";
        objectArray[7] = "\r\u0017OZ\u007fL\u0011\rM\u0006eX\u0001\u000e\u0006\u0017aP\u0007\u000b\\ZdT\u0012\t\u0006\u0451";
        objectArray[8] = "6g\u000fx\u0014~\u001f^\u0013b\u0016\"\u0005J\u0003a]3\u0002Y\u0005$\u00005\u0019_\td\u0014~>N\u0014~\u001a>\n\u0010";
        objectArray[9] = "+z@G8j\u0002C\\]:6\u0018WL^q'\u001fDJ\u001b,!\u0004BF[8j#S[A6*\u0017\r";
        objectArray[10] = Void.TYPE;
        ShortListHudElementImpl5.J[10] = "java/lang/Void";
        objectArray[11] = "#j&6\u0000Q?p$j\u001aE/so{\u001dV)62}\u0006P%v&60K#t$y\u001cw)l5q\u001cC";
        objectArray[12] = "f0~9gwz*|e}cj)7tykl,m9tr`ljrav`,~9Vme-kDpv}+wp";
        objectArray[13] = "|B6W#W`X4\u000b9Cp[\u007f\u001a=Kv^%W8Oc\\\u007f\u000b4LwU#W\u0570";
        objectArray[14] = "B,rCM>I#c\f0&Z$jE";
        objectArray[15] = "3\u0003(\u0002zi-\u000b2M2i7\u0001*\n;rw 1\f8y8\f\r\u0016$l5\u000b;\u0011";
        objectArray[16] = "\u001c\f]\u0003{6\u0000\u0016__a\"\u0010\u0015\u0014Nf1\u0016P\\Hh7\u0006\f_\u0003@\u0005\u0016\u001fNX{&0\u0011TK`$\u0006\f[Oe&";
        objectArray[17] = "KGvU(%b~jO*yxjzLah\u007fy|\t<nd\u007fpI(%CnmS&ew0";
        objectArray[18] = "6\tI!O\u0013*\u0013K}U\u0007:\u0010\u0000lQ\u000f<\u0015Z!\\\u00160UHj\\\u0012,\tK!U\u0013=UfzY#5\u001eCjS\u0012";
        objectArray[19] = "MH\u0014{r%FG\u00054\u001e&HE\u0007{2";
        objectArray[20] = "\u0012\u0002\u001dF3g\u000e\u0018\u001f\u001a)s\u001e\u001bT\u000b-{\u0018\u001e\u000eF b\u0014^\u001c\r f\b\u0002\u001fF)g\u0019^2\u001d%W\u0011\u0015\u0017\r/fY#\u0014\t1B\u0012\u0019\u0014\u001c";
        objectArray[21] = "\u0015p\u0007 \u0010\u0003\tj\u0005|\n\u0017\u0019iNm\u000e\u001f\u001fl\u0014 \u0003\u0006\u0013,\u0006k\u0003\u0002\u000fp\u0005 \u0001\u0019\u0017o\u0001`\u0006X\u001bp\u0007 2\u001a\u001b{\u0005|0\u0013\u001cg\u0012k\f\u0015\u001f";
        objectArray[22] = ")B|H8t5X~\u0014\"`%[5\u0005&h#^oH+q/\u001eI\u00139i#BS\u0007)j\u0007`R";
        objectArray[23] = "d\"\u000bb\u0014\u000ex8\t>\u000e\u001ah;B/\n\u0012n>\u0018b\u0007\u000bb~\u001f5\u0015\u000fn=B\u0005.\u000eo\u001d\r\"\u0007\u001cn\"";
        objectArray[24] = "6=rR@U(5h\u001d=T.5jT$O52aA";
        objectArray[25] = "\u0011`5L[\u0006'E5LLZ+J/\u0007LD+_(v\u001d\u001d|\u001d`";
        objectArray[26] = "\u0010;\raDQ\f!\u000f=^E\u001c\"D,ZM\u001a'\u001eaWT\u0016g\u001f;_H\fg)'WP*=\u0003#E";
        objectArray[27] = "PA\b\u0005<z[N\u0019JQ~[R-\u0001cc_N\u001d\u0001";
        objectArray[28] = "u\u0017M\u001f\bEu\u0017ZC\u0004Jo\\Z]\u0004_h-\u000b\u0004S\u001d";
        objectArray[29] = ";\u0011V|yJ%\u0019L3\u0016M#\u0011YQ>L%";
        objectArray[30] = "Xbz|\u0016.Xbm \u001a!B)m>\u001a4EX;`Nw";
        objectArray[31] = "\tz1\u0005s9\u0015`3Yi-\u0005cxHm%\u0003f\"\u0005`<\u000f&0N`8\u0013z3\u0005i9\u0002&\u0005Cn>\u0012D?Xu\u0004\u0013l\u0013Gd!\u0003f\"";
        objectArray[32] = "\u000f:l]\u000fO\u0000#n\u0012e^\u00062w]M}\n)w]U";
        objectArray[33] = Integer.TYPE;
        ShortListHudElementImpl5.J[33] = "java/lang/Integer";
        objectArray[34] = "O!\u00130\t#O!\u0004l\u0005,Uj\u0004r\u00059R\u001bU+\\y";
        objectArray[35] = "~\\FBt\u0013\u000b|MMe\\jrFFa\u0006\u001e";
        objectArray[36] = "5\u001e+JN0@> E_\u007f!0+N[%U";
        objectArray[37] = "l\\_AExpF]\u001d_l`E\u0016\f[df@LAV}j\u0000M\u001b^ap\u0000W\r]h`ZKAsdnKV\u001c^bm";
        objectArray[38] = "\u0002 \u001cOk{\u0002 \u000b\u0013gt\u0018k\u000b\rga\u001f\u001a[P6";
        objectArray[39] = "C2\u0015E\u000e*C2\u0002\u0019\u0002%Yy\u0002\u0007\u00020^\bPYZt";
        objectArray[40] = Double.TYPE;
        ShortListHudElementImpl5.J[40] = "java/lang/Double";
        objectArray[41] = "\u007f\nv\u000f]3\n*}\u0000L|k$v\u000bH&\u001f";
        objectArray[42] = "\u001eqiIo\t\u0002kk\u0015u\u001d\u0012h \u0004q\u0015\u0014mzI|\f\u0018-I\u000br\u001e\u0010o}";
        objectArray[43] = "d\u0005Im\rdkGR!}mk\u0010(e@4d\u0011M?C?=|\u00143\u0017e}\u0006B`Gy\u0007";
        objectArray[44] = "e,s\u0010\u0012Gjw3z\u001a\u001ab\u0013\u007f\u0010(\u001br4c\u001c\u001c\r\u000e\"rF\u001d\u000612e\u0019\u0018v1pd\u0000\n\bg,hEs";
        objectArray[45] = "\u0016RR|n\u0002\u000ePFw\fW\u0018\\Wp`eO\u001f\t&72\u001cJEhrVEXP'\fQ\u0007E\\u<I\u0005QW\u0017";
        objectArray[46] = "p\u001c\u0016\u0005Y:eP\u0019\n\"hsQ)\u0014NBwK\u0000\u0006O}\u001eB\u0007\u000f\u001dfz\u001c\u0003YR\u0007";
        objectArray[47] = "\u000bm\u00167+6\u0004gC5E(\u0003DV$$2\u000b\u001fC47+\u001a{\u001a&\"dd";
        objectArray[48] = "{,[\u0003O\u0016tw\u001biAJl\u0016C\rSJ\u0010q\u0017YMJu+\u0014R\u0014'";
        objectArray[49] = "(\u0003\n\u001eAjvSMI,\u007fu\u0014~\u0015Tdq!S\u0015K{u\u00047MCny\u0012M\u001b\u0010>eh\u0007\u001a\u0011ku\u0006YJV<\u0018";
        objectArray[50] = "\t\u007fe\u0014U7\b=x\u00196\r*BL7a\u001d _@$\u007f\u001a*]^5q\u00035@O3p\u001amd3\u0014Y+\rwf\u0013\r";
        objectArray[51] = "p?k5\n`%c>9t\u01e2Ajk%\u000bp%3y0D\u000e(is(\njq{fgt";
        objectArray[52] = "E}U\u001d\u007fdOzS\u0012\u0019X3[&,P_3OoMg9\u0015e\bG`?\u001a";
        objectArray[53] = "\u0003I\u000eAJ\u0016_T\u0001\u0013%\u04b4:\u0007\u000e\u0015J\u0016TY^R\u001d";
        objectArray[54] = "iq0\u001d,\u001d5l?OC\u04a2Pj\"\u0015>\u001e!c0\t2";
        objectArray[55] = "=\bml\u007f.cX*;\u0012/`\u001f\u000ejv=`9\u001fI\u0012&3\u0005k2j=s_6\u0003";
        objectArray[56] = "v L:9Ch4\u0005xI\u0017}-\u0019g \u001bD#\u0019w$}&%\u0017k3\u0007pvGwI";
        objectArray[57] = "9C\u0015844e^\u001aj[6mA56>!g[\u00137'\"\u0000]\u001b<;$9S\u0002!+Y";
        objectArray[58] = "nT\u001c[ova\u000f\\1\u01eaG9_\u0007Pt=o\fWL\u000ex=V\u0017Hp.aZR1";
        objectArray[59] = "\u0016MURrNM\u0019QU\u0010\t\u0011\u0013^Ll\u001e\u0006'RKl\u0012\u001a\u0013D7z\u0003@\u0012O\bj\u0014\u001f\u0017?\b(\u0015\u0006\u0005A^t\u0019C|";
        objectArray[60] = "n\u000fs\t\u0004>w\fa\u0011:$s\u001ap\u000bt8u\u0005x\u000fF>i\u000f\u0011\u001aP-p\u001euCB8?`x\u0019H q\u0004!\u000b]o\u000f";
        objectArray[61] = "GxPu_QH#\u0010\u001f\u053f`\u0010sK~D\u001aF \u001bb>";
        objectArray[62] = "%P\u0019_Mp\"CK@'s2ND_KAe\t\u001f\u0001\u0018\u0016%K\u001c\tWp/J@['";
        objectArray[63] = "\u0011q+sF)Ml$!)\u048a(?yyM/\u0018u8}\u0016";
        objectArray[64] = "\nqE\u0013('VlJAG\u01b835C\u0011-0\u000bo\u0015\u00165";
        objectArray[65] = "f-Nd20x9\u0007&Bpc#\u00029\u0005`\n{\u0010>#tp-Cn?\u000ef-Nd20x9\u0007&B";
        objectArray[66] = "PBV!x?ZEP.\u001e5\u0012A\u0005.eXR\u0001\\)s=\b\u0002Wp\u001ed\u0004V\r0d2W\u0006\u0011J";
        objectArray[67] = "yOzZ\"Yl\u001f-\u001aZzSrKl\u001fgPcYwZ]uCfS3H%\u0014&";
        objectArray[68] = "'5\u0001\f*q?7\u0015\u0007H$);\u0004\u0000$\u0016}\u007fTZrA'}\u000e\b%!4(\t\\H\"6\"\u000f\u0005x:46\u0004g";
        objectArray[69] = "<8\u0010d\u001cr6?\u0016kzr}*Ki\u0013q\u0007 \u0014iA$\u007f;T3\u001c\u0015";
        objectArray[70] = "\u0004<E\n~\t].PE\u0000\u0003\n,R\u001c|m\u0004<E\n~\t].PE\u0000\u0016\u000b;P\u0012i\u000f\u0007i[ui\u0007\u001f)I\u00110\u0015\nf7";
        objectArray[71] = "Y\\\u0000qb\u007f\u0007\u0004\u001d\u007f\u001e}_\f\bpI)\u0002ZR$\u001et\u0003\r\u0001`r*[\u0010\u000f";
        objectArray[72] = "\u0012V&]@U\u0015EtB*V\u0005H{]FdR\u000f \u0000\u00133\u0012M#\u000bZU\u0018L\u007fY*";
        objectArray[73] = "\u0004Y\u0004\u0007\u0002A\u0017\f\u0003SoN\n\u001f5\u0014\u0015@\u0001\fn\u0001\u0005S\u0018\u001d\nX\u0017FWc";
        objectArray[74] = "\\\u001a2e:)U\b.iT6^\u00196q(XC\u001ak)$>I\u001b7{T1S\u0011,f0hA\u0004c\u0018";
        objectArray[75] = "Y5:\u0000WiL6j]&lZ\u0004<\f&1N#;\u001a\\g\u001ds'`";
        objectArray[76] = "\u0010S-]RmBE&\bc\u02d2-Pg\u0004\r \u0012@p[\bP";
        objectArray[77] = "\"\f\u0013t2\u0011*\u0014\rt\u0002_O\u0003\u001a9}\r+Z\b,2s&\u0000\u00024|\u0017\u007f\u0012\u0017{\u0002";
        objectArray[78] = "93S\u0017z\u0004e.\\E\u0015\u020e\u0000}\u0001\u001dq\u000207@\u0019*";
        objectArray[79] = "\ne\u00121\u001b\u001dT5Ufv\bWrq?\r\u0012PoK?\n\u0002:gTc\n\u0011\u00064\u0014a\u0012s\ne\u00121\u001b\u001dT5Ufv";
        objectArray[80] = "n\u000f?n\u0007U2\u00120<h\u047fWAmd\fSg\u000b,`W";
        objectArray[81] = "S \u0016>{=K\"\u00025\u0019h].\u00132uZ\nmMd'\rWo\u001f8ea\t7\u00026\u0019nB7\u00187)v@#\u0013U";
        objectArray[82] = "\u0015^tem\u001a\u001a\u001co)\u001d\u0006\u0011no.t\u000bv\\s9z\u001d\u001fE\u007fkqz\rAx3z\u0013\u0014M*8\u001d";
        objectArray[83] = "\u0002_o\u0011uy\u0011\nhE\u0018|\f\u0019e\u0019tN]^9A \u0019\b\u000fw\u0001f}Q\u001dbN\u0018z\u0013\u0000n\u001c(b\u0011\u0014e~";
        objectArray[84] = "=A\u001amE{w\u0000\u001e6.0`\u0004'hU*g\u0019\u001dhR:\r\u0011\u00024R)1BB6JK=A\u001amE{w\u0000\u001e6.";
        objectArray[85] = "*=\n.J\u0011?>Zs;\u0014)\u0006\u0014#A\n5;\u000e\";I=+\u000b4A\u001fn{\u0017N";
        objectArray[86] = "I\u0018n+n\u0010\u0015\u0005ay\u0001\u0115pV<!e\u0016@\u001c}%>";
        objectArray[87] = "\bv0<MNVrfs,K\u001cD6nIG,\u007f2dVq\u0016~=n@*[w<bVP\r$l~,";
        objectArray[88] = "E\t\n\u001a.\bC\u001e\u000e_^\u0010Q\t\u0003\u00052\"\u0005H]Z^\u000f^H\u0004\b8\bM\u001a\u001bb";
        objectArray[89] = "i0\u0019\u0000 L5-\u0016RO\u01ddPw\f\u0002&N=+\u0011\rt";
        objectArray[90] = "?V+h\u001b\u0002cK$:t\u01cc\u0006M9`\t\u0001wD+|\u0005";
        objectArray[91] = "4y\r7Ewhd\u0002e*\u01ae\rb\u001f?Wt|k\r#[";
        objectArray[92] = "1\u001c\u000fkqNoD\u0012e\rG;]\u0003aaum\u001fZ=<\"0\u001f\u0005=<Z+__`\rEkM\u000eza\u001b3P\u0000\u0006";
        objectArray[93] = "\r\f\u0007XlL\u0018\u000fW\u0005\u001dG\u0018\f#_tD\u0018\u001cg@aH\u0015\u0001\u0003Ub\u0018Hp";
        objectArray[94] = "qe%\u000fo\u000bb=wX\u0004\bwx\u0012\u000ek\u001c~i\"i8\u001cpe4\u0013nO yNV<\u0015`}0\u0000`\u0019%\u0004";
        objectArray[95] = "|k\u0000\u0007S\u000e v\u000fU<\u0562E%R\rX\buo\u0013\t\u0003";
        objectArray[96] = "#^DcE\u001c\u007fCK1*\u0018\u001a\u001b\u001el\u001aHfOR0\u0017q!\u0011I:\u0013\ru]\u00157*";
        objectArray[97] = "{JZ $3h\u0012\bwO0}W}+4 jJI:.,v+X,=4nO\u0001>({\u0010\u0014\t 52nBU,pK";
        objectArray[98] = "ai~t_`tj.).ebSshNic\u0015\"{Decot(\u0014y\u0019";
        objectArray[99] = "<\u001enB\u0003\u0014;\r<]i\u0017+\u00003B\u0005%|Gh\u001cYr<\u0005k\u0014\u0019\u00146\u00047Fi";
        objectArray[100] = "8\u0012**|K2\u0015,%\u001akM\"\u0010zd\u0016h\nwpc\u0010g";
        objectArray[101] = "0\u0003:E-/u\nyB\u0013.'e=Zz3<\u0018;M~v";
        objectArray[102] = ";\n|NJ`(R.\u0019!c=\u0017LNH`\b\fvN]\u0018=\nzYYq(Z-\u0019!'h\rmQ_q4\u0001((";
        objectArray[103] = "P\u0015xkB'_\u001f-i,,S\u000bD`\u0010*\u000e\n5\u007fV;Cg+p\u0010,Q\u0005$zE.?";
        objectArray[104] = "\u001fqO\u0010\u0017w\f$HDzr\u00117E\u0018\u0016@@p\u0019@A\u0017\u001f9@\u0014\u0018'\u0007;T\u001fz";
        Object[] objectArray2 = objectArray;
        objectArray[105] = "6SQ0<\u0002jN^bS\u0257\u000fHC8.\u0001~AQ$\"";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ShortListHudElementImpl5.S(l, l2);
            object = w[n];
            try {
                if (!(object instanceof String)) break block2;
                ShortListHudElementImpl5.w[n] = clazz = Class.forName(J[n]);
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
        Field field = ShortListHudElementImpl5.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ShortListHudElementImpl5.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = ShortListHudElementImpl5.S(l, l2);
        Object object = w[n];
        if (object instanceof String) {
            String string = J[n];
            int n2 = string.indexOf(8);
            Class clazz = ShortListHudElementImpl5.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ShortListHudElementImpl5.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ShortListHudElementImpl5.w(clazz3, string2, clazz2)) != null) {
                    ShortListHudElementImpl5.w[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ShortListHudElementImpl5.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ShortListHudElementImpl5.w[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ShortListHudElementImpl5.T(116336839584206L, 0L);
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
        Method method = ShortListHudElementImpl5.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ShortListHudElementImpl5.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = ShortListHudElementImpl5.S(l, l2);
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
                clazz3 = ShortListHudElementImpl5.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ShortListHudElementImpl5.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ShortListHudElementImpl5.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        ShortListHudElementImpl5.w[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ShortListHudElementImpl5.T(116336839584206L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ShortListHudElementImpl5.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ShortListHudElementImpl5.w[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ShortListHudElementImpl5.T(116336839584206L, 0L);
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
            if (c == '\u00f1' || c == 'v' || c == '\u00a2' || c == '\u00c5') {
                field = ShortListHudElementImpl5.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f1' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'v' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ShortListHudElementImpl5.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'j' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ShortListHudElementImpl5.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite q(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ShortListHudElementImpl5" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ShortListHudElementImpl5.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ShortListHudElementImpl5.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ShortListHudElementImpl5.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

