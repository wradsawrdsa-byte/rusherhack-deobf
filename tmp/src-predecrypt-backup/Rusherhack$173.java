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

public final class Rusherhack$173
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$173 CONTINUOUS;
    public static final /* enum */ Rusherhack$173 FEET;
    private static final /* synthetic */ Rusherhack$173[] decrypt5;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$173 valueOf(String string) {
        long l = a ^ 0x3DAAC9E2B4A2L;
        return (Rusherhack$173)((Object)Rusherhack$173.a("\u00ff", Rusherhack$173.class, (Object)string, (long)-5708580534473627344L, (long)l));
    }

    private Rusherhack$173() {
        int n2 = n;
        Rusherhack$173 enum_15A4EC = this;
    }

    private static /* synthetic */ Rusherhack$173[] invoke98() {
        long l = a ^ 0x102F65A992A9L;
        Rusherhack$173[] enum_15A4ECArray = new Rusherhack$173[2];
        enum_15A4ECArray[3 & 4] = CONTINUOUS;
        enum_15A4ECArray[5 >> 2] = FEET;
        return enum_15A4ECArray;
    }

    public static Rusherhack$173[] values() {
        long l = a ^ 0x23F02A187684L;
        return (Rusherhack$173[])decrypt5.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-6983464092678469768L, 8436969471035997023L, MethodHandles.lookup().lookupClass()).a(255024279903842L);
        long l = a ^ 0x3526120AD37EL;
        b = new Object[16];
        c = new String[16];
        Rusherhack$173.a();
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
        String string = "\u00a5\u0013z\u00fd,\u00ba\u00f1t\u0010\u001b\u000e\u0083u\u0091-~\u00a4\u0014\u00e9\u00ca\u0096\u00ec\b\u00ed\u00a5";
        int n2 = "\u00a5\u0013z\u00fd,\u00ba\u00f1t\u0010\u001b\u000e\u0083u\u0091-~\u00a4\u0014\u00e9\u00ca\u0096\u00ec\b\u00ed\u00a5".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$173.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                CONTINUOUS = new Rusherhack$173();
                FEET = new Rusherhack$173();
                decrypt5 = Rusherhack$173.invoke98();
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
            case 0 -> 36;
            case 1 -> 62;
            case 2 -> 24;
            case 3 -> 54;
            case 4 -> 44;
            case 5 -> 46;
            case 6 -> 39;
            case 7 -> 49;
            case 8 -> 50;
            case 9 -> 56;
            case 10 -> 38;
            case 11 -> 29;
            case 12 -> 18;
            case 13 -> 8;
            case 14 -> 47;
            case 15 -> 23;
            case 16 -> 51;
            case 17 -> 63;
            case 18 -> 16;
            case 19 -> 35;
            case 20 -> 22;
            case 21 -> 45;
            case 22 -> 1;
            case 23 -> 37;
            case 24 -> 10;
            case 25 -> 20;
            case 26 -> 59;
            case 27 -> 19;
            case 28 -> 4;
            case 29 -> 34;
            case 30 -> 27;
            case 31 -> 9;
            case 32 -> 13;
            case 33 -> 26;
            case 34 -> 15;
            case 35 -> 17;
            case 36 -> 40;
            case 37 -> 7;
            case 38 -> 52;
            case 39 -> 6;
            case 40 -> 31;
            case 41 -> 21;
            case 42 -> 53;
            case 43 -> 33;
            case 44 -> 2;
            case 45 -> 14;
            case 46 -> 28;
            case 47 -> 41;
            case 48 -> 25;
            case 49 -> 11;
            case 50 -> 57;
            case 51 -> 5;
            case 52 -> 0;
            case 53 -> 30;
            case 54 -> 3;
            case 55 -> 60;
            case 56 -> 58;
            case 57 -> 32;
            case 58 -> 42;
            case 59 -> 48;
            case 60 -> 55;
            case 61 -> 12;
            case 62 -> 43;
            default -> 61;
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
        Rusherhack$173.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "Z5\u0018&\u0001\u007fF/\u001az\u001bkV,Qk\u001fcP)\u000b&\u001agE+Q\u03d7";
        objectArray[1] = "=\b\u000e[!\b\u00141\u0012A#T\u000e%\u0002BhE\n-\u0004G2\b\u000f)\u0011Eh\u03f9]";
        objectArray[2] = "\u0016)lt\u0005\u001f\n3n(\u001f\u000b\u001a0%9\u0018\u0018\u001cuh5\u001a\u0007\u00185ot\u0012\u0012\u001a>{.\u001e\u0005\u0017(%\u001e\u001e\u0019\t:\u007f9\u001f/\u00018n*\u0003\u0003\u00165";
        objectArray[3] = ":\r:\r9H1\u0002+BDP\"\u0005\"\u000b";
        objectArray[4] = "\b^\u0007\u001d\u0018\u0002!g\u001b\u0007\u001a^;s\u000b\u0004QO?{\r\u0001\u000b\u0002:\u007f\u0018\u0003Q\u03f3h";
        objectArray[5] = "?OH\u0006$9#UJZ>-3V\u0001K9>5\u0013Z\\? #\u0013|\\$%>Zz\\? #";
        objectArray[6] = "d\u00035\u0015dWo\f$Z\u000fU{\u000f";
        objectArray[7] = "\u000b\u001b]\fs\n\u0000\u0014LC\u001e\n\u0000\tX";
        objectArray[8] = "\u001fp#i:\n\u0014\u007f2&[\u0004\u001ft6|";
        objectArray[9] = ";\fn\b..z\u000fvc\b\u0016G!L%\u001e\u0016\\&\rY22j\u0010r\u00181*";
        objectArray[10] = "BK3Hdm\u0003H+#\u0472\u0012BF2Zin\u0002E5B\t";
        objectArray[11] = "\n#S4kc\nx\nx\u0017%6$\u00074lnSf\r%z\t\ft\u001c>plN~\r(\u0017";
        objectArray[12] = "%n\u0019sj5ca\u00106\u0007&pf\u001d&@6\u0019>\u001fpl$yn\u00120yX#h\u00110`=ab\u0000&\u0007du{X&j\"zr\u001dK";
        objectArray[13] = "\"9U:\r\u0003c:MQ.1U\u00146k\u0011\u001fs%I*\u0012\u0007";
        objectArray[14] = "jw\t\u0000TE+t\u0011k\u0270:jz\b\u0012YF*y\u000f\n";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "x{@\b\u0011J -Q\u0006h\u0004A'Q\u0016\u0013O$e[\u0007\u0005({wJ\u001c\u000fM9}[\nh";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$173.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$173.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$173.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$173.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$173.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$173.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$173.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$173.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$173.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$173.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$173.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$173.b(590315598372237L, 0L);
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
        Method method = Rusherhack$173.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$173.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$173.a(l, l2);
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
                clazz3 = Rusherhack$173.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$173.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$173.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$173.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$173.b(590315598372237L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$173.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$173.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$173.b(590315598372237L, 0L);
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
            if (c == '\u00d0' || c == 'x' || c == 'r' || c == '\u00f4') {
                field = Rusherhack$173.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d0' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'x' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'r' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$173.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ff' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$173.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$173" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$173.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

