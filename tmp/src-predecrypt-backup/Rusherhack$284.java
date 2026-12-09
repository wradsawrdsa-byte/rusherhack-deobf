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

public final class Rusherhack$284
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$284 NORMAL;
    public static final /* enum */ Rusherhack$284 PACKET;
    private static final /* synthetic */ Rusherhack$284[] field454;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(7009583637324389620L, 1005761085637886162L, MethodHandles.lookup().lookupClass()).a(125063440362988L);
        long l = a ^ 0xE2F9187071AL;
        b = new Object[16];
        c = new String[16];
        Rusherhack$284.a();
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
        String[] stringArray = new String[2];
        int n = 0;
        String string = "ZQC\u00070\u0006\u00ce\u00fa\b\u00e9\u0001\u00d5\u00b7)\u00f74<";
        int n2 = "ZQC\u00070\u0006\u00ce\u00fa\b\u00e9\u0001\u00d5\u00b7)\u00f74<".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$284.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NORMAL = new Rusherhack$284();
                PACKET = new Rusherhack$284();
                field454 = Rusherhack$284.string70();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$284 valueOf(String string) {
        long l = a ^ 0x513FF39006F9L;
        return (Rusherhack$284)((Object)Rusherhack$284.a("\u00e9", Rusherhack$284.class, (Object)string, (long)-2603782474829855074L, (long)l));
    }

    private static /* synthetic */ Rusherhack$284[] string70() {
        long l = a ^ 0x737C8DA8EF2EL;
        Rusherhack$284[] enum_D2BF05Array = new Rusherhack$284[2];
        enum_D2BF05Array[3 >> 2] = NORMAL;
        enum_D2BF05Array[3 >> 1] = PACKET;
        return enum_D2BF05Array;
    }

    public static Rusherhack$284[] values() {
        long l = a ^ 0x2D6F350FDA5CL;
        return (Rusherhack$284[])field454.clone();
    }

    private Rusherhack$284() {
        int n2 = n;
        Rusherhack$284 enum_D2BF05 = this;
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
            case 0 -> 20;
            case 1 -> 55;
            case 2 -> 6;
            case 3 -> 31;
            case 4 -> 57;
            case 5 -> 36;
            case 6 -> 25;
            case 7 -> 29;
            case 8 -> 43;
            case 9 -> 51;
            case 10 -> 34;
            case 11 -> 45;
            case 12 -> 4;
            case 13 -> 59;
            case 14 -> 38;
            case 15 -> 10;
            case 16 -> 53;
            case 17 -> 30;
            case 18 -> 22;
            case 19 -> 19;
            case 20 -> 61;
            case 21 -> 35;
            case 22 -> 60;
            case 23 -> 17;
            case 24 -> 18;
            case 25 -> 23;
            case 26 -> 5;
            case 27 -> 40;
            case 28 -> 46;
            case 29 -> 1;
            case 30 -> 52;
            case 31 -> 15;
            case 32 -> 24;
            case 33 -> 44;
            case 34 -> 32;
            case 35 -> 0;
            case 36 -> 41;
            case 37 -> 42;
            case 38 -> 39;
            case 39 -> 8;
            case 40 -> 16;
            case 41 -> 54;
            case 42 -> 27;
            case 43 -> 58;
            case 44 -> 56;
            case 45 -> 49;
            case 46 -> 21;
            case 47 -> 3;
            case 48 -> 28;
            case 49 -> 62;
            case 50 -> 33;
            case 51 -> 7;
            case 52 -> 13;
            case 53 -> 37;
            case 54 -> 48;
            case 55 -> 11;
            case 56 -> 63;
            case 57 -> 12;
            case 58 -> 2;
            case 59 -> 9;
            case 60 -> 47;
            case 61 -> 14;
            case 62 -> 50;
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
        Rusherhack$284.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "`NbB:\u0006|T`\u001e \u0012lW+\u000f$\u001ajRqB)\u0003f\u0012w\t&\u0017jN+>-\u001dkYw/'\u001d{Y}\u0018";
        objectArray[1] = "]@SO\r^VOB\u0000pFEHKI";
        objectArray[2] = "t\u00181\u0012fBh\u00023N|Vx\u0001x_x^~\u0004\"\u0012}Zk\u0006x\u027d";
        objectArray[3] = "YGv?xEp~j%z\u0019jjz&1\bnb|#kEkfi!1\u022a9";
        objectArray[4] = "QktFKBMqv\u001aQV]r=\u000bVE[7p\u0007TZ_wwFXEYl~\rWC\u0010Jg\u001aPYYZr\u0018MBL|";
        objectArray[5] = "h%\u0016Kk\u0005c*\u0007\u0004\u0000\u0007w)";
        objectArray[6] = "e%Hw\u0010Qn*Y8}Qn7M";
        objectArray[7] = "~Ka]i|Wr}Gk MfmD 1InkAz|Lj~C \u0213\u001e";
        objectArray[8] = ";t`>PN0{qq1@;pu+";
        objectArray[9] = "xPs|NKz\t\u007fk.\u0284BT%\u007fP^0\u0003z}^4";
        objectArray[10] = "ni&\u0002>3l0*\u0015^\u0014\u001d\u001b\u0003%\u0002Lni&\u0002>3l0*\u0015";
        objectArray[11] = "\u0006J(3$p\u0004\u0013$$DI{)\u000b\u0010\u0000\u000f\u0006J(3$p\u0004\u0013$$";
        objectArray[12] = "e\u0001t{\u0011\u0016f\u0000m\u0000Dq|Y#:\u0018\u000f\u007fY-\u0000\u0014I>[m~\u0017I0a";
        objectArray[13] = "\u0014&\tD~[\u0017fVS\u0001\u001a/`\u000f\n;FQc\u000f\u0004\u0001J\u0017\"\rD\u007fI\u0017,7";
        objectArray[14] = "^\u0017\tn68\u0015\b\u000e(\f|\f\n\bxKleR\fms>\u001f\u0017\u0005s}\u0002\u0019VK/||\u001aVE\u00157{\u0019\u0015O/|d\u001eSu";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\u0003m\u001f/m~\u00014\u00138\r\u04309iI,skK>\u0016.}";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$284.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$284.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$284.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$284.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$284.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$284.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$284.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$284.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$284.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$284.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$284.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$284.b(592992813321147L, 0L);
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
        Method method = Rusherhack$284.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$284.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$284.a(l, l2);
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
                clazz3 = Rusherhack$284.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$284.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$284.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$284.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$284.b(592992813321147L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$284.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$284.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$284.b(592992813321147L, 0L);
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
            if (c == '\u00d0' || c == 'Z' || c == 'P' || c == 'g') {
                field = Rusherhack$284.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d0' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'Z' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'P' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$284.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cf' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$284.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$284" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$284.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

