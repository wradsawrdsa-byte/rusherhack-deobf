/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class GlobalsImpl12
implements Globals {
    private static int o;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static float string78(class_243 class_2432) {
        long l = a ^ 0x3A8812824871L;
        return GlobalsImpl12.method45(Globals.mc.field_1724.method_73189(), class_2432);
    }

    public static float method45(class_243 class_2432, class_243 class_2433) {
        float f;
        long l = a ^ 0x68DCB411F18BL;
        class_243 class_2434 = class_2432;
        class_2432 = class_2433;
        class_2433 = class_2434;
        class_243 class_2435 = class_2432;
        float f2 = (float)(class_2435.field_1352 - class_2433.field_1352);
        float f3 = (float)(class_2435.field_1351 - class_2433.field_1351);
        float f4 = (float)(class_2435.field_1350 - class_2433.field_1350);
        int n = GlobalsImpl12.invoke25();
        try {
            float f5 = f2;
            float f6 = f3;
            float f7 = f4;
            f = class_3532.method_15355(f5 * f5 + f6 * f6 + f7 * f7);
            if (!Setting.string87()) {
                GlobalsImpl12.method30(++n);
            }
        }
        catch (class_151 class_1512) {
            throw GlobalsImpl12.a(class_1512);
        }
        return f;
    }

// [decompilation] body replaced: obfuscated control flow
    public static float method35(class_243 var0, boolean var1_1) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public static float field435(class_2382 class_23822) {
        long l = a ^ 0x44813AE46FDCL;
        return GlobalsImpl12.string139(class_243.method_24953(class_23822));
    }

    public static float decrypt10(float f, float f2, float f3, float f4) {
        float f5;
        block11: {
            float f6;
            block9: {
                int n;
                block10: {
                    block7: {
                        block8: {
                            long l = a ^ 0x360F0C7EE660L;
                            float f7 = f;
                            f = f7;
                            n = GlobalsImpl12.invoke14();
                            try {
                                f6 = f2 == f ? 0 : (f2 > f ? 1 : -1);
                                if (n != 0) break block7;
                                if (f6 <= 0) break block8;
                            }
                            catch (class_151 class_1512) {
                                throw GlobalsImpl12.a(class_1512);
                            }
                            f = f2;
                        }
                        f6 = f3 == f ? 0 : (f3 > f ? 1 : -1);
                    }
                    try {
                        if (n != 0) break block9;
                        if (f6 <= 0) break block10;
                    }
                    catch (class_151 class_1513) {
                        throw GlobalsImpl12.a(class_1513);
                    }
                    f = f3;
                }
                try {
                    f5 = f4;
                    if (n != 0) break block11;
                    float f8 = f5 - f;
                    f6 = f8 == 0.0f ? 0 : (f8 > 0.0f ? 1 : -1);
                }
                catch (class_151 class_1514) {
                    throw GlobalsImpl12.a(class_1514);
                }
            }
            if (f6 > 0) {
                f = f4;
            }
            f5 = f;
        }
        return f5;
    }

    public static float T(class_2382 class_23822) {
        long l = a ^ 0x587D0F767AF9L;
        return GlobalsImpl12.string78(class_243.method_24953(class_23822));
    }

    public static float string139(class_243 class_2432) {
        long l = a ^ 0x1A406603B47EL;
        return GlobalsImpl12.method45(Globals.mc.field_1724.method_33571(), class_2432);
    }

    public static class_243 method27(float f, float f2) {
        long l = a ^ 0x3D645866ED65L;
        float f3 = f;
        f = f2;
        f2 = f3;
        return new class_243(Math.cos(Math.toRadians(f2 + 90.0f)) * (double)f, 0.0, Math.sin(Math.toRadians(f2 + 90.0f)) * (double)f);
    }

    public static void method30(int n) {
        o = n;
    }

    public static int invoke25() {
        return o;
    }

    public static int invoke14() {
        int n = GlobalsImpl12.invoke25();
        try {
            if (n == 0) {
                return 118;
            }
        }
        catch (class_151 class_1512) {
            throw GlobalsImpl12.a(class_1512);
        }
        return 0;
    }

    static {
        a = RusherhackImpl47.a(-1109576434494715338L, 3482498727133767872L, MethodHandles.lookup().lookupClass()).a(260339672806224L);
        long l = a ^ 0x4FA59CD5114DL;
        b = new Object[53];
        c = new String[53];
        GlobalsImpl12.b();
        if (GlobalsImpl12.invoke25() == 0) {
            GlobalsImpl12.method30(7);
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 36;
            case 1 -> 7;
            case 2 -> 8;
            case 3 -> 29;
            case 4 -> 28;
            case 5 -> 25;
            case 6 -> 59;
            case 7 -> 52;
            case 8 -> 26;
            case 9 -> 45;
            case 10 -> 37;
            case 11 -> 61;
            case 12 -> 16;
            case 13 -> 40;
            case 14 -> 63;
            case 15 -> 22;
            case 16 -> 48;
            case 17 -> 27;
            case 18 -> 2;
            case 19 -> 1;
            case 20 -> 50;
            case 21 -> 35;
            case 22 -> 20;
            case 23 -> 58;
            case 24 -> 23;
            case 25 -> 54;
            case 26 -> 9;
            case 27 -> 21;
            case 28 -> 19;
            case 29 -> 11;
            case 30 -> 6;
            case 31 -> 4;
            case 32 -> 56;
            case 33 -> 33;
            case 34 -> 14;
            case 35 -> 47;
            case 36 -> 0;
            case 37 -> 18;
            case 38 -> 57;
            case 39 -> 60;
            case 40 -> 30;
            case 41 -> 41;
            case 42 -> 49;
            case 43 -> 55;
            case 44 -> 13;
            case 45 -> 46;
            case 46 -> 51;
            case 47 -> 42;
            case 48 -> 24;
            case 49 -> 34;
            case 50 -> 43;
            case 51 -> 15;
            case 52 -> 31;
            case 53 -> 5;
            case 54 -> 62;
            case 55 -> 38;
            case 56 -> 44;
            case 57 -> 12;
            case 58 -> 3;
            case 59 -> 39;
            case 60 -> 53;
            case 61 -> 10;
            case 62 -> 32;
            default -> 17;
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
        GlobalsImpl12.c[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = b;
        b[0] = "5C\u0013}~\u001b5C\u0004!r\u0014/\b\u0004?r\u0001(yTb#";
        objectArray[1] = "xni3\r>xn~o\u00011b%~q\u0001$eT*)V";
        objectArray[2] = "1)iy#E1)~%/J+b~;/_,\u0013/c}";
        objectArray[3] = "\u001d\u0010fDSn\u0001\nd\u0018Iz\u0011\t/\tMr\u0017\fuDc";
        objectArray[4] = Float.TYPE;
        GlobalsImpl12.c[4] = "java/lang/Float";
        objectArray[5] = "3_X\u0012R\u0018/EZNH\f?F\u0011_L\u00049CK\u0012A\u001d5\u0003xPO\u000f=AL";
        objectArray[6] = Integer.TYPE;
        GlobalsImpl12.c[6] = "java/lang/Integer";
        objectArray[7] = Void.TYPE;
        GlobalsImpl12.c[7] = "java/lang/Void";
        objectArray[8] = "Qh0!w\u0005Qh'}{\nK#'c{\u001fLRw:)^";
        objectArray[9] = Double.TYPE;
        GlobalsImpl12.c[9] = "java/lang/Double";
        objectArray[10] = "XT\\&@QDN^zZETM\u0015k]VR\bHmFP^H\\&aACRRfU";
        objectArray[11] = Boolean.TYPE;
        GlobalsImpl12.c[11] = "java/lang/Boolean";
        objectArray[12] = "-bpSh6-bg\u000fd97)g\u0011d,0X5H4";
        objectArray[13] = "Y\u000e>0O$Y\u000e)lC+CE)rC>D4x-\u001a\u007f";
        objectArray[14] = "j3my\\?v)o%F+f*$4A8`o\u007f#G&voG6Z\"P5c;]";
        objectArray[15] = "+S;\u000f\fx7I9S\u0016l'JrB\u0012d!O(\u000f\u0017`4Mr\u0175";
        objectArray[16] = "mV,5YfqL.iCraOexGzgJ?5Jck\n>oB\u007fq\n\u0019t_rvM$u~gkH8";
        objectArray[17] = "&-";
        objectArray[18] = "b;N\";;~!L~!/n\"\u0007o%'h']\"\u0416";
        objectArray[19] = "`q_-J\u001ak~Nb)\u0017~x";
        objectArray[20] = ">\u0014\u000bU8>5\u001b\u001a\u001aY0>\u0010\u001e@";
        objectArray[21] = "^V\u0013\u001e\u000fI\r\n\bS~U\r\u0014\f\u000b\u0012gYUWQC0Z\u0015\fS\u0002\f\u0002\u0004\u001e\u000e~\n\u001d\bS\u0010BR\f\u001a\u000el";
        objectArray[22] = "__\u001a\u0002v:\f\u0003\u0001O\u0007&\f\u001d\u0005\u0017k\u0014X\\^M9C[\u001c\u0005O{\u007f\u0003\r\u0017\u0012\u0007y\u001c\u0001Z\f;!\r\u0013\u0007p=>\u0001^\u0019Le/\u0013\u0003e";
        objectArray[23] = "I\t\u0006X4$\u0019\u0013D2$\u007f\u0018\u0007\u0016es!O_z\u000brcH\u000fCM!x\u0011";
        objectArray[24] = "o\u0014W\u0005%\u000f)GL\\IS;PJ_%am\u0017\u0017\u0007p6oJ\u0010V%ImOW\u0006I";
        objectArray[25] = ".qv6\u0003\u001bl.*2b\u0576\u0014tup\f\u0010kvp7\\|.0su\u001e@v!a(b";
        objectArray[26] = "\"JxY<qrUdJ\u0003kbJn_\u00031nR6_?i\u007f@k#9vs\ru\u001fagaP\t\u0019~k,N5Aoyq2";
        objectArray[27] = "\u007fD*:\t&qN=dj?t_Df\u000fonY\"\"U;p$z=Q)nB>g\u00057\u0013";
        objectArray[28] = "o-dY;?-r8]Z\u0412U(g\u001f44**bXdXlw;K6'nr|\u001bZb(q>Yf:9cc%";
        objectArray[29] = "\n|Q_5\f\u0002l\u0002\u0004\\\u0110c?@\u0002c\u0015_gQ\u0010>";
        objectArray[30] = "\u001b\u0011YR \u000fYN\u0005VA\u03ff!\u0014Z\u0014/\u0004^\u0016_S\u007fh\u001bP\\\u0011=TCANLA";
        objectArray[31] = "\u001dm$\f]#_2x\b<\u015d'm=\u0001G9Y)0@ND";
        objectArray[32] = "\u001f\u001dbs(\u0015\u001d\u0018%#D\u0004G\u0016<q\u0013S\u001dFa\u001dz\u000f\u001d\u0006%{>UI\u0018";
        objectArray[33] = "\u000ew>10yWr91_\u01ed1s+{61R*,4'\t\f\"=6erI.<{_";
        objectArray[34] = "\u0016Zs{{g\u0005\r{bE\u0447}Ufgx6\u0018]v4#_";
        objectArray[35] = "u\u0017R`\u000ex3DI9b$!SO:\u000e\u0016s\u0014\u0016mSAuI\u00153\u000e>wLRcb";
        objectArray[36] = "2Gun\u001a\t0B2>v\u0018jL+l!O0\u001cw\u0000H\u00130\\2f\fIdB";
        objectArray[37] = "F7\u0005[\u0016G\u0004hY_w\u0140|7\u001cV\f]\u0002s\u0011\u0017\u0005 ";
        objectArray[38] = "HW.\rV\u0000\u0011R)\r9\u0571wS;GPH\u0014\n<\bAp";
        objectArray[39] = "agqd-\u001f#8-`L\u0218[ghi7\u0005%#e(>xf5{$v\u0003#9ziL";
        objectArray[40] = "RO\u0015/\u001e!\\E\u0002q}(_I{s\u0018hCR\u001d7B<]/E(F.CI\u0001r\u00120>";
        objectArray[41] = "b\rQW\u007fA`\b\u0016\u0007\u0013P:\u0006\u000fUD\u0007`VQ9-[`\u0016\u0016_i\u00014\b";
        objectArray[42] = "-Y-g*k/\\j7FqyCwn*C.\u0003&4}\u0014%Tt4!moVw2F-r\u0005ye9/wB)\t";
        objectArray[43] = "2?\u0011 p%k:\u0016 \u001f\u038e\r;\u0004jvmnb\u0003%gU";
        objectArray[44] = "[em\u0001EyUoz_&wP_j\u000fGbQ~\u0003]C0Jxe\u0019\u0019dT\u0005=\u0006\u001dvJcy\\Ih7";
        objectArray[45] = "n(!xz#({:!\u0016\u007f:l<\"zMl.`x+\u001amm<zj&5|.'\u0016";
        objectArray[46] = "VUFBJq\u0010\u0006]\u001b&-\u0002\u0011[\u0018J\u001fTS\u0007B\u001aHU\u0010[@Zt\r\u0001I\u001d&";
        objectArray[47] = "I1dtj&G,,%VvN(\u0007(*p_5:)-\u0019\u001a2g!:f\u00187 qVr\u001f.l6$)S$9O";
        objectArray[48] = "^(yz\u0012%V8*!{\u021b7kh'D<\u000b3y5\u0019";
        objectArray[49] = "8\\t7|lz\u0003(3\u001db\u0002Pqu-h>\u0000/:~\u000b2\u0000/{~7b^`(\u001d";
        objectArray[50] = "^\u000fspY,\u001d\u0004wd26\u000eu!jN9\u001bOqp\f";
        objectArray[51] = "\u001f{>\u001c*S\f,6\u0005\u0014\u03a3tv4\u0000dULec\b}";
        Object[] objectArray2 = objectArray;
        objectArray[52] = "b|P$\u0010\u0011jl\u0003\u007fy\u0578\u000b:Eh\u0010LhcB'\u0001t";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = GlobalsImpl12.e(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                GlobalsImpl12.b[n] = clazz = Class.forName(c[n]);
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
        Field field = GlobalsImpl12.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = GlobalsImpl12.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = GlobalsImpl12.e(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = GlobalsImpl12.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = GlobalsImpl12.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = GlobalsImpl12.c(clazz3, string2, clazz2)) != null) {
                    GlobalsImpl12.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = GlobalsImpl12.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        GlobalsImpl12.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = GlobalsImpl12.f(1428819977443694L, 0L);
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
        Method method = GlobalsImpl12.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = GlobalsImpl12.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = GlobalsImpl12.e(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = c[n];
                int n3 = string2.indexOf(8);
                clazz3 = GlobalsImpl12.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = GlobalsImpl12.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = GlobalsImpl12.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        GlobalsImpl12.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = GlobalsImpl12.f(1428819977443694L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = GlobalsImpl12.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        GlobalsImpl12.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = GlobalsImpl12.f(1428819977443694L, 0L);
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
            if (c == '\u00f0' || c == '\u00dc' || c == 't' || c == '\u00aa') {
                field = GlobalsImpl12.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f0' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00dc' ? lookup.findSetter(clazz, string2, clazz2) : (c == 't' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = GlobalsImpl12.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'b' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = GlobalsImpl12.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/GlobalsImpl12" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(GlobalsImpl12.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

