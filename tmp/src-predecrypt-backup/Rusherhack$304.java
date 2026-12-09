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

public final class Rusherhack$304
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$304 SKY;
    public static final /* enum */ Rusherhack$304 PLAYER;
    public static final /* enum */ Rusherhack$304 CUSTOM;
    private static final /* synthetic */ Rusherhack$304[] field280;
    public static final /* enum */ Rusherhack$304 VOID;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$304[] values() {
        long l = a ^ 0x69F009C84E1CL;
        return (Rusherhack$304[])field280.clone();
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private Rusherhack$304() {
        int n2 = n;
        Rusherhack$304 enum_E8CB3A = this;
    }

    public static Rusherhack$304 valueOf(String string) {
        long l = a ^ 0x75C0A967B149L;
        return (Rusherhack$304)((Object)Rusherhack$304.a("T", Rusherhack$304.class, (Object)string, (long)115433651294037800L, (long)l));
    }

    private static /* synthetic */ Rusherhack$304[] string46() {
        long l = a ^ 0x183F1BFACB7AL;
        Rusherhack$304[] enum_E8CB3AArray = new Rusherhack$304[4];
        enum_E8CB3AArray[3 & 4] = VOID;
        enum_E8CB3AArray[3 & 5] = SKY;
        enum_E8CB3AArray[2] = PLAYER;
        enum_E8CB3AArray[3] = CUSTOM;
        return enum_E8CB3AArray;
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
            case 0 -> 3;
            case 1 -> 56;
            case 2 -> 42;
            case 3 -> 35;
            case 4 -> 60;
            case 5 -> 52;
            case 6 -> 38;
            case 7 -> 29;
            case 8 -> 37;
            case 9 -> 58;
            case 10 -> 9;
            case 11 -> 8;
            case 12 -> 1;
            case 13 -> 23;
            case 14 -> 24;
            case 15 -> 2;
            case 16 -> 10;
            case 17 -> 34;
            case 18 -> 39;
            case 19 -> 20;
            case 20 -> 47;
            case 21 -> 7;
            case 22 -> 63;
            case 23 -> 40;
            case 24 -> 14;
            case 25 -> 45;
            case 26 -> 44;
            case 27 -> 5;
            case 28 -> 22;
            case 29 -> 59;
            case 30 -> 30;
            case 31 -> 21;
            case 32 -> 26;
            case 33 -> 36;
            case 34 -> 62;
            case 35 -> 11;
            case 36 -> 16;
            case 37 -> 12;
            case 38 -> 61;
            case 39 -> 6;
            case 40 -> 18;
            case 41 -> 19;
            case 42 -> 4;
            case 43 -> 27;
            case 44 -> 55;
            case 45 -> 31;
            case 46 -> 57;
            case 47 -> 50;
            case 48 -> 32;
            case 49 -> 51;
            case 50 -> 0;
            case 51 -> 28;
            case 52 -> 13;
            case 53 -> 25;
            case 54 -> 54;
            case 55 -> 17;
            case 56 -> 43;
            case 57 -> 41;
            case 58 -> 33;
            case 59 -> 48;
            case 60 -> 49;
            case 61 -> 15;
            case 62 -> 46;
            default -> 53;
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
        Rusherhack$304.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u0007I}Al\u001c\u001bS\u007f\u001dv\b\u000bP4\fr\u0000\rUnAw\u0004\u0018W4\u012c";
        objectArray[1] = "\u0003$7/\t\u000e\b+&`b\f\u001c(";
        objectArray[2] = "B{1\u001b +It TM+Ii4";
        objectArray[3] = "dq\u0013w]Io~\u00028 Q|y\u000bq";
        objectArray[4] = "y\u001b;Ts\u001fe\u00019\bi\u000bu\u0002r\u0019m\u0003s\u0007(T`\u001a\u007fG.\u001fo\u000es\u001br(d\u0004r\f.9n\u0004b\f$\u000e";
        objectArray[5] = "!>M[HT\b\u0007QAJ\b\u0012\u0013AB\u0001\u0019\u0016\u001bGG[T\u0013\u001fRE\u0001\u0139A";
        objectArray[6] = "8\u00060yU]$\u001c2%OI4\u001fy4KA2\u001a#yFX>Z12F\\\"\u00062yDG:\u001969C\u00066\u00060ybF4\u001c69Sz2\u00122%BF4\u0011";
        objectArray[7] = ":\b0`,\u0003\u00131,z._\t%<yeN\r-:|?\u0003\b)/~e\u016eZ";
        objectArray[8] = "}zI\u0010e-vuX_\u0004#}~\\\u0005";
        objectArray[9] = "_\u00167zR_L\u00003Aif{(\u0014\u001b1O]\u0017b\"L\\K\u0013";
        objectArray[10] = "*\u007f5i\u0001*~'2(|7\u0011{pk\u0017`|3 %M\u001b+\u007fr<\u0007vc/<f|";
        objectArray[11] = "f*\fr+Xu<\bI\u0222%6}\u001e#pU:8\u00039";
        objectArray[12] = "_HHX~%L^LcF\u001bc'K\fscQZX\u001aw";
        objectArray[13] = "a'\u0003\u0018&mdq\u000f\u001e\u0016t1|\u0010\tQdX!\u0000\u001c,51(\u0007\u0014z\nb&Q\u000fmg*v\u001fU\u00163gv\u0011Tq61z\u0017d";
        objectArray[14] = "Sk\u0015x\u000e\u0019@}\u0011C3#\u007fH{.\u0002\n\u0005g\u0006=\u0014\u000e";
        objectArray[15] = "\rQ\r\u0013\u0017r\u001eG\t(\u01a9\u000f]\u0006\u001fBL\u007fQC\u0002Xt";
        objectArray[16] = "Tr{r $Gd\u007fI\b\u0004bAR\fC4Vs.*>'@w";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "T$\u0012aQ\u0003\u0011%@1=\u0013h{@1VD\u00053\u0010\u007f\f?R\u007fBfFR\u001a/\f<=";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$304.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$304.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$304.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$304.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$304.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$304.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$304.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$304.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$304.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$304.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$304.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$304.b(626151385100761L, 0L);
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
        Method method = Rusherhack$304.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$304.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$304.a(l, l2);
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
                clazz3 = Rusherhack$304.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$304.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$304.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$304.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$304.b(626151385100761L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$304.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$304.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$304.b(626151385100761L, 0L);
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
            if (c == 'O' || c == '\u00c4' || c == '\u00ba' || c == 'k') {
                field = Rusherhack$304.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'O' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c4' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ba' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$304.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'T' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$304.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$304" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$304.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

