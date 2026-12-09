/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  baritone.api.pathing.goals.GoalXZ
 */
package org.rusherhack.client.impl;

import baritone.api.pathing.goals.GoalXZ;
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
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AutoSorter;
import org.rusherhack.local.LocalAccess;

public final class GlobalsImpl9
implements Globals {
    private static int field193;
    private static boolean F;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public static void field383() {
        long l = a ^ 0x392AB811EEB7L;
        field193 = -1;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static void field242() {
        block40: {
            block41: {
                block39: {
                    block38: {
                        block32: {
                            block36: {
                                block37: {
                                    block34: {
                                        block35: {
                                            block33: {
                                                var0 = GlobalsImpl9.a ^ 19074203189909L;
                                                var2_1 = AutoSorter.field187();
                                                var3_2 = GlobalsImpl9.b("\u00ba", (Object)GlobalsImpl9.b("d", (long)8482008435181947244L, (long)var0), (long)8482234262616964185L, (long)var0);
                                                var4_3 = GlobalsImpl9.b("\u00ba", (Object)GlobalsImpl9.b("\u00ba", (Object)var3_2, (long)8481501618225659135L, (long)var0), (long)8482121511011509599L, (long)var0);
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                v0 /* !! */  = GlobalsImpl9.b("\u00ba", (Object)GlobalsImpl9.b("\u00ba", (Object)var3_2, (long)8483168515639961956L, (long)var0), (long)8483523789094196282L, (long)var0);
                                                                if (var2_1 != null) break block32;
                                                                if (v0 /* !! */  != false) {
                                                                }
;
                                                            }
                                                            catch (class_151 v1) {
                                                                throw GlobalsImpl9.a(v1);
                                                            }
                                                            v2 = var4_3.isEmpty();
                                                            if (var2_1 != null) break block33;
                                                        }
                                                        catch (class_151 v3) {
                                                            throw GlobalsImpl9.a(v3);
                                                        }
                                                        if (v2 == 0) {
                                                        }
                                                        break block34;
                                                    }
                                                    catch (class_151 v4) {
                                                        throw GlobalsImpl9.a(v4);
                                                    }
                                                    tmp0 = (Double)var4_3.get() - 100.0;
                                                    v2 = tmp0 == 0.0 ? 0 : (tmp0 < 0.0 ? -1 : 1);
                                                }
                                                catch (class_151 v5) {
                                                    throw GlobalsImpl9.a(v5);
                                                }
                                            }
                                            try {
                                                if (var2_1 != null) break block35;
                                                if (v2 >= 0) {
                                                }
                                                break block34;
                                            }
                                            catch (class_151 v6) {
                                                throw GlobalsImpl9.a(v6);
                                            }
                                            v2 = (int)GlobalsImpl9.F;
                                        }
                                        try {
                                            if (var2_1 != null) break block36;
                                            if (v2 == 0) break block37;
                                        }
                                        catch (class_151 v7) {
                                            throw GlobalsImpl9.a(v7);
                                        }
                                    }
                                    return;
                                }
                                v2 = GlobalsImpl9.field193 + (4 ^ 5);
                            }
                            try {
                                GlobalsImpl9.field193 = v2;
                                if (var2_1 == null) break block38;
lbl71:
                                // 2 sources

                                v0 /* !! */  = (CallSite)false;
                            }
                            catch (class_151 v8) {
                                throw GlobalsImpl9.a(v8);
                            }
                        }
                        GlobalsImpl9.F = v0 /* !! */ ;
                    }
                    try {
                        v9 = GlobalsImpl9.field193;
                        if (var2_1 != null) break block39;
                    }
                    catch (class_151 v10) {
                        throw GlobalsImpl9.a(v10);
                    }
                    {
                    }
lbl1000:
                    // 1 sources

                    switch (0) { // [decompilation] switch selector lost
                        case 0: {
                            while (false) {
                            }
                            var4_4 = Globals.mc.field_1724.method_31476().field_9181 * GlobalsImpl9.a("y", (int)479, (long)(3911074011584966107L ^ var0)) + GlobalsImpl9.a("y", (int)15750, (long)(2677217876443468160L ^ var0));
                            var5_6 = (Globals.mc.field_1724.method_31476().field_9180 - (3 & 5)) * GlobalsImpl9.a("y", (int)9016, (long)(3683811713683164991L ^ var0)) + GlobalsImpl9.a("y", (int)12128, (long)(8602891324141863781L ^ var0));
                            break block41;
                        }
                        // 1 sources

                        case 1: {
                            var4_4 = (Globals.mc.field_1724.method_31476().field_9181 + (5 >> 2)) * GlobalsImpl9.a("y", (int)9016, (long)(3683811713683164991L ^ var0)) + GlobalsImpl9.a("y", (int)12128, (long)(8602891324141863781L ^ var0));
                            var5_6 = Globals.mc.field_1724.method_31476().field_9180 * GlobalsImpl9.a("y", (int)9016, (long)(3683811713683164991L ^ var0)) + GlobalsImpl9.a("y", (int)12128, (long)(8602891324141863781L ^ var0));
                            break block41;
                        }
                        // 1 sources

                        case 2: {
                            var4_4 = Globals.mc.field_1724.method_31476().field_9181 * GlobalsImpl9.a("y", (int)9016, (long)(3683811713683164991L ^ var0)) + GlobalsImpl9.a("y", (int)12128, (long)(8602891324141863781L ^ var0));
                            var5_6 = (Globals.mc.field_1724.method_31476().field_9180 + (3 >> 1)) * GlobalsImpl9.a("y", (int)9016, (long)(3683811713683164991L ^ var0)) + GlobalsImpl9.a("y", (int)12128, (long)(8602891324141863781L ^ var0));
                            break block41;
                        }
                        // 1 sources

                        case 3: {
                            var4_4 = (Globals.mc.field_1724.method_31476().field_9181 - (5 >> 2)) * GlobalsImpl9.a("y", (int)9016, (long)(3683811713683164991L ^ var0)) + GlobalsImpl9.a("y", (int)12128, (long)(8602891324141863781L ^ var0));
                            var5_6 = Globals.mc.field_1724.method_31476().field_9180 * GlobalsImpl9.a("y", (int)9016, (long)(3683811713683164991L ^ var0)) + GlobalsImpl9.a("y", (int)12128, (long)(8602891324141863781L ^ var0));
                            break block41;
                        }
                        // 1 sources

                        default: {
                            v9 = Globals.mc.field_1724.method_31476().field_9181 * GlobalsImpl9.a("y", (int)9016, (long)(3683811713683164991L ^ var0)) + GlobalsImpl9.a("y", (int)12128, (long)(8602891324141863781L ^ var0));
                        }
                    }
                }
                var4_4 = v9;
                var5_6 = Globals.mc.field_1724.method_31476().field_9180 * GlobalsImpl9.a("y", (int)9016, (long)(3683811713683164991L ^ var0)) + GlobalsImpl9.a("y", (int)12128, (long)(8602891324141863781L ^ var0));
            }
            var4_5 = new GoalXZ(var4_4, var5_6);
            try {
                try {
                    GlobalsImpl9.b("\u00ba", (Object)GlobalsImpl9.b("\u00ba", (Object)var3_2, (long)8483168515639961956L, (long)var0), (Object)var4_5, (long)8481736323654932342L, (long)var0);
                    v11 = GlobalsImpl9.field193 += 3 >> 1;
                    v12 = 3;
                    if (var2_1 != null) {}
                    if (v11 <= v12) break block40;
                }
                catch (class_151 v13) {
                    throw GlobalsImpl9.a(v13);
                }
                v11 = 3 & 4;
                v12 = 1;
            }
            catch (class_151 v14) {
                throw GlobalsImpl9.a(v14);
            }
lbl275:
            // 2 sources

            GlobalsImpl9.field193 = v11;
        }
    }

    public static void string94() {
        long l = a ^ 0x61B0DCDCB903L;
        field193 = -1;
        F = GlobalsImpl9.b("\u00ba", (Object)GlobalsImpl9.b("\u00ba", (Object)GlobalsImpl9.b("\u00ba", (Object)GlobalsImpl9.b("d", (long)-3593778689228885254L, (long)l), (long)-3593727404970227761L, (long)l), (long)-3590437385991040270L, (long)l), (long)-3589941638659657812L, (long)l);
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x59B6;
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/GlobalsImpl9", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GlobalsImpl9.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = GlobalsImpl9.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/GlobalsImpl9" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 3;
            case 1 -> 12;
            case 2 -> 44;
            case 3 -> 23;
            case 4 -> 39;
            case 5 -> 55;
            case 6 -> 2;
            case 7 -> 42;
            case 8 -> 54;
            case 9 -> 10;
            case 10 -> 7;
            case 11 -> 53;
            case 12 -> 5;
            case 13 -> 34;
            case 14 -> 13;
            case 15 -> 52;
            case 16 -> 15;
            case 17 -> 63;
            case 18 -> 6;
            case 19 -> 48;
            case 20 -> 27;
            case 21 -> 35;
            case 22 -> 59;
            case 23 -> 36;
            case 24 -> 31;
            case 25 -> 45;
            case 26 -> 60;
            case 27 -> 49;
            case 28 -> 56;
            case 29 -> 19;
            case 30 -> 14;
            case 31 -> 28;
            case 32 -> 37;
            case 33 -> 20;
            case 34 -> 32;
            case 35 -> 43;
            case 36 -> 62;
            case 37 -> 16;
            case 38 -> 1;
            case 39 -> 25;
            case 40 -> 26;
            case 41 -> 61;
            case 42 -> 47;
            case 43 -> 30;
            case 44 -> 50;
            case 45 -> 18;
            case 46 -> 9;
            case 47 -> 41;
            case 48 -> 40;
            case 49 -> 17;
            case 50 -> 24;
            case 51 -> 38;
            case 52 -> 21;
            case 53 -> 46;
            case 54 -> 51;
            case 55 -> 11;
            case 56 -> 8;
            case 57 -> 22;
            case 58 -> 0;
            case 59 -> 4;
            case 60 -> 57;
            case 61 -> 29;
            case 62 -> 33;
            default -> 58;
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
        GlobalsImpl9.f[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = e;
        e[0] = "\u001e\t|\bs9\u0002\u0013~Ti-\u0012\u00105Em%\u0014\u0015o\bh!\u0001\u00175\u0144";
        objectArray[1] = Integer.TYPE;
        GlobalsImpl9.f[1] = "java/lang/Integer";
        objectArray[2] = ":,ad`n6(=ldhv\u000fr\u007f}u7#vLDH";
        objectArray[3] = "1B\u001fg,'=FCo(!}j/o*!'L\u0003k\b:<U\u0004j=:";
        objectArray[4] = "\u0015\u001d90\u001aN\u0019\u0019e8\u001eHY5\t8\u001cH\u0003\u0013%<";
        objectArray[5] = "_Ea*6&SA=\"2 \u0013Fv+#?TKam\u000b\u0019\\P{*,.\u007fA{\"4 RV";
        objectArray[6] = "H<&\u001aI\u0015V4<U(\u0010V4?\u0015\u0006\f";
        objectArray[7] = "QN\u00108\u0014.QN\u0007d\u0018!K\u0005\u0007z\u00184LtW'I";
        objectArray[8] = "7a\u000f\u0006\u0017\u00137a\u0018Z\u001b\u001c-*\u0018D\u001b\t*[L\u001cL";
        objectArray[9] = "\bhCZ\u0012J\u0004l\u001fR\u0016LDyC\\\u0005@\u0019z\u001fz%P\u0019}^^!J\u000beaA\tF\u000fzB";
        objectArray[10] = "^\u0004j\u0013n\u001fR\u00006\u001bj\u0019\u0012\u0015y\u000er\u0019R\u00026\u001du\u0011P\u00166=u\u0011P";
        objectArray[11] = Void.TYPE;
        GlobalsImpl9.f[11] = "java/lang/Void";
        objectArray[12] = "CtGlt\u001dCtP0x\u0012Y?P.x\u0007^N\u0002{+G";
        objectArray[13] = Boolean.TYPE;
        GlobalsImpl9.f[13] = "java/lang/Boolean";
        objectArray[14] = "[\u0017PyUm[\u0017G%YbA\\G;YwF-\u0015b\t";
        objectArray[15] = "W/\b;9L\\ \u0019tXBW+\u001d.";
        objectArray[16] = "z>@\u000eMCq1QA'@e=Z\n";
        objectArray[17] = Double.TYPE;
        GlobalsImpl9.f[17] = "java/lang/Double";
        objectArray[18] = "3z;=)\u001e/`9a3\n?crp7\u00029f(=:\u001b5&\u001b\u007f4\t=d/";
        objectArray[19] = ".vI&u\n2lKzo\u001e\"o\u0000kk\u0016$jZ&n\u00121h\u0000\u0408";
        objectArray[20] = "&\u000fl&\u0006&-\u0000}i{>>\u0007t ";
        objectArray[21] = "\u001aY/\"b+SOw'R'N\\I 56BL| RrH\u0011r&?2\u0013B\u007fZ";
        objectArray[22] = ">n\u007fYu=~5,T\t?iy\u0016@h5m\u007f?p`*ey)\\dP?4!B7inw-_\t";
        objectArray[23] = "d(J\tm='>HS\u0001 >$\u0010O[1:&\u0012R`:0\u000e\u0015ol3:\"\u0015H\u0001`a.\u0002Ox=2?J4";
        objectArray[24] = "a\u001d:q\bHlD1hh\u001e=\u0010:c?IcGb\u000fU\u000fc\u001fe4V\fbM";
        objectArray[25] = "H#^,mmM#@>\u0001z\u001b8s5he?\"P\nh}\u0016D\u00031=;\u001a/S6x8v{L6={\t|\f3y\u0001";
        objectArray[26] = "\u0015[j^pFHZt\u0011\u000e\u0018DJi\rYG\u001c\u00174a7INJm[0\fT]";
        objectArray[27] = "AhTj\u007f*\u001ciJ%\u0001t\u0010yW9V+H$\u000bU8%\u001aySo?`\u0000n";
        objectArray[28] = "\tmS\u0011^\u0013X._\f`E_ d\u0000\u001cJS:S#\rJ[\"]\u000e\u001a*\t;\u0005T\fKJ-\u0007\u000e`";
        objectArray[29] = "u~_FIe{l\u000fy8\\/1V\u001a\u000f1\u007fp\r@";
        objectArray[30] = "\"cCU\nR,q\u0013j\\kx`B\u0007V\u00025u\u000b\u00165Z;\"\u001f\t\\\u0017.k\u000ej";
        objectArray[31] = "z%\u007f~J\u0010'vn61\u0006+g\u001ee\u000b\u001b#*!?\u0001\u000f;\u001b";
        objectArray[32] = ":v}<#74d-\u0003\u01cd\u000eh8'n|4o}=y";
        objectArray[33] = "3\u000b\u0014aZUnX\u0005)!Mtx\u0010h]]\u000f\u0004K(BUbT\ns\u0018,";
        objectArray[34] = "jqVmU-9,\u001d32*g2M5_\u0018i+Z<2-n7\u001d;\u0003v?/@Q";
        objectArray[35] = "m#\u0019G\u007f\u0005h#\u0007U\u0013\b(\r\u0010Er\u0017>DJ\u0007+\n*)\u001aFpPS";
        objectArray[36] = "WQ\u001e\r\u0000e\u0006\u0012\u0012\u0010>3\u0001\u001c:\bE \u000b\u0005>\u0012W84\u001a\u0016\u001eS'\u0017`O\u0012\\\"\u0000\fJ\u0012B0l";
        objectArray[37] = "\r#GVg\u0007Xo_X\u0004^\r^\u0005\\`E\u0006f\b\u0005k\\";
        objectArray[38] = "\u0015\f\u000b%\n\u0001I\u000eBxl\u01e7y\u000e\u001cu\u0006\u0005F\u001c\u0013kT>";
        Object[] objectArray2 = objectArray;
        objectArray[39] = "|YJ\u000ejK\u007fZK\\Q\u0015,Z\u0015\u000b='z\u001fISopqZ\u0012S/@,[\f\u001cQ";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = GlobalsImpl9.e(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                GlobalsImpl9.e[n] = clazz = Class.forName(f[n]);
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
        Field field = GlobalsImpl9.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = GlobalsImpl9.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = GlobalsImpl9.e(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = GlobalsImpl9.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = GlobalsImpl9.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = GlobalsImpl9.c(clazz3, string2, clazz2)) != null) {
                    GlobalsImpl9.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = GlobalsImpl9.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        GlobalsImpl9.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = GlobalsImpl9.f(1125592934459610L, 0L);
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
        Method method = GlobalsImpl9.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = GlobalsImpl9.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = GlobalsImpl9.e(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = GlobalsImpl9.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = GlobalsImpl9.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = GlobalsImpl9.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        GlobalsImpl9.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = GlobalsImpl9.f(1125592934459610L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = GlobalsImpl9.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        GlobalsImpl9.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = GlobalsImpl9.f(1125592934459610L, 0L);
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
            if (c == 'R' || c == 'S' || c == 'k' || c == '\u00ce') {
                field = GlobalsImpl9.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'R' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'S' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'k' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = GlobalsImpl9.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ba' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = GlobalsImpl9.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/GlobalsImpl9" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(GlobalsImpl9.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(GlobalsImpl9.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

