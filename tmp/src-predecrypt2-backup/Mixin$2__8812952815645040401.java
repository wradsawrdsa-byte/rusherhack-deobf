/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.util;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Mixin$2 {
    public static final /* synthetic */ int[] X;
    private static final Object[] a;
    private static final String[] b;

    static {
        long l = RusherhackImpl47.a(6639569243560042268L, 8229295441420050540L, MethodHandles.lookup().lookupClass()).a(175190887014696L) ^ 0x7AC2F1EC7EA9L;
        a = new Object[12];
        b = new String[12];
        Mixin$2.a();
        X = new int[((CallSite)Mixin$2.a("N", (long)-2271112164034632742L, (long)l)).length];
        try {
            Mixin$2.a("\u00f5", (long)-2271175201890732702L, (long)l)[Mixin$2.a("\u00ef", (Object)Mixin$2.a("\u00f5", (long)-2271835833044356411L, (long)l), (long)-2271025393882456016L, (long)l)] = (CallSite)(2 ^ 3);
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Mixin$2.a("\u00f5", (long)-2271175201890732702L, (long)l)[Mixin$2.a("\u00ef", (Object)Mixin$2.a("\u00f5", (long)-2271867359738467054L, (long)l), (long)-2271025393882456016L, (long)l)] = (CallSite)2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Mixin$2.a("\u00f5", (long)-2271175201890732702L, (long)l)[Mixin$2.a("\u00ef", (Object)Mixin$2.a("\u00f5", (long)-2270942861764895106L, (long)l), (long)-2271025393882456016L, (long)l)] = (CallSite)3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (b[n3] != null) {
            return n3;
        }
        Object object = a[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 37;
            case 1 -> 9;
            case 2 -> 59;
            case 3 -> 46;
            case 4 -> 53;
            case 5 -> 4;
            case 6 -> 56;
            case 7 -> 5;
            case 8 -> 15;
            case 9 -> 57;
            case 10 -> 0;
            case 11 -> 1;
            case 12 -> 60;
            case 13 -> 38;
            case 14 -> 52;
            case 15 -> 23;
            case 16 -> 44;
            case 17 -> 34;
            case 18 -> 14;
            case 19 -> 41;
            case 20 -> 32;
            case 21 -> 42;
            case 22 -> 25;
            case 23 -> 11;
            case 24 -> 2;
            case 25 -> 36;
            case 26 -> 24;
            case 27 -> 16;
            case 28 -> 54;
            case 29 -> 51;
            case 30 -> 12;
            case 31 -> 27;
            case 32 -> 39;
            case 33 -> 13;
            case 34 -> 8;
            case 35 -> 33;
            case 36 -> 20;
            case 37 -> 48;
            case 38 -> 45;
            case 39 -> 29;
            case 40 -> 50;
            case 41 -> 21;
            case 42 -> 58;
            case 43 -> 31;
            case 44 -> 40;
            case 45 -> 6;
            case 46 -> 30;
            case 47 -> 43;
            case 48 -> 61;
            case 49 -> 47;
            case 50 -> 28;
            case 51 -> 10;
            case 52 -> 55;
            case 53 -> 17;
            case 54 -> 19;
            case 55 -> 18;
            case 56 -> 49;
            case 57 -> 62;
            case 58 -> 26;
            case 59 -> 7;
            case 60 -> 22;
            case 61 -> 3;
            case 62 -> 63;
            default -> 35;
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
        Mixin$2.b[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = a;
        a[0] = "74\u000b\u001cx'74\u001c@t(-\u007f\u001c^t=*\u000eL\u0000\"j:=\u001eAf\u0011oeN\u0007";
        objectArray[1] = "\u001a\r[\u001c\u000e2\u0006\u0017Y@\u0014&\u0016\u0014\u0012_\u0015?\u001c\u0011\u0012G\b.\u0019Q\u0380";
        objectArray[2] = "]'";
        objectArray[3] = "Il\u001az7\u0007\u007fI\u001az [sF\u00001 EsS\u0007@p\u001b%\u0004\u0017s\"Za\u007fB+r\u001c)";
        objectArray[4] = Integer.TYPE;
        Mixin$2.b[4] = "java/lang/Integer";
        objectArray[5] = ".r;\rk\b%}*B\n\u0006.v.\u0018";
        objectArray[6] = "N<{}c8@2(\u0017k7Ni.@>m\u0012<~\u0017hg\u001ag$yfiI";
        objectArray[7] = "0\u0012#|\u001am>\u001cp\u0016\u0012b0GvAG8l\u0012!\u0016\u00112dI|x\u001f<7";
        objectArray[8] = "A\u0002Df\u001a\u0013_\t\u0010\u0002*k\u0001\u001fS>\u0004\n\u0007\u0014Dz";
        objectArray[9] = "X^$W\teVPw=\u0011bQ\u0012pFo1S\u0004`S^5_P%=";
        objectArray[10] = "\\=?p7DR3l\u001a6P]m`s5*\nbm|.[U<~`Q";
        Object[] objectArray2 = objectArray;
        objectArray[11] = "\u001d\u0018)\u0006\u001c\u001b\u0013\u0016zl\u0014\u0014\u001dM|;ANA\u0018-l\u0017DICv\u0002\u0019J\u001a";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Mixin$2.a(l, l2);
            object = a[n];
            try {
                if (!(object instanceof String)) break block2;
                Mixin$2.a[n] = clazz = Class.forName(b[n]);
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
        Field field = Mixin$2.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Mixin$2.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Mixin$2.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            String string = b[n];
            int n2 = string.indexOf(8);
            Class clazz = Mixin$2.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mixin$2.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mixin$2.a(clazz3, string2, clazz2)) != null) {
                    Mixin$2.a[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mixin$2.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mixin$2.a[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mixin$2.b(363466363677170L, 0L);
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
        Method method = Mixin$2.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Mixin$2.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Mixin$2.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = b[n];
                int n3 = string2.indexOf(8);
                clazz3 = Mixin$2.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mixin$2.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mixin$2.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mixin$2.a[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mixin$2.b(363466363677170L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mixin$2.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mixin$2.a[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mixin$2.b(363466363677170L, 0L);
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
            if (c == 'g' || c == 'u' || c == '\u00f5' || c == 'S') {
                field = Mixin$2.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'g' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'u' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Mixin$2.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ef' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'N' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Mixin$2.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/mixin/util/Mixin$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Mixin$2.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

