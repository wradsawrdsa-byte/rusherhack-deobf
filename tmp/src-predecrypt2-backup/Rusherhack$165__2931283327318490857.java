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

public final class Rusherhack$165
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$165[] field265;
    public static final /* enum */ Rusherhack$165 FULL;
    public static final /* enum */ Rusherhack$165 CUT;
    public static final /* enum */ Rusherhack$165 OFF;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$165() {
        int n2 = n;
        Rusherhack$165 enum_02131E = this;
    }

    public static Rusherhack$165[] values() {
        long l = a ^ 0x2BF16793FC1L;
        return (Rusherhack$165[])field265.clone();
    }

    public static Rusherhack$165 valueOf(String string) {
        long l = a ^ 0x3CAB4097519DL;
        return (Rusherhack$165)((Object)Rusherhack$165.a("I", Rusherhack$165.class, (Object)string, (long)3829137929666470874L, (long)l));
    }

    private static /* synthetic */ Rusherhack$165[] field257() {
        long l = a ^ 0x2F8F79D36D4BL;
        Rusherhack$165[] enum_02131EArray = new Rusherhack$165[3];
        enum_02131EArray[2 & 5] = OFF;
        enum_02131EArray[3 >> 1] = FULL;
        enum_02131EArray[2] = CUT;
        return enum_02131EArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-3545992822913105945L, 3758694366152742601L, MethodHandles.lookup().lookupClass()).a(72651629425470L);
        long l = a ^ 0x225B3CDB204FL;
        b = new Object[17];
        c = new String[17];
        Rusherhack$165.a();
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
        String string = "*0\u0012|[\u00e5\u000e\u00f0\b\u0003S[\u009b\u00fb\u00971\u00e5\b\u0081\u00e5UG\u00c8[\u00ca\u0087";
        int n2 = "*0\u0012|[\u00e5\u000e\u00f0\b\u0003S[\u009b\u00fb\u00971\u00e5\b\u0081\u00e5UG\u00c8[\u00ca\u0087".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$165.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                OFF = new Rusherhack$165();
                FULL = new Rusherhack$165();
                CUT = new Rusherhack$165();
                field265 = Rusherhack$165.field257();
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
            case 0 -> 58;
            case 1 -> 5;
            case 2 -> 14;
            case 3 -> 43;
            case 4 -> 53;
            case 5 -> 54;
            case 6 -> 38;
            case 7 -> 45;
            case 8 -> 42;
            case 9 -> 23;
            case 10 -> 33;
            case 11 -> 10;
            case 12 -> 52;
            case 13 -> 11;
            case 14 -> 8;
            case 15 -> 25;
            case 16 -> 34;
            case 17 -> 24;
            case 18 -> 2;
            case 19 -> 36;
            case 20 -> 13;
            case 21 -> 18;
            case 22 -> 20;
            case 23 -> 30;
            case 24 -> 39;
            case 25 -> 59;
            case 26 -> 29;
            case 27 -> 57;
            case 28 -> 49;
            case 29 -> 61;
            case 30 -> 16;
            case 31 -> 50;
            case 32 -> 3;
            case 33 -> 60;
            case 34 -> 19;
            case 35 -> 7;
            case 36 -> 12;
            case 37 -> 48;
            case 38 -> 31;
            case 39 -> 41;
            case 40 -> 27;
            case 41 -> 0;
            case 42 -> 51;
            case 43 -> 15;
            case 44 -> 1;
            case 45 -> 35;
            case 46 -> 6;
            case 47 -> 4;
            case 48 -> 62;
            case 49 -> 22;
            case 50 -> 17;
            case 51 -> 28;
            case 52 -> 44;
            case 53 -> 26;
            case 54 -> 21;
            case 55 -> 32;
            case 56 -> 9;
            case 57 -> 37;
            case 58 -> 40;
            case 59 -> 47;
            case 60 -> 46;
            case 61 -> 55;
            case 62 -> 56;
            default -> 63;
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
        Rusherhack$165.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "[\u0016$htvG\f&4nbW\u000fm%jjQ\n7honD\bm\u0482";
        objectArray[1] = "Q?\u0019@\u000f2x\u0006\u0005Z\rnb\u0012\u0015YF\u007ff\u001a\u0013\\\u001c2c\u001e\u0006^F\u04d81";
        objectArray[2] = "96ZEd[29K\n\u000fY&:";
        objectArray[3] = "/bA3V\u000f$mP|;\u000f$pD";
        objectArray[4] = "pV(1};{Y9~\u0000#h^07";
        objectArray[5] = "|\u0016&35\u0001U/:)7]O;**|LK3,/&\u0001N79-|\u04eb\u001c";
        objectArray[6] = "\u0007[\t\u000f\u001f\u001b\u001bA\u000bS\u0005\u000f\u000bB@B\u0002\u001c\r\u0007\u0000N\u0019\u0007\u000e@\r@\u0019\u0007\u0007G@U\u0014\u001e\r\u0007 N\u0019\u0007\u000e@\r@\u0019\u0007\u0007G";
        objectArray[7] = "?F\u0018%57#\\\u001ay/#3_Qh++5Z\u000b%&29\u001a\n\u007f..#\u001a\u0010i-'3@\f%\u0014!\"[\u0013g%#\"";
        objectArray[8] = "Fyh\u000ek6MvyA\n8F}}\u001b";
        objectArray[9] = "\u0003 4\u00123\u0015B*/,\u0015$e\u0011n\u001d>GT}/\u0017%";
        objectArray[10] = ".\u000f\u0015\u0010@\bo\u0005\u000e.\u026bd/@\u0004\u0016\u0013\u000ei]\u0010O";
        objectArray[11] = "\u0002Fqj\u0005kCLjT&Z|3\u0011nYg\u0006\u001a}/S|";
        objectArray[12] = "LFsg*_\rLhY\u020a3M\tbayY\u000b\u0014v8G";
        objectArray[13] = "+#\\\fY\u0005j)G2s'_\u0012\u0006\u0003TW|~G\tO";
        objectArray[14] = "\bOC1^\u0019\u0000V\\8.\u0005X[[>i\u00151\u0005_bW\u0001A^XcO{\u000bAJ,I\u0001IRD+.BAZD#LJXEMS";
        objectArray[15] = "F\u0013y\u0016J4BAe\u001d3|zE}KL7\u0000\u0007nEKP@\u0001oXT*\u0002\u0012a_3";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "6\u001dsa $3\u0015wbAw\u000b\u001735><qU ;9[1S!&&!s@/!A";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$165.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$165.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$165.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$165.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$165.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$165.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$165.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$165.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$165.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$165.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$165.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$165.b(601107131168644L, 0L);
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
        Method method = Rusherhack$165.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$165.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$165.a(l, l2);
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
                clazz3 = Rusherhack$165.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$165.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$165.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$165.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$165.b(601107131168644L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$165.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$165.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$165.b(601107131168644L, 0L);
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
            if (c == 'Z' || c == '\u00ed' || c == '\u00f0' || c == '\u00cd') {
                field = Rusherhack$165.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Z' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ed' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$165.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'I' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$165.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$165" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$165.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

