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

public final class Rusherhack$280
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$280 RELATIONS;
    private static final /* synthetic */ Rusherhack$280[] field618;
    public static final /* enum */ Rusherhack$280 STATIC;
    public static final /* enum */ Rusherhack$280 DYNAMIC;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$280 valueOf(String string) {
        long l = a ^ 0x2D1979F935E2L;
        return (Rusherhack$280)((Object)Rusherhack$280.a("e", Rusherhack$280.class, (Object)string, (long)5218954754955441162L, (long)l));
    }

    private Rusherhack$280() {
        int n2 = n;
        Rusherhack$280 enum_CC76AD = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(432916856870912792L, 2898455943615524401L, MethodHandles.lookup().lookupClass()).a(187173618091807L);
        long l = a ^ 0x6663E9D6FEA2L;
        b = new Object[17];
        c = new String[17];
        Rusherhack$280.a();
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
        String string = "\u00ea\u0096\u00eb\u00c3\u00dclI\u00f6\u00bf\u00ees\u00f8\u00b2\u00d3t\u000b\b\u000f7\u00ff\u008aQ\u0004\u0087\u008c\b\u00e6\u00d4+\u000bby\u0096-";
        int n2 = "\u00ea\u0096\u00eb\u00c3\u00dclI\u00f6\u00bf\u00ees\u00f8\u00b2\u00d3t\u000b\b\u000f7\u00ff\u008aQ\u0004\u0087\u008c\b\u00e6\u00d4+\u000bby\u0096-".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$280.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                STATIC = new Rusherhack$280();
                DYNAMIC = new Rusherhack$280();
                RELATIONS = new Rusherhack$280();
                field618 = Rusherhack$280.field143();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$280[] values() {
        long l = a ^ 0x4EC7E651C2DAL;
        return (Rusherhack$280[])field618.clone();
    }

    private static /* synthetic */ Rusherhack$280[] field143() {
        long l = a ^ 0xBF091A5F6F6L;
        Rusherhack$280[] enum_CC76ADArray = new Rusherhack$280[3];
        enum_CC76ADArray[3 ^ 3] = STATIC;
        enum_CC76ADArray[3 & 5] = DYNAMIC;
        enum_CC76ADArray[2] = RELATIONS;
        return enum_CC76ADArray;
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
            case 0 -> 28;
            case 1 -> 41;
            case 2 -> 14;
            case 3 -> 60;
            case 4 -> 6;
            case 5 -> 52;
            case 6 -> 10;
            case 7 -> 40;
            case 8 -> 38;
            case 9 -> 20;
            case 10 -> 5;
            case 11 -> 29;
            case 12 -> 44;
            case 13 -> 24;
            case 14 -> 55;
            case 15 -> 62;
            case 16 -> 56;
            case 17 -> 53;
            case 18 -> 46;
            case 19 -> 15;
            case 20 -> 43;
            case 21 -> 47;
            case 22 -> 54;
            case 23 -> 25;
            case 24 -> 39;
            case 25 -> 31;
            case 26 -> 12;
            case 27 -> 23;
            case 28 -> 50;
            case 29 -> 48;
            case 30 -> 33;
            case 31 -> 30;
            case 32 -> 19;
            case 33 -> 3;
            case 34 -> 36;
            case 35 -> 57;
            case 36 -> 7;
            case 37 -> 17;
            case 38 -> 26;
            case 39 -> 22;
            case 40 -> 59;
            case 41 -> 4;
            case 42 -> 27;
            case 43 -> 34;
            case 44 -> 8;
            case 45 -> 42;
            case 46 -> 32;
            case 47 -> 61;
            case 48 -> 49;
            case 49 -> 9;
            case 50 -> 21;
            case 51 -> 37;
            case 52 -> 58;
            case 53 -> 2;
            case 54 -> 11;
            case 55 -> 51;
            case 56 -> 63;
            case 57 -> 18;
            case 58 -> 13;
            case 59 -> 1;
            case 60 -> 45;
            case 61 -> 16;
            case 62 -> 35;
            default -> 0;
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
        Rusherhack$280.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "x$\u001ec!9s+\u000f,J;g(";
        objectArray[1] = "\f[A8b`\u0007TPw\u000f`\u0007ID";
        objectArray[2] = "|y=\u0019r+wv,V\u000f3dq%\u001f";
        objectArray[3] = "/jd\u0013H93pfOR-#s-^V%%vw\u0013S!0t-\u03de";
        objectArray[4] = "=$\u0003+Y\u0017\u0014\u001d\u001f1[K\u000e\t\u000f2\u0010Z\n\u0001\t7J\u0017\u000f\u0005\u001c5\u0010\u03da]";
        objectArray[5] = ":?'@5I&%%\u001c/]6&n\r+U0#4@&L<c&\u000b&H ?%@$S8 !\u0000#\u00124?'@\u0005P:.+<\"Z0?%\u0000$Y";
        objectArray[6] = "\u001f\\\u0000s@X\u0003F\u0002/ZL\u0013EI>]_\u0015\u0000\u00042_@\u0011@\u0003sWU\u0013K\u0017)[B\u001e]I\u0019[^\u0000O\u0013>Zh\bM\u0002-FD\u001f@";
        objectArray[7] = "Y7\u0005+2\u0002p\u000e\u001910^j\u001a\t2{On\u0012\u000f7!\u0002k\u0016\u001a5{\u03cf9";
        objectArray[8] = "&i^L>\u0011-fO\u0003_\u001f&mKY";
        objectArray[9] = "'\u0015\bJi7o\rMHY\u0538\u001dO]M$5|K\b_#";
        objectArray[10] = "P\u001dH_]'\u0018\u0005\r]m\u001e'>;z,\u0003,!r\u001c\n~\u0013J\u0011T\u0012;\u0011";
        objectArray[11] = "(HS oL`P\u0016\"_tNf5\u0018\u0014/(HS oL`P\u0016\"";
        objectArray[12] = "6Ig2zYq\\bX:Yh]f\u001f*05\u0019h*#VtC;:D\ti\u001dp$9\u0000cL7X~Y`J519Le ";
        objectArray[13] = "%V`PSkr\u0017v\u0000(&\u001e\u0014w\u0004Svc\u001d}U\u0014\n'H/BTw.B~\u0005(";
        objectArray[14] = "-x{\t0Ye`>\u000b\u0000vFY\b5Aq\u0017%&Jy\ntm>\u000f{";
        objectArray[15] = "%fa\u0003W\u000f|rqQ4G\u00193d\u0005O\u0017d:nT\bk o<CH\u0016)em\u00044";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "Jt\u000f\t\nW\u0002lJ\u000b:\u0141p.Z\u000eGU\u0011*\u000f\u001c@4";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$280.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$280.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$280.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$280.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$280.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$280.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$280.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$280.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$280.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$280.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$280.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$280.b(597735062723621L, 0L);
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
        Method method = Rusherhack$280.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$280.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$280.a(l, l2);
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
                clazz3 = Rusherhack$280.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$280.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$280.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$280.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$280.b(597735062723621L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$280.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$280.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$280.b(597735062723621L, 0L);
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
            if (c == 'M' || c == '\u00fa' || c == '\u00e3' || c == '\u00e5') {
                field = Rusherhack$280.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'M' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fa' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$280.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'e' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$280.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$280" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$280.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

