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

public final class Rusherhack$224
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$224 CLOSEST;
    public static final /* enum */ Rusherhack$224 NEWEST;
    public static final /* enum */ Rusherhack$224 OLDEST;
    private static final /* synthetic */ Rusherhack$224[] field128;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(1979136025043700640L, 3427257235962156898L, MethodHandles.lookup().lookupClass()).a(266501036438209L);
        long l = a ^ 0x73F61E1C4673L;
        b = new Object[15];
        c = new String[15];
        Rusherhack$224.a();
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
        String string = "\u00e94\u009biC\u00a4\t\u000b\b1\u0091\u00b7\u0012\u00e3\u00dd\u00c5j\b\u00e7X\u00c9f\u008c\u009bat";
        int n2 = "\u00e94\u009biC\u00a4\t\u000b\b1\u0091\u00b7\u0012\u00e3\u00dd\u00c5j\b\u00e7X\u00c9f\u008c\u009bat".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$224.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NEWEST = new Rusherhack$224();
                OLDEST = new Rusherhack$224();
                CLOSEST = new Rusherhack$224();
                field128 = Rusherhack$224.string144();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$224[] values() {
        long l = a ^ 0x66F005C6F247L;
        return (Rusherhack$224[])field128.clone();
    }

    private Rusherhack$224() {
        int n2 = n;
        Rusherhack$224 enum_7D62F7 = this;
    }

    private static /* synthetic */ Rusherhack$224[] string144() {
        long l = a ^ 0x1FF966F19875L;
        Rusherhack$224[] enum_7D62F7Array = new Rusherhack$224[3];
        enum_7D62F7Array[2 & 5] = NEWEST;
        enum_7D62F7Array[2 ^ 3] = OLDEST;
        enum_7D62F7Array[2] = CLOSEST;
        return enum_7D62F7Array;
    }

    public static Rusherhack$224 valueOf(String string) {
        long l = a ^ 0x4164E2033A19L;
        return (Rusherhack$224)((Object)Rusherhack$224.a("H", Rusherhack$224.class, (Object)string, (long)1375664719623571856L, (long)l));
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
            case 0 -> 59;
            case 1 -> 17;
            case 2 -> 19;
            case 3 -> 6;
            case 4 -> 18;
            case 5 -> 2;
            case 6 -> 56;
            case 7 -> 1;
            case 8 -> 57;
            case 9 -> 24;
            case 10 -> 20;
            case 11 -> 5;
            case 12 -> 26;
            case 13 -> 61;
            case 14 -> 46;
            case 15 -> 28;
            case 16 -> 9;
            case 17 -> 45;
            case 18 -> 29;
            case 19 -> 41;
            case 20 -> 38;
            case 21 -> 0;
            case 22 -> 63;
            case 23 -> 47;
            case 24 -> 52;
            case 25 -> 51;
            case 26 -> 33;
            case 27 -> 31;
            case 28 -> 43;
            case 29 -> 8;
            case 30 -> 39;
            case 31 -> 21;
            case 32 -> 12;
            case 33 -> 44;
            case 34 -> 11;
            case 35 -> 15;
            case 36 -> 40;
            case 37 -> 54;
            case 38 -> 3;
            case 39 -> 53;
            case 40 -> 34;
            case 41 -> 22;
            case 42 -> 4;
            case 43 -> 13;
            case 44 -> 30;
            case 45 -> 16;
            case 46 -> 27;
            case 47 -> 37;
            case 48 -> 49;
            case 49 -> 10;
            case 50 -> 50;
            case 51 -> 48;
            case 52 -> 35;
            case 53 -> 32;
            case 54 -> 42;
            case 55 -> 36;
            case 56 -> 7;
            case 57 -> 25;
            case 58 -> 58;
            case 59 -> 23;
            case 60 -> 55;
            case 61 -> 62;
            case 62 -> 60;
            default -> 14;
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
        Rusherhack$224.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "??M%Q?40\\j:= 3";
        objectArray[1] = "\u0017)ieEB\u001c&x*(B\u001c;l";
        objectArray[2] = "*\u0014D1S\u0007!\u001bU~.\u001f2\u001c\\7";
        objectArray[3] = "5`-5)I)z/i3]9ydx7U?|>52Q*~d\u03b2";
        objectArray[4] = ".[\t{C$2A\u000b'Y0\"B@6]8$G\u001a{X<1E@\u0145";
        objectArray[5] = "v\u0015\u0017\u001e\u001fR_,\u000b\u0004\u001d\u000eE8\u001b\u0007V\u001fA0\u001d\u0002\fRD4\b\u0000V\u016c\u0016";
        objectArray[6] = ";!%\tkr\u0012\u00189\u0013i.\b\f)\u0010\"?\f\u0004/\u0015xr\t\u0000:\u0017\"\u014c[";
        objectArray[7] = "\t\u000bAr#\u0005\u0002\u0004P=B\u000b\t\u000fTg";
        objectArray[8] = ".%8<\u0014Cm*!>ldX\u0010\u0011\u00070\".%8<\u0014Cm*!>";
        objectArray[9] = "\u0015@9\u001ed\u000e\nYr&`\u0007\u0015CoapnHUa\u001f\"^JX=@\u001eW\nOy_!\u0007L\\?&z\u0010J\u0006xFe\t\u0001>";
        objectArray[10] = "\u000eW{H=RMXbJEtqqRs\u00193\u000eW{H=RMXbJ";
        objectArray[11] = "-\u0013Fs\u0017xn\u001c_qoRR>y^4E\u0016BHw\u000faw\u0001Gn\r";
        objectArray[12] = ";>\rX\u0004*m6T\bf\u001b\u0001i\u001f\u0016\u001d?>9Y\u0005[F8+\u0015\u001c\u001fyhm\u0006Zf";
        objectArray[13] = " S\u000e2[Bc\\\u00170#\u050b\u001b\u0005\u0005bH\\zF[h\u001c#";
        Object[] objectArray2 = objectArray;
        objectArray[14] = "K2MD\r\u0003\b=TFu\u010dpdF\u0014\u001e\u001d\u0011'\u0018\u001eJ";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$224.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$224.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$224.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$224.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$224.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$224.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$224.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$224.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$224.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$224.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$224.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$224.b(523612002834573L, 0L);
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
        Method method = Rusherhack$224.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$224.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$224.a(l, l2);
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
                clazz3 = Rusherhack$224.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$224.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$224.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$224.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$224.b(523612002834573L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$224.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$224.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$224.b(523612002834573L, 0L);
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
            if (c == 's' || c == '\u00f3' || c == '\u00fc' || c == 'E') {
                field = Rusherhack$224.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 's' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f3' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$224.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'H' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$224.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$224" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$224.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

