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

public final class Rusherhack$175
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$175 VANILLA;
    public static final /* enum */ Rusherhack$175 NCP;
    private static final /* synthetic */ Rusherhack$175[] field540;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$175() {
        int n2 = n;
        Rusherhack$175 enum_191743 = this;
    }

    public static Rusherhack$175 valueOf(String string) {
        long l = a ^ 0x62CCA4BA85C7L;
        return (Rusherhack$175)((Object)Rusherhack$175.a("m", Rusherhack$175.class, (Object)string, (long)-7015769483491601892L, (long)l));
    }

    private static /* synthetic */ Rusherhack$175[] field271() {
        long l = a ^ 0x3FAF579B449BL;
        Rusherhack$175[] enum_191743Array = new Rusherhack$175[2];
        enum_191743Array[5 >> 3] = NCP;
        enum_191743Array[3 >> 1] = VANILLA;
        return enum_191743Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(7816321399068456919L, 6186349595162741197L, MethodHandles.lookup().lookupClass()).a(5397024534264L);
        long l = a ^ 0x13EE81ABF475L;
        b = new Object[16];
        c = new String[16];
        Rusherhack$175.a();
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
        String string = "\u009fPO\u0019\u00ed\u00e1k\u00e2\bWZ\u00c6Y&\u00c4[\u00c7";
        int n2 = "\u009fPO\u0019\u00ed\u00e1k\u00e2\bWZ\u00c6Y&\u00c4[\u00c7".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$175.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NCP = new Rusherhack$175();
                VANILLA = new Rusherhack$175();
                field540 = Rusherhack$175.field271();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$175[] values() {
        long l = a ^ 0x1F187269B8D1L;
        return (Rusherhack$175[])field540.clone();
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
            case 0 -> 45;
            case 1 -> 62;
            case 2 -> 16;
            case 3 -> 28;
            case 4 -> 11;
            case 5 -> 20;
            case 6 -> 4;
            case 7 -> 14;
            case 8 -> 32;
            case 9 -> 8;
            case 10 -> 7;
            case 11 -> 23;
            case 12 -> 39;
            case 13 -> 63;
            case 14 -> 49;
            case 15 -> 41;
            case 16 -> 61;
            case 17 -> 40;
            case 18 -> 48;
            case 19 -> 42;
            case 20 -> 33;
            case 21 -> 29;
            case 22 -> 30;
            case 23 -> 53;
            case 24 -> 43;
            case 25 -> 15;
            case 26 -> 19;
            case 27 -> 27;
            case 28 -> 25;
            case 29 -> 52;
            case 30 -> 38;
            case 31 -> 37;
            case 32 -> 44;
            case 33 -> 5;
            case 34 -> 54;
            case 35 -> 24;
            case 36 -> 22;
            case 37 -> 3;
            case 38 -> 46;
            case 39 -> 12;
            case 40 -> 31;
            case 41 -> 58;
            case 42 -> 26;
            case 43 -> 51;
            case 44 -> 36;
            case 45 -> 56;
            case 46 -> 2;
            case 47 -> 57;
            case 48 -> 35;
            case 49 -> 13;
            case 50 -> 34;
            case 51 -> 6;
            case 52 -> 17;
            case 53 -> 9;
            case 54 -> 59;
            case 55 -> 60;
            case 56 -> 10;
            case 57 -> 50;
            case 58 -> 55;
            case 59 -> 0;
            case 60 -> 21;
            case 61 -> 18;
            case 62 -> 47;
            default -> 1;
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
        Rusherhack$175.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u001ao\u001e\u0002kA\u0011`\u000fM\u0000C\u0005c";
        objectArray[1] = "P\u00153m\u0015([\u001a\"\"x([\u00076";
        objectArray[2] = "\u0003\r\u0004F==\b\u0002\u0015\t@%\u001b\u0005\u001c@";
        objectArray[3] = "92_b\u000fl%(]>\u0015x5+\u0016/\u0011p3.Lb\u0014t&,\u0016\u0139";
        objectArray[4] = "\u0011HQ\u0019{@\rRSEaT\u001dQ\u0018TfG\u001b\u0014CC`Y\r\u0014{V}]+N_[z";
        objectArray[5] = "dwGg\u0002EMN[}\u0000\u0019WZK~K\bSRM{\u0011EVVXyK\u011e\u0004";
        objectArray[6] = "\u000fx(,\u0005\u0015\u0013b*p\u001f\u0001\u0003aaa\u001b\t\u0005d;,\u0016\u0010\t$)g\u0016\u0014\u0015x*,\u0014\u000f\rg.l\u0013N\u0001x(,2\u000e\u0003b.l\u00032\u0005l*p\u0012\u000e\u0003o";
        objectArray[7] = "\bs\u000eE@Y!J\u0012_B\u0005;^\u0002\\\t\u0014?V\u0004YSY:R\u0011[\t\u0102h";
        objectArray[8] = "\u000eFWqi\u001e\u0005IF>\b\u0010\u000eBBd";
        objectArray[9] = "j\u001e<\bYb0F9\u0015=Q\u0019=\u0000(yFPA$\u0011Yk=\u001b|\u0014D";
        objectArray[10] = "Cj\u0001h\u0015=\u00192\u0004uq\u020cy2@1J;\u001aj\u0013nOP";
        objectArray[11] = "\u0002\u0010EO\u0000x\u0012\t|M\u0017u\u0014\r;]~(V\\\u001a_\u0011 \u0018\u0004\u00163Gu\u000e\\\u001eL\u0003u\r\u0012|X\u000e(\u0015\u001e\u0015H\u0017\u0011";
        objectArray[12] = "\u0015'\u0006tP\u0010O\u007f\u0003i4\u04b9/\u007fG-\u000f\u0016L'\u0014r\n";
        objectArray[13] = "51'9\u00068oi\"$b\u0013D\fZg\u0007(k07=_-v";
        objectArray[14] = "\u0016\u0003\u0019KO_N\u0014B\u001c\u007f\u0014-T\u001b\u0012CZR\u0010\u001b\u0011\r8\u0014\t\u0018I\u001dGP\t\u001b\u0007\u007f";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "o[\u001f\u0018j\\2JK\u001e\u0004\bS\u0001C\u001c8F,EC\u001fv$j\\@Gf[.\\C\t\u0004";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$175.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$175.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$175.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$175.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$175.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$175.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$175.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$175.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$175.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$175.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$175.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$175.b(592923265934838L, 0L);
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
        Method method = Rusherhack$175.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$175.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$175.a(l, l2);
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
                clazz3 = Rusherhack$175.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$175.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$175.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$175.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$175.b(592923265934838L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$175.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$175.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$175.b(592923265934838L, 0L);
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
            if (c == '\u00d1' || c == '\u00d0' || c == 'f' || c == '\u00cf') {
                field = Rusherhack$175.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d1' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d0' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'f' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$175.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'L' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'm' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$175.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$175" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$175.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

