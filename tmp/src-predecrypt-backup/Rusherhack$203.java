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

public final class Rusherhack$203
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$203 COPY;
    public static final /* enum */ Rusherhack$203 UPLOAD;
    private static final /* synthetic */ Rusherhack$203[] field94;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-1307651797478214636L, -1301305871565729430L, MethodHandles.lookup().lookupClass()).a(27901409938438L);
        long l = a ^ 0x14966059C2F3L;
        b = new Object[16];
        c = new String[16];
        Rusherhack$203.a();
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
        String string = "\u009b\u00d6\r\u00e7V\u00c4!\u00b5\b|\u0099{\u0085\u00f9$\u00c1e";
        int n2 = "\u009b\u00d6\r\u00e7V\u00c4!\u00b5\b|\u0099{\u0085\u00f9$\u00c1e".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$203.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                UPLOAD = new Rusherhack$203();
                COPY = new Rusherhack$203();
                field94 = Rusherhack$203.field582();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$203 valueOf(String string) {
        long l = a ^ 0x11CC22E57A8L;
        return (Rusherhack$203)((Object)Rusherhack$203.a("F", Rusherhack$203.class, (Object)string, (long)5294723627158077850L, (long)l));
    }

    public static Rusherhack$203[] values() {
        long l = a ^ 0x11A06AA21B7AL;
        return (Rusherhack$203[])field94.clone();
    }

    private Rusherhack$203() {
        int n2 = n;
        Rusherhack$203 enum_58395D = this;
    }

    private static /* synthetic */ Rusherhack$203[] field582() {
        long l = a ^ 0x5B4F6745AD9CL;
        Rusherhack$203[] enum_58395DArray = new Rusherhack$203[2];
        enum_58395DArray[5 >> 3] = UPLOAD;
        enum_58395DArray[3 & 5] = COPY;
        return enum_58395DArray;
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
            case 0 -> 44;
            case 1 -> 43;
            case 2 -> 8;
            case 3 -> 59;
            case 4 -> 49;
            case 5 -> 2;
            case 6 -> 62;
            case 7 -> 45;
            case 8 -> 32;
            case 9 -> 29;
            case 10 -> 46;
            case 11 -> 21;
            case 12 -> 11;
            case 13 -> 13;
            case 14 -> 14;
            case 15 -> 6;
            case 16 -> 30;
            case 17 -> 50;
            case 18 -> 25;
            case 19 -> 52;
            case 20 -> 42;
            case 21 -> 53;
            case 22 -> 4;
            case 23 -> 12;
            case 24 -> 28;
            case 25 -> 57;
            case 26 -> 19;
            case 27 -> 22;
            case 28 -> 55;
            case 29 -> 60;
            case 30 -> 37;
            case 31 -> 10;
            case 32 -> 40;
            case 33 -> 0;
            case 34 -> 63;
            case 35 -> 31;
            case 36 -> 48;
            case 37 -> 51;
            case 38 -> 23;
            case 39 -> 7;
            case 40 -> 34;
            case 41 -> 41;
            case 42 -> 47;
            case 43 -> 5;
            case 44 -> 36;
            case 45 -> 9;
            case 46 -> 24;
            case 47 -> 15;
            case 48 -> 18;
            case 49 -> 33;
            case 50 -> 1;
            case 51 -> 61;
            case 52 -> 3;
            case 53 -> 56;
            case 54 -> 39;
            case 55 -> 35;
            case 56 -> 27;
            case 57 -> 26;
            case 58 -> 58;
            case 59 -> 16;
            case 60 -> 20;
            case 61 -> 17;
            case 62 -> 54;
            default -> 38;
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
        Rusherhack$203.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "5\\\u0002S\u001fw)F\u0000\u000f\u0005c9EK\u001e\u0001k?@\u0011S\u0004o*BK\u02ff";
        objectArray[1] = "a\u0000\u0013\u00160LH9\u000f\f2\u0010R-\u001f\u000fy\u0001V%\u0019\n#LS!\f\by\u02e0\u0001";
        objectArray[2] = "aP\"*bMj_3e\tO~\\";
        objectArray[3] = ".D\tm]r%K\u0018\"0r%V\f";
        objectArray[4] = "o\u0005upYnd\nd?$vw\rmv";
        objectArray[5] = "_o4DX=vV(^ZalB8]\u0011phJ>XK=mN+Z\u0011\u0291?";
        objectArray[6] = "GYy\u00134/[C{O.;K@0^*3MEj\u0013/7XG0\u0141";
        objectArray[7] = "\u0006{\u0014\u0013E\u001e\u001aa\u0016O_\n\nb]^[\u0002\fg\u0007\u0013V\u001b\u0000'\u0006T\u0019.\u0005l\u001eXY\u001f+h\u0000X";
        objectArray[8] = "-{7Jzt&t&\u0005\u001bz-\u007f\"_";
        objectArray[9] = "n\u0004\u0013Wg\u0006?^A-\u0128;?Y\u0018\u0017bUaZ\u001e_";
        objectArray[10] = "$\u0012/R[Pw\u000f)\u0012aLt\u0013=\u0004&\\\u001dM%\f_\fq\u001c<W\b2&L)\u0010QP~I:Ra\u000bx\u0018{S\u0003Xe\u001e;i";
        objectArray[11] = "jb\u0013iTH;8A\u0013`2X\u000b#y\u0013Ez%\u001e(I\u0017";
        objectArray[12] = "GEnmGp\u001f^j{#\u013c{\u0002-vZ%\u0019Z(e\u0018\u0015@\u0002\u007ff\u0013w\u0018\u0007l$#";
        objectArray[13] = "@\u000e\u001d7WA\u0011TOMu$nqd\u0001(\u0016\u0012\u0006W2\u0015GHT";
        objectArray[14] = "~R\u0015l\"8/\bG\u0016\u0545\u0005/\u000f\u001e,'kq\f\u0018d]";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\u00071\u001b\rt\u0007Dp\u001c\u001d\u0016\u0011;u\u001b\u0018o\rY-\u001e\u000b-=\u0000uI\b&_XpZJ\u0016";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$203.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$203.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$203.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$203.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$203.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$203.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$203.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$203.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$203.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$203.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$203.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$203.b(589533921560918L, 0L);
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
        Method method = Rusherhack$203.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$203.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$203.a(l, l2);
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
                clazz3 = Rusherhack$203.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$203.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$203.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$203.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$203.b(589533921560918L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$203.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$203.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$203.b(589533921560918L, 0L);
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
            if (c == '\u00e4' || c == '\u00d3' || c == 'q' || c == '\u00f9') {
                field = Rusherhack$203.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'q' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$203.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 's' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'F' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$203.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$203" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$203.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

