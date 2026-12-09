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

public final class Rusherhack$268
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$268[] field253;
    public static final /* enum */ Rusherhack$268 NORMAL;
    public static final /* enum */ Rusherhack$268 FILL;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$268 valueOf(String string) {
        long l = a ^ 0xD43D67BAD58L;
        return (Rusherhack$268)((Object)Rusherhack$268.a("K", Rusherhack$268.class, (Object)string, (long)-9035947139016696202L, (long)l));
    }

    public static Rusherhack$268[] values() {
        long l = a ^ 0x2DE60FA76DE3L;
        return (Rusherhack$268[])field253.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(1601734037411436184L, 1514399878072178074L, MethodHandles.lookup().lookupClass()).a(62422223505029L);
        long l = a ^ 0x36D265C1B9B1L;
        b = new Object[16];
        c = new String[16];
        Rusherhack$268.a();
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
        String string = "\u001bf\u00a5U\u009b\u0080e\u0091\bCO\u00fa\u008ey\u008b\u00e6\u00c9";
        int n2 = "\u001bf\u00a5U\u009b\u0080e\u0091\bCO\u00fa\u008ey\u008b\u00e6\u00c9".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$268.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NORMAL = new Rusherhack$268();
                FILL = new Rusherhack$268();
                field253 = Rusherhack$268.field78();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private Rusherhack$268() {
        int n2 = n;
        Rusherhack$268 enum_BB40E5 = this;
    }

    private static /* synthetic */ Rusherhack$268[] field78() {
        long l = a ^ 0x598C7B8FDB45L;
        Rusherhack$268[] enum_BB40E5Array = new Rusherhack$268[2];
        enum_BB40E5Array[5 >> 3] = NORMAL;
        enum_BB40E5Array[2 ^ 3] = FILL;
        return enum_BB40E5Array;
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
            case 0 -> 34;
            case 1 -> 3;
            case 2 -> 53;
            case 3 -> 61;
            case 4 -> 41;
            case 5 -> 42;
            case 6 -> 48;
            case 7 -> 40;
            case 8 -> 27;
            case 9 -> 20;
            case 10 -> 0;
            case 11 -> 38;
            case 12 -> 18;
            case 13 -> 32;
            case 14 -> 57;
            case 15 -> 4;
            case 16 -> 9;
            case 17 -> 62;
            case 18 -> 1;
            case 19 -> 44;
            case 20 -> 28;
            case 21 -> 2;
            case 22 -> 46;
            case 23 -> 50;
            case 24 -> 58;
            case 25 -> 43;
            case 26 -> 29;
            case 27 -> 63;
            case 28 -> 7;
            case 29 -> 17;
            case 30 -> 33;
            case 31 -> 5;
            case 32 -> 51;
            case 33 -> 56;
            case 34 -> 22;
            case 35 -> 60;
            case 36 -> 49;
            case 37 -> 19;
            case 38 -> 10;
            case 39 -> 39;
            case 40 -> 45;
            case 41 -> 11;
            case 42 -> 16;
            case 43 -> 55;
            case 44 -> 6;
            case 45 -> 36;
            case 46 -> 23;
            case 47 -> 21;
            case 48 -> 26;
            case 49 -> 25;
            case 50 -> 59;
            case 51 -> 52;
            case 52 -> 12;
            case 53 -> 54;
            case 54 -> 30;
            case 55 -> 15;
            case 56 -> 47;
            case 57 -> 14;
            case 58 -> 24;
            case 59 -> 35;
            case 60 -> 37;
            case 61 -> 13;
            case 62 -> 31;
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
        Rusherhack$268.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "X8pA7yD\"r\u001d-mT!9\f)eR$cA,aG&9\u001d bS/eA\u0228";
        objectArray[1] = "+\u0017@\u00031: \u0018QLL\"3\u001fX\u0005";
        objectArray[2] = "ApfEeV]jd\u0019\u007fBMi/\b{JKluE~N^n/\u04d8";
        objectArray[3] = "q\u0011hlYvX(tv[*B<du\u0010;F4bpJvC0wr\u0010\u04eb\u0011";
        objectArray[4] = "!Hc \u001fW=Ra|\u0005C-Q*m\u0002P+\u0014ax\bL:\u0014w{\u000fQ-Hml\b\f\u001dOf}\u000eP'Xa|/C=_";
        objectArray[5] = "\u001fk-H+\u001c6R1R)@,F!QbQ(N'T8\u001c-J2Vb\u0481\u007f";
        objectArray[6] = "IF\u0011\u0002y2BI\u0000M\u00120VJ";
        objectArray[7] = "P/;\u001bTb[ *T9b[=>";
        objectArray[8] = "\u007f\nTPu't\u0005E\u001f\u0014)\u007f\u000eAE";
        objectArray[9] = "[84\u0010\u000bw\u0019zg/\u0241N\u0010e8\u0011\u0016<\u001am>/\u0016(\u0003=+]\u001c \u0005\u0003";
        objectArray[10] = "E{a\u0018E?\u0003\u007f+D!\u0151|)aFQx\u0000~k\u0011\u001aC";
        objectArray[11] = "\"Wp7g\u000ex\u001bvd\rOw\u0003fdJ_\u001eZ+e<\u000bl\u0018~fq1l\u0001z7\u007fCf\t|\t1\u0001uYq6kMs\n\u001b";
        objectArray[12] = "\u0004Su\u0011{;BW?M\u001f\t|y\u000bw&)\u0007[+\u000b`-M\u0007";
        objectArray[13] = "p1Mxf\u001d65\u0007$\u0002\u0255IcM&rZ54Gq9";
        objectArray[14] = "Y%%\u0018Fi\u001f!oD\"S'\u0011Z7f\u0015Y%%\u0018Fi\u001f!oD";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "Yt\u0017G-2\f$G\u0014Lob?HIr1\u00105@OL1\u0004,\u0010Z>;\f*.";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$268.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$268.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$268.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$268.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$268.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$268.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$268.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$268.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$268.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$268.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$268.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$268.b(591716475749883L, 0L);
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
        Method method = Rusherhack$268.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$268.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$268.a(l, l2);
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
                clazz3 = Rusherhack$268.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$268.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$268.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$268.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$268.b(591716475749883L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$268.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$268.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$268.b(591716475749883L, 0L);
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
            if (c == '\u00df' || c == '\u00db' || c == 'n' || c == '\u00dc') {
                field = Rusherhack$268.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00df' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00db' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'n' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$268.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$268.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$268" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$268.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

