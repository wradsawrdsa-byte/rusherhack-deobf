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

public final class Rusherhack$283
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$283 CYLINDER;
    public static final /* enum */ Rusherhack$283 DIAMOND;
    private static final /* synthetic */ Rusherhack$283[] field57;
    public static final /* enum */ Rusherhack$283 BOX;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$283() {
        int n2 = n;
        Rusherhack$283 enum_D1D901 = this;
    }

    public static Rusherhack$283 valueOf(String string) {
        long l = a ^ 0x5B33536E73F3L;
        return (Rusherhack$283)((Object)Rusherhack$283.a("X", Rusherhack$283.class, (Object)string, (long)68060656388767498L, (long)l));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-2780392879392178284L, -8109256308449150853L, MethodHandles.lookup().lookupClass()).a(41749739097877L);
        long l = a ^ 0x3CD9CD7278D1L;
        b = new Object[17];
        c = new String[17];
        Rusherhack$283.a();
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
        String string = "\u00c3\u00ef\u0019\u0005\u00b4\u001cGnX;\u00b4\u009bT\u00c7\u00d6u\u0010v\u00ba\u0017\u00d4r\u0098w\u00cf\u009f\u00ae\u009e\u00c8\u00b0\u00dc\u00e0\u008e\b)\u0012\u00dd\u00e6\u0019\u0010\u00f9\u00b6";
        int n2 = "\u00c3\u00ef\u0019\u0005\u00b4\u001cGnX;\u00b4\u009bT\u00c7\u00d6u\u0010v\u00ba\u0017\u00d4r\u0098w\u00cf\u009f\u00ae\u009e\u00c8\u00b0\u00dc\u00e0\u008e\b)\u0012\u00dd\u00e6\u0019\u0010\u00f9\u00b6".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$283.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                BOX = new Rusherhack$283();
                CYLINDER = new Rusherhack$283();
                DIAMOND = new Rusherhack$283();
                field57 = Rusherhack$283.field470();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ Rusherhack$283[] field470() {
        long l = a ^ 0x146E1015BB7CL;
        Rusherhack$283[] enum_D1D901Array = new Rusherhack$283[3];
        enum_D1D901Array[5 >> 3] = BOX;
        enum_D1D901Array[3 >> 1] = CYLINDER;
        enum_D1D901Array[2] = DIAMOND;
        return enum_D1D901Array;
    }

    public static Rusherhack$283[] values() {
        long l = a ^ 0x55805CA15584L;
        return (Rusherhack$283[])field57.clone();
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
            case 0 -> 56;
            case 1 -> 55;
            case 2 -> 1;
            case 3 -> 19;
            case 4 -> 45;
            case 5 -> 36;
            case 6 -> 23;
            case 7 -> 49;
            case 8 -> 38;
            case 9 -> 27;
            case 10 -> 22;
            case 11 -> 7;
            case 12 -> 48;
            case 13 -> 6;
            case 14 -> 61;
            case 15 -> 18;
            case 16 -> 10;
            case 17 -> 46;
            case 18 -> 60;
            case 19 -> 9;
            case 20 -> 31;
            case 21 -> 13;
            case 22 -> 54;
            case 23 -> 39;
            case 24 -> 33;
            case 25 -> 37;
            case 26 -> 34;
            case 27 -> 12;
            case 28 -> 15;
            case 29 -> 52;
            case 30 -> 3;
            case 31 -> 57;
            case 32 -> 51;
            case 33 -> 2;
            case 34 -> 17;
            case 35 -> 63;
            case 36 -> 32;
            case 37 -> 24;
            case 38 -> 4;
            case 39 -> 0;
            case 40 -> 40;
            case 41 -> 50;
            case 42 -> 62;
            case 43 -> 30;
            case 44 -> 47;
            case 45 -> 35;
            case 46 -> 29;
            case 47 -> 16;
            case 48 -> 58;
            case 49 -> 20;
            case 50 -> 25;
            case 51 -> 42;
            case 52 -> 44;
            case 53 -> 59;
            case 54 -> 21;
            case 55 -> 28;
            case 56 -> 5;
            case 57 -> 53;
            case 58 -> 8;
            case 59 -> 43;
            case 60 -> 41;
            case 61 -> 14;
            case 62 -> 11;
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
        Rusherhack$283.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "m\u0004=;>&f\u000b,tU$r\b";
        objectArray[1] = "\r\u0016[81\u0017\u0006\u0019Jw\\\u0017\u0006\u0004^";
        objectArray[2] = "\u0002iS\u0001F^\tfBN;F\u001aaK\u0007";
        objectArray[3] = "9[FrJS%AD.PG5B\u000f?TO3GUrYV?\u0007T(QJ%\u0007N>RC5]RrhJ7PD.uC%Z@;]";
        objectArray[4] = "\t=2\u001cj.\u0015'0@p:\u0005${Qt2\u0003!!\u001cq6\u0016#{\u054d";
        objectArray[5] = "t\u0005\t\u00136\u0007]<\u0015\t4[G(\u0005\n\u007fJC \u0003\u000f%\u0007F$\u0016\r\u007f\u0556\u0014";
        objectArray[6] = "<\u0004_q1\t \u001e]-+\u001d0\u001d\u0016<,\u000e6X[0.\u00112\u0018\\q3\u000e<\u0015],0\u0015=\u0011\u0016\u001c,\u0011>\u0017V;\u0013\u000e<\u0015],0\u0015=\u0011k6-\u0017";
        objectArray[7] = "\u0016'?y\u0016\u001d?\u001e#c\u0014A%\n3`_P!\u00025e\u0005\u001d$\u0006 g_\u054cv";
        objectArray[8] = "[%+o1|P*: Pr[!>z";
        objectArray[9] = "+ZYF\f\\iL\u0016C<yVqdFG\u000e+\u0011\u000b\u0004QA.";
        objectArray[10] = "In\u0013>\u0014I\u000bx\\;$\u00d8s(\u0014nJL\u0011t@cJ";
        objectArray[11] = "L\u0019\u001c>4PG\u0013\u0004\u00022_\u0018\u000e\u0010E\"6\rN\u0012zw\\\u0001\u0013A\u0002uR\u001b\u0014F=w\fF\u0002}2&W@\u000b\u001b9,O|";
        objectArray[12] = "\u000b5rur1I#=pB\u04071su%,4S/!(,^";
        objectArray[13] = "ZmL.ns\u0018{\u0003+^P!_4S\u0018P`,\n)d,\u000fn\u001cfa";
        objectArray[14] = "\u0000nmf\u0015lBx\"c%HkQ\u0011\u001aiN`\u0015j'\u00189\nz(1W<";
        objectArray[15] = "v I,\u0005'%s\n2|;L(\u0016(\u001b,s*Hu\r\u0017uu\u0015(G(w+H>|";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "\u0019\u001b/\u00126wI[3Y\n)%X'Dm>\u001aZy\u0019{\u0005\u001c\u0005$D1:\u001e[yR\n";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$283.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$283.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$283.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$283.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$283.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$283.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$283.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$283.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$283.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$283.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$283.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$283.b(605169465842987L, 0L);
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
        Method method = Rusherhack$283.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$283.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$283.a(l, l2);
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
                clazz3 = Rusherhack$283.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$283.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$283.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$283.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$283.b(605169465842987L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$283.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$283.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$283.b(605169465842987L, 0L);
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
            if (c == 'P' || c == '\u00d9' || c == '\u00a3' || c == '\u00db') {
                field = Rusherhack$283.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'P' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d9' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$283.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00aa' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'X' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$283.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$283" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$283.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

