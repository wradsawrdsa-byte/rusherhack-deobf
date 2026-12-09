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

public final class Rusherhack$265
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$265 AVOID;
    public static final /* enum */ Rusherhack$265 OFF;
    private static final /* synthetic */ Rusherhack$265[] field555;
    public static final /* enum */ Rusherhack$265 AGGRAVATE;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$265[] values() {
        long l = a ^ 0x12D34F1DF013L;
        return (Rusherhack$265[])field555.clone();
    }

    private Rusherhack$265() {
        int n2 = n;
        Rusherhack$265 enum_B6CC18 = this;
    }

    public static Rusherhack$265 valueOf(String string) {
        long l = a ^ 0x3F8490B42096L;
        return (Rusherhack$265)((Object)Rusherhack$265.a("$", Rusherhack$265.class, (Object)string, (long)6706341530893856688L, (long)l));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(5115457621566580065L, 4331104363921513343L, MethodHandles.lookup().lookupClass()).a(221862127537112L);
        long l = a ^ 0x21A878C05E1BL;
        b = new Object[17];
        c = new String[17];
        Rusherhack$265.a();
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
        String string = "\u000f\u00c2m\u00a8Q@.\u008f\u00f1\u0088\u00c5\u0091F\u00e1\u00b8\u00a6\b\u00d1\u00ecv\u00c2Y\u00ee\u00bet\b\u00ed\u00fa\u00e52z\u000f0v";
        int n2 = "\u000f\u00c2m\u00a8Q@.\u008f\u00f1\u0088\u00c5\u0091F\u00e1\u00b8\u00a6\b\u00d1\u00ecv\u00c2Y\u00ee\u00bet\b\u00ed\u00fa\u00e52z\u000f0v".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$265.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                OFF = new Rusherhack$265();
                AVOID = new Rusherhack$265();
                AGGRAVATE = new Rusherhack$265();
                field555 = Rusherhack$265.string44();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ Rusherhack$265[] string44() {
        long l = a ^ 0x35A76B6FF2ECL;
        Rusherhack$265[] enum_B6CC18Array = new Rusherhack$265[3];
        enum_B6CC18Array[3 & 4] = OFF;
        enum_B6CC18Array[3 & 5] = AVOID;
        enum_B6CC18Array[2] = AGGRAVATE;
        return enum_B6CC18Array;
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
            case 0 -> 38;
            case 1 -> 50;
            case 2 -> 21;
            case 3 -> 45;
            case 4 -> 17;
            case 5 -> 13;
            case 6 -> 56;
            case 7 -> 18;
            case 8 -> 59;
            case 9 -> 51;
            case 10 -> 3;
            case 11 -> 23;
            case 12 -> 58;
            case 13 -> 27;
            case 14 -> 1;
            case 15 -> 44;
            case 16 -> 57;
            case 17 -> 20;
            case 18 -> 53;
            case 19 -> 24;
            case 20 -> 63;
            case 21 -> 26;
            case 22 -> 35;
            case 23 -> 14;
            case 24 -> 0;
            case 25 -> 15;
            case 26 -> 60;
            case 27 -> 48;
            case 28 -> 16;
            case 29 -> 22;
            case 30 -> 2;
            case 31 -> 62;
            case 32 -> 34;
            case 33 -> 7;
            case 34 -> 43;
            case 35 -> 32;
            case 36 -> 6;
            case 37 -> 36;
            case 38 -> 5;
            case 39 -> 19;
            case 40 -> 30;
            case 41 -> 61;
            case 42 -> 4;
            case 43 -> 8;
            case 44 -> 41;
            case 45 -> 39;
            case 46 -> 25;
            case 47 -> 46;
            case 48 -> 55;
            case 49 -> 52;
            case 50 -> 12;
            case 51 -> 49;
            case 52 -> 33;
            case 53 -> 31;
            case 54 -> 11;
            case 55 -> 37;
            case 56 -> 10;
            case 57 -> 47;
            case 58 -> 29;
            case 59 -> 9;
            case 60 -> 54;
            case 61 -> 28;
            case 62 -> 40;
            default -> 42;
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
        Rusherhack$265.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u0017\u001e+k\u001d%\u000b\u0004)7\u00071\u001b\u0007b&\u00039\u001d\u00028k\u0006=\b\u0000b\u0134";
        objectArray[1] = "^\u001fD1nOw&X+l\u0013m2H('\u0002i:N-}Ol>[/'\u0110>";
        objectArray[2] = "\u0010(\u001cj\u000bT\f2\u001e6\u0011@\u001c1U'\u0015H\u001a4\u000fj\u0010L\u000f6U\u0085";
        objectArray[3] = "ws0\tt\u0017||!F\t\u000fo{(\u000f";
        objectArray[4] = "'#\u0014\u001a\u000b\r;9\u0016F\u0011\u0019+:]W\u0015\u0011-?\u0007\u001a\u0018\b!\u007f\u0006@\u0010\u0014;\u007f\u001cV\u0013\u001d+%\u0000\u001a*\u001b:>\u001fX\u001b\u0019:";
        objectArray[5] = "\u007f>!/7iV\u0007=555L\u0013-6~$H\u001b+3$iM\u001f>1~\u0136\u001f";
        objectArray[6] = "\u0002&`}\u0011N\t)q2zL\u001d*";
        objectArray[7] = "D*\t\b|hO%\u0018G\u0011hO8\f";
        objectArray[8] = "\u0013Oc$|\u0018\u0018@rk\u001d\u0016\u0013Kv1";
        objectArray[9] = "\u007f\u0016qU:<r\\6-\u0185\u0004r]6Kz??[5A@";
        objectArray[10] = "70W\u001bM\\:z\u0010c\u04dfd:{\u0010\u0005\r_w}\u0013\u000f";
        objectArray[11] = "co\f\t\t\u0019n%Kq4o\u001c\u001fB\u0001\fY('OKK";
        objectArray[12] = "E\r\u000e?\fe\u000e\u0002T%`\u04e2|WQ5Ps\u0018\u001f\u0006f\u0006\u0014FS\u0000j\u0007p\u000e\u0004S<`";
        objectArray[13] = "8)\u001cjO&5c[\u0012|@N\u0018/\u0012\u0004nv!\u0019*\t$1";
        objectArray[14] = "E,\u0005H49EpNDZy\u0010)BU\u001diyp\u0004S8k\u0018 [\u0005$\u0007CsP\b=c\u000b$\u0003^Z;\u0018wOVd;D<C8";
        objectArray[15] = "y*T\u000bdjt`\u0013sW\u001d\u0007\u0000b-W\u000e\u0005Z\u001a\u0003a*2b\u0017I&";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "stm~\u001aE#gsva\u0019H!7)QR,i`z\u00075r%fv\u0006Q:r5 a";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$265.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$265.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$265.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$265.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$265.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$265.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$265.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$265.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$265.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$265.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$265.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$265.b(628727156419061L, 0L);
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
        Method method = Rusherhack$265.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$265.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$265.a(l, l2);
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
                clazz3 = Rusherhack$265.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$265.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$265.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$265.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$265.b(628727156419061L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$265.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$265.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$265.b(628727156419061L, 0L);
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
            if (c == '\u00fc' || c == '\u00f6' || c == 'm' || c == '\u00cd') {
                field = Rusherhack$265.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fc' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f6' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'm' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$265.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'F' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '$' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$265.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$265" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$265.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

