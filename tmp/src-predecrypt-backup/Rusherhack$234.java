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

public final class Rusherhack$234
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$234 TICK;
    private static final /* synthetic */ Rusherhack$234[] field512;
    public static final /* enum */ Rusherhack$234 MULTIPLIER;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(2617196563918888262L, 2654179220786703813L, MethodHandles.lookup().lookupClass()).a(38955655220540L);
        long l = a ^ 0xE8209B5345AL;
        b = new Object[16];
        c = new String[16];
        Rusherhack$234.a();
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
        String string = "\u00ea(B\u00dc\u0084R\u00a0i\u00d0/'\u009b\u00e7)vX\b\u00e5\u00dd\u0097~Y\u00b7\u00ce)";
        int n2 = "\u00ea(B\u00dc\u0084R\u00a0i\u00d0/'\u009b\u00e7)vX\b\u00e5\u00dd\u0097~Y\u00b7\u00ce)".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$234.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                MULTIPLIER = new Rusherhack$234();
                TICK = new Rusherhack$234();
                field512 = Rusherhack$234.field22();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$234 valueOf(String string) {
        long l = a ^ 0x51BD0E11D1A1L;
        return (Rusherhack$234)((Object)Rusherhack$234.a("\u00a3", Rusherhack$234.class, (Object)string, (long)-714115324873382504L, (long)l));
    }

    private static /* synthetic */ Rusherhack$234[] field22() {
        long l = a ^ 0x1388E626B977L;
        Rusherhack$234[] enum_907918Array = new Rusherhack$234[2];
        enum_907918Array[3 ^ 3] = MULTIPLIER;
        enum_907918Array[2 ^ 3] = TICK;
        return enum_907918Array;
    }

    public static Rusherhack$234[] values() {
        long l = a ^ 0x5610F8CF2922L;
        return (Rusherhack$234[])field512.clone();
    }

    private Rusherhack$234() {
        int n2 = n;
        Rusherhack$234 enum_907918 = this;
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
            case 1 -> 4;
            case 2 -> 26;
            case 3 -> 41;
            case 4 -> 27;
            case 5 -> 28;
            case 6 -> 61;
            case 7 -> 44;
            case 8 -> 20;
            case 9 -> 0;
            case 10 -> 7;
            case 11 -> 59;
            case 12 -> 32;
            case 13 -> 19;
            case 14 -> 17;
            case 15 -> 23;
            case 16 -> 43;
            case 17 -> 10;
            case 18 -> 46;
            case 19 -> 52;
            case 20 -> 9;
            case 21 -> 1;
            case 22 -> 37;
            case 23 -> 8;
            case 24 -> 12;
            case 25 -> 58;
            case 26 -> 14;
            case 27 -> 49;
            case 28 -> 63;
            case 29 -> 18;
            case 30 -> 48;
            case 31 -> 31;
            case 32 -> 53;
            case 33 -> 57;
            case 34 -> 39;
            case 35 -> 54;
            case 36 -> 3;
            case 37 -> 29;
            case 38 -> 50;
            case 39 -> 42;
            case 40 -> 60;
            case 41 -> 11;
            case 42 -> 62;
            case 43 -> 25;
            case 44 -> 21;
            case 45 -> 5;
            case 46 -> 33;
            case 47 -> 15;
            case 48 -> 6;
            case 49 -> 55;
            case 50 -> 13;
            case 51 -> 35;
            case 52 -> 22;
            case 53 -> 16;
            case 54 -> 45;
            case 55 -> 56;
            case 56 -> 47;
            case 57 -> 24;
            case 58 -> 38;
            case 59 -> 40;
            case 60 -> 2;
            case 61 -> 51;
            case 62 -> 30;
            default -> 34;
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
        Rusherhack$234.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "8-\u001b~(\u001f3\"\n1C\u001d'!";
        objectArray[1] = "D\\\r:\u0010=OS\u001cu}=ON\b";
        objectArray[2] = "B1w:C\"I>fu>:Z9o<";
        objectArray[3] = "\u001d\u0015KgV(\u0001\u000fI;L<\u0011\f\u0002*H4\u0017\tXgM0\u0002\u000b\u0002\u0464";
        objectArray[4] = "\u001fBz\\\u000506{fF\u0007l,ovEL}(gp@\u00160-ceBL\u0433\u007f";
        objectArray[5] = "IIYi0\t`pEs2UzdUpyD~lSu#\t{hFwy\u040a)";
        objectArray[6] = "M\u0012b\u001bv\u0018Q\b`Gl\fA\u000b+Vh\u0004G\u000eq\u001be\u001dKNcPe\u0019W\u0012`\u001bg\u0002O\rd[`CC\u0012b\u001bT\u0001C\u0019`GV\bD\u0005wPj\u000eG";
        objectArray[7] = "L+c>#\u0007P1ab9\u0013@2*s=\u001bF7p>0\u0002Jwbu0\u0006V+a>2\u001dN4e~5\\B+c>\u0014\u001c@1e~% F?ab4\u001c@<";
        objectArray[8] = "vy~!|\u0014}von\u001d\u001av}k4";
        objectArray[9] = "[W\u001cP<U[\u0016\u0002JM\u00f0aS\u0018V,\u0004[\u0017\u0019\u000f|;";
        objectArray[10] = "\u0006NR9\u0013a]MY@\u00077\t\\^\u0007\u0017^\u0014\u0018X&\u00145\u0013ET@@/\u0015BX>\u00078\u0011O3+\u0016?\u0014K\fp\u00154m";
        objectArray[11] = "R `*rORa~0\u0003})TYK9\u001e\u0012~k%9_\fd";
        objectArray[12] = "Bvfn\u001fyB7xtn\u04b9xrbh\u000f(B6c1_";
        objectArray[13] = "XkRp]CX*Lj,h?\u0010tPti#\u0019r\u0011\u0016\u0012\u00185Y\u007f\u0016S\u0006/";
        objectArray[14] = "_6{h;e\u0001>~4@vc>m+#1\u001dyz/.ZZvd0+$\u001da`=@";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "r\u0001H\u0010(^ A\u0018\u0017K\u000fNF\u0005S(H0\u0001\u0012W%#w\u000e\fH ]0\u0019\bEK";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$234.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$234.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$234.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$234.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$234.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$234.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$234.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$234.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$234.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$234.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$234.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$234.b(599795464221452L, 0L);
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
        Method method = Rusherhack$234.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$234.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$234.a(l, l2);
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
                clazz3 = Rusherhack$234.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$234.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$234.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$234.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$234.b(599795464221452L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$234.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$234.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$234.b(599795464221452L, 0L);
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
            if (c == '\u00a4' || c == '\u00ec' || c == '\u00e1' || c == 'C') {
                field = Rusherhack$234.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ec' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$234.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'A' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$234.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$234" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$234.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

