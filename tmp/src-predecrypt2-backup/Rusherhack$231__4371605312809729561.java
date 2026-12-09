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

public final class Rusherhack$231
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$231 OUT;
    private static final /* synthetic */ Rusherhack$231[] string130;
    public static final /* enum */ Rusherhack$231 IN;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$231[] values() {
        long l = a ^ 0x55974DA115CCL;
        return (Rusherhack$231[])string130.clone();
    }

    public static Rusherhack$231 valueOf(String string) {
        long l = a ^ 0xAB7F0FB6872L;
        return (Rusherhack$231)((Object)Rusherhack$231.a("\u00cb", Rusherhack$231.class, (Object)string, (long)-5808368220567733097L, (long)l));
    }

    private static /* synthetic */ Rusherhack$231[] method20() {
        long l = a ^ 0x2ADE3F19D1AL;
        Rusherhack$231[] enum_8B75B4Array = new Rusherhack$231[2];
        enum_8B75B4Array[5 >> 3] = OUT;
        enum_8B75B4Array[5 >> 2] = IN;
        return enum_8B75B4Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(5232191017470887524L, -3300006446834015131L, MethodHandles.lookup().lookupClass()).a(220116833183911L);
        long l = a ^ 0xCF7ACA2653BL;
        b = new Object[16];
        c = new String[16];
        Rusherhack$231.a();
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
        String string = "\u00c8d\u00a6Di^Is\bZj\u00c8\u00b9\u0099\u009b\t\u0010";
        int n2 = "\u00c8d\u00a6Di^Is\bZj\u00c8\u00b9\u0099\u009b\t\u0010".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$231.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                OUT = new Rusherhack$231();
                IN = new Rusherhack$231();
                string130 = Rusherhack$231.method20();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private Rusherhack$231() {
        int n2 = n;
        Rusherhack$231 enum_8B75B4 = this;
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
            case 0 -> 8;
            case 1 -> 33;
            case 2 -> 36;
            case 3 -> 24;
            case 4 -> 30;
            case 5 -> 20;
            case 6 -> 45;
            case 7 -> 12;
            case 8 -> 63;
            case 9 -> 55;
            case 10 -> 2;
            case 11 -> 62;
            case 12 -> 31;
            case 13 -> 17;
            case 14 -> 6;
            case 15 -> 57;
            case 16 -> 42;
            case 17 -> 35;
            case 18 -> 25;
            case 19 -> 10;
            case 20 -> 18;
            case 21 -> 61;
            case 22 -> 21;
            case 23 -> 54;
            case 24 -> 19;
            case 25 -> 59;
            case 26 -> 50;
            case 27 -> 53;
            case 28 -> 9;
            case 29 -> 43;
            case 30 -> 15;
            case 31 -> 34;
            case 32 -> 28;
            case 33 -> 32;
            case 34 -> 38;
            case 35 -> 41;
            case 36 -> 51;
            case 37 -> 39;
            case 38 -> 4;
            case 39 -> 1;
            case 40 -> 52;
            case 41 -> 0;
            case 42 -> 27;
            case 43 -> 16;
            case 44 -> 49;
            case 45 -> 37;
            case 46 -> 56;
            case 47 -> 13;
            case 48 -> 23;
            case 49 -> 26;
            case 50 -> 58;
            case 51 -> 60;
            case 52 -> 47;
            case 53 -> 5;
            case 54 -> 44;
            case 55 -> 40;
            case 56 -> 14;
            case 57 -> 7;
            case 58 -> 48;
            case 59 -> 3;
            case 60 -> 22;
            case 61 -> 29;
            case 62 -> 11;
            default -> 46;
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
        Rusherhack$231.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "T}\u0006pZlHg\u0004,@xXdO=Dp^a\u0015pIiR!\u0014*AuH!\u000e<B|X{\u0012pxuZv\u0004,awKz\u0015";
        objectArray[1] = "3pZ\u0005\u001bc8\u007fKJf{+xB\u0003";
        objectArray[2] = "\u0017h\u0015\u000f\u000ft\u000br\u0017S\u0015`\u001bq\\B\u0011h\u001dt\u0006\u000f\u0014l\bv\\\u01fd";
        objectArray[3] = "NZp\t\u0001\u001fgcl\u0013\u0003C}w|\u0010HRy\u007fz\u0015\u0012\u001f|{o\u0017H\u01ed.";
        objectArray[4] = "T!0y@.H;2%Z:X8y4^2^=#yS+R}12S/N!2yQ4V>69VuZ!0yb7Z*2%`>]6%2\\8^";
        objectArray[5] = "*pgi\u001b\b\u0003I{s\u0019T\u0019]kpRE\u001dUmu\b\b\u0018QxwR\u01faJ";
        objectArray[6] = "\u001f*\u0011gj\u007f\u0014%\u0000(\u0001}\u0000&";
        objectArray[7] = "fh\u000e1o\nmg\u001f~\u0002\nmz\u000b";
        objectArray[8] = "\u0015s8\u001fdt\u001e|)P\u0005z\u0015w-\n";
        objectArray[9] = "&2h\u0013!rm-?\rHPB\u0012\u0004P4{e'a\u001b+,{";
        objectArray[10] = "\n\u0011\u0014\u0019A{A\u000eC\u0007(\u04d43V\u0004SV#K\u0004\u0002\u001b\u0015";
        objectArray[11] = "\bqO:c*\u000fjO;\u0019-]pL0^=4)X-{mX-\u000b8dSSfQ:!!Hz]]%6JsK$\"-Jr1";
        objectArray[12] = "]HA\u0013e;\u0019\u001e T\u000f9SGG@}\"OK \u001f}>F\u001fR\u0004a2!";
        objectArray[13] = "yjv>\u0006k2u! oO\u0006\u0016#8\u0003t)sh'Tj";
        objectArray[14] = "B\u0005/\u007f<*\t\u001axaU\u019c{B?5+r\u0003\u00109}hO";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "A\u0002<`\rP\u0006\u00199\"o\u0001{\u0015.8\b\u0015\t\u000e24oJ\t\u0012;`\u001dQ\u0015\u001e\\";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$231.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$231.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$231.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$231.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$231.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$231.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$231.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$231.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$231.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$231.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$231.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$231.b(624701021956126L, 0L);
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
        Method method = Rusherhack$231.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$231.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$231.a(l, l2);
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
                clazz3 = Rusherhack$231.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$231.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$231.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$231.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$231.b(624701021956126L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$231.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$231.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$231.b(624701021956126L, 0L);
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
            if (c == '\u00c5' || c == '\u00ed' || c == '\u00f1' || c == '\u00f6') {
                field = Rusherhack$231.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ed' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$231.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$231.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$231" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$231.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

