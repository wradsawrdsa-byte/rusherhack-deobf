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

public final class Rusherhack$264
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$264 BOX;
    private static final /* synthetic */ Rusherhack$264[] string23;
    public static final /* enum */ Rusherhack$264 SHADER;
    public static final /* enum */ Rusherhack$264 CSGO;
    public static final /* enum */ Rusherhack$264 IMAGE;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$264[] values() {
        long l = a ^ 0x212AB4E1D22DL;
        return (Rusherhack$264[])string23.clone();
    }

    private Rusherhack$264() {
        int n2 = n;
        Rusherhack$264 enum_B6BE1E = this;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static Rusherhack$264 valueOf(String string) {
        long l = a ^ 0xC5065A045BL;
        return (Rusherhack$264)((Object)Rusherhack$264.a("Q", Rusherhack$264.class, (Object)string, (long)-4618430120383710525L, (long)l));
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
            case 0 -> 8;
            case 1 -> 0;
            case 2 -> 38;
            case 3 -> 49;
            case 4 -> 50;
            case 5 -> 11;
            case 6 -> 41;
            case 7 -> 48;
            case 8 -> 53;
            case 9 -> 34;
            case 10 -> 18;
            case 11 -> 37;
            case 12 -> 13;
            case 13 -> 10;
            case 14 -> 57;
            case 15 -> 32;
            case 16 -> 39;
            case 17 -> 46;
            case 18 -> 5;
            case 19 -> 12;
            case 20 -> 1;
            case 21 -> 17;
            case 22 -> 15;
            case 23 -> 19;
            case 24 -> 54;
            case 25 -> 26;
            case 26 -> 31;
            case 27 -> 28;
            case 28 -> 44;
            case 29 -> 58;
            case 30 -> 52;
            case 31 -> 55;
            case 32 -> 2;
            case 33 -> 42;
            case 34 -> 23;
            case 35 -> 9;
            case 36 -> 3;
            case 37 -> 60;
            case 38 -> 51;
            case 39 -> 62;
            case 40 -> 56;
            case 41 -> 7;
            case 42 -> 29;
            case 43 -> 43;
            case 44 -> 24;
            case 45 -> 61;
            case 46 -> 27;
            case 47 -> 14;
            case 48 -> 36;
            case 49 -> 20;
            case 50 -> 35;
            case 51 -> 4;
            case 52 -> 47;
            case 53 -> 21;
            case 54 -> 22;
            case 55 -> 63;
            case 56 -> 16;
            case 57 -> 40;
            case 58 -> 25;
            case 59 -> 30;
            case 60 -> 6;
            case 61 -> 59;
            case 62 -> 33;
            default -> 45;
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
        Rusherhack$264.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u0013b>0hy\u0018m/\u007f\u0003{\fn";
        objectArray[1] = "0\u0004f)]\u0011;\u000bwf0\u0011;\u0016c";
        objectArray[2] = "\u0014bl{PW\u001fm}4-O\fjt}";
        objectArray[3] = "\u0019bI\u0012\u0001\r\u0005xKN\u001b\u0019\u0015{\u0000_\u001f\u0011\u0013~Z\u0012\u001a\u0015\u0006|\u0000\u0570";
        objectArray[4] = "a8j\u001cHAH\u0001v\u0006J\u001dR\u0015f\u0005\u0001\fV\u001d`\u0000[AS\u0019u\u0002\u0001\u0523\u0001";
        objectArray[5] = "\u0018QWt$!1hKn&}+|[mml/t]h7!*pHjm\u0543x";
        objectArray[6] = "\u0019HLQVQ\u0005RN\rLE\u0015Q\u0005\u001cHM\u0013T_QET\u001f\u0014^\u0016\nS\u001fTO\u0010S\n\u0015UE\u000bA\\\u0002\u0014h\u0010JP\u0013B_>GP\u001fUE";
        objectArray[7] = "\u0005lTq[P\u0019vV-AD\tu\u001d<FW\u000f0F+@I\u00190g6D@\u0018";
        objectArray[8] = "2Z|(*(9UmgK&2^i=";
        objectArray[9] = "T\u0005%_8`\u001e\u0013'X^\u0018+'\u0001+^c\u0005\u0005w\u0000g)\u0013\u0007p";
        objectArray[10] = "~mF\u0017\u0003!4{D\u0010eS\u001fIj._s/?K\u0017\u0015e-8";
        objectArray[11] = "[)I\u001e\u0018o\u0011?K\u0019~\u0233a~\u001fC\u001e6\u0003~E^\u0003V";
        objectArray[12] = "r\u0011\u0013\b\u00189x\u0005]o\u001ciu\u0005\u000f(\f\u0000(\u0011\u0012\u001f\\i}\u001a[\u0013b:(\u0016Y\u001d\u000brwG\u001eo\u0001i`\u001f\u0018V\u000b}.x";
        objectArray[13] = "\u0014kRL3S^}PKU\u015c.<\u0004\u00115\nL<^\f(";
        objectArray[14] = "_J\u001e?\u0007\u0004\u0015\\\u001c8aw\"qu<\nV\\GLv\u001cT[";
        objectArray[15] = "o\u007fk=oy-%sj\u001d)S/-h&w:gr9a\u0005i,z=ol!s+z\u001d";
        objectArray[16] = "p\u0007oPh7:\u0011mW\u000eU\n%H$T\u000ep\u0007oPh7:\u0011mW";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "1wI0.S2*\u0019+J\u0015\f,A,qKed\u001e}696/\u0016y8P~pG>J";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$264.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$264.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$264.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$264.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$264.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$264.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$264.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$264.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$264.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$264.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$264.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$264.b(580915124165494L, 0L);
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
        Method method = Rusherhack$264.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$264.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$264.a(l, l2);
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
                clazz3 = Rusherhack$264.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$264.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$264.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$264.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$264.b(580915124165494L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$264.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$264.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$264.b(580915124165494L, 0L);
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
            if (c == 'd' || c == '\u00c5' || c == '\u00dd' || c == 'W') {
                field = Rusherhack$264.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c5' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$264.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Q' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$264.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$264" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$264.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

