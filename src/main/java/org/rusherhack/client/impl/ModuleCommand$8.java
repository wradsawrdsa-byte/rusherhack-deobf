/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_1887;
import net.minecraft.class_3532;
import net.minecraft.class_5321;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.impl.Rusherhack$73;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.Rusherhack$123;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AutoTrader;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class ModuleCommand$8
extends ModuleCommand {
    public final /* synthetic */ AutoTrader field445;
    private static final long d;
    private static final String[] m;
    private static final String[] n;
    private static final Map o;
    private static final long[] p;
    private static final Integer[] q;
    private static final Map r;
    private static final Object[] A;
    private static final String[] B;

    public ModuleCommand$8(AutoTrader module_C1821F, IModule iFeature) {
        super((IModule)iFeature2);
        ModuleCommand$8 c_D24A03 = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = c_D24A03;
        ((ModuleCommand$8)iFeature).field445 = module_C1821F;
    }

    @CommandExecutor(subCommand={"trades list"})
    public String field347() {
        long l = d ^ 0x2C78DDE9B439L;
        ModuleCommand$8 c_D24A03 = iterator;
        long unused0 = 0x6C630CF0815F28CEL ^ l;
        StringJoiner stringJoiner = new StringJoiner("OZ" + String.valueOf(class_124.field_1060));
        stringJoiner.add("");
        Iterator iterator = c_D24A03.field445.field424.field273().iterator();
        Iterator iterator2 = iterator;
        while (true) {
            if (!iterator2.hasNext()) break;
            Rusherhack$73 c_6CC4C4 = (Rusherhack$73)iterator.next();
            long unused1 = 0x74D7EEEFBC3C4AE6L ^ l;
            stringJoiner.add(c_D24A03.field445.field424.field273().indexOf(c_6CC4C4) + ". " + c_6CC4C4.toString());
            iterator2 = iterator;
        }
        long unused2 = 0x5F2094810D859603L ^ l;
        Object[] objectArray = new Object[3];
        objectArray[3 ^ 3] = AutoTrader.field200.getDisplayName();
        objectArray[3 & 5] = c_D24A03.field445.field424.field273().size();
        objectArray[2] = stringJoiner;
        return ModuleCommand$8.k("\u00e8", "%s whitelist {%s}:%s", (Object)objectArray, (long)5399961296246662496L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    @CommandExecutor(subCommand={"trades remove", "trades rm", "trades del", "trades delete"})
    @CommandExecutor$Argument(value={"index"})
    public String field541(int var1_1) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    @CommandExecutor(subCommand={"trades clear"})
    public String field113() {
        long l = d ^ 0x55D20A36A315L;
        long unused0 = 0x6991EB3153126DA5L ^ l;
        this.field445.field424.field70();
        Object[] objectArray = new Object[4 ^ 5];
        objectArray[5 >> 3] = AutoTrader.field200.getDisplayName();
        return ModuleCommand$8.k("\u00e8", MathUtils.$("Cleared %s whitelist"), (Object)objectArray, (long)6763559580828758604L, (long)l);
    }

    @CommandExecutor(subCommand={"trades add"})
    @CommandExecutor$Argument(value={"firstToSell", "firstToSellMaxPrice", "secondToSell", "secondToSellMaxPrice", "toBuy", "toBuyEnchants"})
    public String string76(class_1792 class_17922, Optional<Integer> optional, Optional<class_1792> optional2, Optional<Integer> optional3, Optional<class_1792> optional4, Optional<EnchantReference> optional5) {
        Rusherhack$123 c_AE0E59;
        long l;
        block15: {
            ModuleCommand$8 c_D24A03;
            block16: {
                Object object;
                int n;
                Object2IntOpenHashMap object2IntOpenHashMap;
                block14: {
                    int n2;
                    Object object2;
                    block13: {
                        l = d ^ 0x43B25C7A0302L;
                        c_D24A03 = object;
                        object2IntOpenHashMap = new Object2IntOpenHashMap();
                        n = RusherhackImpl33.field192();
                        try {
                            try {
                                object2 = optional5;
                                if (n != 0) break block13;
                                if (((Optional)object2).isPresent()) {
                                }
                                break block14;
                            }
                            catch (class_151 class_1512) {
                                throw ModuleCommand$8.e(class_1512);
                            }
                            object2 = optional5.get();
                        }
                        catch (class_151 class_1513) {
                            throw ModuleCommand$8.e(class_1513);
                        }
                    }
                    object = (EnchantReference)object2;
                    int n3 = n2 = 3 >> 2;
                    try {
                        while (true) {
                            if (n3 < ((EnchantReference)object).enchantments().length) {
                                class_5321<class_1887> class_53212 = ((EnchantReference)object).enchantments()[n2];
                                int n4 = n2++;
                                object2IntOpenHashMap.put(class_53212, ((EnchantReference)object).levels()[n4]);
                                n3 = n2;
                                continue;
                            }
                            break;
                        }
                    }
                    catch (class_151 class_1514) {
                        throw ModuleCommand$8.e(class_1514);
                    }
                }
                object = new Rusherhack$73(class_17922, class_3532.method_15340(optional.orElse((int)64), 3 & 5, (int)64), optional2.orElse(class_1802.field_8162), class_3532.method_15340(optional3.orElse((int)64), 3 >> 1, (int)64), optional4.orElse(class_1802.field_8162), (Object2IntOpenHashMap<class_5321<class_1887>>)object2IntOpenHashMap, (int)32767);
                try {
                    try {
                        c_AE0E59 = c_D24A03.field445.field424;
                        if (n != 0) break block15;
                        if (!c_AE0E59.field273().contains(object)) break block16;
                    }
                    catch (class_151 class_1515) {
                        throw ModuleCommand$8.e(class_1515);
                    }
                    long unused0 = 0x4A87A166D51FBA79L ^ l;
                    return "This trade is already on the whitelist";
                }
                catch (class_151 class_1516) {
                    throw ModuleCommand$8.e(class_1516);
                }
            }
            c_AE0E59 = c_D24A03.field445.field424;
        }
        c_AE0E59.field536((Rusherhack$73)object);
        long unused1 = 0x29BDBB784AAEAC49L ^ l;
        Object[] objectArray = new Object[2];
        objectArray[2 & 5] = object;
        objectArray[3 & 5] = AutoTrader.field200.getDisplayName();
        return ModuleCommand$8.k("\u00e8", BlockReference.$("<enc:cb715b9>"), (Object)objectArray, (long)-158773899407895973L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 e(class_151 class_1512) {
        return class_1512;
    }

    private static String d(byte[] byArray) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2973;
        if (ModuleCommand$8.n[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])o.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    o.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ModuleCommand$8", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = m[n2].getBytes("ISO-8859-1");
            ModuleCommand$8.n[n2] = ModuleCommand$8.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return ModuleCommand$8.n[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ModuleCommand$8.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ModuleCommand$8" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7777;
        if (q[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = p[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])r.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    r.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ModuleCommand$8", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ModuleCommand$8.q[n2] = n3;
        }
        return q[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ModuleCommand$8.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ModuleCommand$8" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (B[n3] != null) {
            return n3;
        }
        Object object = A[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 2;
            case 1 -> 5;
            case 2 -> 15;
            case 3 -> 42;
            case 4 -> 53;
            case 5 -> 0;
            case 6 -> 43;
            case 7 -> 4;
            case 8 -> 8;
            case 9 -> 24;
            case 10 -> 13;
            case 11 -> 63;
            case 12 -> 7;
            case 13 -> 39;
            case 14 -> 44;
            case 15 -> 40;
            case 16 -> 35;
            case 17 -> 16;
            case 18 -> 11;
            case 19 -> 58;
            case 20 -> 32;
            case 21 -> 50;
            case 22 -> 21;
            case 23 -> 23;
            case 24 -> 52;
            case 25 -> 6;
            case 26 -> 22;
            case 27 -> 12;
            case 28 -> 28;
            case 29 -> 49;
            case 30 -> 47;
            case 31 -> 3;
            case 32 -> 51;
            case 33 -> 59;
            case 34 -> 41;
            case 35 -> 56;
            case 36 -> 18;
            case 37 -> 54;
            case 38 -> 37;
            case 39 -> 27;
            case 40 -> 19;
            case 41 -> 31;
            case 42 -> 55;
            case 43 -> 1;
            case 44 -> 30;
            case 45 -> 57;
            case 46 -> 10;
            case 47 -> 60;
            case 48 -> 25;
            case 49 -> 17;
            case 50 -> 9;
            case 51 -> 26;
            case 52 -> 14;
            case 53 -> 62;
            case 54 -> 29;
            case 55 -> 20;
            case 56 -> 38;
            case 57 -> 45;
            case 58 -> 33;
            case 59 -> 46;
            case 60 -> 36;
            case 61 -> 48;
            case 62 -> 34;
            default -> 61;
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
        ModuleCommand$8.B[n3] = new String(cArray);
        return n3;
    }

    private static void h() {
        Object[] objectArray = A;
        A[0] = "\u0006\u000fm$\u001cD\u001a\u0015ox\u0006P\n\u0016$i\u0002X\f\u0013~$\u0007\\\u0019\u0011$\u0460";
        objectArray[1] = "s4[\u0012e{o.YN\u007fo\u007f-\u0012_{gy(H\u0012~cl*\u0012\u0089";
        objectArray[2] = "f1\u001c\u0001D\u0007m>\rN9\u001f~9\u0004\u0007";
        objectArray[3] = "04BITk;;S\u00065e00W\\";
        objectArray[4] = "aoQ840}uSd.$mv\u0018u*,ksB8'5g3Ps'1{oS8+*jhZsh\bayCz#";
        objectArray[5] = "&EH09\\-JY\u007f^^8AY4e";
        objectArray[6] = Integer.TYPE;
        ModuleCommand$8.B[6] = "java/lang/Integer";
        objectArray[7] = "f\u007fmz\u000bnxww5ir\u007fj";
        objectArray[8] = "\u0005%RVb\u0001\u0019?P\nx\u0015\t<\u001b\u001b|\u001d\u000f9AVq\u0004\u0003yS\u001dq\u0000\u001f%PVs\u001b\u0007:T\u0016tZ\u000b%RVR\u0018\u00054^*u\u0012\u000f%P\u0016s\u0011";
        objectArray[9] = ".7\u001a\rkq0?\u0000B\fp!$\r\u0018*v";
        objectArray[10] = "^<\u001aj\u0007VB&\u00186\u001dBR%S'\u0019JT \tj\u001cNA\"S\u02c4";
        objectArray[11] = "\u001bR}\u0018.s\u001bRjD\"|\u0001\u0019jZ\"i\u0006h8\u0004w";
        objectArray[12] = Boolean.TYPE;
        ModuleCommand$8.B[12] = "java/lang/Boolean";
        objectArray[13] = ";\u0014\u000bmq)'\u000e\t1k=7\rB o51\b\u0018mj1$\nB\u00a2";
        objectArray[14] = "\u0019Q\\;,plqW4=?\r\u007f\\?9ey";
        objectArray[15] = "+{\u000e'c\n5s\u0014h\u001e\u000b3s\u0016!\u0007\u0010(t\u001d4";
        objectArray[16] = "yXYZDFrWH\u0015)BrK|^\u001b_vWL^";
        objectArray[17] = "\u007f\u0004ftZ\u0002c\u001ed(@\u0016s\u001d/9D\u001eu\u0018utA\u001a`\u001a/\u01de";
        objectArray[18] = Void.TYPE;
        ModuleCommand$8.B[18] = "java/lang/Void";
        objectArray[19] = "\bn'c/i\u0014t%?5}\u0004wn.2n\u00022594p\u00142\r,)t2h)!.";
        objectArray[20] = "\u0015r\rS\u0017T\u0015r\u001a\u000f\u001b[\u000f9\u001a\u0011\u001bN\bHHHK";
        objectArray[21] = "gk4\u0016\b&{q6J\u00122kr}[\u0016:mw'\u0016\u0013>xu}\u0344";
        objectArray[22] = "` f|)h|:d 3|l9/17tj<u|:mf|g7:iz d|8rb?`<?3n f|\u001esl:`</Oj4d >sl7";
        objectArray[23] = "\u0011 ";
        objectArray[24] = "\\\u001e\u0017X%0B\u0016\r\u0017D5B\u0016\u000eWj)";
        objectArray[25] = "\u0001\u0000\u000e8{p\u0001\u0000\u0019dw\u007f\u001bK\u0019zwj\u001c:K.&+";
        objectArray[26] = "\u0011S\f4Td\u0011S\u001bhXk\u000b\u0018\u001bvX~\fiI-\u0000?";
        objectArray[27] = "~A~\u0017\u0010\u001a~AiK\u001c\u0015d\niU\u001c\u0000c{9\fNA";
        objectArray[28] = "\u0019/L\u0007@f\u001d2L\u0016]f^=\u0003\u0001Zz\u00042\u000e\\Am\u001a>\u0001\u0006]!?9\b\u0017M{B\u0012\f\u0006a\u007f\u00155*\u0013]g=:\u0012";
        objectArray[29] = "ne\u0013|X\u0010X@\u0013|OLTO\t7ORTZ\u000eF\u0019\r\u0007\u0018F";
        objectArray[30] = "_g.d-Y_*7eBY\u000fq!l\u0005If/?;9K\u0017h0?.'_g.d-Y_*7eB";
        objectArray[31] = "u<\u0015=2de9R,\u000fpv(G+t\u0014t4E.oyi,\u0011$\u000f";
        objectArray[32] = "u0POoOz(S%\u01bbtu0POoOz(S";
        objectArray[33] = "@lmEzA\u001b `B\u0002\u0128+9}\u001cfNB*`Gr-";
        objectArray[34] = "B4k\u0002GbA:`\u00177u\u00156\u0017\u0011Lb\u001c#*6^\u007f\u0015Jb\u0002E\u007f\u00174bO\\~x";
        objectArray[35] = "]>%\u001a\u0011h[<b\u000elm\u000f!%\u001d+}fy2A\na^/?\u0010\n\u0013]>%\u001a\u0011h[<b\u000el";
        objectArray[36] = "\u0002\u001cjEcF\u001dD,\"0y\nK4\\>\u0006\u001bM*\u0012]\u0014\u000bC.A\"\u0005\r]`\"";
        objectArray[37] = "Z\u000bS\u0012XIIG\u001fV$VO6\t\u0011I1\u000f\u0018W\u0011H@H\u0017S\u0006$\u000bVA\u0016\u0006ULYE\u0001j";
        objectArray[38] = "\u0001\u0007RiL\u0002_\u000f\u0005*+\u0007\u0000\u000e\u000e;|YX]PWJS\u001d]\u0010kI\u0011\u0013\b";
        objectArray[39] = "\u001cJ]lN9LDY6(z@\t[Q\u0014k\u0010\u001dDiBfA\u001d6";
        objectArray[40] = "k\u0016\u0014p\u0004}j\u0003\t5y4VH\t}\u001cw(HDd\u001d\u0018o\u0003\tj\u0016foN\u0010ky";
        objectArray[41] = "5FPr\u0014PwTLq+\u0006fM@\n\u0011\u00031FP{V\f5Q<";
        objectArray[42] = "\"@\u000f\u001c?;w\u0010\f\u0003\u0002\u018cLF\u0014Pd.t\u0010\u0019\u0001d\\";
        objectArray[43] = "S#yo\u001f\u007f\u0003-}5y=\u0003wu,\u0014GRx#4\u000b\u007f\u0004ur4y}\r(i>\b:\u0002,~R";
        objectArray[44] = "<\u000fEkM=l\u0001A1+dgRC&lk\u0001\u0004MlPipCBhG\u0005=T\u001f0Y=kYN0+";
        objectArray[45] = "\u001a,%j\u0010/\t`i.l6\u000e\u0004a\u007f\u0017:\u0013 \u001b\"\u0015jK'j}\u001d0K\\";
        objectArray[46] = "\u0003a\u001eW!l\u0005cYC\\v^f=T8jU\u001a_WmqJ\"\tZ<q8";
        objectArray[47] = "{O\"?.$%M<nIde\u000bF:*&c\u001b7}%\"twzjxzjO,g)z\u0018K,1/n \u001d!`/\u001c";
        objectArray[48] = "f((UMU=d%R5\u04f6\r'zJIFwo:]K9fm}VVPup&B5";
        objectArray[49] = "-%=\u001b(A= z\n\u0015\\%$b\u0000sM&\"d\u0015n1 +hV-T..{S\u0015";
        objectArray[50] = "\u001foQ'@\u007fOaU}&&^3@sZ X^\u0004aJ?\u001dnFsV<\"";
        objectArray[51] = "PXZQ)!C\u0014\u0016\u0015U6RTd\u00136cDD\u0015T9gS(";
        objectArray[52] = "eMtuy\u0006'_hvFV2M^`6J[\u0006a0xM*Yijx6";
        objectArray[53] = "$n\u001ac\u0004bl.\ra{dr\f\u001ee\u001a~zW[m\t}z)[ \u0010|\u0015";
        objectArray[54] = "\u000fu\u0001Y[,\u0000m\u00023\u046f\u0017\u00154\u000bT\u001c{Nx\u0006S";
        objectArray[55] = "bte\u000f0f},#h\u0425Yv0>\u00021by(=";
        objectArray[56] = "Pl\u001e\u0001U\u0014\u000b \u0013\u0006-\u0490;cL\u001eQ\u0007A+\f\tSxP)K\u0002N\u0011C4\u0010\u0016-";
        objectArray[57] = "{+\u0004KlQ.{\u0007TQ\u04fb\u0015-\u001f\u00077D-{\u0012V76";
        objectArray[58] = "'k\u0017.nru>W(\u0014k(}\u0007rxY|<\\),\u000eykVsf6/f\u0007s\u00142/0\u0001g,d\"a\u0001\u0015(dtg\u0015-~i%gg)~?#s_\u007fsn#\u0001";
        objectArray[59] = "\u001d=E\tfy@&\u0011\u0006\u001e\u0217\"k\u001bS#/\u001a;\u0015WyI";
        objectArray[60] = "\u001b\u0001\u001c\u0007w>\u000e\u0019\u0011K\u0012hw^\u0005Dw+\t^H]vDN\u0015\u0005S}:NX\u001cR\u0012";
        objectArray[61] = "lZ@\u0012T'<TDH2t6\rWFSy*k\u0011L\bd=\u001aVC\fsQ[R\u0012\fd \u0004ZH\f\u001f";
        objectArray[62] = " \u0001\nb+5`B\b#\u0015&~\u0011\u00124Bq'BNX*5cFH%jva\u0007";
        objectArray[63] = "t\u0016\u001b/H\u0019t[\u0002.'\t*\u001e\f#[gt\u0016\u001b/H\u0019t[\u0002.'\u000erZ\u0007*\u001e]7\u0003SJ\u001e\u0015?\u0001\u00064\u001eX&\u0000i";
        Object[] objectArray2 = objectArray;
        objectArray[64] = "\u000e\u0017Rx@5\u001d\u0012V:9'\u000b\u0002ioSr\u0000\u0000\rjR)\u000en\u0000|\u00023\u001e\u0015\u0013y\u0006qg";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ModuleCommand$8.C(l, l2);
            object = A[n];
            try {
                if (!(object instanceof String)) break block2;
                ModuleCommand$8.A[n] = clazz = Class.forName(B[n]);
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
        Field field = ModuleCommand$8.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ModuleCommand$8.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = ModuleCommand$8.C(l, l2);
        Object object = A[n];
        if (object instanceof String) {
            String string = B[n];
            int n2 = string.indexOf(8);
            Class clazz = ModuleCommand$8.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ModuleCommand$8.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ModuleCommand$8.o(clazz3, string2, clazz2)) != null) {
                    ModuleCommand$8.A[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ModuleCommand$8.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ModuleCommand$8.A[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ModuleCommand$8.D(259760634303541L, 0L);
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
        Method method = ModuleCommand$8.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ModuleCommand$8.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = ModuleCommand$8.C(l, l2);
        Object object = A[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = B[n];
                int n3 = string2.indexOf(8);
                clazz3 = ModuleCommand$8.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ModuleCommand$8.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ModuleCommand$8.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        ModuleCommand$8.A[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ModuleCommand$8.D(259760634303541L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ModuleCommand$8.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ModuleCommand$8.A[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ModuleCommand$8.D(259760634303541L, 0L);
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
            if (c == 't' || c == '\u00d5' || c == 'S' || c == 'X') {
                field = ModuleCommand$8.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 't' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d5' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'S' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ModuleCommand$8.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ModuleCommand$8.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite k(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ModuleCommand$8" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ModuleCommand$8.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ModuleCommand$8.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ModuleCommand$8.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
    static <T> T k(Object... args) { return null; }
}

