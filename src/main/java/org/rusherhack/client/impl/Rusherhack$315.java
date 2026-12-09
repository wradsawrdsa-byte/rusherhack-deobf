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

public final class Rusherhack$315
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$315 BARITONE;
    private static final /* synthetic */ Rusherhack$315[] field226;
    public static final /* enum */ Rusherhack$315 NORMAL;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(2639728255970956254L, 3308957466444145579L, MethodHandles.lookup().lookupClass()).a(222352534002572L);
        long l = a ^ 0xA4EF09D9141L;
        b = new Object[16];
        c = new String[16];
        Rusherhack$315.a();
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
        String string = "\u00b9\u007f\u00bb\u00b8\u00a9\u001dL%\u0010$qg\u0007\u009f\u009e\u00ff\f\u008ad\u00bc\u00f2\u00a4QK\u00e1";
        int n2 = "\u00b9\u007f\u00bb\u00b8\u00a9\u001dL%\u0010$qg\u0007\u009f\u009e\u00ff\f\u008ad\u00bc\u00f2\u00a4QK\u00e1".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$315.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NORMAL = new Rusherhack$315();
                BARITONE = new Rusherhack$315();
                field226 = Rusherhack$315.D();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$315[] values() {
        long l = a ^ 0x4DC5931BF479L;
        return (Rusherhack$315[])field226.clone();
    }

    private static /* synthetic */ Rusherhack$315[] D() {
        long l = a ^ 0x6340E1AB4BE1L;
        Rusherhack$315[] enum_FE5E59Array = new Rusherhack$315[2];
        enum_FE5E59Array[3 & 4] = NORMAL;
        enum_FE5E59Array[3 >> 1] = BARITONE;
        return enum_FE5E59Array;
    }

    public static Rusherhack$315 valueOf(String string) {
        long l = a ^ 0x715E31BE8A3AL;
        return (Rusherhack$315)((Object)Rusherhack$315.a("\u00c8", Rusherhack$315.class, (Object)string, (long)-2406549086315166562L, (long)l));
    }

    private Rusherhack$315() {
        int n2 = n;
        Rusherhack$315 enum_FE5E59 = this;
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
            case 0 -> 10;
            case 1 -> 13;
            case 2 -> 55;
            case 3 -> 25;
            case 4 -> 54;
            case 5 -> 31;
            case 6 -> 22;
            case 7 -> 52;
            case 8 -> 62;
            case 9 -> 32;
            case 10 -> 23;
            case 11 -> 17;
            case 12 -> 9;
            case 13 -> 4;
            case 14 -> 46;
            case 15 -> 59;
            case 16 -> 16;
            case 17 -> 8;
            case 18 -> 58;
            case 19 -> 50;
            case 20 -> 1;
            case 21 -> 61;
            case 22 -> 2;
            case 23 -> 53;
            case 24 -> 63;
            case 25 -> 36;
            case 26 -> 49;
            case 27 -> 34;
            case 28 -> 15;
            case 29 -> 56;
            case 30 -> 38;
            case 31 -> 39;
            case 32 -> 18;
            case 33 -> 26;
            case 34 -> 43;
            case 35 -> 40;
            case 36 -> 19;
            case 37 -> 12;
            case 38 -> 51;
            case 39 -> 29;
            case 40 -> 42;
            case 41 -> 41;
            case 42 -> 57;
            case 43 -> 35;
            case 44 -> 60;
            case 45 -> 14;
            case 46 -> 21;
            case 47 -> 33;
            case 48 -> 24;
            case 49 -> 5;
            case 50 -> 20;
            case 51 -> 6;
            case 52 -> 37;
            case 53 -> 11;
            case 54 -> 44;
            case 55 -> 47;
            case 56 -> 48;
            case 57 -> 27;
            case 58 -> 7;
            case 59 -> 3;
            case 60 -> 0;
            case 61 -> 30;
            case 62 -> 28;
            default -> 45;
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
        Rusherhack$315.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u0000)-m@\u0002\u000b&<\"+\u0000\u001f%";
        objectArray[1] = "\u0004X\u0016|X$\u000fW\u000735$\u000fJ\u0013";
        objectArray[2] = "?\u0017DMQ,4\u0018U\u0002,4'\u001f\\K";
        objectArray[3] = "g\\LnDW{FN2^CkE\u0005#ZKm@_n_OxB\u0005\u01b9";
        objectArray[4] = "<l\\y\n2\u0015U@c\bn\u000fAP`C\u007f\u000bIVe\u00192\u000eMCgC\u01e5\\";
        objectArray[5] = "|.\u0011$BpU\u0017\r>@,O\u0003\u001d=\u000b=K\u000b\u001b8QpN\u000f\u000e:\u000b\u01a7\u001c";
        objectArray[6] = "+qIL\u0001%7kK\u0010\u001b1'h\u0000\u0001\u001c\"!-M\r\u001e=%mJL\u0016('f^\u0016\u001a?*p\u0000&\u001a#4bZ\u0001\u001b\u0015<`K\u0012\u00079+m";
        objectArray[7] = "tVVP\u0006.hLT\f\u001c:xO\u001f\u001d\u00182~JEP\u001d6kH\u001f\u00bf";
        objectArray[8] = "B\u0014C7\r{I\u001bRxluB\u0010V\"";
        objectArray[9] = "'5\u001e\"[/!+[o7_\u001dm[pHm`(O#H\u0013";
        objectArray[10] = "vs\u0011]\u0018}pmT\u0010t\u0007\u000bJh%0Avs\u0011]\u0018}pmT\u0010";
        objectArray[11] = "7Qrx\u0007\u001f6Ca8l\u04d3\u000b\u0017rx\\\u001f{\u001fs#\u000f%2M*sVU:Lq l";
        objectArray[12] = "M3ezzIK- 7\u0016\u0277wk (i\u000b\n.4{i";
        objectArray[13] = "oe{Y]\u000e7{6`R\u00164gf'B\u007fi+5\u0001\u001c\u001cm$;\u0006,F3!;Z\\N2zh`\u0013\u0000 #z\u0011K\u001em\u001a";
        objectArray[14] = "\u0010%1\u0001?6\\d \u001fX%,g1\\h3\\o0\u0007;\t\u0015=iWby\u001d<2\u0004X";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "|\u00167\u0005=\u001cz\brHQj\u000f/Jh\u0016f\u000bu1Wm\u0011*I7I(\\";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$315.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$315.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$315.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$315.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$315.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$315.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$315.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$315.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$315.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$315.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$315.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$315.b(621668988261275L, 0L);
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
        Method method = Rusherhack$315.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$315.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$315.a(l, l2);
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
                clazz3 = Rusherhack$315.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$315.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$315.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$315.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$315.b(621668988261275L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$315.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$315.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$315.b(621668988261275L, 0L);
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
            if (c == '\u00d2' || c == 'f' || c == '\u00ea' || c == 'r') {
                field = Rusherhack$315.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d2' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'f' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ea' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$315.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$315.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$315" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$315.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

