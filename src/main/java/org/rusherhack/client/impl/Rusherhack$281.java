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

public final class Rusherhack$281
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$281 OUT_OF_RANGE;
    private static final /* synthetic */ Rusherhack$281[] field250;
    public static final /* enum */ Rusherhack$281 EMPTY_WHITELIST;
    public static final /* enum */ Rusherhack$281 NO_PROFESSION;
    public static final /* enum */ Rusherhack$281 EMPTY_TRADE_LIST;
    public static final /* enum */ Rusherhack$281 ALREADY_CHECKED;
    public static final /* enum */ Rusherhack$281 EMPTY_TRADE_MAP;
    private static final long a;
    private static final long b;
    private static final Object[] c;
    private static final String[] d;

    public static Rusherhack$281 valueOf(String string) {
        long l = a ^ 0xC3C205F460EL;
        return (Rusherhack$281)((Object)Rusherhack$281.a("e", Rusherhack$281.class, (Object)string, (long)-1984820744470196364L, (long)l));
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static Rusherhack$281[] values() {
        long l = a ^ 0x3D3F8CEB3ECEL;
        return (Rusherhack$281[])field250.clone();
    }

    private Rusherhack$281() {
        int n2 = n;
        Rusherhack$281 enum_CC9DDA = this;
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
        if (d[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 53;
            case 1 -> 36;
            case 2 -> 23;
            case 3 -> 42;
            case 4 -> 51;
            case 5 -> 27;
            case 6 -> 40;
            case 7 -> 26;
            case 8 -> 59;
            case 9 -> 29;
            case 10 -> 13;
            case 11 -> 21;
            case 12 -> 60;
            case 13 -> 24;
            case 14 -> 46;
            case 15 -> 62;
            case 16 -> 39;
            case 17 -> 57;
            case 18 -> 37;
            case 19 -> 25;
            case 20 -> 32;
            case 21 -> 33;
            case 22 -> 52;
            case 23 -> 44;
            case 24 -> 6;
            case 25 -> 0;
            case 26 -> 14;
            case 27 -> 9;
            case 28 -> 41;
            case 29 -> 58;
            case 30 -> 16;
            case 31 -> 17;
            case 32 -> 20;
            case 33 -> 47;
            case 34 -> 54;
            case 35 -> 49;
            case 36 -> 11;
            case 37 -> 63;
            case 38 -> 31;
            case 39 -> 2;
            case 40 -> 56;
            case 41 -> 18;
            case 42 -> 4;
            case 43 -> 50;
            case 44 -> 28;
            case 45 -> 61;
            case 46 -> 3;
            case 47 -> 19;
            case 48 -> 15;
            case 49 -> 35;
            case 50 -> 22;
            case 51 -> 43;
            case 52 -> 12;
            case 53 -> 45;
            case 54 -> 30;
            case 55 -> 8;
            case 56 -> 48;
            case 57 -> 38;
            case 58 -> 5;
            case 59 -> 1;
            case 60 -> 10;
            case 61 -> 55;
            case 62 -> 7;
            default -> 34;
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
        Rusherhack$281.d[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = c;
        c[0] = "V\u0001N\u001dSXJ\u001bLAILZ\u0018\u0007PMD\\\u001d]\u001dH@I\u001f\u0007\u0181";
        objectArray[1] = "l2C@mcp(A\u001cww`+\n\rs\u007ff.P@~fjnQ\u00071So%I\u000bqbA!W\u000b";
        objectArray[2] = "\u001f%MI\u0013\u0016\u0014*\\\u0006n\u000e\u0007-UO";
        objectArray[3] = "d\b&z\frM1:`\u000e.W%*cE?S-,f\u001frV)9dE\u01ee\u0004";
        objectArray[4] = "\u0013jB\u0004\u0017\u000f\u000fp@X\r\u001b\u001fs\u000bI\t\u0013\u0019vQ\u0004\u0004\n\u00156CO\u0004\u000e\tj@\u0004\u0006\u0015\u0011uDD\u0001T\u001djB\u0004 \u0014\u001fpDD\u0011(\u0019~@X\u0000\u0014\u001f}";
        objectArray[5] = "m\u0013\u000b]B\u001df\u001c\u001a\u0012)\u001fr\u001f";
        objectArray[6] = "7\u0001L\u0004?\f<\u000e]KR\f<\u0013I";
        objectArray[7] = "L/sP4\u0003e\u0016oJ6_\u007f\u0002\u007fI}N{\nyL'\u0003~\u000elN}\u019f,";
        objectArray[8] = "~\u001c3.qVu\u0013\"a\u0010X~\u0018&;";
        objectArray[9] = "!\f\u000fPZ\u000f-\nJ6))F?8z1:W2<}# PrLH\u001e\u000b&\u0010@N[";
        objectArray[10] = "xlg/\u0019\u001btj\"In<\u001dNH\u001e|9\u0004NT\rb\"\u0019\u0012$7]\u001f\u007fp(1\u0018";
        objectArray[11] = "\u0007_N&\r\u001e\u0005][90\u0012R\u0001O,w\u0002;Y^:L\u0010\u000bT]\"^l\u0002\u0018C!\f\u001eP\u0000J80P\u0001\u0019U|BR\u0003\fJA";
        objectArray[12] = ">uD\\5\u000f2s\u0001:\u023fm>eF]s\u000bnsGA";
        objectArray[13] = "\nti7V\"\u0006r,Q*\u0007`RM\u0016\"\rlQV\u0016*@\nti7V\"\u0006r,";
        objectArray[14] = "\u000b(J\u0007 i\u0007.\u000faWNn\ne6FQ\u007f\u001ay6_BnV\t\u001fdm\f4\u0005\u0019!";
        objectArray[15] = "Gzz\u0002\u0018yK|?do^\"XU3~A3HI3fZ!X\u0004Y\\e\u001c>fUZ ";
        objectArray[16] = "\u007f%\u0015\u0010Dss#Pv9L\u001e\f,8)K\u000b\u001d$;~,<%\rL\u001c :`";
        objectArray[17] = "\u000e\u0004u`&\u0015U\tg!BC7\fyh\"SE^aa;o\u000eHuy~\u001d\\P|`B";
        objectArray[18] = "al\u0003_ExmjF9\u0213\u001aa|\u0001^\u0003|1j\u0000B\u007f";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "N\u001b\u0012|>P\u001b\f\r7SFtP\u0012w3V\u0006\u0002\n~*jM\u0014\u001efo\u0018\u001f\f\u0017\u007fS";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$281.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$281.c[n] = clazz = Class.forName(d[n]);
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
        Field field = Rusherhack$281.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$281.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$281.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$281.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$281.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$281.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$281.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$281.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$281.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$281.b(612742236551759L, 0L);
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
        Method method = Rusherhack$281.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$281.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$281.a(l, l2);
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
                clazz3 = Rusherhack$281.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$281.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$281.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$281.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$281.b(612742236551759L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$281.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$281.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$281.b(612742236551759L, 0L);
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
            if (c == '\u00cb' || c == '\u00db' || c == 'v' || c == 'Z') {
                field = Rusherhack$281.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cb' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00db' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'v' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$281.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'n' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'e' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$281.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$281" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$281.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

