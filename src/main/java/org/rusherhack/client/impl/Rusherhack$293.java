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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$293
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$293[] field270;
    public static final /* enum */ Rusherhack$293 PACKET;
    public static final /* enum */ Rusherhack$293 MOTION;
    public static final /* enum */ Rusherhack$293 JUMP;
    public static final /* enum */ Rusherhack$293 DELAY;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$293() {
        int n2 = n;
        Rusherhack$293 enum_DBA485 = this;
    }

    private static /* synthetic */ Rusherhack$293[] field374() {
        long l = a ^ 0x13EEF62209BAL;
        Rusherhack$293[] enum_DBA485Array = new Rusherhack$293[4];
        enum_DBA485Array[5 >> 3] = PACKET;
        enum_DBA485Array[2 ^ 3] = JUMP;
        enum_DBA485Array[2] = MOTION;
        enum_DBA485Array[3] = DELAY;
        return enum_DBA485Array;
    }

    public static Rusherhack$293 valueOf(String string) {
        long l = a ^ 0x287507089150L;
        return (Rusherhack$293)((Object)Rusherhack$293.a("N", Rusherhack$293.class, (Object)string, (long)1483922187613943081L, (long)l));
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static Rusherhack$293[] values() {
        long l = a ^ 0x289B64245DEFL;
        return (Rusherhack$293[])field270.clone();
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

    private static int a(long l, long l2) {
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
            case 0 -> 6;
            case 1 -> 32;
            case 2 -> 51;
            case 3 -> 53;
            case 4 -> 30;
            case 5 -> 21;
            case 6 -> 29;
            case 7 -> 18;
            case 8 -> 26;
            case 9 -> 7;
            case 10 -> 15;
            case 11 -> 46;
            case 12 -> 56;
            case 13 -> 5;
            case 14 -> 25;
            case 15 -> 61;
            case 16 -> 4;
            case 17 -> 23;
            case 18 -> 0;
            case 19 -> 2;
            case 20 -> 54;
            case 21 -> 22;
            case 22 -> 27;
            case 23 -> 43;
            case 24 -> 37;
            case 25 -> 9;
            case 26 -> 38;
            case 27 -> 17;
            case 28 -> 34;
            case 29 -> 41;
            case 30 -> 12;
            case 31 -> 36;
            case 32 -> 63;
            case 33 -> 59;
            case 34 -> 3;
            case 35 -> 1;
            case 36 -> 44;
            case 37 -> 33;
            case 38 -> 31;
            case 39 -> 42;
            case 40 -> 19;
            case 41 -> 14;
            case 42 -> 48;
            case 43 -> 11;
            case 44 -> 58;
            case 45 -> 10;
            case 46 -> 8;
            case 47 -> 55;
            case 48 -> 49;
            case 49 -> 50;
            case 50 -> 62;
            case 51 -> 57;
            case 52 -> 52;
            case 53 -> 40;
            case 54 -> 60;
            case 55 -> 24;
            case 56 -> 35;
            case 57 -> 13;
            case 58 -> 16;
            case 59 -> 20;
            case 60 -> 39;
            case 61 -> 28;
            case 62 -> 45;
            default -> 47;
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
        Rusherhack$293.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "u~~\u000bgCid|W}Wyg7Fy_\u007fbm\u000b|[j`7\u0419";
        objectArray[1] = "b}d\u00014\u0017iruN_\u0015}q";
        objectArray[2] = "\u001f[yT\u0002p\u0014Th\u001bop\u0014I|";
        objectArray[3] = "+\u00169\u0003T\u0007 \u0019(L)\u001f3\u001e!\u0005";
        objectArray[4] = "v\u0019\u0015\bRC_ \t\u0012P\u001fE4\u0019\u0011\u001b\u000eA<\u001f\u0014ACD8\n\u0016\u001b\u0451\u0016";
        objectArray[5] = "s\u0002 i0zo\u0018\"5*n\u007f\u001bi$-}y^&)+b}\u0004.(,!]\u001e.*#{u\u001f)";
        objectArray[6] = "JQ?d\u001ajch#~\u00186y|3}S'}t5x\tjxp zS\u0478*";
        objectArray[7] = "yE\u001dn\rNe_\u001f2\u0017Zu\\T#\u0010Is\u0019\u000f4\u0016We\u0019)4\rRxP/4\u0016We";
        objectArray[8] = "5j\u0014\u0001X;>e\u0005N955n\u0001\u0014";
        objectArray[9] = "\u000e\u0011\u0001\u001eV~\u0007\u0016L`\u0260O[JI\u0007P0\tP\r\u0005";
        objectArray[10] = "&w<8\u001a\\/pqF\u03cbms,t!\u001c\u0012!60#w";
        objectArray[11] = "VB\u001e\n4\u0007_ESt\u001cqc;+2Y_\u0007\b\u0012\u0019hV\u0000E";
        objectArray[12] = "z\u000e\txa.y\u0019M?\u0013gAML1*{?\u0007\u00000#K{K@8#51\u0007A1\u0013";
        objectArray[13] = "[?yIF&\u001d~8Gw6f>x\tN*\u0018t4\bG\u001a\\8t\u0000Gd\u0016tu\tw";
        objectArray[14] = "_\u001efx*nV\u0019+\u0006\u000b\u0012roE\u0006.gDXy7'`\t";
        objectArray[15] = "\u0019\u0005!L}\"\u0012F22mt\rC3u}\u001dS\u0007\"]br\f[`H\u0013'U\u000eg\u0002mm\u0019\u000fn2c&\u0016@0\rhe\u0005>";
        objectArray[16] = "\u0012yCUue\u001b~\u000e+@\u001d0\u0002|w\u0018=C3OF)4D~";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "fL\u0004pHGoKI\u000eg+J,vg\u001d\u0004q\u0019Gn\u001aI";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$293.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$293.b[n] = clazz = Class.forName(c[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = Rusherhack$293.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$293.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$293.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$293.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$293.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$293.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$293.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$293.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$293.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$293.b(593609845852660L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Rusherhack$293.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$293.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$293.a(l, l2);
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
                clazz3 = Rusherhack$293.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$293.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$293.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$293.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$293.b(593609845852660L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$293.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$293.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$293.b(593609845852660L, 0L);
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

    private static MethodHandle a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e6' || c == 'a' || c == '\u00dd' || c == '\u00aa') {
                field = Rusherhack$293.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e6' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'a' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$293.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'R' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'N' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Rusherhack$293.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$293" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$293.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

