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

public final class Rusherhack$260
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$260 NORMAL;
    public static final /* enum */ Rusherhack$260 STRICT;
    public static final /* enum */ Rusherhack$260 OFF;
    private static final /* synthetic */ Rusherhack$260[] field506;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$260() {
        int n2 = n;
        Rusherhack$260 enum_B0C69F = this;
    }

    public static Rusherhack$260[] values() {
        long l = a ^ 0x17E25307F234L;
        return (Rusherhack$260[])field506.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(4345156652646096560L, 26924660548005099L, MethodHandles.lookup().lookupClass()).a(101300286597536L);
        long l = a ^ 0x19DF6B77785BL;
        b = new Object[17];
        c = new String[17];
        Rusherhack$260.a();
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
        String string = "\u00b7\u00beg\u00d4\u00de\u00eaN\u00af\b\u00b2\u00ef\u00c7\u00b7\u00a5\u0007bG\bC\u00fa24\u00f2'\u00eb\u00bf";
        int n2 = "\u00b7\u00beg\u00d4\u00de\u00eaN\u00af\b\u00b2\u00ef\u00c7\u00b7\u00a5\u0007bG\bC\u00fa24\u00f2'\u00eb\u00bf".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$260.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                OFF = new Rusherhack$260();
                NORMAL = new Rusherhack$260();
                STRICT = new Rusherhack$260();
                field506 = Rusherhack$260.field130();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$260 valueOf(String string) {
        long l = a ^ 0x3A02C55354FDL;
        return (Rusherhack$260)((Object)Rusherhack$260.a("\u00f3", Rusherhack$260.class, (Object)string, (long)-2539852016850159124L, (long)l));
    }

    private static /* synthetic */ Rusherhack$260[] field130() {
        long l = a ^ 0x524C9C2BE2B2L;
        Rusherhack$260[] enum_B0C69FArray = new Rusherhack$260[3];
        enum_B0C69FArray[2 & 5] = OFF;
        enum_B0C69FArray[4 ^ 5] = NORMAL;
        enum_B0C69FArray[2] = STRICT;
        return enum_B0C69FArray;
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
            case 0 -> 17;
            case 1 -> 50;
            case 2 -> 37;
            case 3 -> 41;
            case 4 -> 28;
            case 5 -> 10;
            case 6 -> 2;
            case 7 -> 35;
            case 8 -> 29;
            case 9 -> 30;
            case 10 -> 26;
            case 11 -> 48;
            case 12 -> 16;
            case 13 -> 13;
            case 14 -> 61;
            case 15 -> 58;
            case 16 -> 20;
            case 17 -> 44;
            case 18 -> 60;
            case 19 -> 39;
            case 20 -> 43;
            case 21 -> 51;
            case 22 -> 57;
            case 23 -> 6;
            case 24 -> 9;
            case 25 -> 4;
            case 26 -> 47;
            case 27 -> 24;
            case 28 -> 23;
            case 29 -> 40;
            case 30 -> 3;
            case 31 -> 32;
            case 32 -> 15;
            case 33 -> 8;
            case 34 -> 12;
            case 35 -> 49;
            case 36 -> 59;
            case 37 -> 46;
            case 38 -> 7;
            case 39 -> 11;
            case 40 -> 45;
            case 41 -> 31;
            case 42 -> 54;
            case 43 -> 42;
            case 44 -> 36;
            case 45 -> 63;
            case 46 -> 14;
            case 47 -> 25;
            case 48 -> 19;
            case 49 -> 21;
            case 50 -> 38;
            case 51 -> 52;
            case 52 -> 56;
            case 53 -> 53;
            case 54 -> 55;
            case 55 -> 34;
            case 56 -> 0;
            case 57 -> 22;
            case 58 -> 27;
            case 59 -> 18;
            case 60 -> 5;
            case 61 -> 1;
            case 62 -> 33;
            default -> 62;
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
        Rusherhack$260.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "zOAG\rXfUC\u001b\u0017LvV\b\n\u0013DpSRG\u0016@eQ\b\u03d1";
        objectArray[1] = "\u0000R@z{()k\\`yt3\u007fLc2e7wJfh(2s_d2\u03be`";
        objectArray[2] = "X5\b^h8D/\n\u0002r,T,A\u0013v$R)\u001b^s G+A\u03f8";
        objectArray[3] = "a2jnipj={!\u0014hy:rh";
        objectArray[4] = "\u0005*Fo\u0007U,\u0013Zu\u0005\t6\u0007JvN\u00182\u000fLs\u0014U7\u000bYqN\u03c3e";
        objectArray[5] = "u(\u0018u*%i2\u001a)01y1Q849\u007f4\u000bu9 st\u0019>9$o(\u001au;?w7\u001e5<~{(\u0018u\b<{#\u001a)\n5|?\r>63\u007f";
        objectArray[6] = "lxc#^Ugwrl5Wst";
        objectArray[7] = "b\n\u0003j5Ni\u0005\u0012%XNi\u0018\u0006";
        objectArray[8] = "A~LJ( Jq]\u0005I.AzY_";
        objectArray[9] = ">#n\u000efdh0m~\u04cc\n?#d\u0012`m=?`\u001a";
        objectArray[10] = "\u0019Dif9\u0011\u001e\\v}_X \u001czcg\u0010@\u001e/k4 \u001aH{4o@\u0018\u001dsg_";
        objectArray[11] = "idlQ*@-zwTA[<zhS\u0006KU#tC!\u0015:$~F:%opz\u0006qEm%rUA\u0019/gzU$]1|\u007f>";
        objectArray[12] = "15/NSZg&,>,sQ\u001e\u0003zj\u000ee>:\u0007\u0004Xv=";
        objectArray[13] = "O\u0018\u00066\u0007!\u0019\u000b\u0005F\u015dON\u0018\f*\u0001(L\u0004\b\">";
        objectArray[14] = "\u0015o-t\u0019KC|.\u0004gka\u0001rjEU\u0016o$yF";
        objectArray[15] = ")n\u000e\u001e\u0000v\u007f}\rnbDIA 29\"}e\u001bWWtnf";
        Object[] objectArray2 = objectArray;
        objectArray[16] = " Y\b5\tU|\u001a\u000fddF\u001c[_e\\Z|Y\nm\u000fj&\u000f^2T\n$ZVad";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$260.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$260.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$260.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$260.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$260.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$260.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$260.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$260.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$260.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$260.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$260.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$260.b(617766508743516L, 0L);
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
        Method method = Rusherhack$260.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$260.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$260.a(l, l2);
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
                clazz3 = Rusherhack$260.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$260.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$260.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$260.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$260.b(617766508743516L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$260.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$260.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$260.b(617766508743516L, 0L);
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
            if (c == 'b' || c == 'I' || c == '\u00c7' || c == 'H') {
                field = Rusherhack$260.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'b' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'I' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c7' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$260.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00eb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$260.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$260" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$260.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

