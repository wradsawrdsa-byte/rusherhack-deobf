/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1542;
import net.minecraft.class_243;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class EntityUtils
implements Globals {
    private static final long a = RusherhackImpl47.a(-4336925947080066330L, -5830311854145774778L, MethodHandles.lookup().lookupClass()).a(9248134465988L);
    private static final String b;
    private static final Object[] c;
    private static final String[] d;

    public static String getNameForEntity(class_1297 object) {
        class_1297 class_12972;
        block3: {
            class_1297 class_12973;
            block4: {
                long l = a ^ 0x2414B10B37E5L;
                String string = ItemUtils.invoke107();
                class_12973 = object;
                try {
                    class_12972 = class_12973;
                    if (string != null) break block3;
                    if (!(class_12972 instanceof class_1542)) break block4;
                }
                catch (class_151 class_1512) {
                    throw EntityUtils.a(class_1512);
                }
                class_1542 class_15422 = (class_1542)class_12973;
                object = class_12973.method_5477().getString();
                int n = class_15422.method_6983().method_7947();
                if (n > 5 >> 2) {
                    object = (String)object + b + n;
                }
                return object;
            }
            class_12972 = class_12973;
        }
        return class_12972.method_5477().getString();
    }

    public static class_243 interpolateEntityVec(class_1297 class_12972, float f) {
        long l = a ^ 0x352330CB09E7L;
        float f2 = f;
        class_1297 class_12973 = class_12972;
        CallSite callSite = EntityUtils.a("\u00a5", (Object)class_12973, (float)f2, (long)-9004168013711723148L, (long)l);
        return new class_243((double)callSite[5 >> 3], (double)callSite[5 >> 2], (double)callSite[2]);
    }

    public static double[] interpolateEntityPosition(class_1297 class_12972, float f) {
        class_1297 class_12973;
        class_1297 class_12974;
        float f2;
        block5: {
            block6: {
                long l = a ^ 0xD24D6116946L;
                String string = ItemUtils.invoke107();
                f2 = f;
                class_12974 = class_12972;
                try {
                    try {
                        class_12973 = class_12974;
                        if (string != null) break block5;
                        if (class_12973.field_6012 == 0) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw EntityUtils.a(class_1512);
                    }
                    double[] dArray = new double[3];
                    dArray[3 & 4] = class_12974.method_23317();
                    dArray[3 & 5] = class_12974.method_23318();
                    dArray[2] = class_12974.method_23321();
                    return dArray;
                }
                catch (class_151 class_1513) {
                    throw EntityUtils.a(class_1513);
                }
            }
            class_12973 = class_12974;
        }
        class_1297 class_12975 = class_12974;
        double d = MathUtils.interpolate(class_12973.method_23317(), class_12975.field_6014, f2);
        double d2 = MathUtils.interpolate(class_12975.method_23318(), class_12974.field_6036, f2);
        double d3 = MathUtils.interpolate(class_12973.method_23321(), class_12974.field_5969, f2);
        double[] dArray = new double[3];
        dArray[3 >> 2] = d;
        dArray[5 >> 2] = d2;
        dArray[2] = d3;
        return dArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = new Object[29];
        d = new String[29];
        EntityUtils.b();
        long l = a ^ 0x1E6065097DA9L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("Vd\u00d2'(\u00ce\"\u00dd".getBytes("ISO-8859-1"));
                b = EntityUtils.a(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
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

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (d[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 10;
            case 1 -> 20;
            case 2 -> 12;
            case 3 -> 6;
            case 4 -> 1;
            case 5 -> 47;
            case 6 -> 42;
            case 7 -> 38;
            case 8 -> 27;
            case 9 -> 53;
            case 10 -> 28;
            case 11 -> 41;
            case 12 -> 19;
            case 13 -> 33;
            case 14 -> 22;
            case 15 -> 23;
            case 16 -> 25;
            case 17 -> 43;
            case 18 -> 58;
            case 19 -> 13;
            case 20 -> 32;
            case 21 -> 56;
            case 22 -> 7;
            case 23 -> 57;
            case 24 -> 45;
            case 25 -> 16;
            case 26 -> 11;
            case 27 -> 21;
            case 28 -> 8;
            case 29 -> 4;
            case 30 -> 44;
            case 31 -> 63;
            case 32 -> 31;
            case 33 -> 34;
            case 34 -> 14;
            case 35 -> 35;
            case 36 -> 54;
            case 37 -> 52;
            case 38 -> 50;
            case 39 -> 37;
            case 40 -> 5;
            case 41 -> 51;
            case 42 -> 61;
            case 43 -> 59;
            case 44 -> 17;
            case 45 -> 18;
            case 46 -> 46;
            case 47 -> 0;
            case 48 -> 9;
            case 49 -> 3;
            case 50 -> 62;
            case 51 -> 48;
            case 52 -> 2;
            case 53 -> 36;
            case 54 -> 29;
            case 55 -> 30;
            case 56 -> 49;
            case 57 -> 40;
            case 58 -> 60;
            case 59 -> 24;
            case 60 -> 39;
            case 61 -> 55;
            case 62 -> 15;
            default -> 26;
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
        EntityUtils.d[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = c;
        c[0] = "{\u001cwMUMg\u0006u\u0011OYw\u0005>\u0000KQq\u0000dMFH}@e\u0017NTg@U\rSQ`\u0017E\u0017NTg";
        objectArray[1] = "@[_\u001eE\u000e@[HBI\u0001Z\u0010H\\I\u0014]a\u001a\u0002\u0011P";
        objectArray[2] = Float.TYPE;
        EntityUtils.d[2] = "java/lang/Float";
        objectArray[3] = "\u001fw";
        objectArray[4] = "O!_k|_O!H7pPUjH)pER\u001b\u0019p'\u0007";
        objectArray[5] = "\u0014f\\^vP\b|^\u0002lD\u0018\u007f\u0015\u0013hL\u001ezO^eU\u0012:N\u0004mI\b:r\u0004aH.`R\u001cw";
        objectArray[6] = "|=\u0006g{\bw2\u0017(\u0006\u0010d5\u001ea";
        objectArray[7] = "3\u000fL%Nx3\u000f[yBw)D[gBb.5\t>\u0012";
        objectArray[8] = "loq\u001dRSlofA^\\v$f_^IqU4\u0004\u0006\u0003";
        objectArray[9] = Integer.TYPE;
        EntityUtils.d[9] = "java/lang/Integer";
        objectArray[10] = "\rB`m\u0018N\rBw1\u0014A\u0017\tw/\u0014T\u0010x%vA\u0015";
        objectArray[11] = Double.TYPE;
        EntityUtils.d[11] = "java/lang/Double";
        objectArray[12] = "\u0014Y\u001a] H\bC\u0018\u0001:\\\u0018@S\u0010=O\u001e\u0005\b\u0007;Q\b\u00050\u0012&U._\u0014\u001f!";
        objectArray[13] = "5.sU!\\>!b\u001a@R5*f@";
        objectArray[14] = "\u001an{bY?Glb\"8=N~|<T\u000f\u00199'b\u0007X\u00132zfC \u00189z48";
        objectArray[15] = "A\u000fAG@HM\u0002\u0015$GQP\u0012\u000b\\ASE\u0003\u001ci@KM\u0003\u0000|ALM\u0003\u0010C@7\u0015\u0013\u0016\u001dGPH\u0011\u000f]&\u000eIN\u001a\u0019\u001eZWFN$\u001c\u0006\\\u0016KBX\bV\u0005q";
        objectArray[16] = "\u001b-\u00059\u001f\u0018F/\u001cy~\u001aO=\u0002g\u0012(\u001f}]?~DI<\u0018{\u0017@K\u007f\u001c\u0000";
        objectArray[17] = "< J7s64x\u0010j\u000e/j;\u001d,v)h.\f;\u000e~<!M-vu7!\u001fV>~jz\u000b.5uj(pf>(1<\bm5(cG@fhsw?Kmh!\f";
        objectArray[18] = "eQ?\u0017Vb,W{\u00119\u04fe^\u0015oGI+dIs\u0015ZY";
        objectArray[19] = "+\u00044v\u0012;v\u0006-6s2s\u00057#$b*QiOM,*\u00173#\u00017|\u0010";
        objectArray[20] = "Lf<\u001fO1\u0011d%_.8\u0014g?JyhM3g&\u001ef\u00137 ^\u0015m\u0013e";
        objectArray[21] = "^:t\"\u0017P\u00038mbvR\n*s|\u001a`]m(\"F7Wfu&\rO\\mutv";
        objectArray[22] = "g![=D}k,\u000f^K\u00026#\u0005/B~f!Pc\">x?\u001a>^nzjV^";
        objectArray[23] = "1!D)\u0000\u0011r?\u001c10\ra/E'\\?3b\u0019\u007f0V|kZ \\\u001ag=]@";
        objectArray[24] = "z^2\u001d(L~I1@\u0011\u0015(O#\u0019}'{\u0002sE\u0011M7R*Nh\u000e)\n2~";
        objectArray[25] = "FjG.0B\u001bh^nQK\u001ekD{\u0006\u001bG=\u001e\u0017a\u0015\u0019;[oj\u001e\u0019i";
        objectArray[26] = "\u001fO fg\u0003BM9&\u0006\u0001K_'8j3\u001c\u0018|e?d\u0016\u0013!b}\u001c\u001d\u0018!0\u0006";
        objectArray[27] = "*y3\u0015:]w{*U[Trx0@\f\u0007\"+e,k\nu(/T`\u0001uz";
        Object[] objectArray2 = objectArray;
        objectArray[28] = "$Fmudd D.q\u001fbrQKselyB\u00103rfo_*on4|-";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EntityUtils.e(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                EntityUtils.c[n] = clazz = Class.forName(d[n]);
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
        Field field = EntityUtils.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EntityUtils.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = EntityUtils.e(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = EntityUtils.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EntityUtils.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EntityUtils.c(clazz3, string2, clazz2)) != null) {
                    EntityUtils.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EntityUtils.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EntityUtils.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EntityUtils.f(975392192989620L, 0L);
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
        Method method = EntityUtils.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EntityUtils.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = EntityUtils.e(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = d[n];
                int n3 = string2.indexOf(8);
                clazz3 = EntityUtils.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EntityUtils.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EntityUtils.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        EntityUtils.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EntityUtils.f(975392192989620L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EntityUtils.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EntityUtils.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EntityUtils.f(975392192989620L, 0L);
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
            if (c == '\u00de' || c == '\u00dd' || c == 'j' || c == '\u00f5') {
                field = EntityUtils.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00de' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00dd' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'j' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EntityUtils.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'o' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EntityUtils.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/utils/EntityUtils" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtils.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}

