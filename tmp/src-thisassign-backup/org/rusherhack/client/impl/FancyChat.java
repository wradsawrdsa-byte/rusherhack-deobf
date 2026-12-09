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
import java.math.BigInteger;
import java.security.Key;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.events.client.chat.EventChatMessage;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$221;
import org.rusherhack.client.impl.Spammer;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class FancyChat
extends ToggleableModule {
    private final String[] field585;
    private final String[] method54;
    private final String[] field256;
    private final String[] method18;
    private final String[] field485;
    private final String[] field586;
    private final String[] string103;
    private final String[] field480;
    private final String[] C;
    private final String[] field140;
    private final String[] field96;
    private final EnumSetting<Rusherhack$221> field158;
    private final String[] field421;
    private final String[] invoke105;
    private final String[] field573;
    private final String[] decode3;
    private final String[] string78;
    private final String[] field438;
    private final String[] field369;
    private final String[] field279;
    private final String[] string148;
    private final String[] invoke124;
    private final String[] m;
    private final String[] method21;
    private final String[] field229;
    private final String[] field420;
    private final String[] string81;
    private final String[] field143;
    private final String[] field113;
    private final String[] string160;
    private final String[] invoke72;
    private final String[] field95;
    private final String[] field592;
    private final String[] field89;
    private final String[] field445;
    private final String[] method25;
    private final String[] string72;
    private final String[] field351;
    private final String[] field631;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    private String field196(String string) {
        long l = a ^ 0x3F36A9D31CE0L;
        String string2 = Spammer.i();
        FancyChat module_228DA0 = this;
        try {
            Object object;
            block6: {
                long unused0 = 0x2755D24E965041E1L ^ l;
                object = this = new BigInteger(5 >> 2, (byte[])FancyChat.e("\u00d0", (Object)MessageDigest.getInstance("MD5"), (Object)string.getBytes(), (long)7667418727966401975L, (long)l)).toString((int)16);
                while (true) {
                    if (((String)object).length() >= 32) break;
                    object = "0".concat((String)this);
                    try {
                        if (string2 == null) {
                            continue;
                        }
                        break block6;
                    }
                    catch (Throwable throwable) {
                        throw FancyChat.a(throwable);
                    }
                }
                object = this;
            }
            return object;
        }
        catch (Throwable throwable) {
            long unused1 = 0x5F28B5820EF4A8DCL ^ l;
            ChatUtils.print("Failed to convert text to MD5 -> { " + throwable.getMessage());
            return string;
        }
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void field458(EventChatMessage var1_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Nonsensical loop would be emitted - failure
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:438)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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

    public FancyChat() {
        super("FancyChat", "Makes your text look gamer", ModuleCategory.CHAT);
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x7F3D580F2AEAL;
                    long unused0 = 0x58FE8A5366F4C8C3L ^ l;
                    long unused1 = 0x6A3C6F7F350F5D8AL ^ l;
                    FancyChat module_228DA0 = this;
                    long unused2 = 0x6554C39218D5ADECL ^ l;
                    this.field158 = new EnumSetting<Rusherhack$221>("Mode", Rusherhack$221.NHACK);
                    String[] stringArray = new String[3];
                    stringArray[5 >> 3] = "\u2081";
                    stringArray[4 ^ 5] = "\u2780";
                    stringArray[2] = "\uff11";
                    this.field421 = stringArray;
                    String[] stringArray2 = new String[3];
                    stringArray2[2 & 5] = "\u2082";
                    stringArray2[3 >> 1] = "\u2781";
                    stringArray2[2] = "\uff12";
                    this.field438 = stringArray2;
                    String[] stringArray3 = new String[3];
                    stringArray3[2 & 5] = "\u2083";
                    stringArray3[3 >> 1] = "\u2782";
                    stringArray3[2] = "\uff13";
                    this.field95 = stringArray3;
                    String[] stringArray4 = new String[3];
                    stringArray4[3 >> 2] = "\u2084";
                    stringArray4[2 ^ 3] = "\u2783";
                    stringArray4[2] = "\uff14";
                    this.field351 = stringArray4;
                    String[] stringArray5 = new String[3];
                    stringArray5[3 & 4] = "\u2085";
                    stringArray5[4 ^ 5] = "\u2784";
                    stringArray5[2] = "\uff15";
                    this.field113 = stringArray5;
                    String string = Spammer.i();
                    try {
                        try {
                            String[] stringArray6 = new String[3];
                            stringArray6[5 >> 3] = "\u2086";
                            stringArray6[3 & 5] = "\u2785";
                            stringArray6[2] = "\uff16";
                            this.decode3 = stringArray6;
                            String[] stringArray7 = new String[3];
                            stringArray7[3 ^ 3] = "\u2087";
                            stringArray7[3 & 5] = "\u2786";
                            stringArray7[2] = "\uff17";
                            this.field143 = stringArray7;
                            String[] stringArray8 = new String[3];
                            stringArray8[3 & 4] = "\u2088";
                            stringArray8[3 >> 1] = "\u2787";
                            stringArray8[2] = "\uff18";
                            this.field256 = stringArray8;
                            String[] stringArray9 = new String[3];
                            stringArray9[3 >> 2] = "\u2089";
                            stringArray9[3 >> 1] = "\u2788";
                            stringArray9[2] = "\uff19";
                            this.string160 = stringArray9;
                            String[] stringArray10 = new String[4];
                            stringArray10[5 >> 3] = "\u2080";
                            stringArray10[2 ^ 3] = "\u2070";
                            stringArray10[2] = "\u24ea";
                            stringArray10[3] = "\uff10";
                            this.field96 = stringArray10;
                            String[] stringArray11 = new String[2 ^ 3];
                            stringArray11[3 >> 2] = "\uff01";
                            this.C = stringArray11;
                            String[] stringArray12 = new String[5];
                            stringArray12[5 >> 3] = "\u224b";
                            stringArray12[3 & 5] = "\u2591";
                            stringArray12[2] = "\u2665";
                            stringArray12[3] = "\u2022";
                            stringArray12[4] = "\u2500";
                            this.field585 = stringArray12;
                            String[] stringArray13 = new String[6];
                            stringArray13[3 >> 2] = "\u249c";
                            stringArray13[5 >> 2] = "\u249c";
                            stringArray13[2] = "\u24d0";
                            stringArray13[3] = "\uff41";
                            stringArray13[4] = "\u24d0";
                            stringArray13[5] = "\uff41";
                            this.m = stringArray13;
                            String[] stringArray14 = new String[6];
                            stringArray14[3 & 4] = "\u249d";
                            stringArray14[3 >> 1] = "\u24d1";
                            stringArray14[2] = "\uff42";
                            stringArray14[3] = "\u249d";
                            stringArray14[4] = "\u24d1";
                            stringArray14[5] = "\uff42";
                            this.string148 = stringArray14;
                            String[] stringArray15 = new String[3];
                            stringArray15[3 & 4] = "\u249e";
                            stringArray15[3 & 5] = "\u24d2";
                            stringArray15[2] = "\uff43";
                            this.field480 = stringArray15;
                            String[] stringArray16 = new String[3];
                            stringArray16[5 >> 3] = "\u249f";
                            stringArray16[2 ^ 3] = "\u24d3";
                            stringArray16[2] = "\uff44";
                            this.field445 = stringArray16;
                            String[] stringArray17 = new String[3];
                            stringArray17[2 & 5] = "\u24d4";
                            stringArray17[2 ^ 3] = "\u24a0";
                            stringArray17[2] = "\uff45";
                            this.invoke72 = stringArray17;
                            String[] stringArray18 = new String[3];
                            stringArray18[3 >> 2] = "\uff46";
                            stringArray18[3 >> 1] = "\u24d5";
                            stringArray18[2] = "\u24a1";
                            this.method25 = stringArray18;
                            String[] stringArray19 = new String[3];
                            stringArray19[5 >> 3] = "\u24a2";
                            stringArray19[5 >> 2] = "\u24d6";
                            stringArray19[2] = "\uff47";
                            this.invoke124 = stringArray19;
                            String[] stringArray20 = new String[3];
                            stringArray20[5 >> 3] = "\u24d7";
                            stringArray20[2 ^ 3] = "\u24a3";
                            stringArray20[2] = "\uff48";
                            this.string103 = stringArray20;
                            String[] stringArray21 = new String[3];
                            stringArray21[5 >> 3] = "\uff49";
                            stringArray21[2 ^ 3] = "\u24d8";
                            stringArray21[2] = "\u24a4";
                            this.field89 = stringArray21;
                            String[] stringArray22 = new String[3];
                            stringArray22[3 ^ 3] = "\u24d9";
                            stringArray22[3 & 5] = "\u24a5";
                            stringArray22[2] = "\uff4a";
                            this.string78 = stringArray22;
                            String[] stringArray23 = new String[3];
                            stringArray23[3 >> 2] = "\uff4b";
                            stringArray23[4 ^ 5] = "\u24a6";
                            stringArray23[2] = "\uff4b";
                            this.field485 = stringArray23;
                            String[] stringArray24 = new String[3];
                            stringArray24[3 ^ 3] = "\uff4c";
                            stringArray24[3 & 5] = "\u24a7";
                            stringArray24[2] = "\u24db";
                            this.field592 = stringArray24;
                            String[] stringArray25 = new String[3];
                            stringArray25[3 & 4] = "\u24dc";
                            stringArray25[3 >> 1] = "\u24a8";
                            stringArray25[2] = "\uff4d";
                            this.method18 = stringArray25;
                            String[] stringArray26 = new String[3];
                            stringArray26[2 & 5] = "\uff4e";
                            stringArray26[3 >> 1] = "\u24a9";
                            stringArray26[2] = "\u24dd";
                            this.field140 = stringArray26;
                            String[] stringArray27 = new String[3];
                            stringArray27[2 & 5] = "\u24aa";
                            stringArray27[3 >> 1] = "\u24de";
                            stringArray27[2] = "\uff4f";
                            this.field586 = stringArray27;
                            String[] stringArray28 = new String[3];
                            stringArray28[3 >> 2] = "\u24df";
                            stringArray28[3 & 5] = "\u24ab";
                            stringArray28[2] = "\uff50";
                            this.field229 = stringArray28;
                            String[] stringArray29 = new String[3];
                            stringArray29[3 & 4] = "\u24ac";
                            stringArray29[2 ^ 3] = "\u24e0";
                            stringArray29[2] = "\uff51";
                            this.method54 = stringArray29;
                            String[] stringArray30 = new String[3];
                            stringArray30[3 >> 2] = "\u24ad";
                            stringArray30[3 & 5] = "\u24e1";
                            stringArray30[2] = "\uff52";
                            this.field573 = stringArray30;
                            String[] stringArray31 = new String[3];
                            stringArray31[2 & 5] = "\uff53";
                            stringArray31[2 ^ 3] = "\u24ae";
                            stringArray31[2] = "\u24e2";
                            this.field279 = stringArray31;
                            String[] stringArray32 = new String[3];
                            stringArray32[3 & 4] = "\u24e3";
                            stringArray32[2 ^ 3] = "\u24af";
                            stringArray32[2] = "\uff54";
                            this.method21 = stringArray32;
                            String[] stringArray33 = new String[3];
                            stringArray33[0] = "\u24b0";
                            stringArray33[1] = "\u24e4";
                            stringArray33[2] = "\uff55";
                            this.string72 = stringArray33;
                            String[] stringArray34 = new String[3];
                            stringArray34[0] = "\uff56";
                            stringArray34[1] = "\u24b1";
                            stringArray34[2] = "\u24e5";
                            this.string81 = stringArray34;
                            String[] stringArray35 = new String[3];
                            stringArray35[0] = "\u24e6";
                            stringArray35[1] = "\u24b2";
                            stringArray35[2] = "\uff57";
                            this.field631 = stringArray35;
                            String[] stringArray36 = new String[3];
                            stringArray36[0] = "\uff58";
                            stringArray36[1] = "\u24b3";
                            stringArray36[2] = "\u24e7";
                            this.field420 = stringArray36;
                            String[] stringArray37 = new String[3];
                            stringArray37[0] = "\u24e8";
                            stringArray37[1] = "\u24b4";
                            stringArray37[2] = "\uff59";
                            this.invoke105 = stringArray37;
                            String[] stringArray38 = new String[3];
                            stringArray38[0] = "\uff5a";
                            stringArray38[1] = "\u24b5";
                            stringArray38[2] = "\u24e9";
                            this.field369 = stringArray38;
                            Setting[] settingArray = new Setting[1];
                            settingArray[0] = this.field158;
                            this.registerSettings(settingArray);
                            if (string == null) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (MatchException matchException) {
                            throw FancyChat.a(matchException);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (MatchException matchException) {
                        throw FancyChat.a(matchException);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x17B027BD56FEL;
        return this.field158.getDisplayValue();
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static Throwable a(Throwable throwable) {
        return throwable;
    }

    private static String a(byte[] byArray) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x94F;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/FancyChat", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes("ISO-8859-1");
            FancyChat.c[n2] = FancyChat.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = FancyChat.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/FancyChat" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xB8B;
        if (g[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = f[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/FancyChat", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            FancyChat.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = FancyChat.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/FancyChat" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (k[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 34;
            case 1 -> 46;
            case 2 -> 47;
            case 3 -> 18;
            case 4 -> 49;
            case 5 -> 60;
            case 6 -> 59;
            case 7 -> 33;
            case 8 -> 12;
            case 9 -> 13;
            case 10 -> 20;
            case 11 -> 50;
            case 12 -> 53;
            case 13 -> 19;
            case 14 -> 8;
            case 15 -> 5;
            case 16 -> 48;
            case 17 -> 38;
            case 18 -> 44;
            case 19 -> 36;
            case 20 -> 30;
            case 21 -> 43;
            case 22 -> 35;
            case 23 -> 16;
            case 24 -> 63;
            case 25 -> 37;
            case 26 -> 11;
            case 27 -> 2;
            case 28 -> 51;
            case 29 -> 29;
            case 30 -> 1;
            case 31 -> 17;
            case 32 -> 0;
            case 33 -> 27;
            case 34 -> 56;
            case 35 -> 15;
            case 36 -> 10;
            case 37 -> 25;
            case 38 -> 42;
            case 39 -> 57;
            case 40 -> 41;
            case 41 -> 62;
            case 42 -> 40;
            case 43 -> 45;
            case 44 -> 3;
            case 45 -> 26;
            case 46 -> 54;
            case 47 -> 7;
            case 48 -> 21;
            case 49 -> 55;
            case 50 -> 22;
            case 51 -> 58;
            case 52 -> 24;
            case 53 -> 31;
            case 54 -> 6;
            case 55 -> 23;
            case 56 -> 9;
            case 57 -> 32;
            case 58 -> 4;
            case 59 -> 14;
            case 60 -> 61;
            case 61 -> 39;
            case 62 -> 28;
            default -> 52;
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
        FancyChat.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "\u0002,z%U^\t9dj9Z\u000f\u0004b0\u001eT\r?";
        objectArray[1] = Integer.TYPE;
        FancyChat.k[1] = "java/lang/Integer";
        objectArray[2] = "y9hQ\u000f]r6y\u001erEa1pW";
        objectArray[3] = "Z\u001dOJ\r\u001bF\u0007M\u0016\u0017\u000fV\u0004\u0006\u0007\u0013\u0007P\u0001\\J\u0016\u0003E\u0003\u0006\u0137";
        objectArray[4] = "G\u0014\u0006|\u0019|L\u001b\u00173cx_\u001a\u0007|U|H";
        objectArray[5] = "qj1R\u0012`mp3\u000e\bt}sx\u001f\f|{v\"R\txntx\u0255";
        objectArray[6] = "s\u0013D/QKo\tFsK_\u007f\n\rbLLyOVuJRoOn`WVI\u0015JmP";
        objectArray[7] = "?\u0019VzM\n0\u001bUi\n\r,Vm~\u0010\n4\u001fE_\n\u001e0\u000bT";
        objectArray[8] = "\u0015l";
        objectArray[9] = "\u0001p";
        objectArray[10] = "*\u000b^\u00157b6\u0011\\I-v&\u0012\u0017X)~ \u0017M\u0015$g,WLO,{6WzS$c\u0010\rPW6";
        objectArray[11] = Void.TYPE;
        FancyChat.k[11] = "java/lang/Void";
        objectArray[12] = "\"\u001fZ:\u000bN>\u0005Xf\u0011Z.\u0006\u0013w\u0015R(\u0003I:\u0018K$CH}WL$\u0003Y{\u000e\u0015\u001a\u0004Sp\u0016L\u000e\u0002S`\u001cU9%\\z\u001dW(\u001f\u007fu\n^";
        objectArray[13] = "\n\u001b";
        objectArray[14] = "tOs\u00040k\u0001ox\u000b!$|wk\f(m\u0014";
        objectArray[15] = "3U\\&\"j/O^z8~?L\u0015k<v9IO&9r,K\u0015\u04f0";
        objectArray[16] = "Z\u001f8 ez/?3/t5R' (}|:";
        objectArray[17] = "\u0012\u007fV\tua\u000eeTUou\u001ef\u001fDhf\u0018#BBs`\u0014cV\tTq\tyXI`";
        objectArray[18] = "\u0010Z-5\u001e<\u001bU<z\u007f2\u0010^8 ";
        objectArray[19] = "T\u0003Pj-\u001eH\u0019R67\nX\u001a\u0019'3\u0002^\u001fCj\u0400";
        objectArray[20] = "X9FPYKS6W\u001f4OS*QR\u0003B@";
        objectArray[21] = Character.TYPE;
        FancyChat.k[21] = "java/lang/Character";
        objectArray[22] = "\"o|\u0017_dWOw\u0018N+*Wd\u001fGbB";
        objectArray[23] = "x{9\u00156[\r[2\u001a'\u0014pC!\u001d.]\u0018";
        objectArray[24] = "eRdxNE\u0010row_\nmj|pVC\u0005";
        objectArray[25] = "5D]C;s@dVL*<=|EK#uU";
        objectArray[26] = ",C=-Q\u0005Yc6\"@J${%%I\u0003L";
        objectArray[27] = "\u001a\u0002(Sp(o\"#\\ag\u0012:0[h.z";
        objectArray[28] = "6H*mG\u000eCh!bVA>p2e_\bV";
        objectArray[29] = "Y\u0005\u001dr%\u0012,%\u0016}4]Q=\u0005z=\u00149";
        objectArray[30] = "R\\\u0017E\u001f.'|\u001cJ\u000eaZd\u000fM\u0007(2";
        objectArray[31] = "`\u0017\u0012\u000f%b\u00157\u0019\u00004-h/\n\u0007=d\u0000";
        objectArray[32] = "\u001dN:m7qhn1b&>\u0015v\"e/w}";
        objectArray[33] = "`\u0014}qo\u000e\u00154v~~Ah,eyw\b\u0000";
        objectArray[34] = "s{\u001bEV+\u0006[\u0010JGd{C\u0003MN-\u0013";
        objectArray[35] = ";$\u001f?$\u0001N\u0004\u001405N3\u001c\u00077<\u0007[";
        objectArray[36] = "U;2\u0012t?I!0Nn+Y\"{_j#_'!\u0012g:Sg0Jc$N:{_j#_'!\u0012e\"[={yp/T=\u0016Tg>w,&Og-_";
        objectArray[37] = "BX\u001cxy\u00187x\u0017whWJ`\u0004pa\u001e\"";
        objectArray[38] = "\u0004\u0002dYFWq\"oVW\u0018\f:|Q^Qd";
        objectArray[39] = "CYw\u000f<W6y|\u0000-\u0018Kao\u0007$Q#";
        objectArray[40] = "~>\fM\u0019-\u000b\u001e\u0007B\bbv\u0006\u0014E\u0001+\u001e";
        objectArray[41] = "2U";
        objectArray[42] = "g~ Z\u0010 \u0012^+U\u0001ooF8R\b&\u0007";
        objectArray[43] = Boolean.TYPE;
        FancyChat.k[43] = "java/lang/Boolean";
        objectArray[44] = "D\tT\u0011\u0013pX\u0013VM\tdH\u0010\u001d\\\rlN\u0015G\u0011\bh[\u0017\u001d\u0158";
        objectArray[45] = "\u0001\u000f`Vc\u0004t/kYrK\t7x^{\u0002a";
        objectArray[46] = "c6c&\u0004\u000e\u0016\u0016h)\u0015Ak\u000e{.\u001c\b\u0003";
        objectArray[47] = "yUVq>\u0001\fu]~/NqmNy&\u0007\u0019";
        objectArray[48] = "]E@\u0013O\b(eK\u001c^GU}X\u001bW\u000e=";
        objectArray[49] = "C)";
        objectArray[50] = "K5,6g<>\u0015'9vsC\r4>\u007f:+";
        objectArray[51] = "\nKZg}\u0018\u007fkQhlW\u0002sBoe\u001ej";
        objectArray[52] = "I;8\u0002\u001cjB4)MqnB(\u001d\u0006CsF4-\u0006";
        objectArray[53] = "\u0016n%lJ1cN.c[~\u001eV=dR7v";
        objectArray[54] = "E)DU_k0\tOZN$M\u0011\\]Gm%";
        objectArray[55] = "vI\u0016$7\u001f\u0003i\u001d+&P~q\u000e,/\u0019\u0016";
        objectArray[56] = "q$\u001eiP{\u0004\u0004\u0015fA4y\u001c\u0006aH}\u0011";
        objectArray[57] = "TV-\u0017:(!v&\u0018+g\\n5\u001f\".4";
        objectArray[58] = "e4'pU]\u0010\u0014,\u007fD\u0012m\f?xM[\u0005";
        objectArray[59] = "Wtb@tY\"TiOe\u0016_LzHl_7";
        objectArray[60] = "#!`\u0019re(.qV\u000f};)x\u001f\u001e| ,r\u001d.";
        objectArray[61] = "v'\u001eR]X\u0003\u0007\u0015]L\u0017~\u001f\u0006ZE^\u0016";
        objectArray[62] = "Nsm\u0005\u0016U;Sf\n\u0007\u001aFKu\r\u000eS.";
        objectArray[63] = "UjA}~$ JJrok]RYuf\"5";
        objectArray[64] = "P3]g\u000eF%\u0013Vh\u001f\tX\u000bEo\u0016@0";
        objectArray[65] = "\u001b\u0014[p\u0010>\u0007\u000eY,\n*\u0017\r\u0012=\r9\u0011HO;\u0016?\u001d\b[p'%\u0001\u000bo;\u0016?\u001d\b[";
        objectArray[66] = "\u0013wA\\>\u000b\r\u007f[\u0013B\u001f\u0017rXP";
        objectArray[67] = "6|h^;R*fj\u0002!F:e!\u0013%N<`{^(W0 i\u0015(S,|j^$H={c\u0015gj6jz\u001c,d8zj\u0017&U ";
        objectArray[68] = "PK\ts\u0005bLQ\u000b/\u001fv\\R@>\u001b~ZW\u001as\u0016gV\u0017\b8\u0016cJK\u000bs\u001ax[L\u00028YZP]\u001b1\u0012";
        objectArray[69] = "{\u001d=IZgR$!SX;H01P\u0013*O#7\u0015N,T%;UZgs4&OT'Gj";
        objectArray[70] = "9\u001dI\u007f+4a@Y\"\u0012\u0175\u0003A\t\u007f~\u007fs\nBsq#";
        objectArray[71] = "\u0010m-jV\u0012\u0014q\"k9\u001a\u0014\u007f\u0017zT\u001b\u0018sO:\u0001\u0011\u00009>xV\u0005B\u0003";
        objectArray[72] = "*wHe?zr*X8\u0006\u0518\u0010+\bej1``Ciem";
        objectArray[73] = "h7jP\u0016l\u007f#5Vtso;\bX\u0010aoG:\bKn=7i@\u0006#\u0002";
        objectArray[74] = "]l(;A?Z;t: \u00f51l\u007fiJnVhcfK\u0001";
        objectArray[75] = "37\tI*\u0017 2\u0011_PQ9\u0019\u0004N=W\u00154\u0018\\P@ 8Z\n4\u0010e6\\1=S;dXUm\u00165bc";
        objectArray[76] = "\u0006\f@DqtD[T\u0006Kn[ROT7\u0005\u0006\f@DqtD[T\u0006K?\u0004P]\u0007:}SD\u001f=";
        objectArray[77] = "L\u001e{1pn\u0014CklI\u039fvB;1%%\u0006\tp=*y";
        objectArray[78] = "\u000b\u0019\u0014+]\u0016SD\u0004vd\u02751ET+\b]A\u000e\u001f'\u0007\u0001";
        objectArray[79] = "^$\f\u001fnf\u0006y\u001cBW\u01d8dxL\u001f;-\u00143\u0007\u00134q";
        objectArray[80] = "m!d;\u000bB5|tf2\u03c1W}$;^\t'6o7QU";
        objectArray[81] = ":AiQQ_b\u001cy\fh\u01f9\u0000\u001d)Q\u0004\u0014pVb]\u000bH";
        objectArray[82] = "g^w\u001aN\u0015t[o\f4Smie\u001aYUA]f\u000f4BtQ$YP\u00121_\"bYQo\r&\u0006\t\u0014a\u000b\u001d";
        objectArray[83] = ")\u000b3<qi>\u001fl:\u0013\u01fdC\u000671m|sKi2}\u0019sKp>jp$\t7`\u0013";
        objectArray[84] = "`\u0015I@#G8HY\u001d\u001a\u03a0ZI\t@v\f*\u0002BLyP";
        objectArray[85] = "\\W2~\u0000S\u0004\n\"#9\u0517f\u000br~U\u0018\u0016@9rZD";
        objectArray[86] = "-/viRhurf4k\u02d1\u0017s6i\u0007#g8}e\b\u007f";
        objectArray[87] = "p$ob8J=4z0\u0006\u0006@p&j\u007f\u001012q~=*zrzw<[8%n5\u0006";
        objectArray[88] = "-\u0003y\u00146@u^iI\u000f\u0458\u0017_9\u0014c\u000bg\u0014r\u0018lW";
        objectArray[89] = "Jv\u0016&'\u0007\u0012+\u0006{\u001e\u0102p*V&rL\u0000a\u001d*}\u0010";
        objectArray[90] = "\u001bsOKi{\fg\u0010M\u000b\u050aq~KFunA3\u0015Ee\u000b";
        objectArray[91] = "XG\u001eb\u0017O\u0000\u001a\u000e?.\u0167b\u001b^bB\u0004\u0012P\u0015nMX";
        objectArray[92] = "W\u0004n\u0007\u001f{W\niNI\u0019%-Y*# \u0007\u0013aJA \t\u0014(\u001c";
        objectArray[93] = "\u0016\fkVu^NQ{\u000bL\u055c,P+V \u0015\\\u001b`Z/I";
        objectArray[94] = "!7\u0010\u001dlyyj\u0000@U\u0505\u001bkP\u001d92k \u001b\u00116n";
        objectArray[95] = "5K\u0013rt\u001em\u0016\u0003/M\u0135\u000f\u0017Sr!U\u007f\\\u0018~.\t";
        objectArray[96] = "\\)MuO}\u000e-Mx1$gs\u0012xH\u007f\u00161El\nE";
        objectArray[97] = "zR-W};\"\u000f=\nD\u019c@\reQ=q1O2E\u007fKz\u000f9L~:8X-\u000eD";
        objectArray[98] = ",z\u007fxn\u001c:/ r\u000b\u001e9=Ydp\u001e=.q\t1]08&xs\n$z\u001c9;\u001a78uny]iA";
        objectArray[99] = " \t\u00057Y\u0002\"\fN3$&\u001d%>\n$\u001d8\u001c\u000b4F\u001f=W\u000f";
        objectArray[100] = "{Y~\u0019;$9\u000ej[\u0001)&%}\u001fl/\n\ba\r\u0001oy\u0005cZp-.\u0011!`";
        objectArray[101] = "eZE>Zu=\u0007UccN_\u0006\u0005>\u000f>/MN2\u0000b";
        objectArray[102] = "iBs\u001e!H1\u001fcC\u0018\u042bS\u001e3\u001et\u0003#Ux\u0012{_";
        objectArray[103] = "-\u0005\\ym_uXL$TJ\u0017Y\u001cy8\u0014g\u0012Wu7H";
        objectArray[104] = "{\u0017B}#;#JR \u001a\u042eAK\u0002}vp1\u0000Iqy,";
        objectArray[105] = "Kx]b_P\t/I e]\u0016\u000bYr\u001fh\u000b:PjeP\u0013}Wi\u0000YO\u007f\\\u001b";
        objectArray[106] = "J%Q\u0001'\u001e\brEC\u001d\u000b\u001d{Z\u0004}oI\"K\u001a`\u0016\r#\u0004\u0002\u001d";
        objectArray[107] = "C5\u001a]\u0014\u0000\u001bh\n\u0000-\u0380yiZ]AK\t\"\u0011QN\u0017";
        objectArray[108] = "B\u0019\u0006\u000f>T\u0000N\u0012M\u0004^\u0004H\u0018\n\u007fz\u0019]\u0002v>\u001d\u001cXX\u0007|J\b\u001ab\u000b<I\u0006DRFbJ\u0016!";
        objectArray[109] = "Mj;rO]J=gs.\u03ab!ok{\u001e\u0002\u001fh<'\u001f";
        objectArray[110] = "rag*M\u0003pd,.0\u0006uhv2Y\u0005\u000f=(*R\u001cvy)eJa";
        objectArray[111] = "R 1jS(A%)|)nX\u0011'hHtPJ6lL+\u0004.f)B-?pcvP(N24b\u0012\u0012";
        objectArray[112] = "8\u0018Qaq!`EA<H\u03ec\u0002D\u0011a$jr\u000fZm+6";
        objectArray[113] = "8k3Z\"XcasWK\nn'KQ0\u001ej4c<q]g\"4M3\ns`\u000e";
        objectArray[114] = "xY\u0000^\n\u000f/FUb\u0015P\u0012^F\u0003\u000fXI\u001b\u0003\u001c\u000bJ0_\u0002S\u00137s\u001aX\u001bSF1MLYi";
        objectArray[115] = "B~})\u0018K\u001a#mt!\u039dx\"=)M\u0000\biv%B\\";
        objectArray[116] = ":q'\u0007U\fb,7Zl\u015a\u0000-g\u0007\u0000Gpf,\u000b\u000f\u001b";
        objectArray[117] = ">\u001dDN)Rf@T\u0013\u0010\u0552\u0004A\u0004N|\u0019t\nOBsE";
        objectArray[118] = "R<\u0015Y\fXA9\rOv\u001eX\u001d\u001fH\f\u0019?o@_\u0014\u001fF+A\u0010\fbN4BO\u0004\u0007Gh@Dv";
        objectArray[119] = "v(/\u001eFB-f!J\u0018r t><C\t7}+\u0001|\u001b+d/p\u0018J+`x\u0001Z\u001d?\"B";
        objectArray[120] = "]pp\u0001\bwY`\u007f\rek\u0000`w\u0011\u0019\u0007P>y\u000f\n>\u001f4fVe6Pl\u007f\u0005\\yZs&j";
        objectArray[121] = "%L(\bt\u001c}\u00118UM\u0224\u001f\u0010h\b!Wo[#\u0004.\u000b";
        objectArray[122] = "Y$<U \u0014\u0001y,\b\u0019\u0446cx|Uu_\u001337Yz\u0003";
        objectArray[123] = "lZ#]\u0003c.\r7\u001f9h;\u001a#MR\u007fV[\u007fJA*n\u0000}\\PhV[\u007fJA*n\u0000}\\PhVX\u007f@@('\u001a(T\u0002\u0012";
        objectArray[124] = "qh|1P\u0005)5lli\u04ebK4<1\u0005N;\u007fw=\n\u0012";
        objectArray[125] = "Mu}xfY\u0015(m%_\u053aw)=x3\u0012\u0007bvt<N";
        objectArray[126] = "(pY\np<s|\u0014ShMkw\u0006\u000ev1|`2\u0002q1p|\u0006\u0014\rt{k\f\u000b6u,e\u0010R\r}!e\n\u0016d*c\"To";
        objectArray[127] = "V0Mb#k\u000em]?\u001a\u0535ll\rbv \u001c'Fny|";
        objectArray[128] = "\u0018_<MG;\u000e\ncG\"-\r\u0018\u001aQY9\t\u000b2<\u0018z\u0004\u001deMZ-\u0010__";
        objectArray[129] = "\f~[;y\u0004T#Kf@\u03e96\"\u001b;,OFiP7#\u0013";
        objectArray[130] = "WxXo/?\u0015/L-\u0015!\u0000<vgi#\u0016@\r'v+\u0002yB-irm";
        objectArray[131] = "juS\u001e\u0003u2(CC:\u026dP)\u0013\u001eV> bX\u0012Yb";
        objectArray[132] = "\u001di$}EkE44 |r'7d\"\u001ar\u001alnb\u0017\u001b\u001c<iy\u0015&G6)t|";
        objectArray[133] = "\fi3\u0005=LT4#X\u0004\u010e65s\u0005h\u0007F~8\tg[";
        objectArray[134] = "B;R3R\u0016\u001afBnk\u0261xg\u00123\u0007]\b,Y?\b\u0001";
        objectArray[135] = ".B\fG\b++\u000e\u0016N\u001aRk\u00181^\u00023q\u0010j\u0018@6nE\u001bZ\u0017\",\u007f";
        objectArray[136] = "lx,$C=4%<yz\u013dV$l$\u0016v&o'(\u0019*";
        objectArray[137] = "_\f\u0004>\u001cz\u0007Q\u0014c%\u0527ePD>I1\u0015\u001b\u000f2Fm";
        objectArray[138] = "<7\f^_8dj\u001c\u0003f\u0463\u0006kL^\nsv \u0007R\u0005/";
        objectArray[139] = "ZZ0L\u001f~\u0018\u0016h\u001d|(f\u001chD\u0005>\u0017^?PG\u0004\\\u001e4YFu\u001eI \u001b|";
        objectArray[140] = "\bl-)j)P1=tS\u055720m)?bB{&%0>";
        objectArray[141] = "*7Xq/i92@gU2<\u0000Jq8)\f4IdU>98\u000b21n|6\r\t(k+#W9e5(32";
        objectArray[142] = "LdR82Y\u00149Be\u000b\u01b4v8\u00137eMFc]91\u0013";
        objectArray[143] = "0N0Fk,5\u0002*OyU`\u000b.N}9\tInGbox\u000b9S U0N0Fk,5\u0002*OyU";
        objectArray[144] = "\u0017Q8J\u00167\u0013A7F{(FR\u0013G\u0000;BH9L{}\u0013J+\u001b\n?D^i!G8AE?QC(NIR";
        objectArray[145] = "|\u00195J\"P>N!\b\u0018J!G-ZyG=!h\u000bvY~\u00193\t`H<!,\u000bt_#\u0011aUwOF";
        objectArray[146] = "\t^v5D\u0017\f\u0012l<VnJ\u000en=N\u0015]c)mR\u000b@\u001a,!H\u0002Rc";
        objectArray[147] = "\u001az~{lZ\u001f6dr~#J?`szO#*f{%\u0018Gz#u##\u001az~{lZ\u001f6dr~#";
        objectArray[148] = "HswXVsN6'Y*k\r)-T*)O,2\u0012[k\u00188p(\u001a#\b+2AMaOuK";
        Object[] objectArray2 = objectArray;
        objectArray[149] = "k`d\u0019\u0012l4l`\u0019\u0000V4d,_>0.\te\u001c\u00014/p!\u001dN,R0c]\u001d++tb\u0012\u0005V";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = FancyChat.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                FancyChat.j[n] = clazz = Class.forName(k[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field o(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field p(Class clazz, String string, Class clazz2) {
        Field field = FancyChat.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = FancyChat.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = FancyChat.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = FancyChat.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FancyChat.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FancyChat.o(clazz3, string2, clazz2)) != null) {
                    FancyChat.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FancyChat.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FancyChat.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FancyChat.D(1323725762189779L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method o(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method p(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = FancyChat.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = FancyChat.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = FancyChat.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = k[n];
                int n3 = string2.indexOf(8);
                clazz3 = FancyChat.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FancyChat.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FancyChat.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        FancyChat.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FancyChat.D(1323725762189779L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FancyChat.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FancyChat.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FancyChat.D(1323725762189779L, 0L);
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

    private static MethodHandle h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f4' || c == 'J' || c == '\u00d4' || c == 'M') {
                field = FancyChat.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f4' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'J' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = FancyChat.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = FancyChat.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/FancyChat" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(FancyChat.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(FancyChat.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(FancyChat.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

