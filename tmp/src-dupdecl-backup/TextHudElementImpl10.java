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
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.impl.ListHudElementImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$250;
import org.rusherhack.client.impl.Rusherhack$297;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class TextHudElementImpl10
extends TextHudElement {
    private final StringSetting invoke56;
    private final EnumSetting<Rusherhack$297> string36;
    private final BooleanSetting field477;
    private final EnumSetting<Rusherhack$250> field312;
    private final BooleanSetting field446;
    private static final long e;
    private static final String[] f;
    private static final String[] o;
    private static final Map p;
    private static final long[] q;
    private static final Long[] u;
    private static final Map v;
    private static final Object[] I;
    private static final String[] J;

    public TextHudElementImpl10() {
        super("Time");
        long l = e ^ 0x476F3413411L;
        long unused0 = 0x1A1E079D83D218DDL ^ l;
        TextHudElementImpl10 c_7F2B97 = this;
        long unused1 = 0x6E4BE7C208B662B1L ^ l;
        this.string36 = new EnumSetting<Rusherhack$297>("Mode", Rusherhack$297.REAL_LIFE);
        TextHudElementImpl10 c_7F2B972 = this;
        long unused2 = 0x41895C7B74B14900L ^ l;
        c_7F2B97.field312 = new EnumSetting<Rusherhack$250>("Format", Rusherhack$250.TWELVE);
        TextHudElementImpl10 c_7F2B973 = this;
        long unused3 = 0x7900AF51DA510999L ^ l;
        long unused4 = 0x1D8C439ECD41721L ^ l;
        this.invoke56 = new StringSetting("Custom", "'u\"\"u<<o.").setNameVisible((2 & 5) != 0).setVisibility(() -> {
            long l = e ^ 0x32AD7235604BL;
            return ((Rusherhack$250)((Object)((Object)this.field312.getValue()))).equals((Object)Rusherhack$250.CUSTOM);
        });
        TextHudElementImpl10 c_7F2B974 = this;
        long unused5 = 0x5698ECC84AF3F7B6L ^ l;
        this.field477 = new BooleanSetting("Seconds", (4 ^ 5) != 0).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    long l = e ^ 0x314A1BBA5C9BL;
                    String[] stringArray = ListHudElementImpl.field419();
                    try {
                        try {
                            bl = ((Rusherhack$250)((Object)((Object)this.field312.getValue()))).equals((Object)Rusherhack$250.CUSTOM);
                            if (stringArray != null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (MatchException matchException) {
                            throw TextHudElementImpl10.a(matchException);
                        }
                        return (2 ^ 3) != 0;
                    }
                    catch (MatchException matchException) {
                        throw TextHudElementImpl10.a(matchException);
                    }
                }
                bl = false;
            }
            return bl;
        });
        TextHudElementImpl10 c_7F2B975 = this;
        long unused6 = 0x62A903615250C0EEL ^ l;
        this.field446 = new BooleanSetting("AM/PM", 3 >> 1).setVisibility(() -> {
            boolean bl;
            block10: {
                block11: {
                    long l = e ^ 0x62E887F4E6B1L;
                    String[] stringArray = ListHudElementImpl.field419();
                    try {
                        try {
                            try {
                                try {
                                    bl = ((Rusherhack$250)((Object)((Object)this.field312.getValue()))).equals((Object)Rusherhack$250.CUSTOM);
                                    if (stringArray != null) break block10;
                                    if (!bl) {
                                    }
                                    break block11;
                                }
                                catch (MatchException matchException) {
                                    throw TextHudElementImpl10.a(matchException);
                                }
                                bl = ((Rusherhack$250)((Object)((Object)this.field312.getValue()))).equals((Object)Rusherhack$250.TWELVE);
                                if (stringArray != null) break block10;
                            }
                            catch (MatchException matchException) {
                                throw TextHudElementImpl10.a(matchException);
                            }
                            if (bl) {
                            }
                            break block11;
                        }
                        catch (MatchException matchException) {
                            throw TextHudElementImpl10.a(matchException);
                        }
                        return (4 ^ 5) != 0;
                    }
                    catch (MatchException matchException) {
                        throw TextHudElementImpl10.a(matchException);
                    }
                }
                bl = false;
            }
            return bl;
        });
        TextHudElementImpl10 c_7F2B976 = this;
        long unused7 = 0x7E5C48237BD2B9C9L ^ l;
        c_7F2B976.setDescription(ItemReference.$("Shows the time; in-game or IRL"));
        Setting[] settingArray = new Setting[5];
        settingArray[2 & 5] = this.string36;
        settingArray[3 >> 1] = this.field312;
        settingArray[2] = this.invoke56;
        settingArray[3] = this.field477;
        settingArray[4] = this.field446;
        TextHudElementImpl10.q("\u00e7", (Object)c_7F2B976, (Object)settingArray, (long)-4836332721119210583L, (long)l);
    }

    /*
     * Exception decompiling
     */
    @Override
    public String getText() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 10[SWITCH]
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

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static MatchException a(MatchException matchException) {
        return matchException;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x31AF;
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
                throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl10", exception);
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
            TextHudElementImpl10.o[n2] = TextHudElementImpl10.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TextHudElementImpl10.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl10" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long e(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3513;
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
                throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl10", exception);
            }
            long l4 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[2] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            TextHudElementImpl10.u[n2] = l4;
        }
        return u[n2];
    }

    private static long e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = TextHudElementImpl10.e(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl10" + " : " + string + " : " + methodType.toString(), exception);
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
        Object object = I[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 19;
            case 1 -> 55;
            case 2 -> 13;
            case 3 -> 28;
            case 4 -> 47;
            case 5 -> 24;
            case 6 -> 21;
            case 7 -> 33;
            case 8 -> 26;
            case 9 -> 43;
            case 10 -> 58;
            case 11 -> 51;
            case 12 -> 63;
            case 13 -> 3;
            case 14 -> 17;
            case 15 -> 11;
            case 16 -> 52;
            case 17 -> 0;
            case 18 -> 54;
            case 19 -> 56;
            case 20 -> 50;
            case 21 -> 35;
            case 22 -> 60;
            case 23 -> 18;
            case 24 -> 2;
            case 25 -> 25;
            case 26 -> 6;
            case 27 -> 57;
            case 28 -> 1;
            case 29 -> 34;
            case 30 -> 53;
            case 31 -> 49;
            case 32 -> 9;
            case 33 -> 36;
            case 34 -> 10;
            case 35 -> 61;
            case 36 -> 16;
            case 37 -> 45;
            case 38 -> 41;
            case 39 -> 32;
            case 40 -> 37;
            case 41 -> 7;
            case 42 -> 15;
            case 43 -> 22;
            case 44 -> 40;
            case 45 -> 12;
            case 46 -> 14;
            case 47 -> 48;
            case 48 -> 27;
            case 49 -> 46;
            case 50 -> 44;
            case 51 -> 38;
            case 52 -> 20;
            case 53 -> 42;
            case 54 -> 31;
            case 55 -> 30;
            case 56 -> 23;
            case 57 -> 29;
            case 58 -> 59;
            case 59 -> 5;
            case 60 -> 39;
            case 61 -> 62;
            case 62 -> 4;
            default -> 8;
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
        TextHudElementImpl10.J[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = I;
        I[0] = "\u0014\u001dA\\Vq\b\u0007C\u0000Le\u0018\u0004\b\u0011Hm\u001e\u0001R\\Mi\u000b\u0003\b\u04c0";
        objectArray[1] = "\u0012\u0015\u00112^b\u000e\u000f\u0013nDv\u001e\fX\u007f@~\u0018\t\u00022Ez\r\u000bX[";
        objectArray[2] = "\u0012>{6Fb\u000e$yj\\v\u001e'2{[e\u0018bo}@c\u0014\"{6qy\b!O}@c\u0014\"{";
        objectArray[3] = "\u001fDH5z@\u0014KYz\u0016C\u001aI[5:";
        objectArray[4] = Boolean.TYPE;
        TextHudElementImpl10.J[4] = "java/lang/Boolean";
        objectArray[5] = "\u0006@\u0019bI\u000b\u001aZ\u001b>S\u001f\nYP/T\f\f\u001c\r)O\n\u0000\\\u0019bh\n\u001b[\u0010+h\u001b\u001dF\u0017\"\\";
        objectArray[6] = "\u0015\u00153\ni\u001e\t\u000f1Vs\n\u0019\fzGw\u0002\u001f\t \nr\u0006\n\u000bz\u0529";
        objectArray[7] = "F\u0000#\u0006\u0004\u0006Z\u001a!Z\u001e\u0012J\u0019jK\u001a\u001aL\u001c0\u0006\u0017\u0003@\\\"M\u0017\u0007\\\u0000!\u0006\u001e\u0006M\\\f]\u00126E\u0017)M\u0018\u0007";
        objectArray[8] = "\u001aL\u0010\\0\u007f\u0011C\u0001\u0013Mg\u0002D\bZ";
        objectArray[9] = Void.TYPE;
        TextHudElementImpl10.J[9] = "java/lang/Void";
        objectArray[10] = "X0~a\u0012UD*|=\bAT)7,\u000fRRlj*\u0014T^,~a\"OX.|.\u000esR6m&\u000eG";
        objectArray[11] = "KFf\u001c0\u001dUN|Sx\u001dODd\u0014q\u0006\u000fe\u007f\u0012r\r@IC\bn\u0018MNu\u000f";
        objectArray[12] = "\u001ep~\u001b:\u001d\u0002j|G \t\u0012i7V$\u0001\u0014lm\u001b)\u0018\u0018,\u007fP)\u001c\u0004p|\u001b+\u0007\u001cox[,F\u0010p~\u001b\u0001\u001c\u0014oKP.\r\u0003gwV-";
        objectArray[13] = "xD\tj=Ld^\u000b6'Xt]@' Kr\u0018\b!.MbD\u000bj\u0006\u007frW\u001a1=\\TY\u0000\"&^bD\u000f&#\\";
        objectArray[14] = "5\u0017KZ5(\u001c.W@7t\u0006:GC|e\u0001)A\u0006!c\u001a/MF5(=>P\\;h\t`";
        objectArray[15] = "\u001d8x\u0011\u0017G\u0001\"zM\rS\u0011!1\\\n@\u0017d|P\b_\u0013${\u0011\u0004@\u0015?rZ\u000bF\\\u0019kM\f\\\u0015\t~O\u0011G\u0000/";
        objectArray[16] = "\u0016K}<:A\nQ\u007f` U\u001aR4q'F\u001c\u0017iw<@\u0010W}<\u001bQ\rMs|/";
        objectArray[17] = "6\u001f\fw20=\u0010\u001d8S>6\u001b\u0019b";
        objectArray[18] = "\u0016\u0010.YY]\n\n,\u0005CI\u001a\tg\u0014GA\u001c\f=YBE\t\u000eg\u04a9";
        objectArray[19] = "v\u001e:r\u0005e\u0003>1}\u0014*~&\"z\u001dc\u0016";
        objectArray[20] = "\u001cD'WQa\u0017K6\u00182l\u0002F9s\u0007n\u0013U%_\u0010c";
        objectArray[21] = "Yt\u0012\u001blMZx\u0001T\u000eVPt\b.+TV";
        objectArray[22] = Long.TYPE;
        TextHudElementImpl10.J[22] = "java/lang/Long";
        objectArray[23] = "(O|0?\u0004(Okl3\u000b2\u0004kr3\u001e5u>-j";
        objectArray[24] = "}\u0017+o\u000f#~\u001b8 G8e\u001b<z\u000f\u0013v\u00028ZH:r02|L6c\u00028|";
        objectArray[25] = Integer.TYPE;
        TextHudElementImpl10.J[25] = "java/lang/Integer";
        objectArray[26] = "@\u007fy\"\\f@\u007fn~PiZ4n`P|]E>=\u0001";
        objectArray[27] = "G}k;zJ[gig`^Kd\"vdVMax;iOA!Kyg]Ic\u007f";
        objectArray[28] = "\u0016\u001f\u000eF#z\n\u0005\f\u001a9n\u001a\u0006G\u000b>}\u001cC\u001c\u001c8c\nC$\t%g,\u0019\u0000\u0004\"";
        objectArray[29] = "9\u007fqT\u001d\br?j\u001a\"\u01dd\u0000zhY\u0019C1\"}N\u001c";
        objectArray[30] = "\rn\rue]\u0018bA<TS\n/b'0A\nSV?;U\u0017j\u0005t>Mg";
        objectArray[31] = "sS](\u0010j?\u00144/\t*$\nOB\u001a&\"\u0007D{Im'\u001f4yK(}\u0015^>\u0013k!n";
        objectArray[32] = "fQ?\u0001>N*\u0016V\f$\u001f9\n?\u000f^\u0013#Uo\u0006c\u0001<\u001clk";
        objectArray[33] = ")`W\u001b$\fru\b\u0004\\[)iR\u001a\u000b\fv4\tv3\u00045mZ\ngW4;";
        objectArray[34] = "b\u0003/\u001bjV)C4UU\u047f[\u0000r\u000b7]+](Yd";
        objectArray[35] = "y=e.;Yq!r,\u0002Ds=\u0015;}Rl{n3aEnB";
        objectArray[36] = "\u001aBLQ\u0003n\u001aEO\u0018bgLCi\u000b\u0019}K^S\u000b\u001em!\u000f\fQ\u0006#\u0019SV\u0017\b\u001c\u001aBLQ\u0003n\u001aEO\u0018b";
        objectArray[37] = "f8w\u0010@\u0011%9iF=\n;9jBT\u0006\u00027jRP`geq\u001fF\n =2C=";
        objectArray[38] = "D4\u0005FNI\u0019nW\u0015>B\u0016v4EEX\u0011k\u000eEBH{:Q\u001fZ\u0006Cf\u000bYT9D4\u0005FNI\u0019nW\u0015>";
        objectArray[39] = "/+LO/[%1BPHQs%@Z4Fd\u0011L]4Jx%Z!!\u0015t8^P8Uyw!\u001f+PwvEEr[\u007fJ";
        objectArray[40] = "muzFj\bxqfZ\u0014E\u00041a^~Q>gb\u0001mi9ngP,Som8C\u0014";
        objectArray[41] = "w>\u0019ZW\u001d<~\u0002\u0014h\u02f8N;\u0000WSV\u007fc\u0015@V";
        objectArray[42] = "l\u001c\u000f=\u0018e'\\\u0014s'wUL\u001e8XxjYS2C\u001e9R\u0016=A!,\u001f\u001c&'";
        objectArray[43] = "I8\t*\u0006o\u0019,HcemH\u001a\u0011m\u0019g\\$x,\u0007nLzBz\u00041_B\u0017k\u00141E'G\u007fUx&";
        objectArray[44] = "\"\u000e_|W.nI6Jh^Xm{\u0016\t.uYV+Ei";
        objectArray[45] = "6SV)\ba>OA+1}5jO7V]5`O 1t=G])\u000bj2U^Q\\e+T\u001f*Ty<V&";
        objectArray[46] = "\u0015dVrg?VeH$\u001a0FfR ] /9\u00142*5E~LqvN\u0015dVrg?VeH$\u001a";
        objectArray[47] = "\b}W\r!X\bzTD@Q^|j_%GmaWW*N^\u0000\u0017\r?\u001aHjPU|F3;QM{KA;VN2*";
        objectArray[48] = "(XsIA\u0015,\\c\b>qY\u007fYozjZ{\u001d\u0004PEeI#\u0000TU$";
        objectArray[49] = "\u0001{I\u001bY4U(HM5-\u00036T\u0015Y\u001f^w\u000fH5&\b!O\n\u000f8\u00073Lr";
        objectArray[50] = "\u0019\u0010}Eot\u001b\u001byW\u0006~I\u0007[Q}n^\u001ao@gbB{*^bo\u001cA|]=|$EtGo9@\u001f-Lg\u0005";
        objectArray[51] = "2(b.\u0003O:4u,:Z8-w?F40-cmYQ`9\"$:\t=3xn\u0000_>lkV";
        objectArray[52] = ".%7U\u0004Yee,\u001b;\u040f\u0017&jEYRg{0\u0017\n";
        objectArray[53] = "!+~l3UspoaA\u0007\u0011ssi+\u0013+%p68+,,ugy\u0011z/*tA";
        objectArray[54] = ";`KS\u0011o,i\u001fJt\u03f3P}GWL}*zPC\u0010\f";
        objectArray[55] = "\u0013|i\t\u0005$X<rG:\u0236*{w\r\u0001>X{p\u000eH";
        objectArray[56] = "\u001dPr<T\t\u001eT= ?Q\u0014i#(^Y\u0007Px=\u0001F";
        objectArray[57] = "N\u0005|MV0\u0002B\u0015lkV,\u007fP'\b0\u0019Ru\u001aDw";
        Object[] objectArray2 = objectArray;
        objectArray[58] = "9<\u0010{\u0002=;?\u0019yzl?3\u00049zi=1\u001a9@w2#\u0019A\u0014a0!\u0019{\nn\"\"a/\u001cl \"[1\u0013~#Z\u000f'\u0011|#`\u0011(\u0003\u007f[";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TextHudElementImpl10.S(l, l2);
            object = I[n];
            try {
                if (!(object instanceof String)) break block2;
                TextHudElementImpl10.I[n] = clazz = Class.forName(J[n]);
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
        Field field = TextHudElementImpl10.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TextHudElementImpl10.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = TextHudElementImpl10.S(l, l2);
        Object object = I[n];
        if (object instanceof String) {
            String string = J[n];
            int n2 = string.indexOf(8);
            Class clazz = TextHudElementImpl10.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextHudElementImpl10.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextHudElementImpl10.w(clazz3, string2, clazz2)) != null) {
                    TextHudElementImpl10.I[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextHudElementImpl10.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextHudElementImpl10.I[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextHudElementImpl10.T(1214354851768078L, 0L);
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
        Method method = TextHudElementImpl10.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TextHudElementImpl10.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = TextHudElementImpl10.S(l, l2);
        Object object = I[n];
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
                clazz3 = TextHudElementImpl10.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextHudElementImpl10.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextHudElementImpl10.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextHudElementImpl10.I[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextHudElementImpl10.T(1214354851768078L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextHudElementImpl10.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextHudElementImpl10.I[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextHudElementImpl10.T(1214354851768078L, 0L);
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
            if (c == '\u00ec' || c == '\u00cd' || c == 'O' || c == '\u00d2') {
                field = TextHudElementImpl10.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ec' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cd' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'O' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TextHudElementImpl10.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'g' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = TextHudElementImpl10.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite q(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl10" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TextHudElementImpl10.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TextHudElementImpl10.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(TextHudElementImpl10.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

