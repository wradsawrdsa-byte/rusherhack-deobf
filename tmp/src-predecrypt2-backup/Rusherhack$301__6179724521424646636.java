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

public final class Rusherhack$301
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$301 DOTS;
    public static final /* enum */ Rusherhack$301 LINES;
    private static final /* synthetic */ Rusherhack$301[] field211;
    public static final /* enum */ Rusherhack$301 FLAT;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$301() {
        int n2 = n;
        Rusherhack$301 enum_E2E4C9 = this;
    }

    public static Rusherhack$301 valueOf(String string) {
        long l = a ^ 0x45C68579BB2AL;
        return (Rusherhack$301)((Object)Rusherhack$301.a("\u00e5", Rusherhack$301.class, (Object)string, (long)5666210069470692040L, (long)l));
    }

    public static Rusherhack$301[] values() {
        long l = a ^ 0x244B26863705L;
        return (Rusherhack$301[])field211.clone();
    }

    private static /* synthetic */ Rusherhack$301[] method16() {
        long l = a ^ 0x640E6FB8EE31L;
        Rusherhack$301[] enum_E2E4C9Array = new Rusherhack$301[3];
        enum_E2E4C9Array[3 ^ 3] = FLAT;
        enum_E2E4C9Array[3 >> 1] = DOTS;
        enum_E2E4C9Array[2] = LINES;
        return enum_E2E4C9Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(5979351182463785701L, 3529495462665793954L, MethodHandles.lookup().lookupClass()).a(31308813962727L);
        long l = a ^ 0x7B1C691878D1L;
        b = new Object[17];
        c = new String[17];
        Rusherhack$301.a();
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
        String string = "b\r\u00c6j\u008cm\u00bbb\b!\u00f6\u00f9*r\u0082\u0018$\b\u0091\u0010\u00dd\u009c\u00d7\u00aeo[";
        int n2 = "b\r\u00c6j\u008cm\u00bbb\b!\u00f6\u00f9*r\u0082\u0018$\b\u0091\u0010\u00dd\u009c\u00d7\u00aeo[".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$301.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                FLAT = new Rusherhack$301();
                DOTS = new Rusherhack$301();
                LINES = new Rusherhack$301();
                field211 = Rusherhack$301.method16();
                break;
            }
            n3 = string.charAt(n4);
        }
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
            case 0 -> 29;
            case 1 -> 9;
            case 2 -> 33;
            case 3 -> 35;
            case 4 -> 39;
            case 5 -> 52;
            case 6 -> 32;
            case 7 -> 11;
            case 8 -> 42;
            case 9 -> 24;
            case 10 -> 40;
            case 11 -> 16;
            case 12 -> 28;
            case 13 -> 5;
            case 14 -> 21;
            case 15 -> 61;
            case 16 -> 12;
            case 17 -> 0;
            case 18 -> 48;
            case 19 -> 56;
            case 20 -> 50;
            case 21 -> 13;
            case 22 -> 57;
            case 23 -> 38;
            case 24 -> 8;
            case 25 -> 47;
            case 26 -> 58;
            case 27 -> 37;
            case 28 -> 59;
            case 29 -> 60;
            case 30 -> 34;
            case 31 -> 27;
            case 32 -> 22;
            case 33 -> 25;
            case 34 -> 10;
            case 35 -> 18;
            case 36 -> 17;
            case 37 -> 54;
            case 38 -> 43;
            case 39 -> 15;
            case 40 -> 7;
            case 41 -> 2;
            case 42 -> 6;
            case 43 -> 26;
            case 44 -> 30;
            case 45 -> 20;
            case 46 -> 45;
            case 47 -> 62;
            case 48 -> 36;
            case 49 -> 51;
            case 50 -> 55;
            case 51 -> 4;
            case 52 -> 23;
            case 53 -> 14;
            case 54 -> 1;
            case 55 -> 19;
            case 56 -> 63;
            case 57 -> 53;
            case 58 -> 41;
            case 59 -> 44;
            case 60 -> 46;
            case 61 -> 31;
            case 62 -> 49;
            default -> 3;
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
        Rusherhack$301.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "jibdT\u0018vs`8N\ffp+)J\u0004`uqdO\u0000uw+\u044b";
        objectArray[1] = "R!\"\u0015cJ{\u0018>\u000fa\u0016a\f.\f*\u0007e\u0004(\tpJ`\u0000=\u000b*\u04652";
        objectArray[2] = ";Q!T\u001a~'K#\b\u0000j7Hh\u0019\u0007y1\r'\u0014\u0001f5W/\u0015\u0006%\u0015M/\u0017\t\u007f=L(";
        objectArray[3] = "h\u0001kNQ\u001cc\u000ez\u0001,\u0004p\tsH";
        objectArray[4] = "G5a\u0013L,[/cOV8K,(^R0M)r\u0013_)AisT\u0010.A)bRIw\u007f.hYQ.~.cJv8F#jXL\u001bI4c";
        objectArray[5] = "grkcV6l}z,=4x~";
        objectArray[6] = "^xoM}tUw~\u0002\u0010tUjj";
        objectArray[7] = "l\naB\f`E3}X\u000e<_'m[E-[/k^\u001f`^+~\\E\u044f\f";
        objectArray[8] = ")kS%Z\u0019\"dBj;\u0017)oF0";
        objectArray[9] = "B\u0013vH8UYL28\u01f7o\u001dB(I0\u0001^P$GQ";
        objectArray[10] = "Nt\u0017$?sKg\u0003l\u0006<w4F06|\u00146\u001d/x\u0010M0\u001efjsOk\u0001(\u0006";
        objectArray[11] = "\u0000\u0004\u001fY/X\u001b[[)\b&+d#Kz^\u0012Q\u0019P%\u001a";
        objectArray[12] = "t\"kGJ\bo}/7gsPS\f7A\u000e*n>\rZQn";
        objectArray[13] = "N(\u000bd@!I*_g{2\u001c0\u00194<\"uh\u001c5\u0014p\u0019$\u000fdALOj\u0002i\u0017/M1\u001d'{w\t;Yb\u0016p\u000boZY";
        objectArray[14] = "wj`\u000ba\tqf{\u0000\u0002TM,.\u00172\u0014..u\b|xw(vAn\u001busi\u000f\u0002";
        objectArray[15] = "*z,yZu1%h\t\u007f\b\u0014\u001d\u0010k\u000fs8/*pP7";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "C;K.\u001d\"Xd\u000f^\u018f\u0018\u001cj\u0015/\u0015v_x\u0019!";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$301.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$301.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$301.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$301.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$301.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$301.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$301.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$301.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$301.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$301.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$301.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$301.b(584197586210204L, 0L);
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
        Method method = Rusherhack$301.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$301.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$301.a(l, l2);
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
                clazz3 = Rusherhack$301.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$301.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$301.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$301.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$301.b(584197586210204L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$301.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$301.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$301.b(584197586210204L, 0L);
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
            if (c == '\u00ea' || c == 'd' || c == '\u00ef' || c == '\u00d9') {
                field = Rusherhack$301.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ea' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'd' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ef' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$301.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ba' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$301.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$301" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$301.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

