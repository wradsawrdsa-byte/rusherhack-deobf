/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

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

public final class Rusherhack$298
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$298 THROWN_ITEM;
    private static final /* synthetic */ Rusherhack$298[] field421;
    public static final /* enum */ Rusherhack$298 OTHER;
    public static final /* enum */ Rusherhack$298 FISHING_HOOK;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$298[] values() {
        long l = a ^ 0x303AA6612E0FL;
        return (Rusherhack$298[])field421.clone();
    }

    public static Rusherhack$298 valueOf(String string) {
        long l = a ^ 0x364926D4BD13L;
        return (Rusherhack$298)((Object)Rusherhack$298.a("a", Rusherhack$298.class, (Object)string, (long)5727384616202256003L, (long)l));
    }

    private static /* synthetic */ Rusherhack$298[] invoke47() {
        long l = a ^ 0x9285D5D6829L;
        Rusherhack$298[] enum_DE52A4Array = new Rusherhack$298[3];
        enum_DE52A4Array[3 ^ 3] = THROWN_ITEM;
        enum_DE52A4Array[3 >> 1] = FISHING_HOOK;
        enum_DE52A4Array[2] = OTHER;
        return enum_DE52A4Array;
    }

    private Rusherhack$298() {
        int n2 = n;
        Rusherhack$298 enum_DE52A4 = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-1720184125590698275L, 4003526990809626492L, MethodHandles.lookup().lookupClass()).a(75709166425869L);
        long l = a ^ 0x2F0965E99E58L;
        b = new Object[17];
        c = new String[17];
        Rusherhack$298.a();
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
        String string = "\u00bc\u00df(\u00e2:\" -\u0097\u00b1\u00bb\u0088\u00b6!\u00d1\u00b4\b\u00b3\u00fe\u007f\u0018\u0096\u00e8\u0003T\u0010U\u00ac\u00f9\u00b0\u0005#\f\u00da\u00ea\u0002)-L\u008eP\u00f0";
        int n2 = "\u00bc\u00df(\u00e2:\" -\u0097\u00b1\u00bb\u0088\u00b6!\u00d1\u00b4\b\u00b3\u00fe\u007f\u0018\u0096\u00e8\u0003T\u0010U\u00ac\u00f9\u00b0\u0005#\f\u00da\u00ea\u0002)-L\u008eP\u00f0".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$298.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                THROWN_ITEM = new Rusherhack$298();
                FISHING_HOOK = new Rusherhack$298();
                OTHER = new Rusherhack$298();
                field421 = Rusherhack$298.invoke47();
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
            case 0 -> 52;
            case 1 -> 30;
            case 2 -> 7;
            case 3 -> 59;
            case 4 -> 15;
            case 5 -> 53;
            case 6 -> 46;
            case 7 -> 34;
            case 8 -> 28;
            case 9 -> 37;
            case 10 -> 58;
            case 11 -> 11;
            case 12 -> 62;
            case 13 -> 25;
            case 14 -> 63;
            case 15 -> 18;
            case 16 -> 14;
            case 17 -> 12;
            case 18 -> 56;
            case 19 -> 32;
            case 20 -> 57;
            case 21 -> 20;
            case 22 -> 36;
            case 23 -> 3;
            case 24 -> 21;
            case 25 -> 40;
            case 26 -> 26;
            case 27 -> 39;
            case 28 -> 24;
            case 29 -> 61;
            case 30 -> 2;
            case 31 -> 29;
            case 32 -> 0;
            case 33 -> 55;
            case 34 -> 45;
            case 35 -> 27;
            case 36 -> 50;
            case 37 -> 23;
            case 38 -> 31;
            case 39 -> 9;
            case 40 -> 49;
            case 41 -> 8;
            case 42 -> 22;
            case 43 -> 6;
            case 44 -> 42;
            case 45 -> 5;
            case 46 -> 1;
            case 47 -> 60;
            case 48 -> 17;
            case 49 -> 43;
            case 50 -> 33;
            case 51 -> 48;
            case 52 -> 44;
            case 53 -> 41;
            case 54 -> 51;
            case 55 -> 38;
            case 56 -> 35;
            case 57 -> 19;
            case 58 -> 16;
            case 59 -> 4;
            case 60 -> 10;
            case 61 -> 54;
            case 62 -> 47;
            default -> 13;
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
        Rusherhack$298.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "Y,\\'DSR#Mh/QF ";
        objectArray[1] = "'-V\u0011P#,\"G^=#,?S";
        objectArray[2] = "SS<^\n1X\\-\u0011w)K[$X";
        objectArray[3] = "-G`*\t\u001b1]bv\u0013\u000f!^)g\u0017\u0007'[s*\u022c";
        objectArray[4] = "o`\u0016$^>FY\n>\\b\\M\u001a=\u0017sXE\u001c8M>\u0263\u0017";
        objectArray[5] = "^M\u001fq)xBW\u001d-3lRTV<7dTQ\fq:}X\u0011\r6uzXQ\u001c0,#fV\u0016;4zrP\u0016+>cEw\u00191?aTM:>(h";
        objectArray[6] = "toL\u0018Q9huNDK-xv\u0005UL>~3^BJ h3\u007f_N)i";
        objectArray[7] = "F\u0004s53@o=o/1\u001cu)\u007f,z\rq!y) @\u024as";
        objectArray[8] = "HO V<7C@1\u0019]9HK5C";
        objectArray[9] = "\u0002\u001bg\r%\u001eHY}\r\u0019\u02588\u0016)X(\u001dI@i\u0007i|";
        objectArray[10] = "O\u0019<Q3'\u0005[&Q\u000f\u03b6u\u0014r\u0004>$\u0004B2[\u007f";
        objectArray[11] = "WBefw-VK>\u001e48\r\u0007mY$Q\u0010@>\u007fs,W\u001d|\u001es>\u0015\u0018>w(-\u0004\u0011\u0000 r4\u0011G|!{oi";
        objectArray[12] = "y5\u000bb\u001623w\u0011b*\u0017\u001fE9]*jsz\u0011;H 1`\u0011";
        objectArray[13] = "\u000bKTA(oA\tNA\u0014Qq!l{RZp'fa\u00147\u0001\u0004N\u0018v}C\u001eN";
        objectArray[14] = "\nM\"#L\u0015@\u000f8#p9q&\u001d\u000768g=\u001a\u00013w\nM\"#L\u0015@\u000f8#";
        objectArray[15] = "OX+^\bi\u0019\u0019i\n0)sZz\u001cR;\u001a\u0001i\r[\u0005J\fi\u0002\u000el\u0011\u001fx\u000b0";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "u+YYn8.6\u001fS\u0016nIq\nHt| *\u0019Y}Bp'\u0019V(++4\b_\u0016";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$298.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$298.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$298.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$298.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$298.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$298.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$298.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$298.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$298.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$298.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$298.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$298.b(610119467165205L, 0L);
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
        Method method = Rusherhack$298.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$298.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$298.a(l, l2);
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
                clazz3 = Rusherhack$298.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$298.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$298.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$298.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$298.b(610119467165205L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$298.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$298.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$298.b(610119467165205L, 0L);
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
            if (c == 'M' || c == '\u00fe' || c == '\u00ba' || c == 'b') {
                field = Rusherhack$298.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'M' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fe' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ba' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$298.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '$' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'a' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$298.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/Rusherhack$298" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$298.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

