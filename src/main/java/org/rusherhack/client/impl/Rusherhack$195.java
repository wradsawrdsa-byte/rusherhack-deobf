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

public final class Rusherhack$195
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$195[] invoke12;
    public static final /* enum */ Rusherhack$195 FADE;
    public static final /* enum */ Rusherhack$195 SLIDE;
    public static final /* enum */ Rusherhack$195 STATIC;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$195() {
        int n2 = n;
        Rusherhack$195 enum_45E106 = this;
    }

    public static Rusherhack$195[] values() {
        long l = a ^ 0x7D3CFF048FF8L;
        return (Rusherhack$195[])invoke12.clone();
    }

    private static /* synthetic */ Rusherhack$195[] decrypt2() {
        long l = a ^ 0x7DC9C74EF9L;
        Rusherhack$195[] enum_45E106Array = new Rusherhack$195[3];
        enum_45E106Array[3 >> 2] = STATIC;
        enum_45E106Array[5 >> 2] = SLIDE;
        enum_45E106Array[2] = FADE;
        return enum_45E106Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(1990996583446514222L, 7815243321372854056L, MethodHandles.lookup().lookupClass()).a(280368371346623L);
        long l = a ^ 0x61BFE7F5A0AEL;
        b = new Object[17];
        c = new String[17];
        Rusherhack$195.a();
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
        String string = "\u000b\u00e8-;\u0007\u00e1\u00a5)\b]-QM\u00a9\u001c\u00ec8\b\u0097\u00bc;\u00c6\u00f8\u00d0D=";
        int n2 = "\u000b\u00e8-;\u0007\u00e1\u00a5)\b]-QM\u00a9\u001c\u00ec8\b\u0097\u00bc;\u00c6\u00f8\u00d0D=".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$195.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                STATIC = new Rusherhack$195();
                SLIDE = new Rusherhack$195();
                FADE = new Rusherhack$195();
                invoke12 = Rusherhack$195.decrypt2();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$195 valueOf(String string) {
        long l = a ^ 0x4614E65201A9L;
        return (Rusherhack$195)((Object)Rusherhack$195.a("\u00d4", Rusherhack$195.class, (Object)string, (long)2095233179179720375L, (long)l));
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
            case 1 -> 21;
            case 2 -> 29;
            case 3 -> 34;
            case 4 -> 22;
            case 5 -> 5;
            case 6 -> 53;
            case 7 -> 24;
            case 8 -> 56;
            case 9 -> 23;
            case 10 -> 28;
            case 11 -> 43;
            case 12 -> 35;
            case 13 -> 6;
            case 14 -> 39;
            case 15 -> 12;
            case 16 -> 3;
            case 17 -> 45;
            case 18 -> 51;
            case 19 -> 7;
            case 20 -> 20;
            case 21 -> 41;
            case 22 -> 18;
            case 23 -> 40;
            case 24 -> 52;
            case 25 -> 47;
            case 26 -> 25;
            case 27 -> 26;
            case 28 -> 0;
            case 29 -> 1;
            case 30 -> 58;
            case 31 -> 9;
            case 32 -> 33;
            case 33 -> 57;
            case 34 -> 13;
            case 35 -> 37;
            case 36 -> 63;
            case 37 -> 38;
            case 38 -> 36;
            case 39 -> 30;
            case 40 -> 46;
            case 41 -> 8;
            case 42 -> 32;
            case 43 -> 62;
            case 44 -> 59;
            case 45 -> 11;
            case 46 -> 15;
            case 47 -> 19;
            case 48 -> 27;
            case 49 -> 42;
            case 50 -> 17;
            case 51 -> 31;
            case 52 -> 49;
            case 53 -> 60;
            case 54 -> 50;
            case 55 -> 16;
            case 56 -> 10;
            case 57 -> 4;
            case 58 -> 2;
            case 59 -> 61;
            case 60 -> 14;
            case 61 -> 55;
            case 62 -> 54;
            default -> 48;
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
        Rusherhack$195.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "m`N=\f9qzLa\u0016-ay\u0007p\u0012%g|]=\u0017!r~\u0007\u0269";
        objectArray[1] = "7~V{\u00165\u001eGJa\u0014i\u0004SZb_x\u0000[\\g\u00055\u0005_Ie_\u0261W";
        objectArray[2] = "wr>5\u0000\u0005|}/zk\u0007h~";
        objectArray[3] = "|-c)qkw\"rf\u001ckw?f";
        objectArray[4] = "q5|>\u0007\u0015z:mqz\ri=d8";
        objectArray[5] = "n\u000e\u0013L`!G7\u000fVb}]#\u001fU)lY+\u0019Ps!\\/\fR)\u0275\u000e";
        objectArray[6] = "I/3*B\u0014U51vX\u0000E6zg\\\bC3 *Q\u0011Os!m\u001e$J89a^\u0015d<'a";
        objectArray[7] = ";}]X_v'g_\u0004Eb7d\u0014\u0015Bq1!O\u0002Do'!n\u001f@f&";
        objectArray[8] = ">\u001f\f\u0019Eq5\u0010\u001dV$\u007f>\u001b\u0019\f";
        objectArray[9] = "B\u0005Z$h4T]Z\u001bH\u0012bv=w8<\u0011URa`<";
        objectArray[10] = ";Mq.\u007fThSin@\u0011kFmz\u0007\u0001\u0002\u0018~opT9Yylyo9\u0019zwp\u0005>\u0012kg@VmC)({\u0005s[i\u0017";
        objectArray[11] = "V\u0007\\C\u0004_@_\\|1lsez7j\\\u0004^\u0004\u0012\u0005J\\^";
        objectArray[12] = "iG\bjW`\u007f\u001f\bU\u014a\u000f>\u0001\blIhi\u0014\u0013i9";
        objectArray[13] = "M\b;zw4[P;EB\u001f`z\u0011EueF\t2*c=F";
        objectArray[14] = "\\(msGEQy,+!P`}&!AL\nz-0Q|[}w+\u0011\u0016\\vf;!";
        objectArray[15] = "0\u0004\u00113xa&\\\u0011\f\u0118\u000egB\u00115fi0W\n0";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "\u001dpzD\u001aVF`cL!\n!;9BA\u0016K<2SQ&\u001a;hH\u0011L\u001d0yX!";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$195.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$195.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$195.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$195.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$195.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$195.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$195.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$195.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$195.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$195.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$195.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$195.b(598561243533781L, 0L);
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
        Method method = Rusherhack$195.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$195.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$195.a(l, l2);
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
                clazz3 = Rusherhack$195.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$195.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$195.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$195.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$195.b(598561243533781L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$195.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$195.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$195.b(598561243533781L, 0L);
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
            if (c == 'O' || c == '\u00fe' || c == '\u00d9' || c == 'c') {
                field = Rusherhack$195.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'O' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fe' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$195.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$195.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$195" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$195.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

