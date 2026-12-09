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
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.impl.FileOutput$2;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.local.LocalAccess;

public final class Logger$2
extends Logger {
    public static final SimpleDateFormat field543;
    private static final long a;
    private static final String[] j;
    private static final String[] k;
    private static final Map l;
    private static final Object[] o;
    private static final String[] r;

    public Logger$2() {
        super("PacketLogger");
        long l = a ^ 0x2106EB0AA036L;
        Logger$2 c_CEA48F = this;
        long unused0 = 0x52E85461241D3354L ^ l;
        long unused1 = 0x48101CA0512E7450L ^ l;
        long unused2 = 0x41BF5A36E3E2E107L ^ l;
        c_CEA48F.outputs.add(new FileOutput$2(this, RusherhackImpl49.field334.toPath().resolve("logs").resolve("packetlogger")));
    }

// [decompilation] body replaced: obfuscated control flow
    static {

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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3443;
        if (k[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])Logger$2.l.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    Logger$2.l.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Logger$2", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = j[n2].getBytes("ISO-8859-1");
            Logger$2.k[n2] = Logger$2.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return k[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Logger$2.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Logger$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (r[n3] != null) {
            return n3;
        }
        Object object = o[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 11;
            case 1 -> 4;
            case 2 -> 12;
            case 3 -> 55;
            case 4 -> 20;
            case 5 -> 19;
            case 6 -> 40;
            case 7 -> 63;
            case 8 -> 50;
            case 9 -> 37;
            case 10 -> 47;
            case 11 -> 28;
            case 12 -> 26;
            case 13 -> 57;
            case 14 -> 46;
            case 15 -> 0;
            case 16 -> 17;
            case 17 -> 44;
            case 18 -> 54;
            case 19 -> 62;
            case 20 -> 29;
            case 21 -> 22;
            case 22 -> 8;
            case 23 -> 15;
            case 24 -> 56;
            case 25 -> 14;
            case 26 -> 52;
            case 27 -> 18;
            case 28 -> 5;
            case 29 -> 2;
            case 30 -> 23;
            case 31 -> 36;
            case 32 -> 16;
            case 33 -> 60;
            case 34 -> 39;
            case 35 -> 31;
            case 36 -> 59;
            case 37 -> 9;
            case 38 -> 33;
            case 39 -> 58;
            case 40 -> 35;
            case 41 -> 32;
            case 42 -> 1;
            case 43 -> 21;
            case 44 -> 13;
            case 45 -> 6;
            case 46 -> 51;
            case 47 -> 43;
            case 48 -> 61;
            case 49 -> 30;
            case 50 -> 48;
            case 51 -> 45;
            case 52 -> 25;
            case 53 -> 49;
            case 54 -> 42;
            case 55 -> 27;
            case 56 -> 34;
            case 57 -> 24;
            case 58 -> 3;
            case 59 -> 53;
            case 60 -> 7;
            case 61 -> 38;
            case 62 -> 10;
            default -> 41;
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
        Logger$2.r[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = o;
        o[0] = ";\u0012\u0005u.\u0000'\b\u0007)4\u00147\u000bL80\u001c1\u000e\u0016u=\u0005=N\u00172r\u0002=\u000e\u00064+[7\u000f\f/9\r N!42\u00011\u0018\u0016\u001a?\u0001=\u000f\f";
        objectArray[1] = "8gINkP3hX\u0001\u0016H oQH";
        objectArray[2] = "*\u0002!\u0011fo4\n;^\u0004s3\u0017";
        objectArray[3] = "gL'Qt$lC6\u001e\u0015*gH2D";
        objectArray[4] = Boolean.TYPE;
        Logger$2.r[4] = "java/lang/Boolean";
        objectArray[5] = "\u0005-<4]\u0004\u0000b\f<\u001f\b";
        objectArray[6] = "hr#\u0017^Yk|{\u0010\u0019[g=\u0005\u0017\u0004_";
        objectArray[7] = "{EOJ-Ng_M\u00167Zw\\\u0006\u00073RqY\\J>K}\u0019]\u00106Wg\u0019a\n/N`u]\r3_qE";
        objectArray[8] = "9z\u0010q#V%`\u0012-9B5cY<=J3f\u0003q\u040e";
        objectArray[9] = "Dt<P3)Xn>\f)=Hmu\u001d..N(7\u0011&;Bh<P\r3La>\f";
        objectArray[10] = "rF'V\u0004\\.\u0018<\tz\u02daO\u001b)\u0011\b\n5EhQ\u001c";
        objectArray[11] = "\u000f\u0010_\u0019\u007f)\u0001\u0001\u000e\u0019\u00151L\f\u001d\u0015i-1I\b\u0016x'T\n\u0017\u0015/";
        objectArray[12] = "8s[b\u000fy{lX5~umr%5\u0018e<`^6\u0006dx\u001e\u001ec\u001cfo&O\u007f\u0004s\u0001";
        objectArray[13] = "|\u007f\u0005\u000eSn\">E\u001akh W\u0012\u0000\u000b\u0014{0\t\u0011\bvzp\u0015\u001ak";
        objectArray[14] = "(of\u0015}:%5}/)@p7{L<.+lkH\u0005yplz\u0016k\"+|~/";
        objectArray[15] = "lw\u000b>\u0010A.'\u0003-b\u0000Q/K$\u0001\u0015?t\u00104\u0005,h/\u0010%[B3t\u0000!b";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "\u000eq\u000fU\u0000v\u000f1\u0013^cn_5\u001a\\\u001dy2wDZ\u0000-\\,\u001fJ\u0004\u0014\u000eq\u000fU\u0000v\u000f1\u0013^c";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Logger$2.e(l, l2);
            object = o[n];
            try {
                if (!(object instanceof String)) break block2;
                Logger$2.o[n] = clazz = Class.forName(r[n]);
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
        Field field = Logger$2.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Logger$2.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Logger$2.e(l, l2);
        Object object = o[n];
        if (object instanceof String) {
            String string = r[n];
            int n2 = string.indexOf(8);
            Class clazz = Logger$2.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Logger$2.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Logger$2.c(clazz3, string2, clazz2)) != null) {
                    Logger$2.o[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Logger$2.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Logger$2.o[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Logger$2.f(270055714947182L, 0L);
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
        Method method = Logger$2.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Logger$2.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Logger$2.e(l, l2);
        Object object = o[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = r[n];
                int n3 = string2.indexOf(8);
                clazz3 = Logger$2.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Logger$2.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Logger$2.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Logger$2.o[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Logger$2.f(270055714947182L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Logger$2.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Logger$2.o[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Logger$2.f(270055714947182L, 0L);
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
            if (c == 'z' || c == '\u00eb' || c == '\u00e7' || c == 'D') {
                field = Logger$2.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'z' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00eb' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e7' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Logger$2.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'M' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Logger$2.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite f(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Logger$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Logger$2.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Logger$2.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
    static <T> T f(Object... args) { return null; }
}

