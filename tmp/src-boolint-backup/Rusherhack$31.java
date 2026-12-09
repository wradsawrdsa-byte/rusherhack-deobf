/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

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
import net.minecraft.class_151;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.impl.BooleanSetting$2;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$31
extends BooleanSetting$2 {
    private long invoke130;
    private final BooleanSetting field604;
    private double invoke138;
    private int field442;
    private double field219;
    private int invoke89;
    private int field500;
    private final NumberSetting<Float> field334;
    private final NumberSetting<Double> string12;
    private static final long a;
    private static final String[] h;
    private static final String[] i;
    private static final Map j;
    private static final long k;
    private static final Object[] l;
    private static final String[] m;

    public Rusherhack$31() {
        super(RenderImpl7.field245("Rpeqsv~x\\pwp"));
        long l = a ^ 0x3A9D8872A4D3L;
        long unused0 = 0x53B5D5C85F72F7D7L ^ l;
        Rusherhack$31 c_362CA9 = this;
        long unused1 = 0x7B01C502FB2D31C3L ^ l;
        c_362CA9.string12 = new NumberSetting<Double>("o>Y+X", 5.0, 1.0, 10.0);
        Rusherhack$31 c_362CA92 = this;
        long unused2 = 0xD8DA8388EC1D600L ^ l;
        this.field334 = new NumberSetting<Float>(RenderImpl7.field245("Ls~|z"), Float.valueOf(1.0f), Float.valueOf(0.1f), Float.valueOf(1.0f));
        Rusherhack$31 c_362CA93 = this;
        long unused3 = 0x14D44B4DF929EA55L ^ l;
        this.field604 = new BooleanSetting("Speed", 5 >> 2);
        Setting[] settingArray = new Setting[2];
        settingArray[5 >> 3] = this.string12;
        settingArray[3 >> 1] = this.field334;
        Rusherhack$31.c("\u00a3", (Object)this, (Object)settingArray, (long)-7549027492153099750L, (long)l);
        Rusherhack$31 c_362CA94 = this;
        c_362CA94.invoke138 = 0.0;
        c_362CA94.field219 = 0.0;
        this.invoke89 = 2 ^ 3;
        this.field442 = this.invoke89;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void invoke72(int n, int n2, RenderContext renderContext, IRenderer2D iRenderer2D) {
        Rusherhack$31 c_362CA9;
        reference var10_14;
        int n3;
        int n4;
        CallSite callSite;
        Rusherhack$31 c_362CA92;
        long l;
        block47: {
            block53: {
                Rusherhack$31 c_362CA93;
                block51: {
                    reference v14;
                    CallSite callSite2;
                    block49: {
                        CallSite callSite3;
                        block50: {
                            block54: {
                                Rusherhack$31 c_362CA94;
                                block46: {
                                    reference v3;
                                    block44: {
                                        block45: {
                                            block42: {
                                                reference tmp2;
                                                block43: {
                                                    block40: {
                                                        CallSite callSite4;
                                                        block41: {
                                                            block39: {
                                                                Rusherhack$31 c_362CA95;
                                                                block38: {
                                                                    l = a ^ 0x237C0F3D35EDL;
                                                                    callSite2 = Rusherhack$31.c("P", (long)434066721164640364L, (long)l);
                                                                    int n5 = n2;
                                                                    c_362CA92 = this;
                                                                    callSite = Rusherhack$31.c("\u00a3", (Object)Rusherhack$31.c("u", (long)432682640381342131L, (long)l), (long)432579165752299898L, (long)l);
                                                                    if (callSite == null) {
                                                                        return;
                                                                    }
                                                                    try {
                                                                        try {
                                                                            c_362CA95 = c_362CA92;
                                                                            if (callSite2 == null) break block38;
                                                                            if (Rusherhack$31.c("\u00f2", (Object)c_362CA95, (long)434220454945347741L, (long)l) < (int)k) break block39;
                                                                        }
                                                                        catch (class_151 class_1512) {
                                                                            throw (Throwable)Rusherhack$31.c("P", (Object)class_1512, (long)433703113364362849L, (long)l);
                                                                        }
                                                                        c_362CA95 = c_362CA92;
                                                                    }
                                                                    catch (class_151 class_1513) {
                                                                        throw (Throwable)Rusherhack$31.c("P", (Object)class_1513, (long)433703113364362849L, (long)l);
                                                                    }
                                                                }
                                                                Rusherhack$31.c("\u00d6", (Object)c_362CA95, (int)(5 >> 3), (long)434220454945347741L, (long)l);
                                                            }
                                                            callSite3 = Rusherhack$31.c("\u00a3", (Object)Rusherhack$31.c("u", (long)433416620561974255L, (long)l), (long)433274036240772107L, (long)l);
                                                            n4 = (int)((float)(Rusherhack$31.c("\u00f2", (Object)Rusherhack$31.c("u", (long)432682640381342131L, (long)l), (long)433669464289720330L, (long)l) / Rusherhack$31.c("\u00a3", (Object)callSite3, (long)432734239180775985L, (long)l)) * Rusherhack$31.c("\u00a3", (Object)((Float)((Object)Rusherhack$31.c("\u00a3", (Object)Rusherhack$31.c("\u00f2", (Object)c_362CA92, (long)434307432857009753L, (long)l), (long)433810321537768044L, (long)l))), (long)433251860630668990L, (long)l));
                                                            n3 = (int)((float)(Rusherhack$31.c("\u00f2", (Object)Rusherhack$31.c("u", (long)432682640381342131L, (long)l), (long)433069746155543893L, (long)l) / Rusherhack$31.c("\u00a3", (Object)callSite3, (long)432734239180775985L, (long)l)) * Rusherhack$31.c("\u00a3", (Object)((Float)((Object)Rusherhack$31.c("\u00a3", (Object)Rusherhack$31.c("\u00f2", (Object)c_362CA92, (long)434307432857009753L, (long)l), (long)433810321537768044L, (long)l))), (long)433251860630668990L, (long)l));
                                                            try {
                                                                try {
                                                                    reference v3 = Rusherhack$31.c("\u00f2", (Object)c_362CA92, (long)435612242564194055L, (long)l) - 0.0;
                                                                    v3 = v3 == 0 ? 0 : (v3 < 0 ? -1 : 1);
                                                                    if (callSite2 == null) break block40;
                                                                    if (v3 >= 0) break block41;
                                                                }
                                                                catch (class_151 class_1514) {
                                                                    throw (Throwable)Rusherhack$31.c("P", (Object)class_1514, (long)433703113364362849L, (long)l);
                                                                }
                                                                Rusherhack$31.c("\u00d6", (Object)c_362CA92, (double)0.0, (long)435612242564194055L, (long)l);
                                                            }
                                                            catch (class_151 class_1515) {
                                                                throw (Throwable)Rusherhack$31.c("P", (Object)class_1515, (long)433703113364362849L, (long)l);
                                                            }
                                                        }
                                                        v3 = (callSite4 = Rusherhack$31.c("\u00f2", (Object)c_362CA92, (long)433560464355912104L, (long)l) - 0.0) == 0 ? 0 : (callSite4 < 0 ? -1 : 1);
                                                    }
                                                    try {
                                                        try {
                                                            if (callSite2 == null) break block42;
                                                            if (v3 >= 0) break block43;
                                                        }
                                                        catch (class_151 class_1516) {
                                                            throw (Throwable)Rusherhack$31.c("P", (Object)class_1516, (long)433703113364362849L, (long)l);
                                                        }
                                                        Rusherhack$31.c("\u00d6", (Object)c_362CA92, (double)0.0, (long)433560464355912104L, (long)l);
                                                    }
                                                    catch (class_151 class_1517) {
                                                        throw (Throwable)Rusherhack$31.c("P", (Object)class_1517, (long)433703113364362849L, (long)l);
                                                    }
                                                }
                                                v3 = (tmp2 = Rusherhack$31.c("\u00f2", (Object)c_362CA92, (long)435612242564194055L, (long)l) + (double)n4 - (double)Rusherhack$31.c("\u00a3", (Object)callSite3, (long)434029766760411985L, (long)l)) == 0 ? 0 : (tmp2 > 0 ? 1 : -1);
                                            }
                                            try {
                                                try {
                                                    if (callSite2 == null) break block44;
                                                    if (v3 <= 0) break block45;
                                                }
                                                catch (class_151 class_1518) {
                                                    throw (Throwable)Rusherhack$31.c("P", (Object)class_1518, (long)433703113364362849L, (long)l);
                                                }
                                                Rusherhack$31.c("\u00d6", (Object)c_362CA92, (double)((double)(Rusherhack$31.c("\u00a3", (Object)callSite3, (long)434029766760411985L, (long)l) - n4)), (long)435612242564194055L, (long)l);
                                            }
                                            catch (class_151 class_1519) {
                                                throw (Throwable)Rusherhack$31.c("P", (Object)class_1519, (long)433703113364362849L, (long)l);
                                            }
                                        }
                                        try {
                                            c_362CA94 = c_362CA92;
                                            if (callSite2 == null) break block46;
                                            reference v3 = Rusherhack$31.c("\u00f2", (Object)c_362CA94, (long)433560464355912104L, (long)l) + (double)n3 - (double)Rusherhack$31.c("\u00a3", (Object)callSite3, (long)433121226492739094L, (long)l);
                                            v3 = v3 == 0 ? 0 : (v3 > 0 ? 1 : -1);
                                        }
                                        catch (class_151 class_15110) {
                                            throw (Throwable)Rusherhack$31.c("P", (Object)class_15110, (long)433703113364362849L, (long)l);
                                        }
                                    }
                                    if (v3 < 0) break block54;
                                    c_362CA94 = c_362CA92;
                                }
                                Rusherhack$31.c("\u00d6", (Object)c_362CA94, (double)((double)(Rusherhack$31.c("\u00a3", (Object)callSite3, (long)433121226492739094L, (long)l) - n3)), (long)433560464355912104L, (long)l);
                            }
                            reference var10_14 = Rusherhack$31.c("P", (long)432373469588405574L, (long)l) - Rusherhack$31.c("\u00f2", (Object)c_362CA92, (long)433829711036224525L, (long)l);
                            var10_14 = Rusherhack$31.c("\u00a3", (Object)((Double)((Object)Rusherhack$31.c("\u00a3", (Object)Rusherhack$31.c("\u00f2", (Object)c_362CA92, (long)432870353280811575L, (long)l), (long)433810321537768044L, (long)l))), (long)434446696462729812L, (long)l) / 50.0 * (double)var10_14;
                            try {
                                block48: {
                                    try {
                                        try {
                                            try {
                                                c_362CA9 = c_362CA92;
                                                if (callSite2 == null) break block47;
                                                if (Rusherhack$31.c("\u00f2", (Object)c_362CA9, (long)435612242564194055L, (long)l) + (double)n4 >= (double)Rusherhack$31.c("\u00a3", (Object)callSite3, (long)434029766760411985L, (long)l)) break block48;
                                            }
                                            catch (class_151 class_15111) {
                                                throw (Throwable)Rusherhack$31.c("P", (Object)class_15111, (long)433703113364362849L, (long)l);
                                            }
                                            reference v14 = Rusherhack$31.c("\u00f2", (Object)c_362CA92, (long)435612242564194055L, (long)l) - 0.0;
                                            v14 = v14 == 0 ? 0 : (v14 < 0 ? -1 : 1);
                                            if (callSite2 == null) break block49;
                                        }
                                        catch (class_151 class_15112) {
                                            throw (Throwable)Rusherhack$31.c("P", (Object)class_15112, (long)433703113364362849L, (long)l);
                                        }
                                        if (v14 > 0) break block50;
                                    }
                                    catch (class_151 class_15113) {
                                        throw (Throwable)Rusherhack$31.c("P", (Object)class_15113, (long)433703113364362849L, (long)l);
                                    }
                                }
                                Rusherhack$31 c_362CA9 = c_362CA92;
                                c_362CA9 = c_362CA9;
                                Rusherhack$31.c("\u00d6", (Object)c_362CA96, (int)(Rusherhack$31.c("\u00f2", (Object)c_362CA96, (long)432837827473057067L, (long)l) * -1), (long)432837827473057067L, (long)l);
                                Rusherhack$31.c("\u00d6", (Object)c_362CA96, (int)(Rusherhack$31.c("\u00f2", (Object)c_362CA96, (long)434220454945347741L, (long)l) + (4 ^ 5)), (long)434220454945347741L, (long)l);
                                break block47;
                            }
                            catch (class_151 class_15114) {
                                throw (Throwable)Rusherhack$31.c("P", (Object)class_15114, (long)433703113364362849L, (long)l);
                            }
                        }
                        try {
                            c_362CA93 = c_362CA92;
                            if (callSite2 == null) break block51;
                            reference v14 = Rusherhack$31.c("\u00f2", (Object)c_362CA93, (long)433560464355912104L, (long)l) + (double)n3 - (double)Rusherhack$31.c("\u00a3", (Object)callSite3, (long)433121226492739094L, (long)l);
                            v14 = v14 == 0 ? 0 : (v14 > 0 ? 1 : -1);
                        }
                        catch (class_151 class_15115) {
                            throw (Throwable)Rusherhack$31.c("P", (Object)class_15115, (long)433703113364362849L, (long)l);
                        }
                    }
                    try {
                        block52: {
                            try {
                                try {
                                    if (v14 >= 0) break block52;
                                    c_362CA93 = c_362CA92;
                                    if (callSite2 == null) break block51;
                                }
                                catch (class_151 class_15116) {
                                    throw (Throwable)Rusherhack$31.c("P", (Object)class_15116, (long)433703113364362849L, (long)l);
                                }
                                if (!(Rusherhack$31.c("\u00f2", (Object)c_362CA93, (long)433560464355912104L, (long)l) <= 0.0)) break block53;
                            }
                            catch (class_151 class_15117) {
                                throw (Throwable)Rusherhack$31.c("P", (Object)class_15117, (long)433703113364362849L, (long)l);
                            }
                        }
                        Rusherhack$31 c_362CA93 = c_362CA92;
                        c_362CA93 = c_362CA93;
                        Rusherhack$31.c("\u00d6", (Object)c_362CA97, (int)(Rusherhack$31.c("\u00f2", (Object)c_362CA97, (long)432965493860020171L, (long)l) * -1), (long)432965493860020171L, (long)l);
                    }
                    catch (class_151 class_15118) {
                        throw (Throwable)Rusherhack$31.c("P", (Object)class_15118, (long)433703113364362849L, (long)l);
                    }
                }
                Rusherhack$31.c("\u00d6", (Object)c_362CA93, (int)(Rusherhack$31.c("\u00f2", (Object)c_362CA93, (long)434220454945347741L, (long)l) + (4 ^ 5)), (long)434220454945347741L, (long)l);
            }
            c_362CA9 = c_362CA92;
        }
        Rusherhack$31.c("\u00d6", (Object)c_362CA9, (double)(Rusherhack$31.c("\u00f2", (Object)c_362CA9, (long)435612242564194055L, (long)l) + var10_14 * (double)Rusherhack$31.c("\u00f2", (Object)c_362CA92, (long)432837827473057067L, (long)l)), (long)435612242564194055L, (long)l);
        IRenderer2D iRenderer2D2 = iRenderer2D;
        Rusherhack$31 c_362CA98 = c_362CA92;
        Rusherhack$31.c("\u00d6", (Object)c_362CA98, (double)(Rusherhack$31.c("\u00f2", (Object)c_362CA98, (long)433560464355912104L, (long)l) + var10_14 * (double)Rusherhack$31.c("\u00f2", (Object)c_362CA92, (long)432965493860020171L, (long)l)), (long)433560464355912104L, (long)l);
        iRenderer2D.begin(Rusherhack$31.c("\u00a3", (Object)renderContext, (long)433902564925352550L, (long)l));
        iRenderer2D2.drawGraphicRectangle(callSite, Rusherhack$31.c("\u00f2", (Object)c_362CA92, (long)435612242564194055L, (long)l), Rusherhack$31.c("\u00f2", (Object)c_362CA92, (long)433560464355912104L, (long)l), n4, n3);
        iRenderer2D2.end();
        Rusherhack$31.c("\u00d6", (Object)c_362CA98, (long)Rusherhack$31.c("P", (long)432373469588405574L, (long)l), (long)433829711036224525L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 c(class_151 class_1512) {
        return class_1512;
    }

    private static String c(byte[] byArray) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4EA7;
        if (i[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])j.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$31", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = h[n2].getBytes("ISO-8859-1");
            Rusherhack$31.i[n2] = Rusherhack$31.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return i[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$31.b(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$31" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (m[n3] != null) {
            return n3;
        }
        Object object = Rusherhack$31.l[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 49;
            case 1 -> 1;
            case 2 -> 20;
            case 3 -> 16;
            case 4 -> 52;
            case 5 -> 43;
            case 6 -> 45;
            case 7 -> 10;
            case 8 -> 11;
            case 9 -> 26;
            case 10 -> 62;
            case 11 -> 38;
            case 12 -> 46;
            case 13 -> 23;
            case 14 -> 51;
            case 15 -> 35;
            case 16 -> 61;
            case 17 -> 57;
            case 18 -> 54;
            case 19 -> 48;
            case 20 -> 34;
            case 21 -> 37;
            case 22 -> 27;
            case 23 -> 8;
            case 24 -> 17;
            case 25 -> 3;
            case 26 -> 30;
            case 27 -> 0;
            case 28 -> 15;
            case 29 -> 40;
            case 30 -> 28;
            case 31 -> 55;
            case 32 -> 25;
            case 33 -> 44;
            case 34 -> 5;
            case 35 -> 6;
            case 36 -> 29;
            case 37 -> 18;
            case 38 -> 36;
            case 39 -> 4;
            case 40 -> 24;
            case 41 -> 9;
            case 42 -> 39;
            case 43 -> 32;
            case 44 -> 14;
            case 45 -> 31;
            case 46 -> 41;
            case 47 -> 19;
            case 48 -> 22;
            case 49 -> 56;
            case 50 -> 21;
            case 51 -> 7;
            case 52 -> 60;
            case 53 -> 2;
            case 54 -> 42;
            case 55 -> 12;
            case 56 -> 53;
            case 57 -> 50;
            case 58 -> 59;
            case 59 -> 13;
            case 60 -> 58;
            case 61 -> 47;
            case 62 -> 33;
            default -> 63;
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
        Rusherhack$31.m[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = l;
        l[0] = "7\u0011r]98+\u000bp\u0001#,;\b;\u0010'$=\ra]\" (\u000f;\u0463";
        objectArray[1] = Double.TYPE;
        Rusherhack$31.m[1] = "java/lang/Double";
        objectArray[2] = "\u00076lU\u0007;\u001b,n\t\u001d/\u000b/%\u0018\u0019'\r*\u007fU\u001c#\u0018(%\t\u0010 \f!yU\u0218";
        objectArray[3] = "is!\u0015xYb|0Z\u0005Aq{9\u0013";
        objectArray[4] = "Wy\u0012Ml\u001e\\v\u0003\u0002\u0004\u001eRy\u0010";
        objectArray[5] = Float.TYPE;
        Rusherhack$31.m[5] = "java/lang/Float";
        objectArray[6] = "<\"~\u000e\u001b\u001d7-oAq\u001e#!d\n";
        objectArray[7] = "=xF6\u0006\u00126wWyj\u00118uU6F";
        objectArray[8] = Boolean.TYPE;
        Rusherhack$31.m[8] = "java/lang/Boolean";
        objectArray[9] = "`s6E\u0003b|i4\u0019\u0019vlj\u007f\b\u001eej/\"\u000e\u0005cfo6E?bbc4\u0019\"r{u8\u0005\u0016";
        objectArray[10] = Integer.TYPE;
        Rusherhack$31.m[10] = "java/lang/Integer";
        objectArray[11] = "<2 Jej (\"\u0016\u007f~0+i\u0007{v6.3J~r#,i\u0420";
        objectArray[12] = "3_J\u0013)e\u001afV\t+9\u0000rF\n`(\u0007a@O=.\u001cgL\u000f)e;vQ\u0015'%\u000f(";
        objectArray[13] = Void.TYPE;
        Rusherhack$31.m[13] = "java/lang/Void";
        objectArray[14] = "pl!AUhlv#\u001dO||uh\fKtzp2AFmv03\u001bNql0)\rMx|j5At~mq*\u0003E|m";
        objectArray[15] = "$uGcBD$uP?NK>>P!N^9O\u0002x\u001e";
        objectArray[16] = "\u000f5/_7\u0013\u0013/-\u0003-\u0007\u0003,f\u0012)\u000f\u0005)<_,\u000b\u0010+f\u0184";
        objectArray[17] = Long.TYPE;
        Rusherhack$31.m[17] = "java/lang/Long";
        objectArray[18] = "\u0006E'LHG\u001a_%\u0010RS\n\\n\u0001U@\f\u00193\u0007NF\u0000Y'LiW\u001dC)\f]";
        objectArray[19] = "Q>+xU\u0010Z1:74\u001eQ:>m";
        objectArray[20] = "\u001fz8/{\u000b\u001fz/sw\u0004\u00051/mw\u0011\u0002@}1\"S";
        objectArray[21] = "\u001fT\u0017\f\f\u0012\u0003N\u0015P\u0016\u0006\u0013M^A\u0012\u000e\u0015H\u0004\f\u001f\u0017\u0019\b\u0002G\u0010\u0003\u0015T^p\u001b\t\u0014C\u0002a\u0011\t\u0004C\bV";
        objectArray[22] = "@\u0015\u001b\u001e&\u0001@\u0015\fB*\u000eZ^\f\\*\u001b]/\\\u0003y";
        objectArray[23] = "-\u0010=\u0003\u001721\n?_\r&!\ttN\t.'\f.\u0003\u00047+L(H\u000b#'\u0010td7\",\u0006?_\u00005p&";
        objectArray[24] = "Dv\u0006\u0015^`Xl\u0004IDtHoOX@|Nj\u0015\u0015Ex[hO\u0262";
        objectArray[25] = "\rGvpf]$~jjd\u0001>jzi/\u00109y|,r\u0016\"\u007fplf]\u0005nmvh\u001d10";
        objectArray[26] = "\u000f\u001e=@W@\u0004\u0011,\u000f*U\u0016\u000b.L";
        objectArray[27] = "@3EB]G\\)G\u001eGSL*\f\u000fC[J/VBNBFoP\tAVJ3\f\u000b]S_)K\u000f\u0001fJ9V\u0019]Wh3C\u001cG[L";
        objectArray[28] = "\n\u001b\bV5\u000b\n\u001b\u001f\n9\u0004\u0010P\u001f\u00149\u0011\u0017!OIh";
        objectArray[29] = "D\u001b\u0001\u0011wmX\u0001\u0003MmyH\u0002H\\iqN\u0007\u0012\u0011dhBG!SjzJ\u0005\u0015";
        objectArray[30] = "??RV!?#%P\n;+3&\u001b\u001b?#5#AV2:9cG\u001d=.5?\u001b\u001f!+ %\\\u001b}\u0003\u0017?T\b;#3";
        objectArray[31] = "T\u0017F\u001fyD\u0014\u0010\u0004u\u021d~RP\u000eMs\u0014U\u0017TM";
        objectArray[32] = "b- \u001eJA\"*bt\u0552{djhL@\u0011c-2L";
        objectArray[33] = "\u0014X6\u0000\u0011#V\u000fg\u0015!<AV$\u0016f,(\u000bbA\u0019$B\f%\u001b\u0019B\u0014X6\u0000\u0011#V\u000fg\u0015!";
        objectArray[34] = "\u00038\f~cfC?N\u0014d\\U*\u0014ob8\u0004-\u001b~\u000f5R.\u0005ykdU!\u0014\u0014";
        objectArray[35] = "\nLPb=>\u001d\u001a_bB\u02c5`\u001c\u001ek!>\u000eZ\u0015jy";
        objectArray[36] = "@y o\u001dd\u0000~b\u0005\u054e^\u0015zn8\u001a,\u0013w6l";
        objectArray[37] = "\u007f%5(\u00024jq3)=:~d\u00150Y(~\u0018'0\u0004k,#)aR5\u0013";
        objectArray[38] = "\\J\"()L^L{$K[\\W#~'i\r\u0017s'K\u0001\u0001Z {%G\n[x\u0019";
        objectArray[39] = "\u0015w\u001e{\u001d,\u0004n\u001b:&'\u0002y\u0019 G#\u0003\u0010\u000f\"\u001at\u0016mY']3x";
        objectArray[40] = "\u0005]/L\u00168\u0016\u001c-\u0007i(\u0007\f%\u0011i,\b_x\u0019\u0014z\r\u0018?wX!S\f!O\u0019.\u0007\u000fD";
        objectArray[41] = "cu{D=V}u&\u0019T\u02bb\flz\u000b&Z<6uH78";
        objectArray[42] = "]4X2-\u001c\u001d3\u001aX\u02a9&\\,A$!]\u0007qK7";
        objectArray[43] = "*@_\u0010xBjG\u001dz\u0493x*\f\\\u0019v\u0016l\u0007]A";
        objectArray[44] = "\u00182f.VWZe7;fZC%c1\u000bhM<t8f\u000f\u001fb13\f\bX81U";
        objectArray[45] = "mu9>&\u0019~4;uY\u000ed'R4:Zm.ju5\u000enK";
        objectArray[46] = "\f\u001bMp\u0005(\u0002P\u000begye\u001a\u000by\u001dk\u0019K\n&\u0004U_\u001fQfY)\u000e\u001e\u000e\u007fg";
        objectArray[47] = "~e\u001bl\u0004p>*Yiy\u0231G.\u001dg\u0003*;\u007f\u001c8\u001a\u0014}+GxGh,*\u0018ay";
        objectArray[48] = "o!M=@3,#\r/},<9\f<:<Uf\u000b!\u001co'e\u000b?\rRo!M=@3,#\r/}";
        objectArray[49] = "\u0017=\u000b`8a\u0017 P Hw\u000b\"\u0013=.`*9\f=\r}\u0012<\b+Hv\tdT;:p\u0004<\u0000P";
        objectArray[50] = "\bGB2u \u001f\u0011M2\n\u03ffbJ\u0002&a%\u0002\u0019[(3B";
        objectArray[51] = "{5Bn%P#1L:\u0018I/1@h_YFhB:tH~*C<`7{5Bn%P#1L:\u0018";
        objectArray[52] = "l]D\u0000pun[\u001d\f\u0012bl@EV~P=\u0000\u0014\f\u001281MFS|~:L\u001e1";
        objectArray[53] = "[\u0019}4)DLOr4V\u029d1\u001cl2.YS\u000b:=.";
        objectArray[54] = "\u001c@kof\u0007\\G)\u0005\u010c=\u001dXryjFF\u0005xj";
        objectArray[55] = "VI)\r](\u0016Nkg\u0426\u0012V\u0005*\u0004S|\u0010\u000e+\\";
        objectArray[56] = "\u001f27<S`K ~<?\u022d \"e&Mo\u0010xje\\\r\u0011!?7Z5P.k4?";
        objectArray[57] = "f_X5&\u0004&X\u001a_\u0458>f\u0013[<(P \u0018Zd";
        objectArray[58] = "|D]w9\u0007~B\u0004{[\u0010|Y\\!7\"-\u0018\u0004|[J!T_$5\f*U\u0007F";
        objectArray[59] = "T\u007fcmW)C)lm(\u03bd>/-dK)Pi&e\u0013";
        objectArray[60] = "f|\tP}EorU\u0017B\u0010i`Y\u000e.\">&\u0007Yyui}XX \u0007k{\u0001TB";
        objectArray[61] = "@Z\u001c^V}\u0003X\\Lkr\u001eAIN5u\u001e[M2Pf\nG\u001d@Sf\u0014V ";
        objectArray[62] = "<MV\"n/9\u0003\u000f~\u000f24rS{?n`BZuc)";
        Object[] objectArray2 = objectArray;
        objectArray[63] = "]L\u0016d8\u0018N\r\u0014/G\u000eH\u001b\u0002\u0010=\u000bJ\u0012\u001c4\u001d\u000fY\u000e\u00149(\u0006_r\u001e (\u0012^\u0011\u0019''\u00182KFe\u007f\u0004XL\u0001?\u007fb\u000bIGg!\b\f\u000e\u001dgG[\tHE9-\\N\u0012E_~Y\bJ\u001b5y\u001eRJ}n$[]\u0017E/+\u000f^r";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$31.m(l, l2);
            object = Rusherhack$31.l[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$31.l[n] = clazz = Class.forName(m[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field g(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field h(Class clazz, String string, Class clazz2) {
        Field field = Rusherhack$31.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$31.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = Rusherhack$31.m(l, l2);
        Object object = Rusherhack$31.l[n];
        if (object instanceof String) {
            String string = m[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$31.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$31.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$31.g(clazz3, string2, clazz2)) != null) {
                    Rusherhack$31.l[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$31.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$31.l[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$31.n(1348582389811217L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method g(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method h(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Rusherhack$31.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$31.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = Rusherhack$31.m(l, l2);
        Object object = Rusherhack$31.l[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = m[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$31.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$31.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$31.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$31.l[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$31.n(1348582389811217L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$31.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$31.l[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$31.n(1348582389811217L, 0L);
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

    private static MethodHandle d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f2' || c == '\u00d6' || c == 'u' || c == 'O') {
                field = Rusherhack$31.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f2' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d6' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'u' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$31.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'P' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Rusherhack$31.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$31" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$31.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$31.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}

