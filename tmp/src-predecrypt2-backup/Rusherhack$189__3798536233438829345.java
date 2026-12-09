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

public final class Rusherhack$189
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$189 LINES;
    private static final /* synthetic */ Rusherhack$189[] field466;
    public static final /* enum */ Rusherhack$189 QUADS;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$189[] values() {
        long l = a ^ 0x663876DB0CADL;
        return (Rusherhack$189[])field466.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-3399384474043332607L, -5460808619070402743L, MethodHandles.lookup().lookupClass()).a(177245405904638L);
        long l = a ^ 0x67A3D793343DL;
        b = new Object[16];
        c = new String[16];
        Rusherhack$189.a();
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
        String string = "\u0090\u0019\u00e0\u00d2\u00ee\u009d\u00c5\u009d\b\u00a9\u00a1\u009a\u0001B\u0006\u009f\u00c4";
        int n2 = "\u0090\u0019\u00e0\u00d2\u00ee\u009d\u00c5\u009d\b\u00a9\u00a1\u009a\u0001B\u0006\u009f\u00c4".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$189.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                LINES = new Rusherhack$189();
                QUADS = new Rusherhack$189();
                field466 = Rusherhack$189.string114();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private Rusherhack$189() {
        int n2 = n;
        Rusherhack$189 enum_389E80 = this;
    }

    public static Rusherhack$189 valueOf(String string) {
        long l = a ^ 0x72D5B2E9FCA0L;
        return (Rusherhack$189)((Object)Rusherhack$189.a("v", Rusherhack$189.class, (Object)string, (long)-4451364025251599342L, (long)l));
    }

    private static /* synthetic */ Rusherhack$189[] string114() {
        long l = a ^ 0x7B5551434BC3L;
        Rusherhack$189[] enum_389E80Array = new Rusherhack$189[2];
        enum_389E80Array[5 >> 3] = LINES;
        enum_389E80Array[4 ^ 5] = QUADS;
        return enum_389E80Array;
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
            case 0 -> 13;
            case 1 -> 63;
            case 2 -> 8;
            case 3 -> 51;
            case 4 -> 26;
            case 5 -> 23;
            case 6 -> 42;
            case 7 -> 41;
            case 8 -> 7;
            case 9 -> 31;
            case 10 -> 56;
            case 11 -> 59;
            case 12 -> 60;
            case 13 -> 25;
            case 14 -> 24;
            case 15 -> 10;
            case 16 -> 32;
            case 17 -> 9;
            case 18 -> 47;
            case 19 -> 57;
            case 20 -> 61;
            case 21 -> 38;
            case 22 -> 22;
            case 23 -> 17;
            case 24 -> 53;
            case 25 -> 16;
            case 26 -> 33;
            case 27 -> 12;
            case 28 -> 46;
            case 29 -> 3;
            case 30 -> 40;
            case 31 -> 48;
            case 32 -> 55;
            case 33 -> 29;
            case 34 -> 6;
            case 35 -> 58;
            case 36 -> 30;
            case 37 -> 27;
            case 38 -> 45;
            case 39 -> 35;
            case 40 -> 43;
            case 41 -> 0;
            case 42 -> 49;
            case 43 -> 28;
            case 44 -> 62;
            case 45 -> 44;
            case 46 -> 34;
            case 47 -> 2;
            case 48 -> 52;
            case 49 -> 50;
            case 50 -> 54;
            case 51 -> 1;
            case 52 -> 37;
            case 53 -> 19;
            case 54 -> 39;
            case 55 -> 11;
            case 56 -> 4;
            case 57 -> 5;
            case 58 -> 21;
            case 59 -> 14;
            case 60 -> 20;
            case 61 -> 36;
            case 62 -> 18;
            default -> 15;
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
        Rusherhack$189.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "5)\u00190]t)3\u001blG`90P}Ch?5\n0Fl*7P\u0442";
        objectArray[1] = "\u000bF@$'?\"\u007f\\>%c8kL=nr<cJ84?9g_:n\u044dk";
        objectArray[2] = "bL\u001dNfEiC\f\u0001\rG}@";
        objectArray[3] = "\fg\u001e8VD\u0007h\u000fw;D\u0007u\u001b";
        objectArray[4] = "\u0016z/n C\u001du>!][\u000er7h";
        objectArray[5] = "X[V\u0019m\u0006DATEw\u0012TB\u001fTs\u001aRGE\u0019v\u001eGE\u001fEz\u001dSLC\u0019\u0106";
        objectArray[6] = "}t2\u001a1+an0F+?qm{W/7wh!\u001a\".{( ]m){h1[4pEo;P,)Qi;@&0fN4Z'2wt\u0017U0;";
        objectArray[7] = "6X\u0007\u001buG\u001fa\u001b\u0001w\u001b\u0005u\u000b\u0002<\n\u0001}\r\u0007fG\u0004y\u0018\u0005<\u0435V";
        objectArray[8] = "%CCLvP.LR\u0003\u0017^%GVY";
        objectArray[9] = "\"\u0012~L9\u0003kR{SX\u0494\u0019R#E1\u0001aQe^!q\"UvE(\t!\u0013mUX";
        objectArray[10] = "BlL\r0e\ne\\\u0007Ix\u0012j]\u0004\u000eh{4B\u0019w8KwYU%\u0006@2I\u00009~CtR\u0010I?\u0019bD\u0010*w\u0010rNi";
        objectArray[11] = "5\u000edl\u0015t0\rv\u000b\u0439MdVkg\u0007\";\u0007|p";
        objectArray[12] = "\u000e\r\u000eY3)\u000b\u000e\u001c>\u0004M+'(>1v\u001f\f\u001d\u00074u\r";
        objectArray[13] = "\u0019XWDsYYV\u0016_\u001d\u0012%\u0006QHtN]\u0005\u0017Sd>\u001e\u0001\u0004HmF\u001dG\u001fX\u001d";
        objectArray[14] = "L$-N\u001aiI'?)\u0424P\u001d|\"E\b?B-5Rt";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\u001a\f7\u0006<{\u001f\u000f%a\u0016\u00030'\u0011a>$\u000b\r$X;'\u0019";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$189.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$189.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$189.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$189.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$189.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$189.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$189.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$189.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$189.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$189.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$189.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$189.b(607195326138484L, 0L);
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
        Method method = Rusherhack$189.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$189.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$189.a(l, l2);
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
                clazz3 = Rusherhack$189.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$189.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$189.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$189.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$189.b(607195326138484L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$189.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$189.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$189.b(607195326138484L, 0L);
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
            if (c == 'x' || c == '\u00cd' || c == 'L' || c == 'c') {
                field = Rusherhack$189.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'x' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cd' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'L' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$189.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'v' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$189.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$189" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$189.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

