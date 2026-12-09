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

public final class Rusherhack$313
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$313[] field102;
    public static final /* enum */ Rusherhack$313 COMBINED;
    public static final /* enum */ Rusherhack$313 DIFFERENTIATE;
    public static final /* enum */ Rusherhack$313 SEPARATED;
    public static final /* enum */ Rusherhack$313 OFF;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$313() {
        int n2 = n;
        Rusherhack$313 enum_F9AD51 = this;
    }

    private static /* synthetic */ Rusherhack$313[] string31() {
        long l = a ^ 0x39B5F74839DFL;
        Rusherhack$313[] enum_F9AD51Array = new Rusherhack$313[4];
        enum_F9AD51Array[5 >> 3] = OFF;
        enum_F9AD51Array[5 >> 2] = SEPARATED;
        enum_F9AD51Array[2] = COMBINED;
        enum_F9AD51Array[3] = DIFFERENTIATE;
        return enum_F9AD51Array;
    }

    public static Rusherhack$313[] values() {
        long l = a ^ 0x561F1F1CA626L;
        return (Rusherhack$313[])field102.clone();
    }

    public static Rusherhack$313 valueOf(String string) {
        long l = a ^ 0x7DD7A3C13F3L;
        return (Rusherhack$313)((Object)Rusherhack$313.a("r", Rusherhack$313.class, (Object)string, (long)-3158689264415952426L, (long)l));
    }

// [decompilation] body replaced: obfuscated control flow
    static {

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
            case 0 -> 51;
            case 1 -> 27;
            case 2 -> 36;
            case 3 -> 21;
            case 4 -> 55;
            case 5 -> 49;
            case 6 -> 39;
            case 7 -> 22;
            case 8 -> 24;
            case 9 -> 4;
            case 10 -> 42;
            case 11 -> 58;
            case 12 -> 13;
            case 13 -> 61;
            case 14 -> 16;
            case 15 -> 62;
            case 16 -> 0;
            case 17 -> 46;
            case 18 -> 8;
            case 19 -> 15;
            case 20 -> 38;
            case 21 -> 29;
            case 22 -> 11;
            case 23 -> 47;
            case 24 -> 53;
            case 25 -> 3;
            case 26 -> 10;
            case 27 -> 5;
            case 28 -> 59;
            case 29 -> 31;
            case 30 -> 28;
            case 31 -> 1;
            case 32 -> 23;
            case 33 -> 34;
            case 34 -> 14;
            case 35 -> 56;
            case 36 -> 48;
            case 37 -> 7;
            case 38 -> 35;
            case 39 -> 33;
            case 40 -> 41;
            case 41 -> 52;
            case 42 -> 17;
            case 43 -> 18;
            case 44 -> 32;
            case 45 -> 30;
            case 46 -> 20;
            case 47 -> 37;
            case 48 -> 44;
            case 49 -> 54;
            case 50 -> 63;
            case 51 -> 9;
            case 52 -> 40;
            case 53 -> 6;
            case 54 -> 25;
            case 55 -> 57;
            case 56 -> 50;
            case 57 -> 26;
            case 58 -> 45;
            case 59 -> 60;
            case 60 -> 19;
            case 61 -> 12;
            case 62 -> 43;
            default -> 2;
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
        Rusherhack$313.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u0001*XM\u0015a\u001d0Z\u0011\u000fu\r3\u0011\u0000\u000b}\u000b6KM\u000ey\u001e4\u0011\u0560";
        objectArray[1] = "\u0007\nZ\u0010Pi.3F\nR54'V\t\u0019$0/P\fCi5+E\u000e\u0019\u0544g";
        objectArray[2] = "xV!dmLsY0+\u0006NgZ";
        objectArray[3] = "%q\u001fe'{.~\u000e*J{.c\u001a";
        objectArray[4] = "3s\u0019wYH8|\b8$P+{\u0001q";
        objectArray[5] = "\u000b\u000f\u0017\u001fFW\u0017\u0015\u0015C\\C\u0007\u0016^R[P\u0001S\u0005E]N\u0017S P]P";
        objectArray[6] = "Br+bj\u0010kK7xhLq_'{#]uW!~y\u0010pS4|#\u053d\"";
        objectArray[7] = "_&h:Q\tC<jfK\u001dS?!wO\u0015U:{:B\fYzz}\r9\\1bqM\br5|q";
        objectArray[8] = "\u0006nx4^\"\rai{?,\u0006jm!";
        objectArray[9] = "PTL\tb^\f\u0017NB\u000b\rk\u001c\u000eV7NPG\fX7!QY\u001f\u0004d\u001a\n[\u0011\u0004\u000b";
        objectArray[10] = "m+\u0014xD@u8\u001b\u0004\u0173.8kWj_@mf^o";
        objectArray[11] = "3kN\u007f|i+xA\u0003FI\u0014\u001aUrs{'tMa|";
        objectArray[12] = "\u0005pF/M#\u001dcIS|\f\"Oy\t}\u000b0@}\u000f}M\u0005pF/M#\u001dcI";
        objectArray[13] = "w\u00146\u000fo+?VtK\u001e<'\u000b0YY,NU7\u000bus.\u0016wO/Bt\u0010#\bqy/\u0012-\b\u001e{5\u0014vEw3wV24";
        objectArray[14] = "iI;*<\u0018qZ4V\u001a;Xq\u0013\u001f\u001d;L8 '3\n}V84<";
        objectArray[15] = "k+JS\u007f\u0017s8E/\u0181y>k\tAd\u0017kf\u0000D\u0002";
        objectArray[16] = "QOF`a6I\\I\u001cW\u001f}tuZQ\u00148WEn`%VOVa";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "\u000e9`3b^S$57SI3o%>o\n\b4'0oe\t*4l<^R(:lS";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$313.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$313.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$313.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$313.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$313.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$313.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$313.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$313.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$313.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$313.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$313.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$313.b(621553866020491L, 0L);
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
        Method method = Rusherhack$313.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$313.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$313.a(l, l2);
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
                clazz3 = Rusherhack$313.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$313.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$313.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$313.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$313.b(621553866020491L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$313.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$313.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$313.b(621553866020491L, 0L);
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
            if (c == 'j' || c == '\u00a4' || c == '\u00cd' || c == 'H') {
                field = Rusherhack$313.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'j' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a4' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$313.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'c' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'r' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$313.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$313" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$313.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

