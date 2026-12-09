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

public final class Rusherhack$167
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$167[] string58;
    public static final /* enum */ Rusherhack$167 UPPER_CASE;
    public static final /* enum */ Rusherhack$167 NORMAL;
    public static final /* enum */ Rusherhack$167 LOWER_CASE;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$167() {
        int n2 = n;
        Rusherhack$167 enum_061076 = this;
    }

    public static Rusherhack$167 valueOf(String string) {
        long l = a ^ 0x362081CE2F5CL;
        return (Rusherhack$167)((Object)Rusherhack$167.a("f", Rusherhack$167.class, (Object)string, (long)-5483460506852977591L, (long)l));
    }

    public static Rusherhack$167[] values() {
        long l = a ^ 0x1F776DE9F7E0L;
        return (Rusherhack$167[])string58.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(6482837655902301451L, 771869696232634613L, MethodHandles.lookup().lookupClass()).a(180432408568495L);
        long l = a ^ 0x35EB9F2D696CL;
        b = new Object[17];
        c = new String[17];
        Rusherhack$167.a();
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
        String string = "\u00ce2\u00d6,3\u00036\u00cc\u008d~\u00c5V\u00fa=\u00e8\n\b$c\u00ca\u0085\u009d\"\u00c5\u008b\u0010\u00ed\u00b4\u0005\u00cf\u009c\u00fb{\u00e9\u00b7\u0013\u00b0\u00ce\u00a2\u0096\u0099\u00dd";
        int n2 = "\u00ce2\u00d6,3\u00036\u00cc\u008d~\u00c5V\u00fa=\u00e8\n\b$c\u00ca\u0085\u009d\"\u00c5\u008b\u0010\u00ed\u00b4\u0005\u00cf\u009c\u00fb{\u00e9\u00b7\u0013\u00b0\u00ce\u00a2\u0096\u0099\u00dd".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$167.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NORMAL = new Rusherhack$167();
                LOWER_CASE = new Rusherhack$167();
                UPPER_CASE = new Rusherhack$167();
                string58 = Rusherhack$167.field528();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ Rusherhack$167[] field528() {
        long l = a ^ 0x565887BFF850L;
        Rusherhack$167[] enum_061076Array = new Rusherhack$167[3];
        enum_061076Array[3 & 4] = NORMAL;
        enum_061076Array[3 >> 1] = LOWER_CASE;
        enum_061076Array[2] = UPPER_CASE;
        return enum_061076Array;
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
            case 0 -> 38;
            case 1 -> 27;
            case 2 -> 63;
            case 3 -> 49;
            case 4 -> 14;
            case 5 -> 40;
            case 6 -> 20;
            case 7 -> 18;
            case 8 -> 28;
            case 9 -> 16;
            case 10 -> 57;
            case 11 -> 5;
            case 12 -> 35;
            case 13 -> 58;
            case 14 -> 3;
            case 15 -> 45;
            case 16 -> 41;
            case 17 -> 9;
            case 18 -> 46;
            case 19 -> 34;
            case 20 -> 37;
            case 21 -> 62;
            case 22 -> 36;
            case 23 -> 12;
            case 24 -> 43;
            case 25 -> 29;
            case 26 -> 32;
            case 27 -> 50;
            case 28 -> 55;
            case 29 -> 53;
            case 30 -> 25;
            case 31 -> 26;
            case 32 -> 15;
            case 33 -> 24;
            case 34 -> 6;
            case 35 -> 22;
            case 36 -> 7;
            case 37 -> 30;
            case 38 -> 17;
            case 39 -> 8;
            case 40 -> 31;
            case 41 -> 13;
            case 42 -> 11;
            case 43 -> 48;
            case 44 -> 2;
            case 45 -> 33;
            case 46 -> 44;
            case 47 -> 42;
            case 48 -> 52;
            case 49 -> 10;
            case 50 -> 21;
            case 51 -> 51;
            case 52 -> 0;
            case 53 -> 61;
            case 54 -> 39;
            case 55 -> 1;
            case 56 -> 4;
            case 57 -> 54;
            case 58 -> 47;
            case 59 -> 60;
            case 60 -> 59;
            case 61 -> 23;
            case 62 -> 19;
            default -> 56;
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
        Rusherhack$167.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "{8_ C>p7No(<d4";
        objectArray[1] = "\r\u0016!r\u007fW\u0006\u00190=\u0012W\u0006\u0004$";
        objectArray[2] = "]HK\u000b9\u0000VGZDD\u0018E@S\r";
        objectArray[3] = "\u0001\u001b\u0001\f:j\u001d\u0001\u0003P ~\r\u0002HA$v\u000b\u0007\u0012\f!r\u001e\u0005H\u01da";
        objectArray[4] = "_\u0018!\u001aM\u0019v!=\u0000OEl5-\u0003\u0004Th=+\u0006^\u0019m9>\u0004\u0004\u01cf?";
        objectArray[5] = ")$<0\u0000a5>>l\u001au%=u}\u001e}#8/0\u0013d/x.j\u001bx5x4|\u0018q%\"(0\"x'/>l?q5%:y\u0017";
        objectArray[6] = "|\b3]OZ`\u00121\u0001UNp\u0011z\u0010R]vT7\u001cPBr\u00140]\\]t\u000f9\u0016S[=) \u0001TAt95\u0003IZa\u001f";
        objectArray[7] = ">?r\u0019f/\u0017\u0006n\u0003ds\r\u0012~\u0000/b\t\u001ax\u0005u/\f\u001em\u0007/\u01f9^";
        objectArray[8] = "#\u0014P\u00134j(\u001bA\\Ud#\u0010E\u0006";
        objectArray[9] = "-y'-N0xsb<?LPB\u0018\u0014{\n-y'-N0xsb<";
        objectArray[10] = "\u001c\u0006(`T~\u001f@4]Xm\u001dA9\u001aH\u0004@\fl'Km\u0014A0 &=\u0004U=<Vo\u0018S2]C>\u0005\u0001&'@x\u0019<";
        objectArray[11] = "BS:>\u0006<\u001f@1~h+~\u0007}o\u0001f\u000eUai\u000e\u0007GCio\tw\u0015_o`h";
        objectArray[12] = "g\u001c\u0003dT^2\u0016Fu% \u001a\"4Nr/\u0014&4\u0014\u001f\u0005'\r\b.J\u000fb\u001c";
        objectArray[13] = "-T\u0016?J|x^S.;\u027d\u0017\b\f0\u0006>pKV!\\";
        objectArray[14] = "E:3Yh\u0000\u00100vH\u0019\u0488\u007ff)V$B\u0018%sG~:";
        objectArray[15] = "|\u0002sMFO&O\u007fI>\u0005GIdYWH7\u001bx_X)~\rpY_Y,\u0011vV>";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "4_tWnIaU1F\u001f.VfC}H8GeC'%\u0012tN\u007f\u001dp\u00181_";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$167.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$167.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$167.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$167.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$167.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$167.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$167.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$167.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$167.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$167.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$167.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$167.b(583532351067156L, 0L);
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
        Method method = Rusherhack$167.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$167.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$167.a(l, l2);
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
                clazz3 = Rusherhack$167.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$167.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$167.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$167.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$167.b(583532351067156L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$167.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$167.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$167.b(583532351067156L, 0L);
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
            if (c == '\u00e5' || c == 'G' || c == '\u00cc' || c == 'S') {
                field = Rusherhack$167.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e5' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'G' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$167.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'f' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$167.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$167" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$167.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

