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

public final class Rusherhack$187
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$187 ALL;
    private static final /* synthetic */ Rusherhack$187[] B;
    public static final /* enum */ Rusherhack$187 SIMILAR;
    public static final /* enum */ Rusherhack$187 OFF;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$187[] values() {
        long l = a ^ 0x36922D0289A5L;
        return (Rusherhack$187[])B.clone();
    }

    public static Rusherhack$187 valueOf(String string) {
        long l = a ^ 0x7BEE16789522L;
        return (Rusherhack$187)((Object)Rusherhack$187.a("\u00cd", Rusherhack$187.class, (Object)string, (long)7343453990551489263L, (long)l));
    }

    private Rusherhack$187() {
        int n2 = n;
        Rusherhack$187 enum_32B1B3 = this;
    }

    private static /* synthetic */ Rusherhack$187[] method51() {
        long l = a ^ 0x2B22FF0C29F3L;
        Rusherhack$187[] enum_32B1B3Array = new Rusherhack$187[3];
        enum_32B1B3Array[5 >> 3] = OFF;
        enum_32B1B3Array[4 ^ 5] = SIMILAR;
        enum_32B1B3Array[2] = ALL;
        return enum_32B1B3Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(1436073847203499349L, -2033647609225522592L, MethodHandles.lookup().lookupClass()).a(129991272637486L);
        long l = a ^ 0x5EC93A40BEA5L;
        b = new Object[17];
        c = new String[17];
        Rusherhack$187.a();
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
        String string = "\u0089\u00fe\u00bffEa\u00d7\u00ed\b\u00fb\t<\u00d1S\u0091OJ\b@\u00e5\u0012\u00ad\u00dc\u00ba\u0016\u0002";
        int n2 = "\u0089\u00fe\u00bffEa\u00d7\u00ed\b\u00fb\t<\u00d1S\u0091OJ\b@\u00e5\u0012\u00ad\u00dc\u00ba\u0016\u0002".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$187.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                OFF = new Rusherhack$187();
                SIMILAR = new Rusherhack$187();
                ALL = new Rusherhack$187();
                B = Rusherhack$187.method51();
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
            case 0 -> 27;
            case 1 -> 40;
            case 2 -> 56;
            case 3 -> 62;
            case 4 -> 10;
            case 5 -> 12;
            case 6 -> 45;
            case 7 -> 41;
            case 8 -> 13;
            case 9 -> 0;
            case 10 -> 3;
            case 11 -> 7;
            case 12 -> 32;
            case 13 -> 23;
            case 14 -> 52;
            case 15 -> 16;
            case 16 -> 54;
            case 17 -> 20;
            case 18 -> 42;
            case 19 -> 21;
            case 20 -> 50;
            case 21 -> 58;
            case 22 -> 22;
            case 23 -> 49;
            case 24 -> 47;
            case 25 -> 26;
            case 26 -> 61;
            case 27 -> 15;
            case 28 -> 14;
            case 29 -> 8;
            case 30 -> 29;
            case 31 -> 60;
            case 32 -> 38;
            case 33 -> 39;
            case 34 -> 17;
            case 35 -> 48;
            case 36 -> 57;
            case 37 -> 6;
            case 38 -> 46;
            case 39 -> 35;
            case 40 -> 28;
            case 41 -> 31;
            case 42 -> 43;
            case 43 -> 1;
            case 44 -> 5;
            case 45 -> 63;
            case 46 -> 25;
            case 47 -> 51;
            case 48 -> 19;
            case 49 -> 18;
            case 50 -> 34;
            case 51 -> 30;
            case 52 -> 55;
            case 53 -> 33;
            case 54 -> 24;
            case 55 -> 4;
            case 56 -> 11;
            case 57 -> 44;
            case 58 -> 9;
            case 59 -> 36;
            case 60 -> 2;
            case 61 -> 53;
            case 62 -> 59;
            default -> 37;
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
        Rusherhack$187.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "a11FG-j> \t,/~=";
        objectArray[1] = "P\u0014m\u000f\u00005[\u001b|@m5[\u0006h";
        objectArray[2] = "tVsE1[\u007fYb\nLCl^kC";
        objectArray[3] = "[{hk\"AGaj78UWb!&<]Qg{k9YDe!\u000e";
        objectArray[4] = "w@xc:<^ydy8`Dmtzsq@er\u007f)<Eag}sY\u0017";
        objectArray[5] = "r_>-.\nnE<q4\u001e~Fw`3\rx\u0003,w5\u0013n\u0003\nw.\u0016sJ\fw5\u0013n";
        objectArray[6] = "\u0014U`\u0007\u0013`\bOb[\tt\u0018L)J\u000eg\u001e\tdF\fx\u001aIc\u0007\u0000g\u001cRjL\u000faUts[\b{\u001cdfY\u0015`\tB";
        objectArray[7] = "\u0000$\bGZ])\u001d\u0014]X\u00013\t\u0004^\u0013\u00107\u0001\u0002[I]2\u0005\u0017Y\u00138`";
        objectArray[8] = "o # \byd/2oiwo$65";
        objectArray[9] = "\u0015\\\u0019\u000fmv\u0013^]\u0017\f\u0016n``)E\u0017/\u001fXUn,\u0014\u0019Z\u0011v";
        objectArray[10] = "tw Ka/)z?R\u0002~O?7\tdo0`*\u000f9Rv|wU?-)aq\b\u0002";
        objectArray[11] = "\b>Wu\t\u001c\u000e<\u0013mhnv\u0003o-\u0011\u001fP&T+\u0013[H";
        objectArray[12] = "HvdDo\u0007\u0014v<\"!\u001f\u001c01e1v\tp9\u001a \u0011\u0019..\"f\fB+a]9\u0011Dv\\\u0012dN\u001e}-Nd\u0016x";
        objectArray[13] = "\u0005YUHHNY^\fP0\u00069\u0003\u0017\u0011V\u0017F\\\n\u0017\u000b*\u0000@WM\rU_]Q\u00100";
        objectArray[14] = "<saof}:q%w\u0007\u04f1\u000679\u007f`:fk86lF";
        objectArray[15] = "GQc|E#AS'd$_3f[$] \u001fI`\"_d\u0007";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "_'b\u0016cXY%&\u000e\u0002)ec:\u0006e\u001f\u0005?;Oi";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$187.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$187.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$187.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$187.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$187.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$187.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$187.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$187.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$187.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$187.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$187.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$187.b(591085753313730L, 0L);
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
        Method method = Rusherhack$187.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$187.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$187.a(l, l2);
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
                clazz3 = Rusherhack$187.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$187.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$187.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$187.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$187.b(591085753313730L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$187.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$187.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$187.b(591085753313730L, 0L);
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
            if (c == 'd' || c == '\u00ca' || c == '\u00d2' || c == '\u00d6') {
                field = Rusherhack$187.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ca' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$187.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00aa' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$187.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$187" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$187.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

