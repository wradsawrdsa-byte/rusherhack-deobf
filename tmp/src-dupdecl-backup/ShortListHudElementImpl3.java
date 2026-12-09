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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_3532;
import net.minecraft.class_5250;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.impl.ColorSetting$3;
import org.rusherhack.client.impl.ResizeableHudElementImpl3;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ShortListHudElementImpl3
extends ShortListHudElement {
    private final BooleanSetting field299;
    private final DecimalFormat field540;
    private final BooleanSetting field178;
    private final BooleanSetting string82;
    private final BooleanSetting method51;
    private final ColorSetting string54;
    private final BooleanSetting field368;
    private static final long e;
    private static final String[] g;
    private static final String[] o;
    private static final Map p;
    private static final long[] q;
    private static final Integer[] u;
    private static final Map v;
    private static final Object[] w;
    private static final String[] J;

    public ShortListHudElementImpl3() {
        super("Direction");
        long l = e ^ 0x183AE4843FCEL;
        long unused0 = 0x30807B799227A66EL ^ l;
        ShortListHudElementImpl3 c_76FD5C = this;
        long unused1 = 0x42D07A6636EA63F2L ^ l;
        this.field178 = new BooleanSetting("Label", (4 ^ 5) != 0);
        ShortListHudElementImpl3 c_76FD5C2 = this;
        long unused2 = 0x5C93027278B11D66L ^ l;
        c_76FD5C.string54 = ((ColorSetting)new ColorSetting$3(this, "Color", new Color(5 >> 3, (int)100, (int)255)).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    long l = e ^ 0x2C5ED84BD30CL;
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
                            throw ShortListHudElementImpl3.a(class_1512);
                        }
                        return (5 >> 2) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw ShortListHudElementImpl3.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        })).setAlphaAllowed((2 & 5) != 0);
        long unused3 = 0x3A4853E1FDE8FBCAL ^ l;
        ShortListHudElementImpl3 c_76FD5C3 = this;
        ShortListHudElementImpl3 c_76FD5C4 = this;
        ShortListHudElementImpl3 c_76FD5C5 = this;
        long unused4 = 0xF504A3753ABC6FBL ^ l;
        c_76FD5C5.field368 = new BooleanSetting("Colon", (2 ^ 3) != 0);
        ShortListHudElementImpl3 c_76FD5C6 = this;
        long unused5 = 0x50D0E757019D911CL ^ l;
        c_76FD5C4.method51 = new BooleanSetting("Yaw", (2 ^ 3) != 0);
        ShortListHudElementImpl3 c_76FD5C7 = this;
        long unused6 = 0x1FEE662DDC6E3906L ^ l;
        c_76FD5C6.field299 = new BooleanSetting("Pitch", (3 & 5) != 0);
        ShortListHudElementImpl3 c_76FD5C8 = this;
        long unused7 = 0x66CB04D36B2D69BL ^ l;
        c_76FD5C4.string82 = new BooleanSetting("Facing", (4 ^ 5) != 0);
        ShortListHudElementImpl3 c_76FD5C9 = this;
        long unused8 = 0x7E1CB7977DA49DFL ^ l;
        c_76FD5C3.field540 = new DecimalFormat("^y^");
        c_76FD5C3.setDescription(WindowViewHandlerBase.$("The direction the player is looking"));
        Setting[] settingArray = new Setting[2];
        settingArray[5 >> 3] = this.string54;
        settingArray[4 ^ 5] = this.field368;
        c_76FD5C3.field178.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[4];
        settingArray2[3 ^ 3] = this.field178;
        settingArray2[4 ^ 5] = this.method51;
        settingArray2[2] = this.field299;
        settingArray2[3] = this.string82;
        ShortListHudElementImpl3.q("\u00f2", (Object)this, (Object)settingArray2, (long)1251607314873043542L, (long)l);
    }

    /*
     * Exception decompiling
     */
    private String invoke56() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 2[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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
     * Exception decompiling
     */
    private String field631() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 2[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public class_2561[] getComponents() {
        ArrayList arrayList;
        long l;
        block33: {
            boolean bl;
            block31: {
                Setting[] settingArray;
                block32: {
                    ShortListHudElementImpl3 c_76FD5C;
                    block28: {
                        block29: {
                            boolean bl2;
                            class_5250 class_52502;
                            block30: {
                                String string;
                                class_2583 class_25832;
                                block25: {
                                    block26: {
                                        boolean bl3;
                                        block27: {
                                            String string2;
                                            block24: {
                                                block23: {
                                                    l = e ^ 0x39ADCF0F8F06L;
                                                    c_76FD5C = arrayList2;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    class_25832 = class_2583.field_24360.method_36139(c_76FD5C.string54.getValueRGB());
                                                    settingArray = ResizeableHudElementImpl3.invoke62();
                                                    try {
                                                        if (!((Boolean)c_76FD5C.field368.getValue()).booleanValue()) break block23;
                                                        long unused0 = 0x32801389A5BAAC90L ^ l;
                                                        string2 = "mN";
                                                        break block24;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw ShortListHudElementImpl3.a(class_1512);
                                                    }
                                                }
                                                string2 = "I";
                                            }
                                            string = string2;
                                            try {
                                                bl = (Boolean)c_76FD5C.method51.getValue();
                                                if (settingArray != null) break block25;
                                                if (!bl) break block26;
                                            }
                                            catch (class_151 class_1513) {
                                                throw ShortListHudElementImpl3.a(class_1513);
                                            }
                                            class_52502 = class_2561.method_43473();
                                            try {
                                                try {
                                                    bl3 = (Boolean)c_76FD5C.field178.getValue();
                                                    if (settingArray != null) break block26;
                                                    if (!bl3) break block27;
                                                }
                                                catch (class_151 class_1514) {
                                                    throw ShortListHudElementImpl3.a(class_1514);
                                                }
                                                long unused1 = 0x3E59481B2A9897A0L ^ l;
                                                class_52502.method_10852(class_2561.method_43470("Yaw" + string).method_27696(class_25832));
                                            }
                                            catch (class_151 class_1515) {
                                                throw ShortListHudElementImpl3.a(class_1515);
                                            }
                                        }
                                        bl3 = arrayList2.add(class_52502.method_27693(c_76FD5C.field540.format(class_3532.method_15393(Globals.mc.field_1724.method_36454()))));
                                    }
                                    bl = (Boolean)c_76FD5C.field299.getValue();
                                }
                                try {
                                    if (settingArray != null) break block28;
                                    if (!bl) break block29;
                                }
                                catch (class_151 class_1516) {
                                    throw ShortListHudElementImpl3.a(class_1516);
                                }
                                class_52502 = class_2561.method_43473();
                                try {
                                    try {
                                        bl2 = (Boolean)c_76FD5C.field178.getValue();
                                        if (settingArray != null) break block29;
                                        if (!bl2) break block30;
                                    }
                                    catch (class_151 class_1517) {
                                        throw ShortListHudElementImpl3.a(class_1517);
                                    }
                                    long unused2 = 0x7E0C2F2FC9F6153EL ^ l;
                                    class_52502.method_10852(class_2561.method_43470("Pitch" + string).method_27696(class_25832));
                                }
                                catch (class_151 class_1518) {
                                    throw ShortListHudElementImpl3.a(class_1518);
                                }
                            }
                            bl2 = arrayList2.add(class_52502.method_27693(c_76FD5C.field540.format(Globals.mc.field_1724.method_36455())));
                        }
                        bl = (Boolean)c_76FD5C.string82.getValue();
                    }
                    try {
                        try {
                            if (settingArray != null) break block31;
                            if (!bl) break block32;
                        }
                        catch (class_151 class_1519) {
                            throw ShortListHudElementImpl3.a(class_1519);
                        }
                        long unused3 = 0x46619D171EE4E933L ^ l;
                        Object[] objectArray = new Object[2];
                        objectArray[3 >> 2] = c_76FD5C.field631();
                        objectArray[3 >> 1] = c_76FD5C.invoke56();
                        arrayList2.add(class_2561.method_43470((String)((Object)ShortListHudElementImpl3.q("m", "%s [%s]", (Object)objectArray, (long)-6806414760904228907L, (long)l))));
                    }
                    catch (class_151 class_15110) {
                        throw ShortListHudElementImpl3.a(class_15110);
                    }
                }
                try {
                    arrayList = arrayList2;
                    if (settingArray != null) break block33;
                    bl = arrayList.isEmpty();
                }
                catch (class_151 class_15111) {
                    throw ShortListHudElementImpl3.a(class_15111);
                }
            }
            try {
                if (bl) {
                    long unused4 = 0x65E992FB27CFD04AL ^ l;
                    arrayList2.add(class_2561.method_43470(WindowViewHandlerBase.$("No Direction settings enabled")));
                }
            }
            catch (class_151 class_15112) {
                throw ShortListHudElementImpl3.a(class_15112);
            }
            arrayList = arrayList2;
        }
        return (class_2561[])ShortListHudElementImpl3.q("\u00f2", (Object)arrayList, (Object)new class_2561[2 & 5], (long)-6807058483951092831L, (long)l);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7327;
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
                throw new RuntimeException("org/rusherhack/client/impl/ShortListHudElementImpl3", exception);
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
            ShortListHudElementImpl3.o[n2] = ShortListHudElementImpl3.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ShortListHudElementImpl3.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ShortListHudElementImpl3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2621;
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
                throw new RuntimeException("org/rusherhack/client/impl/ShortListHudElementImpl3", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ShortListHudElementImpl3.u[n2] = n3;
        }
        return u[n2];
    }

    private static int e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ShortListHudElementImpl3.e(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ShortListHudElementImpl3" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 1;
            case 1 -> 30;
            case 2 -> 51;
            case 3 -> 45;
            case 4 -> 28;
            case 5 -> 52;
            case 6 -> 35;
            case 7 -> 15;
            case 8 -> 49;
            case 9 -> 56;
            case 10 -> 11;
            case 11 -> 61;
            case 12 -> 4;
            case 13 -> 3;
            case 14 -> 10;
            case 15 -> 18;
            case 16 -> 59;
            case 17 -> 60;
            case 18 -> 23;
            case 19 -> 48;
            case 20 -> 37;
            case 21 -> 43;
            case 22 -> 16;
            case 23 -> 20;
            case 24 -> 54;
            case 25 -> 39;
            case 26 -> 31;
            case 27 -> 57;
            case 28 -> 14;
            case 29 -> 12;
            case 30 -> 42;
            case 31 -> 34;
            case 32 -> 36;
            case 33 -> 27;
            case 34 -> 32;
            case 35 -> 40;
            case 36 -> 46;
            case 37 -> 8;
            case 38 -> 22;
            case 39 -> 44;
            case 40 -> 50;
            case 41 -> 9;
            case 42 -> 63;
            case 43 -> 19;
            case 44 -> 21;
            case 45 -> 58;
            case 46 -> 33;
            case 47 -> 25;
            case 48 -> 0;
            case 49 -> 7;
            case 50 -> 38;
            case 51 -> 6;
            case 52 -> 29;
            case 53 -> 47;
            case 54 -> 5;
            case 55 -> 53;
            case 56 -> 26;
            case 57 -> 55;
            case 58 -> 62;
            case 59 -> 17;
            case 60 -> 41;
            case 61 -> 24;
            case 62 -> 13;
            default -> 2;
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
        ShortListHudElementImpl3.J[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = w;
        w[0] = "zF.C+Wf\\,\u001f1Cv_g\u000e5KpZ=C0OeXg\u015a";
        objectArray[1] = "HN{\u0014nVTTyHtBDW2YsQB\u0012o_hWNR{\u0014^LHPy[rpBHhSrD";
        objectArray[2] = "\u0002FC2q^\u001e\\AnkJ\u000e_\n\u007flY\b\u001aWyw_\u0004ZC2PN\u0019@Mrd";
        objectArray[3] = "FqD'\u000fJoHX=\r\u0016u\\H>F\u0007rON{\u001b\u0001iIB;\u000fJNX_!\u0001\nz\u0006";
        objectArray[4] = Void.TYPE;
        ShortListHudElementImpl3.J[4] = "java/lang/Void";
        objectArray[5] = "bJs4:G~Pqh SnS:y$[hV`4)Bd\u0016g\u007f<FdVs4\u000b]aWfI-FyQz}";
        objectArray[6] = Boolean.TYPE;
        ShortListHudElementImpl3.J[6] = "java/lang/Boolean";
        objectArray[7] = "\u0005\u0004q \u0019(\u000e\u000b`ou+\u0000\tb Y";
        objectArray[8] = "K!\u007f\u0018l\\U)eW$\\O#}\u0010-G\u000f\u0002f\u0016.L@.Z\f2YM)l\u000b";
        objectArray[9] = "+\u007f$\u001b\u001eb7e&G\u0004v'fmV\u0000~!c7\u001b\rg-#%P\rc1\u007f&\u001b\u0004b #\u000b@\bR(h.P\u0002c";
        objectArray[10] = "e/qYu=n `\u0016\b%}'i_";
        objectArray[11] = "^EQ`F\u000fB_S<\\\u001bR\\\u0018-X\u0013TYB`U\nX\u0019C'\u001a\rXYR!CTf^X*[\rg^S9|\u001b_SZ+F8PDS";
        objectArray[12] = "RBP[_\u0019NXR\u0007E\r^[\u0019\u0016A\u0005X^C[L\u001cT\u001eQ\u0010L\u0018HBR[N\u0003P]V\u001bIB\\BP[o\u0000RS\\'H\nXBR\u001bN\t";
        objectArray[13] = "F\u0001c\u0018\u00187Z\u001baD\u0002#J\u0018*U\u00050L]bS\u000b6\\\u0001a\u0018#\u0004L\u0012pC\u0018'j\u001cjP\u0003%\\\u0001eT\u0006'";
        objectArray[14] = "A\u001e1\r&\nh'-\u0017$Vr3=\u0014oGu ;Q2An&7\u0011&\nI7*\u000b(J}i";
        objectArray[15] = "C\u001f\u0002\u0005N7C\u001f\u0015YB8YT\u0015GB-^%E\u001e\u0010l";
        objectArray[16] = Double.TYPE;
        ShortListHudElementImpl3.J[16] = "java/lang/Double";
        objectArray[17] = Integer.TYPE;
        ShortListHudElementImpl3.J[17] = "java/lang/Integer";
        objectArray[18] = "9\u0011=U\u001aK9\u0011*\t\u0016D#Z*\u0017\u0016Q$+zJG";
        objectArray[19] = "\u00012;\u0001Gl\u00012,]Kc\u001by,CKv\u001c\bx\u001b\u001c";
        objectArray[20] = Float.TYPE;
        ShortListHudElementImpl3.J[20] = "java/lang/Float";
        objectArray[21] = "<6\n\u0007\f\u001a<6\u001d[\u0000\u0015&}\u001dE\u0000\u0000!\fO\u001cP";
        objectArray[22] = ";\u001a\u0013 i)'\u0000\u0011|s=7\u0003Zmw51\u0006\u0000 z,=F3bt>5\u0004\u0007";
        objectArray[23] = ";e,?\f%'\u007f.c\u001617|er\u001291y??\u001f =9\u0019d\r81e\u0003p\u001d;\u0015G\u0002";
        objectArray[24] = "d\fE\tZ\u0019x\u0016GU@\rh\u0015\fDD\u0005n\u0010V\tI\u001cbPQ^[\u0018n\u0013\fn`\u0019o3CII\u000bn\f";
        objectArray[25] = "\f<\u0005\r\u0014$\u0010&\u0007Q\u000e0\u0000%L@\n8\u0006 \u0016\r\u000f<\u0013\"L\u0406";
        objectArray[26] = "Bf@\u0010 4k_\\\n\"hqKL\tiyvXJL4\u007fm^F\f 4JO[\u0016.t~\u0011";
        objectArray[27] = "tb\u001cx\u0002>tb\u000b$\u000e1n)\u000b:\u000e$iX]dZg";
        objectArray[28] = "<K\u0011l\u001am7D\u0000#{c<O\u0004y";
        objectArray[29] = "\u0016jU*~\n\u0016jBvr\u0005\f!Bhr\u0010\u000bP\u00131+P";
        objectArray[30] = "?L\u001fY\u0005f!D\u0005\u0016gz&Y";
        objectArray[31] = "od.Ud\u0018od9\th\u0017u/9\u0017h\u0002r^hN?@";
        objectArray[32] = "^`W\u00135`QyU\\_qWhL\u0013wR[sL\u0013o";
        objectArray[33] = "^\u001f75\u00127+?<:\u0003xJ171\u0007\">";
        objectArray[34] = "\u0004XT(m<qx_'|s\u0010vT,x)d";
        objectArray[35] = "H|\u001a+\r_=\\\u0011$\u001c\u0010\\R\u001a/\u0018J(";
        objectArray[36] = ">d; 0:+n;$K!:w0''\u0013n6k}tD=6o~{zg0kxK.)l1=r==s2@";
        objectArray[37] = "\u000es;AL\u0018R3{ZvJ[bXB\u001cxZr\u007f^\u0010LL\u000ebX\u0014\u0013HwrA\u0006]74~GMRO~z\u0002G#";
        objectArray[38] = "8\u0003q\u001dKab\u0001;\tv;4\u0007j\u001c\u001a\tcD4JM^f\u001f`\u0014H'6D4\nv?!\u0000lFIe#Jx{";
        objectArray[39] = "\u0005)tPTJ\r(g\u000f*F\u0007h^OFl\u0003rw]GSj{nLO\u0011\u0001)|\tT)";
        objectArray[40] = "+W&=dyxPj8X{&\u0006s.\u000f,xQ+B4p}\u000bz/3i|T";
        objectArray[41] = "EE:f\u0014,\u0019\u0005z}.x\u0011D\\qJj\u00118`vNw\u0011Wk'\u0012-|";
        objectArray[42] = "P~H:{jW F\u007f\u001cx\u0006ahcdc\u0002TEc{|\u0006q!;fi\fxSwgyU\u001d\u001adu>\ft\u001d:{{k";
        objectArray[43] = "i[3aYn|Q3e\"umH8fNG9\tc0\u0019\u0010lFaoE+~Qi=\"|r\r6f\u0019ne\u0005d\u0001";
        objectArray[44] = "#r0)$\u001230yO\u03edp?r;s3\u0001\"zf";
        objectArray[45] = "\u0015tv\u0010\u0002\\\u0012*xUeNCkAL\u001eTDv{L\u0019D.)%U\u001d\\\u001fg'W\u00155\u0015tv\u0010\u0002\\\u0012*xUe";
        objectArray[46] = "\u007f\u0007E<WF9\u001cY<)\u0011@DB0F\u00039\u0014\u0019dX=\u007f\u001fL5\u0017D/D\u0018+)";
        objectArray[47] = "\b.f`\t=W:`rn/8nnj\u0001=A>5>\u001f\u0003\u00075`oPzWn4qn";
        objectArray[48] = "\u001ej.\u001d\u000f\u001b\u00194 Xh\u001dHu\u0019I\f\u000fHS\bjh\u0018[n&]Q\u000bOq% ";
        objectArray[49] = "f> )Q-<<j=lwj:;(\u0000E=ye~R\u0012d>?=\u000ec6,g#ls\u007f==rS)}w)O";
        objectArray[50] = "eG\u0001Aw61@QD\u001e4za\u000eSb$\u0001\u0010\u0011Ay0s\\\u0010Q U";
        objectArray[51] = "8\u001b\fcU&$D\u0013\u007f2=1\u0001\u0011y^\u000f`FM!\nXc\u0019\u001bq\f!3BOo29$\u0006\u0017#\rc&L\u0003\u001e";
        objectArray[52] = "\u000e\u0016\u0000=\u000ew\bPO/>yTL\u00152WumB\u0015\"S\u0013\u000fQ\u001b8[aCP\u000ba>";
        objectArray[53] = "6\fj\u0002V\u000f&N#d\u0225m`\u001d3Y]\u0004gC=\u001c";
        objectArray[54] = "\u0015c8$l\u0000M&fc\u001d\u0016I7caa\u0001^\u0003ofa\rB7y\u001a|\u000bFh}cl\u0012T&\u0002 `\u0014\u001f)zjdQ\u0015X";
        objectArray[55] = "m\u0006L\u0015\u0005\r}D\u0005s\u0000om\u0013LJ\u0004\u0002zD\rIi\u0002gDE\u001e\u0004\u00150\u0005Fs";
        objectArray[56] = "4\u001db5\u0006\u0012f\u000f'.>\u0018 1|=[\u0014\u0010\nx7D\"*\u000bw=Ryg\u0017v7[\u000b+\u0016fn>";
        objectArray[57] = "k_ PP1{\u001di6\u048bSw_+\nG\"jWv";
        objectArray[58] = "\f-\u0000dM\u0011\u001coI\u0002\u02ads\u0010-\u000b>Z\u0002\r%V";
        objectArray[59] = "C\f\u0019$$fSNPB\u01fc\u0004_\f\u0012~3uB\u0004O";
        objectArray[60] = "'X;;jz7\u001ar]\u04c2\u0018/Ni$l|:Pgm";
        objectArray[61] = "\u0019s\u0011\u0006w5KaI\u0018\u0015!\u0017w\u0015\u0013y\u0013A5LO$D\u0010u\u0012\u0015h}\u0003a\r\u0016\u0015'\u0002o\u0007\u0016du\u00107\u0019t";
        objectArray[62] = "I6k_>1Yt\"9\u023bS\u001b 1Vl*K{eHR";
        objectArray[63] = ":oQ\u000bAg*-\u0018m\u055f\u0005hy\u000b\u0002\u0013|8\"_\u001c-";
        objectArray[64] = "`\u001e?uL/4\u0019op%%h\u0019U}K,d\u0018:v\u001ap>uieO+a\u0007%d_r\u0004";
        objectArray[65] = "~4_4(oxr\u0010&\u0018u*mS;_eC5T<\u007fn1yU,&\u000b~4_4(oxr\u0010&\u0018";
        objectArray[66] = "'\u0007\u001bq&\u0014 \u001e\u001a.K\u001c&\u001eAv'.p\\\u001d,vy'\u0010\u0018\u007f,B5\u0007\u0010-K";
        objectArray[67] = "20XB\u0002Uh&\u0000L2Ua%-HIEv8\u0019YSIjY^AXA2 \u000e\u001a\f_\fc\u001c]\t_t)\u0018\u0018\u0003.";
        objectArray[68] = "\u001cGmB'OFE'V\u001a\u0015\u0010CvCv'D\u0007&\u0019 p\u0019YkY}\u000e\u0005\u0006tE\u001a\u0011\u0005Dp\u0019%K\u0007\u000ed$";
        objectArray[69] = "MaM\u0007U6]#\u0004a\u0387TQaF]B%Li\u001b";
        objectArray[70] = "r\u0005\u000f'Y/u\u001c\u000ex4's\u001cU X\u0015%^\tz\bBr\u0012\f)Sy`\u0005\u0004{4";
        objectArray[71] = "5\u0007-\u0012\n?e\\y\f4(m\u0019\"\u0014HF5\u0007-\u0012\n?e\\y\f4!;R'\u0016M\"o\\6}\u000b\"`\fy\u0004[y4\u0012G";
        objectArray[72] = "\\\bN(\u0019?^\u0019\u000b5#gYf\u001ah\u0012}\u000e\nIo^x";
        objectArray[73] = "!\u0001bkl!s\u0013:u\u000e>#\u0014buYj~B8!\u000e3:\u001dt{\u007fa(Ej";
        objectArray[74] = "^.{\u0007\u001d\u0017Bqd\u001bz\fW4f\u001d\u0016>\u0006s:EAi[0}\u001cGV\u000127\bz";
        objectArray[75] = "~/z^s\u0000k1t\u0017\u0019\n|1}Nedqv'\u0019)Z+p#\u001f\u0019[\u007f!w\u0019`\u000b$ui'";
        objectArray[76] = "lb\u0016K\bcptSR8\u02d1\fyNS\b,uiWAFS";
        Object[] objectArray2 = objectArray;
        objectArray[77] = "e)#\u0016k{1.s\u0013\u0002df\u000b3\u0006ki\u0001%xMbsx&,Cs\u0018fsx\u001ciae'v\r\u0002";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ShortListHudElementImpl3.S(l, l2);
            object = w[n];
            try {
                if (!(object instanceof String)) break block2;
                ShortListHudElementImpl3.w[n] = clazz = Class.forName(J[n]);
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
        Field field = ShortListHudElementImpl3.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ShortListHudElementImpl3.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = ShortListHudElementImpl3.S(l, l2);
        Object object = w[n];
        if (object instanceof String) {
            String string = J[n];
            int n2 = string.indexOf(8);
            Class clazz = ShortListHudElementImpl3.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ShortListHudElementImpl3.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ShortListHudElementImpl3.w(clazz3, string2, clazz2)) != null) {
                    ShortListHudElementImpl3.w[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ShortListHudElementImpl3.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ShortListHudElementImpl3.w[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ShortListHudElementImpl3.T(1973325895277186L, 0L);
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
        Method method = ShortListHudElementImpl3.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ShortListHudElementImpl3.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = ShortListHudElementImpl3.S(l, l2);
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
                clazz3 = ShortListHudElementImpl3.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ShortListHudElementImpl3.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ShortListHudElementImpl3.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        ShortListHudElementImpl3.w[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ShortListHudElementImpl3.T(1973325895277186L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ShortListHudElementImpl3.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ShortListHudElementImpl3.w[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ShortListHudElementImpl3.T(1973325895277186L, 0L);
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
            if (c == 'H' || c == '\u00df' || c == '\u00c2' || c == '\u00fb') {
                field = ShortListHudElementImpl3.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00df' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ShortListHudElementImpl3.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'm' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ShortListHudElementImpl3.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite q(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ShortListHudElementImpl3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ShortListHudElementImpl3.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ShortListHudElementImpl3.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ShortListHudElementImpl3.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

