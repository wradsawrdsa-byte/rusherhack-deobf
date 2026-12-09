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

public final class Rusherhack$267
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$267 VANILLA;
    public static final /* enum */ Rusherhack$267 ALTERNATE;
    private static final /* synthetic */ Rusherhack$267[] field497;
    public static final /* enum */ Rusherhack$267 SEQUENTIAL;
    public static final /* enum */ Rusherhack$267 INSTANT;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static Rusherhack$267 valueOf(String string) {
        long l = a ^ 0xF64095B6CBBL;
        return (Rusherhack$267)((Object)Rusherhack$267.a("\u00b5", Rusherhack$267.class, (Object)string, (long)2555010975055014067L, (long)l));
    }

    private Rusherhack$267() {
        int n2 = n;
        Rusherhack$267 enum_BB13C3 = this;
    }

    public static Rusherhack$267[] values() {
        long l = a ^ 0x74D7992ABE9FL;
        return (Rusherhack$267[])field497.clone();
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
            case 0 -> 15;
            case 1 -> 21;
            case 2 -> 53;
            case 3 -> 11;
            case 4 -> 3;
            case 5 -> 34;
            case 6 -> 35;
            case 7 -> 14;
            case 8 -> 41;
            case 9 -> 25;
            case 10 -> 17;
            case 11 -> 57;
            case 12 -> 38;
            case 13 -> 24;
            case 14 -> 60;
            case 15 -> 55;
            case 16 -> 54;
            case 17 -> 6;
            case 18 -> 1;
            case 19 -> 7;
            case 20 -> 4;
            case 21 -> 33;
            case 22 -> 50;
            case 23 -> 56;
            case 24 -> 0;
            case 25 -> 8;
            case 26 -> 16;
            case 27 -> 49;
            case 28 -> 28;
            case 29 -> 9;
            case 30 -> 10;
            case 31 -> 36;
            case 32 -> 58;
            case 33 -> 62;
            case 34 -> 59;
            case 35 -> 39;
            case 36 -> 40;
            case 37 -> 32;
            case 38 -> 46;
            case 39 -> 51;
            case 40 -> 2;
            case 41 -> 5;
            case 42 -> 44;
            case 43 -> 37;
            case 44 -> 47;
            case 45 -> 23;
            case 46 -> 31;
            case 47 -> 63;
            case 48 -> 29;
            case 49 -> 18;
            case 50 -> 20;
            case 51 -> 48;
            case 52 -> 26;
            case 53 -> 42;
            case 54 -> 13;
            case 55 -> 30;
            case 56 -> 43;
            case 57 -> 12;
            case 58 -> 22;
            case 59 -> 52;
            case 60 -> 19;
            case 61 -> 61;
            case 62 -> 45;
            default -> 27;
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
        Rusherhack$267.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "*Z6N `6@4\u0012:t&C\u007f\u0003>| F%N3e,\u00067\u00053a0Z4N1z(E0\u000e6;$Z6N\u0010y*K:27s Z4\u000e1p";
        objectArray[1] = "\\IB8\u0002&WFSw\u007f>DAZ>";
        objectArray[2] = "\u0006n\u000fr}|\u001at\r.gh\nwF?c`\fr\u001crfd\u0019pF\u0155";
        objectArray[3] = "9v]i?r\u0010OAs=.\n[Qpv?\u000eSWu,r\u000bWBwv\u0155Y";
        objectArray[4] = "\u00044Y\u0012g\u0006\u0018.[N}\u0012\b-\u0010_y\u001a\u000e(J\u0012t\u0003\u0002hKU;\u0004\u0002(ZSb]</PXz\u0004()PHp\u001d\u001f\u000e_Rq\u001f\u000e4|]f\u0016";
        objectArray[5] = "\u0019MH\u001b:\u000b0tT\u00018W*`D\u0002sF.hB\u0007)\u000b+lW\u0005s\u012cy";
        objectArray[6] = "q\u0003(SV>z\f9\u001c=<n\u000f";
        objectArray[7] = "\u001b\"^\u0011l>\u0010-O^\u0001>\u00100[";
        objectArray[8] = "w\u0005S[n!|\nB\u0014\u000f/w\u0001FN";
        objectArray[9] = "w\frS!27AuLST\u0007;\u000eo\u0017CND>\u0016+xv\u0004s\u00114";
        objectArray[10] = "o)\u007f85N/dx'G7\u0010\u0003\u001e\t\u0001*Va3}?\u0004n!~z ";
        objectArray[11] = "\u000b\tA\u0002aMKDF\u001d\u0013\u00b62C\u0004\u0002a\n\n\u0005\u0019\u0004zu";
        objectArray[12] = "\u0007\u0004\r6\u0004x\\ZS#hxR\u0001\u0010%/h;X\u0004!\u0005e\u0000]\u0010!\u0017\u0006AU\u000ewSx\u000b]\u0002HTg[\u001b\u00016\u000f9\u0005\u000em";
        objectArray[13] = ",pl\u0001&_l=k\u001eT\u04e3\u0015:)\u0001&\u0018-|4\u0007=";
        objectArray[14] = ";Z-\u000bF\u001f{\u0017*\u00144|OrM>r{CbTs\rV?SbKM\u001b8L";
        objectArray[15] = " q\u0004\u0007dFi.[|!>cx_C6@)pS|w\u000ezw\u0007\u0002=\u0006vH";
        objectArray[16] = "2n>C56r#9\\GGOCNa\u0001GWR\u0003\u000263sm;B{4l";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "$9AGow\"9@AT#\u001e?@Ck4`uHOTu.&O\u001b*?&*p";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$267.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$267.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$267.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$267.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$267.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$267.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$267.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$267.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$267.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$267.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$267.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$267.b(600543162070262L, 0L);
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
        Method method = Rusherhack$267.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$267.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$267.a(l, l2);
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
                clazz3 = Rusherhack$267.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$267.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$267.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$267.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$267.b(600543162070262L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$267.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$267.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$267.b(600543162070262L, 0L);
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
            if (c == 'c' || c == 'K' || c == 'Z' || c == 'e') {
                field = Rusherhack$267.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'c' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'K' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'Z' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$267.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00b5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$267.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$267" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$267.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

