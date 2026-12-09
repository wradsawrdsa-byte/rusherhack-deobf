/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.AutoCloseableImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl4;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl7 {
    public static final File field541;
    public static final File field327;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public static File invoke42() {
        block11: {
            File file;
            block10: {
                boolean bl;
                File file2;
                block8: {
                    int[] nArray;
                    long l;
                    block9: {
                        l = a ^ 0x77299AF95A5AL;
                        nArray = AutoCloseableImpl.invoke39();
                        long unused0 = 0x54FEB0B8680DA77AL ^ l;
                        file2 = new File(field541, "password");
                        try {
                            try {
                                bl = file2.exists();
                                if (nArray == null) break block8;
                                if (!bl) break block9;
                            }
                            catch (class_151 class_1512) {
                                throw RusherhackImpl7.a(class_1512);
                            }
                            return file2;
                        }
                        catch (class_151 class_1513) {
                            throw RusherhackImpl7.a(class_1513);
                        }
                    }
                    long unused1 = 0x226E2E9D270BBF67L ^ l;
                    file = file2 = new File(field327, RenderImpl4.invoke117("<enc:5f8cd1e5>"));
                    try {
                        if (nArray == null) break block10;
                        bl = file.exists();
                    }
                    catch (class_151 class_1514) {
                        throw RusherhackImpl7.a(class_1514);
                    }
                }
                if (!bl) break block11;
                file = file2;
            }
            return file;
        }
        return null;
    }

    public static File invoke() {
        block11: {
            File file;
            block10: {
                boolean bl;
                File file2;
                block8: {
                    int[] nArray;
                    long l;
                    block9: {
                        l = a ^ 0x62B537AE219AL;
                        nArray = AutoCloseableImpl.invoke39();
                        long unused0 = 0x4697B4A38DF67AD7L ^ l;
                        file2 = new File(field541, "username");
                        try {
                            try {
                                bl = file2.exists();
                                if (nArray == null) break block8;
                                if (!bl) break block9;
                            }
                            catch (class_151 class_1512) {
                                throw RusherhackImpl7.a(class_1512);
                            }
                            return file2;
                        }
                        catch (class_151 class_1513) {
                            throw RusherhackImpl7.a(class_1513);
                        }
                    }
                    long unused1 = 0x94E8BBD81BDBD12L ^ l;
                    file = file2 = new File(field327, RenderImpl4.invoke117("<enc:685d9816>"));
                    try {
                        if (nArray == null) break block10;
                        bl = file.exists();
                    }
                    catch (class_151 class_1514) {
                        throw RusherhackImpl7.a(class_1514);
                    }
                }
                if (!bl) break block11;
                file = file2;
            }
            return file;
        }
        return null;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x72EC;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/RusherhackImpl7", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes("ISO-8859-1");
            RusherhackImpl7.c[n2] = RusherhackImpl7.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RusherhackImpl7.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/RusherhackImpl7" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 51;
            case 1 -> 32;
            case 2 -> 27;
            case 3 -> 47;
            case 4 -> 58;
            case 5 -> 53;
            case 6 -> 48;
            case 7 -> 45;
            case 8 -> 25;
            case 9 -> 52;
            case 10 -> 42;
            case 11 -> 17;
            case 12 -> 5;
            case 13 -> 40;
            case 14 -> 19;
            case 15 -> 41;
            case 16 -> 30;
            case 17 -> 8;
            case 18 -> 50;
            case 19 -> 36;
            case 20 -> 28;
            case 21 -> 60;
            case 22 -> 14;
            case 23 -> 63;
            case 24 -> 0;
            case 25 -> 46;
            case 26 -> 22;
            case 27 -> 15;
            case 28 -> 10;
            case 29 -> 29;
            case 30 -> 59;
            case 31 -> 62;
            case 32 -> 7;
            case 33 -> 26;
            case 34 -> 31;
            case 35 -> 61;
            case 36 -> 37;
            case 37 -> 9;
            case 38 -> 35;
            case 39 -> 11;
            case 40 -> 43;
            case 41 -> 49;
            case 42 -> 38;
            case 43 -> 4;
            case 44 -> 20;
            case 45 -> 23;
            case 46 -> 13;
            case 47 -> 21;
            case 48 -> 55;
            case 49 -> 34;
            case 50 -> 18;
            case 51 -> 6;
            case 52 -> 33;
            case 53 -> 39;
            case 54 -> 1;
            case 55 -> 12;
            case 56 -> 16;
            case 57 -> 56;
            case 58 -> 54;
            case 59 -> 44;
            case 60 -> 2;
            case 61 -> 24;
            case 62 -> 57;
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
        RusherhackImpl7.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "XzA!v\u000eD`C}l\u001aTc\blh\u0012RfR!m\u0016Gd\b}a\u0015SmT!\u011d";
        objectArray[1] = "\u0019y\u0016\u0018QD\u0012v\u0007W,\\\u0001q\u000e\u001e";
        objectArray[2] = ")D\u0012\u0005S\u001e7L\bJ1\u0004 D\b\u0001";
        objectArray[3] = " (Q\u001fPI%ga\u0017\u0012E";
        objectArray[4] = "\u0012V*Q\fO\u000eL(\r\u0016[\u001eOc\u001c\u0012S\u0018J9Q\u001fJ\u0014\n8\u000b\u0017V\u000e\n\u0004\u0011\u000eO\tf8\u0016\u0012^\u0018V";
        objectArray[5] = "M\u000bH\u007f\neF\u0004Y0wpT\u001e[s";
        objectArray[6] = "\u0015\u0010l7][\u001e\u001f}x0_\u001e\u0003I3\u0002B\u001a\u001fy3";
        objectArray[7] = Boolean.TYPE;
        RusherhackImpl7.f[7] = "java/lang/Boolean";
        objectArray[8] = "marG[\\q{p\u001bAHax;\nE@g}aG\u050a";
        objectArray[9] = "\u001c\u0006-C9S\u0000\u001c/\u001f#G\u0010\u001fd\u000e'O\u0016\u001a>C\u0250";
        objectArray[10] = "|\u0019";
        objectArray[11] = "F\u000e/he0F\u000e84i?\\E8*i*[4js9";
        objectArray[12] = "\u0002;gd2\u0018\t4v+S\u0016\u0002?rq";
        objectArray[13] = "\u001bjHE9F[z\u0014V\u0001\u04f1&)\u0019XdM\u001ayK\bd";
        objectArray[14] = "k\bT/zN:\bVC\u04f91>VT/~Vl\u0018\u0013*\u001c\b6Y\u0006!{Zx\u001e\u0003C";
        objectArray[15] = "P'GA\u00076\u0002i\u0000De-\u000eR\u001eR\b+\"\u007f\u0002@eh\u0015}FB\u001e;\u0000o\u001a-\\`Wz\u001bJ\u000e.\u0010\u007fy";
        objectArray[16] = "OO\\a9(\u001f\u001d\fa@o\u0018\u0007U~)h\u0012\u0005<=q*\u0019\u001d[o?m\u001c";
        objectArray[17] = "eZM_aQ'D\u0013Q\fE_\u001dB\u001f`\u000b8O\fXeif\u0015MMn\u000e4[\nH\f";
        objectArray[18] = "\\\u0004\u0003E#:\fVSEZk\u0016U\u0018\\!\u0006[_\u0002Yga\u000bP\r_Z";
        objectArray[19] = "\u0007R@\u001fwcV\n\u0001D\u0019jV\u0015a\u0002~}V\u0013E\t\u0019<\nWU\u001a~nD\u0010Px 4\u0005\u0005[\u001frzB\u00009";
        objectArray[20] = "e)&!\\\u00037ga$>\u000f;~d$_\u0002'\u0018$(C\u001b6|%)\u000e\u000e\\%s,GY;u|#Ad";
        objectArray[21] = "\"mY\u0006r\u000bf+_\u0016\u0013\u0261\u001c)O\u0017~\rajC\u0017/`";
        objectArray[22] = "TH \u000f[,\u0005\u0010aT5%\u0005\u000f4\u000eKJQBg\u0004W-\u0003\f \u00015sYM5\nR!\u0017\n0h";
        objectArray[23] = "nyM'\u001eJ=l_{qk\u0010Bz\u0018HM<:Ic\u001bX.f";
        objectArray[24] = "qH\u0013\u007fY\u00171XOla\u02c2L\u000bBb\u0004\u001cp[\u00102\u0004";
        Object[] objectArray2 = objectArray;
        objectArray[25] = "G b\u0010&Z\u00070>\u0003\u001eAzfzReE\u0015):\u0000l(E <\u0016sG\n`n\u001f\u001e";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl7.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl7.e[n] = clazz = Class.forName(f[n]);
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
        Field field = RusherhackImpl7.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl7.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RusherhackImpl7.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl7.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl7.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl7.a(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl7.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl7.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl7.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl7.b(849130707050004L, 0L);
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
        Method method = RusherhackImpl7.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl7.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RusherhackImpl7.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl7.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl7.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl7.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl7.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl7.b(849130707050004L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl7.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl7.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl7.b(849130707050004L, 0L);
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
            if (c == '\u00d3' || c == '\u00f1' || c == '\u00e4' || c == '\u00fe') {
                field = RusherhackImpl7.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f1' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl7.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'C' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl7.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/RusherhackImpl7" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl7.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle1() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl7.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

