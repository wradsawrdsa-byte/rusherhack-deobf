/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.argument.parser.impl;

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
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class DoubleArg
implements IArg<Double> {
    private static final long a = RusherhackImpl47.a(-3133622870456885115L, 8921855660433342000L, MethodHandles.lookup().lookupClass()).a(112843507713913L);
    private static final String c;
    private static final Object[] d;
    private static final String[] e;

    @Override
    public Double parse(CommandProcessingSink commandProcessingSink, String object) {
        long l = a ^ 0x135F6F793BFAL;
        DoubleArg doubleArg = object2;
        Object object2 = object;
        object = doubleArg;
        try {
            return Double.parseDouble((String)object2);
        }
        catch (Throwable throwable) {
            throw new ArgumentException(RusherhackImpl26.field571(c));
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = new Object[11];
        e = new String[11];
        DoubleArg.b();
        long l = a ^ 0x540C96C47008L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("r\u009b~d\u0005\u00b0\u0090\u0000\u00c0\u00a6\u00e6\u00b7>`J\u00e9".getBytes("ISO-8859-1"));
                c = DoubleArg.a(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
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

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (e[n3] != null) {
            return n3;
        }
        Object object = d[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 19;
            case 1 -> 12;
            case 2 -> 6;
            case 3 -> 26;
            case 4 -> 5;
            case 5 -> 60;
            case 6 -> 51;
            case 7 -> 17;
            case 8 -> 61;
            case 9 -> 34;
            case 10 -> 22;
            case 11 -> 59;
            case 12 -> 32;
            case 13 -> 11;
            case 14 -> 52;
            case 15 -> 30;
            case 16 -> 13;
            case 17 -> 43;
            case 18 -> 40;
            case 19 -> 21;
            case 20 -> 46;
            case 21 -> 36;
            case 22 -> 54;
            case 23 -> 63;
            case 24 -> 8;
            case 25 -> 16;
            case 26 -> 57;
            case 27 -> 10;
            case 28 -> 15;
            case 29 -> 9;
            case 30 -> 25;
            case 31 -> 49;
            case 32 -> 35;
            case 33 -> 55;
            case 34 -> 56;
            case 35 -> 41;
            case 36 -> 33;
            case 37 -> 53;
            case 38 -> 4;
            case 39 -> 58;
            case 40 -> 48;
            case 41 -> 45;
            case 42 -> 50;
            case 43 -> 62;
            case 44 -> 3;
            case 45 -> 39;
            case 46 -> 47;
            case 47 -> 38;
            case 48 -> 18;
            case 49 -> 1;
            case 50 -> 37;
            case 51 -> 7;
            case 52 -> 42;
            case 53 -> 28;
            case 54 -> 27;
            case 55 -> 44;
            case 56 -> 23;
            case 57 -> 20;
            case 58 -> 31;
            case 59 -> 2;
            case 60 -> 0;
            case 61 -> 14;
            case 62 -> 29;
            default -> 24;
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
        DoubleArg.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] = "X[\b\u0016\u001a,DA\nJ\u00008TBA[\u0007+R\u0007\fW\u00054VG\u000b\u0016\t+P\\\u0002]\u0006-\u0019Y\u000eJ\u001b<E\u0007\u0006U\u00185\u0019m\u0000M\n5Rh\u001d_";
        objectArray[1] = "7Jhg3\b+Pj;)\u001c;S!*.\u000f=\u0016l&,\u00109Vkg1\u000f7[j:2\u00146_!\n.\u00105Ya-\u0011\u000f7[j:2\u00146_\\ /\u0016";
        objectArray[2] = ".\\F`\u0012(%SW/o06T^f";
        objectArray[3] = "a\\GP<GjSV\u001fVD~_]T";
        objectArray[4] = Double.TYPE;
        DoubleArg.e[4] = "java/lang/Double";
        objectArray[5] = "h@zEN;tZx\u0019T/dY3\bP'b\\iEU#w^3\u00aa";
        objectArray[6] = ",\u0018\u000fs?C'\u0017\u001e<^M,\u001c\u001af";
        objectArray[7] = "\u0013@\u001c&NX\u0010C\u0004d!\u001b@J\u0018pf\u000b)\u0014\u0015%^\u0015BI\u0005q\u0019e\u0013@\u001c&NX\u0010C\u0004d!";
        objectArray[8] = "u{\u000b\\O\u001c2*\u001a\u001f=\u04daN#\nYYN\u007f&\fX\u0003,wdN\u0007_\u001drbO]=";
        objectArray[9] = "#\u0015 \nvA Khhh\u0014?R<hkG'Q*\nnC9)h\u0016*\u0019'\u0018m\u0010+CE\u0013?\u0011+\u0012x\u0010<\ti}";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "`l\\0\u000fOcoDr`\n3x^f,\u0015'hAf`K$8AiQN\"9\u001b\u000bZ\u0002b}U`\u0007\u00126:%";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = DoubleArg.e(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                DoubleArg.d[n] = clazz = Class.forName(e[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = DoubleArg.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = DoubleArg.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = DoubleArg.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = DoubleArg.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = DoubleArg.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = DoubleArg.c(clazz3, string2, clazz2)) != null) {
                    DoubleArg.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = DoubleArg.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        DoubleArg.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = DoubleArg.f(439229734640984L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = DoubleArg.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = DoubleArg.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = DoubleArg.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = e[n];
                int n3 = string2.indexOf(8);
                clazz3 = DoubleArg.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = DoubleArg.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = DoubleArg.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        DoubleArg.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = DoubleArg.f(439229734640984L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = DoubleArg.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        DoubleArg.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = DoubleArg.f(439229734640984L, 0L);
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

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ca' || c == '\u00f6' || c == 'P' || c == 'l') {
                field = DoubleArg.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ca' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f6' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'P' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = DoubleArg.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00aa' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = DoubleArg.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/command/argument/parser/impl/DoubleArg" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(DoubleArg.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

