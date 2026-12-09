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

public final class Rusherhack$242
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$242 ORES;
    public static final /* enum */ Rusherhack$242 LIQUID_MOTION;
    private static final /* synthetic */ Rusherhack$242[] K;
    public static final /* enum */ Rusherhack$242 PALETTE;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(3671569108946964925L, -1639118785401366319L, MethodHandles.lookup().lookupClass()).a(254001060237143L);
        long l = a ^ 0x44302B1E09FL;
        b = new Object[17];
        c = new String[17];
        Rusherhack$242.a();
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
        String string = "\u009e\u00ec\u00f5P\u00e1\u00aa\u00ed\u0095\u0010o)H\u0082\u00b8\u0092\u00bd\u00c3\u0015'\u00d7\u00abx\u00feM\"\b\u00a6\u0084\u00a5\u0002\u0010}=l";
        int n2 = "\u009e\u00ec\u00f5P\u00e1\u00aa\u00ed\u0095\u0010o)H\u0082\u00b8\u0092\u00bd\u00c3\u0015'\u00d7\u00abx\u00feM\"\b\u00a6\u0084\u00a5\u0002\u0010}=l".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$242.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                PALETTE = new Rusherhack$242();
                ORES = new Rusherhack$242();
                LIQUID_MOTION = new Rusherhack$242();
                K = Rusherhack$242.field43();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$242[] values() {
        long l = a ^ 0x5C2C0E368B10L;
        return (Rusherhack$242[])K.clone();
    }

    public static Rusherhack$242 valueOf(String string) {
        long l = a ^ 0x3216E7B6505EL;
        return (Rusherhack$242)((Object)Rusherhack$242.a("\u00f2", Rusherhack$242.class, (Object)string, (long)-4357601853437490092L, (long)l));
    }

    private static /* synthetic */ Rusherhack$242[] field43() {
        long l = a ^ 0x61093784F159L;
        Rusherhack$242[] enum_9C8001Array = new Rusherhack$242[3];
        enum_9C8001Array[5 >> 3] = PALETTE;
        enum_9C8001Array[3 & 5] = ORES;
        enum_9C8001Array[2] = LIQUID_MOTION;
        return enum_9C8001Array;
    }

    private Rusherhack$242() {
        int n2 = n;
        Rusherhack$242 enum_9C8001 = this;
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
            case 0 -> 58;
            case 1 -> 62;
            case 2 -> 22;
            case 3 -> 5;
            case 4 -> 17;
            case 5 -> 23;
            case 6 -> 16;
            case 7 -> 21;
            case 8 -> 13;
            case 9 -> 59;
            case 10 -> 38;
            case 11 -> 19;
            case 12 -> 34;
            case 13 -> 47;
            case 14 -> 32;
            case 15 -> 53;
            case 16 -> 33;
            case 17 -> 27;
            case 18 -> 40;
            case 19 -> 61;
            case 20 -> 52;
            case 21 -> 39;
            case 22 -> 46;
            case 23 -> 57;
            case 24 -> 30;
            case 25 -> 4;
            case 26 -> 11;
            case 27 -> 37;
            case 28 -> 56;
            case 29 -> 12;
            case 30 -> 8;
            case 31 -> 20;
            case 32 -> 14;
            case 33 -> 6;
            case 34 -> 42;
            case 35 -> 0;
            case 36 -> 51;
            case 37 -> 1;
            case 38 -> 41;
            case 39 -> 2;
            case 40 -> 36;
            case 41 -> 63;
            case 42 -> 48;
            case 43 -> 26;
            case 44 -> 50;
            case 45 -> 24;
            case 46 -> 9;
            case 47 -> 10;
            case 48 -> 25;
            case 49 -> 28;
            case 50 -> 44;
            case 51 -> 3;
            case 52 -> 45;
            case 53 -> 31;
            case 54 -> 7;
            case 55 -> 49;
            case 56 -> 54;
            case 57 -> 29;
            case 58 -> 15;
            case 59 -> 35;
            case 60 -> 18;
            case 61 -> 60;
            case 62 -> 43;
            default -> 55;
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
        Rusherhack$242.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "fAbOz\u007fz[`\u0013`kjX+\u0002dcl]qOagy_+\u0466";
        objectArray[1] = "KPwJ/HWJu\u00165\\GI>\u00072OA\fe\u00104QW\f]\u0005)UqVy\b.";
        objectArray[2] = "}\u0018 5q,v\u00171z\f4e\u001083";
        objectArray[3] = "W1Wc-\u0014~\bKy/Hd\u001c[zdY`\u0014]\u007f>\u0014e\u0010H}d\u043d7";
        objectArray[4] = "\u0013#\u001b_R!\u000f9\u0019\u0003H5\u001f:R\u0012L=\u0019?\b_A$\u0015\u007f\u001a\u0014A \t#\u0019_C;\u0011<\u001d\u001fDz\u001d#\u001b_e:\u001f9\u001d\u001fT\u0006\u00197\u0019\u0003E:\u001f4";
        objectArray[5] = "\u000fRp[k%\u0004]a\u0014\u0000'\u0010^";
        objectArray[6] = "\u0002\u000e\u0006B}}\t\u0001\u0017\r\u0010}\t\u001c\u0003";
        objectArray[7] = "@a$fxbiX8|z>sL(\u007f1/wD.zkbr@;x1\u044b ";
        objectArray[8] = "lxdAtSgwu\u000e\u0015]l|qT";
        objectArray[9] = "x+eDNg*,?&n\u0015\u0002\u0005\u0005z{\\x+eDNg*,?";
        objectArray[10] = "OUOS\u0002|\u0012\u0014PHeh\u001a\nL]\"xsRI@\n'JQ^J\u0019\u0016J\n\b\tX\u007fC\u0003PZe*H\u0010RW\u000fw\t\u000fI0";
        objectArray[11] = "nY;l+\u0000<^a\u000e\u0010;m\u0001;5.Rh\nv|";
        objectArray[12] = "S\u0018\u0015g:z\u0001\u001fO\u0005\u0005\u001b  );!}\u000f\u0003\u0012i&'";
        objectArray[13] = "~B\u0010\u000e@~,EJl|\u0004\u0019|m o\u0000\u0007}m+~E~B\u0010\u000e@~,EJ";
        objectArray[14] = "r}2xQ2-z?e \u007fK\u007f98\u0019n\"v0`JSr\"d8\u001d:{+<k ";
        objectArray[15] = ";r/w$niuu\u0015\u00b3U8*/.!<=!bg\\";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "8f\u0002.\u001cIf/R(d\u001e\u0003nZ*]\u000fjgSr\u000e2:3\u0007*Y[3:_yd";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$242.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$242.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$242.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$242.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$242.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$242.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$242.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$242.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$242.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$242.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$242.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$242.b(617116848930401L, 0L);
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
        Method method = Rusherhack$242.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$242.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$242.a(l, l2);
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
                clazz3 = Rusherhack$242.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$242.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$242.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$242.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$242.b(617116848930401L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$242.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$242.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$242.b(617116848930401L, 0L);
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
            if (c == 'K' || c == 'G' || c == '\u00ec' || c == 'w') {
                field = Rusherhack$242.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'K' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'G' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ec' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$242.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00db' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$242.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$242" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$242.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

