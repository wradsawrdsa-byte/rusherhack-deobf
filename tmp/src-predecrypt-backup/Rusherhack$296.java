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

public final class Rusherhack$296
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$296 DOWN;
    public static final /* enum */ Rusherhack$296 BOBBLE;
    public static final /* enum */ Rusherhack$296 GLIDE;
    private static final /* synthetic */ Rusherhack$296[] invoke39;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$296 valueOf(String string) {
        long l = a ^ 0x7184E4C7E80DL;
        return (Rusherhack$296)((Object)Rusherhack$296.a("\u00cd", Rusherhack$296.class, (Object)string, (long)-4050148520601859957L, (long)l));
    }

    private static /* synthetic */ Rusherhack$296[] invoke14() {
        long l = a ^ 0x4C69BE9E652FL;
        Rusherhack$296[] enum_DC9E39Array = new Rusherhack$296[3];
        enum_DC9E39Array[2 & 5] = GLIDE;
        enum_DC9E39Array[3 >> 1] = DOWN;
        enum_DC9E39Array[2] = BOBBLE;
        return enum_DC9E39Array;
    }

    public static Rusherhack$296[] values() {
        long l = a ^ 0x2FE9AD6FD2A9L;
        return (Rusherhack$296[])invoke39.clone();
    }

    private Rusherhack$296() {
        int n2 = n;
        Rusherhack$296 enum_DC9E39 = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(2462148922913213351L, 1427340676144346918L, MethodHandles.lookup().lookupClass()).a(19539159101460L);
        long l = a ^ 0x684FD61C526CL;
        b = new Object[17];
        c = new String[17];
        Rusherhack$296.a();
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
        String string = "\u00d1\u001bG\u0099\u00a0gg\u009f\b|G\u00d0\u00d2]\u00c5\u0017\u00a1\b\u00c3A7\u00dc\u00afq,\u009d";
        int n2 = "\u00d1\u001bG\u0099\u00a0gg\u009f\b|G\u00d0\u00d2]\u00c5\u0017\u00a1\b\u00c3A7\u00dc\u00afq,\u009d".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$296.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                GLIDE = new Rusherhack$296();
                DOWN = new Rusherhack$296();
                BOBBLE = new Rusherhack$296();
                invoke39 = Rusherhack$296.invoke14();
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
            case 0 -> 2;
            case 1 -> 50;
            case 2 -> 15;
            case 3 -> 39;
            case 4 -> 35;
            case 5 -> 37;
            case 6 -> 24;
            case 7 -> 1;
            case 8 -> 27;
            case 9 -> 33;
            case 10 -> 52;
            case 11 -> 26;
            case 12 -> 57;
            case 13 -> 36;
            case 14 -> 18;
            case 15 -> 16;
            case 16 -> 41;
            case 17 -> 47;
            case 18 -> 13;
            case 19 -> 43;
            case 20 -> 53;
            case 21 -> 55;
            case 22 -> 58;
            case 23 -> 21;
            case 24 -> 40;
            case 25 -> 7;
            case 26 -> 54;
            case 27 -> 60;
            case 28 -> 3;
            case 29 -> 25;
            case 30 -> 23;
            case 31 -> 63;
            case 32 -> 48;
            case 33 -> 0;
            case 34 -> 51;
            case 35 -> 56;
            case 36 -> 28;
            case 37 -> 49;
            case 38 -> 42;
            case 39 -> 19;
            case 40 -> 62;
            case 41 -> 61;
            case 42 -> 29;
            case 43 -> 9;
            case 44 -> 5;
            case 45 -> 31;
            case 46 -> 12;
            case 47 -> 8;
            case 48 -> 46;
            case 49 -> 4;
            case 50 -> 17;
            case 51 -> 32;
            case 52 -> 38;
            case 53 -> 34;
            case 54 -> 6;
            case 55 -> 45;
            case 56 -> 11;
            case 57 -> 10;
            case 58 -> 59;
            case 59 -> 30;
            case 60 -> 14;
            case 61 -> 22;
            case 62 -> 20;
            default -> 44;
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
        Rusherhack$296.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u0002o\u0000\u007f'#\u001eu\u0002#=7\u000evI29?\bs\u0013\u007f<;\u001dqI\u0401";
        objectArray[1] = "\u0010]\u0007\u000f{I\u001bR\u0016@\u0010K\u000fQ";
        objectArray[2] = "~\u0001\u0003\u007f\u0019au\u000e\u00120tau\u0013\u0006";
        objectArray[3] = "\u001b\u0005/\u001b\u0003!\u0010\n>T~9\u0003\r7\u001d";
        objectArray[4] = "\u001b|GG\u001fr2E[]\u001d.(QK^V?,YM[\fr)]XYV\u040c{";
        objectArray[5] = "Eu2\u0017\u0003jlL.\r\u00016vX>\u000eJ'rP8\u000b\u0010jwT-\tJ\u0414%";
        objectArray[6] = "\u00128\u0014cEg\u000e\"\u0016?_s\u001e!].[{\u0018$\u0007cVb\u0014d\u0006$\u0019e\u0014$\u0017\"@<*#\u001d)Xe+#\u0016:\u007fs\u0013.\u001f(EP\u001c9\u0016";
        objectArray[7] = ":t\u001e7g\r&n\u001ck}\u00196mWzy\u00110h\r7t\b<(\fp;\u000f<h\u001dvbV\u0002o\u0017}z\u000f\u0016i\u0017mp\u0016!N\u0018wq\u00140t;xf\u001d";
        objectArray[8] = "F\\o8\u0006zMS~wgtFXz-";
        objectArray[9] = "'\"j\fc3!-36\u0141^{)0\r6ox(k\tX";
        objectArray[10] = ",\u0011\u0000\u001c8,*\u001eY&\u0202Ap\u001aZ\u001dmps\u001b\u0001\u0019";
        objectArray[11] = "\u000bpZqwF\u000f+A>\u0018C[-Z#_S2pG0tCY2\\u{=\br\u0018-uL\b*I0\u0018\u0004\u000b4\u0018!c\u0000P/WN";
        objectArray[12] = "W \u0018\u001f\u0019\u0018Q/A%h2}Z9h\"\u0015\u0007uG\u001eO\u0013\b,";
        objectArray[13] = ";s,+\u001bKw{mo`\u001b\u0007&l,\u0003Zv&4}\u001e7='hp\rF=\u007f9m`";
        objectArray[14] = "\u0006\\&h^_\u000bL q2\u0011;\u0006e1QPJ\u0006=`L=\u0001\u0007am_L\u0001_0p2";
        objectArray[15] = "~1*a-\u001ex>s[Y7_M\u0002[vC{;t6pL\"";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "4\u001e\u0006jGD2\u0011_P0n\u000bhc0LLn\u0015\u000e6C\u0015";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$296.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$296.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$296.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$296.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$296.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$296.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$296.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$296.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$296.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$296.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$296.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$296.b(600597600215473L, 0L);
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
        Method method = Rusherhack$296.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$296.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$296.a(l, l2);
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
                clazz3 = Rusherhack$296.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$296.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$296.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$296.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$296.b(600597600215473L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$296.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$296.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$296.b(600597600215473L, 0L);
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
            if (c == '\u00e1' || c == 'G' || c == '\u00cf' || c == '\u00eb') {
                field = Rusherhack$296.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e1' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'G' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cf' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$296.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$296.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$296" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$296.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

