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

public final class Rusherhack$266
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$266[] decrypt7;
    public static final /* enum */ Rusherhack$266 EXPOSED;
    public static final /* enum */ Rusherhack$266 NORMAL;
    public static final /* enum */ Rusherhack$266 MINIMAL;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$266[] values() {
        long l = a ^ 0x5D8AC94CF3E0L;
        return (Rusherhack$266[])decrypt7.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-9223129118916740544L, -8953883290993873982L, MethodHandles.lookup().lookupClass()).a(8374012904160L);
        long l = a ^ 0x59F41E472EE2L;
        b = new Object[17];
        c = new String[17];
        Rusherhack$266.a();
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
        String string = "\u0015\u009a*\u00e8u(\u0096\u0088\b^\u008f\u0007o(\u009aE\u001a\u0010Y\u00b4K-m.x\u008f\u00a9\u0085\u0007^\u00ba\u000f\u00d5\u000e";
        int n2 = "\u0015\u009a*\u00e8u(\u0096\u0088\b^\u008f\u0007o(\u009aE\u001a\u0010Y\u00b4K-m.x\u008f\u00a9\u0085\u0007^\u00ba\u000f\u00d5\u000e".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$266.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NORMAL = new Rusherhack$266();
                MINIMAL = new Rusherhack$266();
                EXPOSED = new Rusherhack$266();
                decrypt7 = Rusherhack$266.invoke98();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$266 valueOf(String string) {
        long l = a ^ 0x4D759D8A097CL;
        return (Rusherhack$266)((Object)Rusherhack$266.a("\u00c3", Rusherhack$266.class, (Object)string, (long)981186973527266586L, (long)l));
    }

    private Rusherhack$266() {
        int n2 = n;
        Rusherhack$266 enum_B6FEC2 = this;
    }

    private static /* synthetic */ Rusherhack$266[] invoke98() {
        long l = a ^ 0x7B4D92628B71L;
        Rusherhack$266[] enum_B6FEC2Array = new Rusherhack$266[3];
        enum_B6FEC2Array[3 ^ 3] = NORMAL;
        enum_B6FEC2Array[2 ^ 3] = MINIMAL;
        enum_B6FEC2Array[2] = EXPOSED;
        return enum_B6FEC2Array;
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
            case 0 -> 53;
            case 1 -> 1;
            case 2 -> 35;
            case 3 -> 24;
            case 4 -> 44;
            case 5 -> 61;
            case 6 -> 15;
            case 7 -> 49;
            case 8 -> 12;
            case 9 -> 25;
            case 10 -> 31;
            case 11 -> 40;
            case 12 -> 5;
            case 13 -> 47;
            case 14 -> 11;
            case 15 -> 41;
            case 16 -> 17;
            case 17 -> 26;
            case 18 -> 18;
            case 19 -> 37;
            case 20 -> 43;
            case 21 -> 36;
            case 22 -> 52;
            case 23 -> 28;
            case 24 -> 4;
            case 25 -> 55;
            case 26 -> 54;
            case 27 -> 60;
            case 28 -> 22;
            case 29 -> 7;
            case 30 -> 23;
            case 31 -> 8;
            case 32 -> 58;
            case 33 -> 14;
            case 34 -> 16;
            case 35 -> 63;
            case 36 -> 9;
            case 37 -> 62;
            case 38 -> 10;
            case 39 -> 57;
            case 40 -> 0;
            case 41 -> 42;
            case 42 -> 30;
            case 43 -> 3;
            case 44 -> 38;
            case 45 -> 51;
            case 46 -> 19;
            case 47 -> 20;
            case 48 -> 50;
            case 49 -> 45;
            case 50 -> 21;
            case 51 -> 27;
            case 52 -> 48;
            case 53 -> 39;
            case 54 -> 46;
            case 55 -> 6;
            case 56 -> 32;
            case 57 -> 2;
            case 58 -> 59;
            case 59 -> 13;
            case 60 -> 33;
            case 61 -> 34;
            case 62 -> 29;
            default -> 56;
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
        Rusherhack$266.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u0010AAS7j\f[C\u000f-~\u001cX\b\u001e)v\u001a]RS,r\u000f_\b\u049a";
        objectArray[1] = "f:(OP\u000bO\u00034URWU\u0017$V\u0019FQ\u001f\"SC\u000bT\u001b7Q\u0019\u04c2\u0006";
        objectArray[2] = "\u0003\u0019W4?n* K.=204[-v#4<](,n18H*v\u04a7c";
        objectArray[3] = ".z\u000b1\u0015X2`\tm\u000fL\"cB|\u000bD$f\u00181\u0006](&\u0019vIZ(f\bp\u0010\u0003\u0016a\u0002{\bZ\u0002g\u0002k\u0002C5@\rq\u0003A$z.~\u0014H";
        objectArray[4] = "\u0010@\r\u0012g4\u001bO\u001c]\u001a,\bH\u0015\u0014";
        objectArray[5] = "4HuqU9(Rw-O-8Q<<H>>\u0014g+N (\u0014F6J))";
        objectArray[6] = "odcz\u00115dkr5z7ph";
        objectArray[7] = ",(H\u0000\u0010J''YO}J':M";
        objectArray[8] = "Y\u0010\u001dtc9R\u001f\f;\u00027Y\u0014\ba";
        objectArray[9] = "<gS#\u001a\u0001-;\u0019\u001f;7\u000eA9R:g<gS#\u001a\u0001-;\u0019";
        objectArray[10] = "3_{vMA\u007fEew+\u0001fA}&l\u0011\u000f\u0019\u007fqVC0[{'\u0017\u007f4Nb2I\u0018d_}5+Cu^=-\u0015\u000fo@<K";
        objectArray[11] = "D\u001a\r;A'UFG\u0007k\u0006t>uC-+OJ\u0000kK:\u0013\u0000";
        objectArray[12] = "jG\u0007.\u007fa{\u001bM\u0012\u02aa\u00079BG#hyiBO,";
        objectArray[13] = "\u0002\u001f\bD\u0016r\u0013CBx\u0401\u0014Q\u001aHI\u0001j\u0001\u001a@Fz";
        objectArray[14] = "11[u7l13_q\u000e%\u000boIvwkl?Xip\t0?@mln`._j\u000e";
        objectArray[15] = "N\u001c3P\u0003 _@yl*\u0007b<G%+FN\u001c3P\u0003 _@y";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "#\u0000}nc!r\u001a20\u001ff\u0018Fd<f(\u007f\u0016u#aJ#\u0016m'}-s\u0007r \u001f";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$266.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$266.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$266.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$266.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$266.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$266.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$266.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$266.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$266.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$266.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$266.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$266.b(605146405647214L, 0L);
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
        Method method = Rusherhack$266.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$266.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$266.a(l, l2);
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
                clazz3 = Rusherhack$266.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$266.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$266.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$266.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$266.b(605146405647214L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$266.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$266.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$266.b(605146405647214L, 0L);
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
            if (c == '\u00e9' || c == '\u00f0' || c == '\u00f4' || c == 'a') {
                field = Rusherhack$266.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e9' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f0' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$266.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'e' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$266.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$266" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$266.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

