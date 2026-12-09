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

public final class Rusherhack$202
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$202[] method15;
    public static final /* enum */ Rusherhack$202 TICK_LENGTH;
    public static final /* enum */ Rusherhack$202 TICKS;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$202() {
        int n2 = n;
        Rusherhack$202 enum_56844A = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-6164356800984359778L, 5338287386646480648L, MethodHandles.lookup().lookupClass()).a(17211264772371L);
        long l = a ^ 0x330FC88ABADCL;
        b = new Object[16];
        c = new String[16];
        Rusherhack$202.a();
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
        String string = "m\r\u00c6\u00ef~=\u00b4\u00df\u0010l\u00a0\u00fb\u00be\u00b3\u00aeo\u00de\u00d6\u008a%.>\u0015\u0003\u0086";
        int n2 = "m\r\u00c6\u00ef~=\u00b4\u00df\u0010l\u00a0\u00fb\u00be\u00b3\u00aeo\u00de\u00d6\u008a%.>\u0015\u0003\u0086".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$202.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                TICKS = new Rusherhack$202();
                TICK_LENGTH = new Rusherhack$202();
                method15 = Rusherhack$202.field312();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$202[] values() {
        long l = a ^ 0x7CA191964745L;
        return (Rusherhack$202[])method15.clone();
    }

    private static /* synthetic */ Rusherhack$202[] field312() {
        long l = a ^ 0xD9FA0FF169L;
        Rusherhack$202[] enum_56844AArray = new Rusherhack$202[2];
        enum_56844AArray[3 >> 2] = TICKS;
        enum_56844AArray[4 ^ 5] = TICK_LENGTH;
        return enum_56844AArray;
    }

    public static Rusherhack$202 valueOf(String string) {
        long l = a ^ 0x5B74D29C8B4AL;
        return (Rusherhack$202)((Object)Rusherhack$202.a("z", Rusherhack$202.class, (Object)string, (long)-3780997972211310759L, (long)l));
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
            case 0 -> 0;
            case 1 -> 29;
            case 2 -> 24;
            case 3 -> 40;
            case 4 -> 36;
            case 5 -> 23;
            case 6 -> 4;
            case 7 -> 22;
            case 8 -> 49;
            case 9 -> 37;
            case 10 -> 10;
            case 11 -> 2;
            case 12 -> 57;
            case 13 -> 26;
            case 14 -> 25;
            case 15 -> 3;
            case 16 -> 56;
            case 17 -> 58;
            case 18 -> 61;
            case 19 -> 48;
            case 20 -> 27;
            case 21 -> 19;
            case 22 -> 1;
            case 23 -> 16;
            case 24 -> 15;
            case 25 -> 34;
            case 26 -> 35;
            case 27 -> 51;
            case 28 -> 20;
            case 29 -> 55;
            case 30 -> 54;
            case 31 -> 50;
            case 32 -> 38;
            case 33 -> 32;
            case 34 -> 52;
            case 35 -> 46;
            case 36 -> 45;
            case 37 -> 41;
            case 38 -> 63;
            case 39 -> 60;
            case 40 -> 21;
            case 41 -> 7;
            case 42 -> 5;
            case 43 -> 9;
            case 44 -> 39;
            case 45 -> 59;
            case 46 -> 33;
            case 47 -> 28;
            case 48 -> 53;
            case 49 -> 11;
            case 50 -> 12;
            case 51 -> 17;
            case 52 -> 6;
            case 53 -> 30;
            case 54 -> 13;
            case 55 -> 14;
            case 56 -> 47;
            case 57 -> 31;
            case 58 -> 43;
            case 59 -> 42;
            case 60 -> 62;
            case 61 -> 44;
            case 62 -> 18;
            default -> 8;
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
        Rusherhack$202.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "UP[<R7IJY`H#YI\u0012qL+_LH<I/JN\u0012\u038d";
        objectArray[1] = "sTpqO1ZmlkMm@y|h\u0006|Dqzm\\1Auoo\u0006\u0380\u0013";
        objectArray[2] = "v\u0019\u001d?c\u0005j\u0003\u001fcy\u0011z\u0000Tr}\u0019|\u0005\u000e?p\u0000pE\u000fx?\u0007p\u0005\u001e~f^z\u0004\u0014et\bmE9~\u007f\u0004|\u0013\u000ePr\u0004p\u0004\u0014";
        objectArray[3] = "urZd)#~}K+T;mzBb";
        objectArray[4] = "\u0000!&*Ln\u001c;$vVz\f8ogQi\n}#mP\u007fA\u0011(jZV\u000e= c[i-22a";
        objectArray[5] = "\fJ\u00111b\u0002%s\r+`^?g\u001d(+O;o\u001b-q\u0002>k\u000e/+\u03b3l";
        objectArray[6] = "$_BAM\u0007/PS\u000e&\u0005;S";
        objectArray[7] = "\u0003s4\u0012k+\b|%]\u0006+\ba1";
        objectArray[8] = ",1QEL\n'>@\n-\u0004,5DP";
        objectArray[9] = ",jD\u0013YSj,\\C6\u0011\u0017jA@S\u0002joY\u0016H=-7\u001e\u001d\t@(/H\u00066";
        objectArray[10] = ":V\u0012L5\u001bdH\u001as\u0019&Ny8sz\u000bt\u0005\u0013\u000f$\u0015|";
        objectArray[11] = "\u0017[[2\tcIES\r%^ct}I4Ygkj\rFsY\bZq\u0018mQ";
        objectArray[12] = "2iP\u001bT(j\u007fC\u001d.,gbU\u0016i<\u000e:X\u0018P)bv\u0015\u0002WR4a\u0010\u001e\u0011/1yF\u0005.na~H\u0001T6wmN{";
        objectArray[13] = "H|\u0013m3\u0018\u0016b\u001bR\u02dddLt\u00022r\u001bH`\u0019)C";
        objectArray[14] = "w\n\u0002\u001d4X3_\u000b@\f\u0018M\b\u000b\u0018i\u000b0\r\u0013Nr4wUTE3IrM\u0002^\f";
        Object[] objectArray2 = objectArray;
        objectArray[15] = ")>\u001f-fww \u0017\u0012\u0184\u000b-6\u000er't)\"\u0015i";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$202.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$202.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$202.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$202.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$202.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$202.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$202.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$202.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$202.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$202.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$202.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$202.b(579956043351310L, 0L);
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
        Method method = Rusherhack$202.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$202.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$202.a(l, l2);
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
                clazz3 = Rusherhack$202.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$202.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$202.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$202.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$202.b(579956043351310L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$202.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$202.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$202.b(579956043351310L, 0L);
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
            if (c == '\u00ed' || c == '\u00ca' || c == 'w' || c == 'N') {
                field = Rusherhack$202.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ed' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ca' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'w' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$202.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'b' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$202.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$202" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$202.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

