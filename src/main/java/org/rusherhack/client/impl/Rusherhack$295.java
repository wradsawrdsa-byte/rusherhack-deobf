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

public final class Rusherhack$295
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$295[] field226;
    public static final /* enum */ Rusherhack$295 LINES;
    public static final /* enum */ Rusherhack$295 FILL;
    public static final /* enum */ Rusherhack$295 OUTLINE;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$295[] values() {
        long l = a ^ 0x5046C3B890DAL;
        return (Rusherhack$295[])field226.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(3591199573757476297L, -6827584181116444748L, MethodHandles.lookup().lookupClass()).a(3340649191855L);
        long l = a ^ 0x6C8150F3A46CL;
        b = new Object[17];
        c = new String[17];
        Rusherhack$295.a();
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
        String string = "u\u001a~\u00e1~\u00ce\u0001b\b\u00b3\u00c10O\u001e\u00cdG\u00c7\bdW\u00f9\u00fd\u0000b g";
        int n2 = "u\u001a~\u00e1~\u00ce\u0001b\b\u00b3\u00c10O\u001e\u00cdG\u00c7\bdW\u00f9\u00fd\u0000b g".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$295.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                FILL = new Rusherhack$295();
                OUTLINE = new Rusherhack$295();
                LINES = new Rusherhack$295();
                field226 = Rusherhack$295.F();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private Rusherhack$295() {
        int n2 = n;
        Rusherhack$295 enum_DC4624 = this;
    }

    private static /* synthetic */ Rusherhack$295[] F() {
        long l = a ^ 0x42E9FE2C526FL;
        Rusherhack$295[] enum_DC4624Array = new Rusherhack$295[3];
        enum_DC4624Array[3 ^ 3] = FILL;
        enum_DC4624Array[3 & 5] = OUTLINE;
        enum_DC4624Array[2] = LINES;
        return enum_DC4624Array;
    }

    public static Rusherhack$295 valueOf(String string) {
        long l = a ^ 0x13FF6908EDDAL;
        return (Rusherhack$295)((Object)Rusherhack$295.a("\u00e9", Rusherhack$295.class, (Object)string, (long)6544526689026408713L, (long)l));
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
            case 0 -> 33;
            case 1 -> 18;
            case 2 -> 32;
            case 3 -> 0;
            case 4 -> 43;
            case 5 -> 1;
            case 6 -> 13;
            case 7 -> 44;
            case 8 -> 25;
            case 9 -> 61;
            case 10 -> 45;
            case 11 -> 26;
            case 12 -> 47;
            case 13 -> 15;
            case 14 -> 11;
            case 15 -> 42;
            case 16 -> 17;
            case 17 -> 31;
            case 18 -> 24;
            case 19 -> 16;
            case 20 -> 30;
            case 21 -> 58;
            case 22 -> 52;
            case 23 -> 22;
            case 24 -> 10;
            case 25 -> 59;
            case 26 -> 36;
            case 27 -> 63;
            case 28 -> 57;
            case 29 -> 60;
            case 30 -> 3;
            case 31 -> 20;
            case 32 -> 34;
            case 33 -> 6;
            case 34 -> 35;
            case 35 -> 50;
            case 36 -> 7;
            case 37 -> 21;
            case 38 -> 38;
            case 39 -> 27;
            case 40 -> 19;
            case 41 -> 62;
            case 42 -> 48;
            case 43 -> 28;
            case 44 -> 46;
            case 45 -> 51;
            case 46 -> 55;
            case 47 -> 40;
            case 48 -> 29;
            case 49 -> 39;
            case 50 -> 23;
            case 51 -> 14;
            case 52 -> 4;
            case 53 -> 2;
            case 54 -> 41;
            case 55 -> 9;
            case 56 -> 5;
            case 57 -> 12;
            case 58 -> 8;
            case 59 -> 56;
            case 60 -> 53;
            case 61 -> 37;
            case 62 -> 49;
            default -> 54;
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
        Rusherhack$295.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "hY\u0017[J\u0004tC\u0015\u0007P\u0010d@^\u0016T\u0018bE\u0004[Q\u001cwG^\u01c6";
        objectArray[1] = "gD\"zK\rN}>`IQTi.c\u0002@Pa(fX\rUe=d\u0002\u0190\u0007";
        objectArray[2] = "R,XrZWY#I=1UM ";
        objectArray[3] = "u/Z\t'I~ KFJI~=_";
        objectArray[4] = "\u000eA\u00108h)\u0005N\u0001w\u00151\u0016I\b>";
        objectArray[5] = "\u0005kc[R@,R\u007fAP\u001c6FoB\u001b\r2NiGA@7J|E\u001b\u01dde";
        objectArray[6] = "\u007fiH9pbcsJejvsp\u0001tn~uu[9cgy5Z~,R|~BrlcRz\\r";
        objectArray[7] = "\u0002\u0017=uGS\u001e\r?)]G\u000e\u000et8ZT\bK?-PH\u0019K).WU\u000e\u001739P\b>\u00108(VT\u0004\u0007?)wG\u001e\u0000";
        objectArray[8] = "k6Ld\u001az`9]+{tk2Yq";
        objectArray[9] = "xelbGz|p%\u0010`]W_\\{P,ar:\u007fEe";
        objectArray[10] = "k-\t~mJcp\u0000{\u000f_;.\u0019zHORp\b-jXk8\bnj!iw\u001eim\u001b?7\u0004n\u000f\u00185'\rud\u0010h.\b\u0017";
        objectArray[11] = "\r\fq/:\u0002\t\u00198]\u001dd]\u00009$#\u0014\u0000\t1fS";
        objectArray[12] = "X\u001f0\u0002{'\\\nypU\u001co%A6_AX\u001f0\u0002{'\\\ny";
        objectArray[13] = "'_i\u001c\\1#J n\u0237WwS!\u0017E'*Z)U";
        objectArray[14] = "k\u000bKcF\u0013=\u0010\u0013a#CWUOu]\rm\u0003\u000foZolS\bqAU:\u0013\u0012v#";
        objectArray[15] = "h\u0017b\u007f\u0012\u0015)Mk/*TUM1>T\u001ao\u001bq$SxnKv:HB8\u000bl=*";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "9\tA\u0001'(=\u001c\bs\n\u000f\u0014:*s%0b\u0005\u0018\u0015!%+";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$295.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$295.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$295.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$295.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$295.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$295.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$295.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$295.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$295.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$295.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$295.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$295.b(599057918043823L, 0L);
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
        Method method = Rusherhack$295.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$295.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$295.a(l, l2);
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
                clazz3 = Rusherhack$295.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$295.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$295.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$295.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$295.b(599057918043823L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$295.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$295.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$295.b(599057918043823L, 0L);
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
            if (c == 'F' || c == '\u00da' || c == '\u00e5' || c == '\u00c3') {
                field = Rusherhack$295.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'F' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00da' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$295.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$295.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$295" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$295.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

