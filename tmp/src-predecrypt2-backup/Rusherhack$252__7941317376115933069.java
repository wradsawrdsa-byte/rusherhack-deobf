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

public final class Rusherhack$252
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$252 NONE;
    public static final /* enum */ Rusherhack$252 ENABLED;
    private static final /* synthetic */ Rusherhack$252[] invoke35;
    public static final /* enum */ Rusherhack$252 DISABLED;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$252 valueOf(String string) {
        long l = a ^ 0x51123EA9A21AL;
        return (Rusherhack$252)((Object)Rusherhack$252.a("m", Rusherhack$252.class, (Object)string, (long)8113502578805796195L, (long)l));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(2789395539863676293L, 6397275467699516907L, MethodHandles.lookup().lookupClass()).a(90970756435331L);
        long l = a ^ 0x66C7862A4109L;
        b = new Object[17];
        c = new String[17];
        Rusherhack$252.a();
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
        String string = "\u00d5\u00db\u008bz%h\u0003r\bq\u00c2\u0018\u00c8\u00dd\u00d8\u0089L\u0010\u00c7/\u009d\u00a5L\u00a9\u00db^_\u00dcCR\u00b2\u00fa\u00d3\u00eb";
        int n2 = "\u00d5\u00db\u008bz%h\u0003r\bq\u00c2\u0018\u00c8\u00dd\u00d8\u0089L\u0010\u00c7/\u009d\u00a5L\u00a9\u00db^_\u00dcCR\u00b2\u00fa\u00d3\u00eb".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$252.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NONE = new Rusherhack$252();
                ENABLED = new Rusherhack$252();
                DISABLED = new Rusherhack$252();
                invoke35 = Rusherhack$252.string17();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private Rusherhack$252() {
        int n2 = n;
        Rusherhack$252 enum_A41BDB = this;
    }

    public static Rusherhack$252[] values() {
        long l = a ^ 0x561837FB0DE1L;
        return (Rusherhack$252[])invoke35.clone();
    }

    private static /* synthetic */ Rusherhack$252[] string17() {
        long l = a ^ 0x4F41D07E1217L;
        Rusherhack$252[] enum_A41BDBArray = new Rusherhack$252[3];
        enum_A41BDBArray[2 & 5] = NONE;
        enum_A41BDBArray[5 >> 2] = ENABLED;
        enum_A41BDBArray[2] = DISABLED;
        return enum_A41BDBArray;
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
            case 0 -> 8;
            case 1 -> 33;
            case 2 -> 55;
            case 3 -> 4;
            case 4 -> 9;
            case 5 -> 0;
            case 6 -> 32;
            case 7 -> 21;
            case 8 -> 14;
            case 9 -> 40;
            case 10 -> 17;
            case 11 -> 47;
            case 12 -> 6;
            case 13 -> 26;
            case 14 -> 50;
            case 15 -> 43;
            case 16 -> 60;
            case 17 -> 25;
            case 18 -> 11;
            case 19 -> 10;
            case 20 -> 38;
            case 21 -> 27;
            case 22 -> 13;
            case 23 -> 41;
            case 24 -> 30;
            case 25 -> 44;
            case 26 -> 34;
            case 27 -> 23;
            case 28 -> 51;
            case 29 -> 12;
            case 30 -> 35;
            case 31 -> 20;
            case 32 -> 31;
            case 33 -> 16;
            case 34 -> 49;
            case 35 -> 24;
            case 36 -> 22;
            case 37 -> 52;
            case 38 -> 46;
            case 39 -> 48;
            case 40 -> 18;
            case 41 -> 37;
            case 42 -> 7;
            case 43 -> 39;
            case 44 -> 1;
            case 45 -> 58;
            case 46 -> 3;
            case 47 -> 54;
            case 48 -> 63;
            case 49 -> 19;
            case 50 -> 5;
            case 51 -> 42;
            case 52 -> 61;
            case 53 -> 59;
            case 54 -> 2;
            case 55 -> 36;
            case 56 -> 62;
            case 57 -> 29;
            case 58 -> 56;
            case 59 -> 57;
            case 60 -> 53;
            case 61 -> 28;
            case 62 -> 15;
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
        Rusherhack$252.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = ">\u001b\u001a\u0000\u001f]5\u0014\u000bOt_!\u0017";
        objectArray[1] = "\u0006qo2O\u0016\r~~}\"\u0016\rcj";
        objectArray[2] = "-X\u0010\tt5&W\u0001F\t-5P\b\u000f";
        objectArray[3] = "\u00106k5iN\f,iisZ\u001c/\"xwR\u001a*x5rV\u000f(\"\u03fc";
        objectArray[4] = "7+=\"+\u001b\u001e\u0012!8)G\u0004\u00061;bV\u0000\u000e7>8\u001b\u0005\n\"<b\u03d2W";
        objectArray[5] = "\u0002K\u00104QJ\u001eQ\u0012hK^\u000eRYyOV\bW\u00034BO\u0004\u0017\u0002nJS\u001e\u0017>nFR8M\u001evP";
        objectArray[6] = "\b\u001e'J\u0017X\u0014\u0004%\u0016\rL\u0004\u0007n\u0007\tD\u0002\u00024J\f@\u0017\u0000n\u0016\u0000C\u0003\t2J\u0544";
        objectArray[7] = "f\u0001x\u0015-\u007fO8d\u000f/#U,t\fd2Q$r\t>\u007fT g\u000bd\u03b6\u0006";
        objectArray[8] = "N1H$\u00129E>Yks7N5]1";
        objectArray[9] = "\u0003G\f8\u001c\u0017SF\toc;\u007fey\u0016.:9\u0016Xm\t\tXFYh^";
        objectArray[10] = "UCUW0,\\EA>s\"Z\u0000IycK\u0007M\u001d\u000fq4\u000f\u0003\u001b\u0007\rrPAUEquZD\u0018>fuO\u0014\u0019Yos[}";
        objectArray[11] = "d\u0016_zr/ \u0012\u001bh\t3X\u0015H9xd$\u0012B<5\u001faB\u001atrcfH\u001f9\t";
        objectArray[12] = "d/.NK^4.+\u00194\u011e^y\u007fUO\u0002/uc_X?";
        objectArray[13] = "Ugv\nT`\u0011`zP*\u01e9i2v\n[~\u00155|\u000f\u0016\u0005Pe$GQyWo!\n*";
        objectArray[14] = "\r_(\u0003\fh]^-TsEvo^#7D{4-\u0002LcHU}\u0003I4";
        objectArray[15] = "\u0012LS/S8BMVx,\u01b6(\u001a\u00024WdY\u0016\u001e>@";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "G\rA\u0007\u0002-\u0017\fDP}\n: 3mG'B\f\u0001\f\u0017&G[";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$252.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$252.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$252.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$252.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$252.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$252.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$252.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$252.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$252.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$252.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$252.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$252.b(627478315792135L, 0L);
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
        Method method = Rusherhack$252.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$252.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$252.a(l, l2);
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
                clazz3 = Rusherhack$252.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$252.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$252.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$252.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$252.b(627478315792135L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$252.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$252.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$252.b(627478315792135L, 0L);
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
            if (c == '\u00e8' || c == '\u00fd' || c == 'J' || c == 'Q') {
                field = Rusherhack$252.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e8' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fd' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'J' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$252.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'm' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$252.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$252" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$252.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

