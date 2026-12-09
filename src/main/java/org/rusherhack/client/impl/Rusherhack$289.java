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

public final class Rusherhack$289
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$289[] invoke81;
    public static final /* enum */ Rusherhack$289 KMH;
    public static final /* enum */ Rusherhack$289 BPS;
    public static final /* enum */ Rusherhack$289 BOTH;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$289 valueOf(String string) {
        long l = a ^ 0x480418E25832L;
        return (Rusherhack$289)((Object)Rusherhack$289.a("\u00ca", Rusherhack$289.class, (Object)string, (long)-2695075328620210648L, (long)l));
    }

    private Rusherhack$289() {
        int n2 = n;
        Rusherhack$289 enum_D87E9F = this;
    }

    private static /* synthetic */ Rusherhack$289[] method15() {
        long l = a ^ 0x5E6437F380B7L;
        Rusherhack$289[] enum_D87E9FArray = new Rusherhack$289[3];
        enum_D87E9FArray[3 & 4] = BPS;
        enum_D87E9FArray[4 ^ 5] = KMH;
        enum_D87E9FArray[2] = BOTH;
        return enum_D87E9FArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(5161746924048864765L, -1112192440799052556L, MethodHandles.lookup().lookupClass()).a(91952643197380L);
        long l = a ^ 0x4AFA1CCE0B1FL;
        b = new Object[17];
        c = new String[17];
        Rusherhack$289.a();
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
        String string = "\u00ce\u009f\u0003\u00dd\u00bcL\u00c4\u0015\b\u00f1\u00f0J\u0093:\u00e7\u00a1\u00b2\bw\u00fe\u00e6\u0004h\u0087\u000e\n";
        int n2 = "\u00ce\u009f\u0003\u00dd\u00bcL\u00c4\u0015\b\u00f1\u00f0J\u0093:\u00e7\u00a1\u00b2\bw\u00fe\u00e6\u0004h\u0087\u000e\n".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$289.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                BPS = new Rusherhack$289();
                KMH = new Rusherhack$289();
                BOTH = new Rusherhack$289();
                invoke81 = Rusherhack$289.method15();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$289[] values() {
        long l = a ^ 0x154628326CB4L;
        return (Rusherhack$289[])invoke81.clone();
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
            case 0 -> 19;
            case 1 -> 30;
            case 2 -> 52;
            case 3 -> 27;
            case 4 -> 2;
            case 5 -> 23;
            case 6 -> 12;
            case 7 -> 43;
            case 8 -> 25;
            case 9 -> 41;
            case 10 -> 49;
            case 11 -> 5;
            case 12 -> 0;
            case 13 -> 44;
            case 14 -> 39;
            case 15 -> 35;
            case 16 -> 22;
            case 17 -> 31;
            case 18 -> 15;
            case 19 -> 58;
            case 20 -> 8;
            case 21 -> 18;
            case 22 -> 6;
            case 23 -> 59;
            case 24 -> 28;
            case 25 -> 7;
            case 26 -> 1;
            case 27 -> 20;
            case 28 -> 3;
            case 29 -> 13;
            case 30 -> 24;
            case 31 -> 45;
            case 32 -> 11;
            case 33 -> 46;
            case 34 -> 14;
            case 35 -> 55;
            case 36 -> 21;
            case 37 -> 33;
            case 38 -> 63;
            case 39 -> 50;
            case 40 -> 26;
            case 41 -> 62;
            case 42 -> 29;
            case 43 -> 37;
            case 44 -> 32;
            case 45 -> 60;
            case 46 -> 51;
            case 47 -> 10;
            case 48 -> 17;
            case 49 -> 61;
            case 50 -> 34;
            case 51 -> 56;
            case 52 -> 16;
            case 53 -> 42;
            case 54 -> 36;
            case 55 -> 57;
            case 56 -> 40;
            case 57 -> 53;
            case 58 -> 9;
            case 59 -> 47;
            case 60 -> 54;
            case 61 -> 4;
            case 62 -> 48;
            default -> 38;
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
        Rusherhack$289.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "4\u0002Er\u007f\u001d(\u0018G.e\t8\u001b\f?a\u0001>\u001eVrd\u0005+\u001c\f\u0466";
        objectArray[1] = "\u0013\u001a\u0015qB\n:#\tk@V 7\u0019h\u000bG$?\u001fmQ\n!;\no\u000b\u041es";
        objectArray[2] = "\u0016\u0017'\u0005\u007f>\u001d\u00186J\u0014<\t\u001b";
        objectArray[3] = "b>\rO\u007f\u0006i1\u001c\u0000\u0012\u0006i,\b";
        objectArray[4] = "2U+[\u001a\u001b9Z:\u0014g\u0003*]3]";
        objectArray[5] = "\"n\u001f\u001a\nk\u000bW\u0003\u0000\b7\u0011C\u0013\u0003C&\u0015K\u0015\u0006\u0019k\u0010O\u0000\u0004C\u047fB";
        objectArray[6] = "eJ{\u0010\u0005ayPyL\u001fuiS2]\u001b}oVh\u0010\u001eyzT2\u0397";
        objectArray[7] = ";g\u0006 6&'}\u0004|,27~Om(:1{\u0015 \u0380";
        objectArray[8] = "\u000b|,\u0017|\u0000\u0000s=X\u001d\u000e\u000bx9\u0002";
        objectArray[9] = "S'o\"\u0018@\f&6]\u0380x\u0006<{&^CCcv6";
        objectArray[10] = "Y:\u0013yW\f\u0006;J\u0006`llC\u0019\u007fNKJ{F~\u0017";
        objectArray[11] = "\u0013\u0011+X5\u0000L\u0010r'\u0002\u007f!(OI1\\\u0002\u0015w\u00160\u0005";
        objectArray[12] = "Z@u:\tu\u001fZ 3sb\n_m14rc\u0001}>\u0018lX@~9\t\u001cX\u0001{;\rcZ_w>s%\u0018^v&\u001a`\u0002\u000b\u007f\\";
        objectArray[13] = "Xii=\u0006-\u0007h0B8Pv\u0010c;\u001fjK(<:F";
        objectArray[14] = "~5)Ci+!4p<\u0186\u0013+.=G/(nq0W\u0014";
        objectArray[15] = "CFM`vjDM\b1\u000e\u000e\u007f\u0004\fji-\u0000\u0006RflSD\u0005]fp,F[Qc\u000e";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "T=Q\u0002%HW6\b\u0003U\u02c8htV\u00182Z\u0017v\b\u00147$Su\u0007\u0014+[Q+\u000b\u0011U";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$289.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$289.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$289.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$289.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$289.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$289.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$289.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$289.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$289.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$289.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$289.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$289.b(602894766701973L, 0L);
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
        Method method = Rusherhack$289.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$289.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$289.a(l, l2);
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
                clazz3 = Rusherhack$289.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$289.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$289.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$289.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$289.b(602894766701973L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$289.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$289.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$289.b(602894766701973L, 0L);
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
            if (c == 'n' || c == '\u00c4' || c == '\u00ce' || c == '\u00e6') {
                field = Rusherhack$289.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'n' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c4' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ce' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$289.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'l' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ca' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$289.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$289" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$289.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

