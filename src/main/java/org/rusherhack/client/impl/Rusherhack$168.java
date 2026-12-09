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

public final class Rusherhack$168
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$168 HORIZONTAL;
    private static final /* synthetic */ Rusherhack$168[] field111;
    public static final /* enum */ Rusherhack$168 VERTICAL;
    private static String[] invoke86;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$168[] values() {
        long l = a ^ 0x2B68C4D93185L;
        return (Rusherhack$168[])field111.clone();
    }

    public static Rusherhack$168 valueOf(String string) {
        long l = a ^ 0x7E8894B41E6DL;
        return (Rusherhack$168)((Object)Rusherhack$168.a("\u00b5", Rusherhack$168.class, (Object)string, (long)-4286229246599132622L, (long)l));
    }

    private Rusherhack$168() {
        int n2 = n;
        Rusherhack$168 enum_068BC5 = this;
    }

    private static /* synthetic */ Rusherhack$168[] decrypt4() {
        long l = a ^ 0x1C88E69FB590L;
        Rusherhack$168[] enum_068BC5Array = new Rusherhack$168[2];
        enum_068BC5Array[3 & 4] = HORIZONTAL;
        enum_068BC5Array[3 & 5] = VERTICAL;
        return enum_068BC5Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(7906642997764442235L, -1688074822907844940L, MethodHandles.lookup().lookupClass()).a(278395225550798L);
        long l = a ^ 0x3B7E1EC9573DL;
        b = new Object[21];
        c = new String[21];
        Rusherhack$168.a();
        if (Rusherhack$168.field85() != null) {
            Rusherhack$168.a("\u00b5", (Object)new String[3], (long)-8227425217694571592L, (long)l);
        }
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
        String string = "I\u00c3-A\u00e9'\u00c3`\u0096\u0012\u00a5\u00af\f\u00b7I\u00f4\u0010\u0084 2\u00d5\u00c4\u0093\u00a6G\u00ed\u0084\\\u00e0V\u009e_\u00a0";
        int n2 = "I\u00c3-A\u00e9'\u00c3`\u0096\u0012\u00a5\u00af\f\u00b7I\u00f4\u0010\u0084 2\u00d5\u00c4\u0093\u00a6G\u00ed\u0084\\\u00e0V\u009e_\u00a0".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$168.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                HORIZONTAL = new Rusherhack$168();
                VERTICAL = new Rusherhack$168();
                field111 = Rusherhack$168.decrypt4();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static void field388(String[] stringArray) {
        invoke86 = stringArray;
    }

    public static String[] field85() {
        return invoke86;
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
            case 0 -> 49;
            case 1 -> 38;
            case 2 -> 58;
            case 3 -> 20;
            case 4 -> 37;
            case 5 -> 39;
            case 6 -> 32;
            case 7 -> 53;
            case 8 -> 23;
            case 9 -> 35;
            case 10 -> 57;
            case 11 -> 30;
            case 12 -> 54;
            case 13 -> 10;
            case 14 -> 42;
            case 15 -> 63;
            case 16 -> 55;
            case 17 -> 40;
            case 18 -> 26;
            case 19 -> 24;
            case 20 -> 17;
            case 21 -> 16;
            case 22 -> 27;
            case 23 -> 8;
            case 24 -> 21;
            case 25 -> 52;
            case 26 -> 56;
            case 27 -> 19;
            case 28 -> 9;
            case 29 -> 13;
            case 30 -> 14;
            case 31 -> 45;
            case 32 -> 11;
            case 33 -> 2;
            case 34 -> 46;
            case 35 -> 0;
            case 36 -> 6;
            case 37 -> 60;
            case 38 -> 43;
            case 39 -> 47;
            case 40 -> 7;
            case 41 -> 36;
            case 42 -> 28;
            case 43 -> 62;
            case 44 -> 15;
            case 45 -> 12;
            case 46 -> 41;
            case 47 -> 61;
            case 48 -> 34;
            case 49 -> 31;
            case 50 -> 59;
            case 51 -> 4;
            case 52 -> 5;
            case 53 -> 1;
            case 54 -> 22;
            case 55 -> 18;
            case 56 -> 44;
            case 57 -> 29;
            case 58 -> 33;
            case 59 -> 50;
            case 60 -> 48;
            case 61 -> 51;
            case 62 -> 3;
            default -> 25;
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
        Rusherhack$168.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\b:G\u001e Y\u0014 EB:M\u0004#\u000eS>E\u0002&T\u001e;A\u0017$\u000e\u03fe";
        objectArray[1] = "3\u0014Z47\u00008\u001bK{\\\u0002,\u0018";
        objectArray[2] = "5\u0016'0J.>\u00196\u007f'.>\u0004\"";
        objectArray[3] = "\u0005\u001926W'\u000e\u0016#y*?\u001d\u0011*0";
        objectArray[4] = "qRPnw`XkLtu<B\u007f\\w>-FwZrd`CsOp>\u0380\u0011";
        objectArray[5] = "]U:!TtAO8}N`QLslJhWI)!Gq[\t({OmA\t2mLdQS.!vmS^8}kdAT<hC";
        objectArray[6] = "Oc\f\u0003ydfZ\u0010\u0019{8|N\u0000\u001a0)xF\u0006\u001fjd}B\u0013\u001d0\u0384/";
        objectArray[7] = "T@O\u001c\u0000[HZM@\u001aOXY\u0006Q\u001d\\^\u001cF]\u0006G][KS\u0006GT\\\u0006F\u000b^^\u001cf]\u0006G][KS\u0006GT\\";
        objectArray[8] = "q\u0004k\n1\u0001\u0004$`\u0005 Ny<s\u0002)\u0007\u0011";
        objectArray[9] = "\ftPv\u000e<yT[y\u001fs\u0004LH~\u0016:l";
        objectArray[10] = Void.TYPE;
        Rusherhack$168.c[10] = "java/lang/Void";
        objectArray[11] = "\u0019*p.B5\u0012%aa#;\u0019.e;";
        objectArray[12] = "p\u000b&DVVdFZ\u0173(\u0007}\u00066\u000fYRg\u0000d";
        objectArray[13] = "\fj\u0019 s^\u0017w\nDfI\u0015e\u0004\u0003v He\u001bz'[\n%Q)\u0018\u001a\u001f}\u0017~\u007fF\u000e(\u000fDeR\u0001|\u0002:~O\u0012\u0018";
        objectArray[14] = "I5\u0005n]\u0013\u0005-Vj:Qu}U6DG\u0012!Dc\\}O)^-\u0000\u001a\u00138\u000b5:";
        objectArray[15] = "YQ+\u0010>jM\u001cW>\r]l`\u001c)\u0004\u0007YQ+\u0010>jM\u001c";
        objectArray[16] = "r\u007f\u0017[B)$#U\u001f8xI$A\u0001Fn.xPT^TspJ\u001a\u00023/a\u001f\u00028";
        objectArray[17] = "Us\u0006t`RA>z\u01f1\u001e\u0003X~\u0016?oVBxD\u0004";
        objectArray[18] = "A\u001f\u0006eb'URzU[\u0010i==S@\u0003lo\u0013e`:V\u0002\u0007(";
        objectArray[19] = "ZtEeQ\u0005N99\u0138/VOvW|F\u0013A9\u0007\u0015";
        Object[] objectArray2 = objectArray;
        objectArray[20] = "\u001f\u0011-\u00003=\u000b\\Q\u03b7Mn\n\u0013?\u0019$+\u0004\\oprj\u0007_j\nv/G[Q";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$168.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$168.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$168.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$168.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$168.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$168.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$168.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$168.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$168.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$168.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$168.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$168.b(814216352826614L, 0L);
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
        Method method = Rusherhack$168.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$168.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$168.a(l, l2);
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
                clazz3 = Rusherhack$168.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$168.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$168.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$168.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$168.b(814216352826614L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$168.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$168.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$168.b(814216352826614L, 0L);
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
            if (c == '\u00e2' || c == '\u00d3' || c == '\u00de' || c == 'z') {
                field = Rusherhack$168.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e2' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00de' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$168.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'V' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00b5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$168.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$168" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$168.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

