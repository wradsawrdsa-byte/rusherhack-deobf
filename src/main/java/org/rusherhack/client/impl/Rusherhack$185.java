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

public final class Rusherhack$185
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$185[] field520;
    public static final /* enum */ Rusherhack$185 MACRO;
    public static final /* enum */ Rusherhack$185 ACTIVE;
    public static final /* enum */ Rusherhack$185 UNTIL_MOVE;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$185 valueOf(String string) {
        long l = a ^ 0x74F8F096732EL;
        return (Rusherhack$185)((Object)Rusherhack$185.a("p", Rusherhack$185.class, (Object)string, (long)-6029104697037743938L, (long)l));
    }

    public static Rusherhack$185[] values() {
        long l = a ^ 0x25D19858490DL;
        return (Rusherhack$185[])field520.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-1453465190000329266L, -797332116751360898L, MethodHandles.lookup().lookupClass()).a(128284669159288L);
        long l = a ^ 0x522274FC066FL;
        b = new Object[17];
        c = new String[17];
        Rusherhack$185.a();
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u00d7ES\u00ed\u0017\u0019tB\u00d9=\u00c8\u0087q\u00d3\u0099\u00a0\bI|\u00fe\u0095~x\u00e5L\br_H\u00f1\u00ffoI\u00e5";
        int n2 = "\u00d7ES\u00ed\u0017\u0019tB\u00d9=\u00c8\u0087q\u00d3\u0099\u00a0\bI|\u00fe\u0095~x\u00e5L\br_H\u00f1\u00ffoI\u00e5".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$185.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                ACTIVE = new Rusherhack$185();
                UNTIL_MOVE = new Rusherhack$185();
                MACRO = new Rusherhack$185();
                field520 = Rusherhack$185.method33();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ Rusherhack$185[] method33() {
        long l = a ^ 0x662F7E2925E4L;
        Rusherhack$185[] enum_31D25BArray = new Rusherhack$185[3];
        enum_31D25BArray[3 >> 2] = ACTIVE;
        enum_31D25BArray[3 & 5] = UNTIL_MOVE;
        enum_31D25BArray[2] = MACRO;
        return enum_31D25BArray;
    }

    private Rusherhack$185() {
        int n2 = n;
        Rusherhack$185 enum_31D25B = this;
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
            case 0 -> 9;
            case 1 -> 45;
            case 2 -> 57;
            case 3 -> 5;
            case 4 -> 52;
            case 5 -> 47;
            case 6 -> 30;
            case 7 -> 17;
            case 8 -> 63;
            case 9 -> 21;
            case 10 -> 33;
            case 11 -> 22;
            case 12 -> 19;
            case 13 -> 31;
            case 14 -> 8;
            case 15 -> 11;
            case 16 -> 29;
            case 17 -> 41;
            case 18 -> 54;
            case 19 -> 0;
            case 20 -> 50;
            case 21 -> 15;
            case 22 -> 38;
            case 23 -> 4;
            case 24 -> 1;
            case 25 -> 61;
            case 26 -> 51;
            case 27 -> 55;
            case 28 -> 28;
            case 29 -> 40;
            case 30 -> 12;
            case 31 -> 48;
            case 32 -> 13;
            case 33 -> 26;
            case 34 -> 18;
            case 35 -> 23;
            case 36 -> 56;
            case 37 -> 58;
            case 38 -> 14;
            case 39 -> 36;
            case 40 -> 3;
            case 41 -> 10;
            case 42 -> 43;
            case 43 -> 53;
            case 44 -> 62;
            case 45 -> 27;
            case 46 -> 39;
            case 47 -> 42;
            case 48 -> 46;
            case 49 -> 16;
            case 50 -> 20;
            case 51 -> 59;
            case 52 -> 2;
            case 53 -> 24;
            case 54 -> 25;
            case 55 -> 32;
            case 56 -> 7;
            case 57 -> 35;
            case 58 -> 6;
            case 59 -> 60;
            case 60 -> 49;
            case 61 -> 34;
            case 62 -> 37;
            default -> 44;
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
        Rusherhack$185.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "^\u007f;\u0000:xBe9\\ lRfrM$dTc(\u0000!`Aar\u029d";
        objectArray[1] = "\r+\u001f;\u0015)$\u0012\u0003!\u0017u>\u0006\u0013\"\\d:\u000e\u0015'\u0006)?\n\u0000%\\\u02b4m";
        objectArray[2] = "5\u007fQcG >p@,,\"*s";
        objectArray[3] = "\bxA\f>\u0007\u0003wPCS\u0007\u0003jD";
        objectArray[4] = "H\u0017\u001b=[_C\u0018\nr&GP\u001f\u0003;";
        objectArray[5] = "}\u000f>\u0004:PT6\"\u001e8\fN\"2\u001ds\u001dJ*4\u0018)PO.!\u001as\u02cd\u001d";
        objectArray[6] = "s[G]\u0012$oAE\u0001\b0\u007fB\u000e\u0010\u000f#y\u0007B\u001a\u000e52kI\u001d\u0004\u001c}GA\u0014\u0005#^HS\u0016";
        objectArray[7] = "rn1$qMnt3xkY~wxioQxr\"$bHt20obLhn3$`Wpq7dg\u0016|n1$FV~t7dwjxz3xfV~y";
        objectArray[8] = "RvTC\u001fdYyE\f~jRrAV";
        objectArray[9] = "!K\"Z\u00153,\u0010'Zns\u001d\u0013qX\u0001!lY%X\u0017_&FgO\u0010.l\u0012gYn";
        objectArray[10] = "=\u001b~\u000b\u001dRjH)m?i\u0011}\tm\u001d\u001cjA)\u001fJO=";
        objectArray[11] = "t\u001a+N\u0017\u001c#I|(\u0204n(EjU\n\u0004a_fSp";
        objectArray[12] = "{a\u000f\u000eyr,2XhWK@\u001ca%\u001eg mY\u000fl0s:";
        objectArray[13] = "9\u0006\u0019\u001b4m~\fV\u0016R,i\u0006\u0016\n\u0015<\u0000X\t\u0000/*;[\u0005\bkR;\f\u0013\b,#qX\u0013\u001eRkd\u0010\u0017\u0001m,n_\u001ag";
        objectArray[14] = "\u0015\u000f^'9@B\\\tA\u0003t.r*\u0016\u001bu,~n&b\u0002\u0014T\u001cq1U";
        objectArray[15] = "LS\u0011\u0018P,\u001b\u0000F~\u048f^\u0010\fP\u0003M4Y\u0016\\\u0005";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "kb*\u0007\f\u001284{Pw\u0003Va(F\u0018Q'+|F\u000e/m4>Q\t^'`>Gw";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$185.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$185.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$185.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$185.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$185.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$185.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$185.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$185.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$185.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$185.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$185.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$185.b(626730038107280L, 0L);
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
        Method method = Rusherhack$185.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$185.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$185.a(l, l2);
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
                clazz3 = Rusherhack$185.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$185.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$185.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$185.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$185.b(626730038107280L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$185.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$185.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$185.b(626730038107280L, 0L);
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
            if (c == '\u00ea' || c == '\u00d6' || c == '\u00ee' || c == '\u00e8') {
                field = Rusherhack$185.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ea' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d6' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ee' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$185.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'p' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$185.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$185" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$185.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

