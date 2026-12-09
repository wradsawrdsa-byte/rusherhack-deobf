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
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$53 {
    public static final /* synthetic */ int[] field54;
    private static final Object[] a;
    private static final String[] b;

    static {
        long l = RusherhackImpl47.a(-6022682620749586140L, -2030488134508198141L, MethodHandles.lookup().lookupClass()).a(82344304164889L) ^ 0x230160F20767L;
        a = new Object[11];
        b = new String[11];
        Rusherhack$53.a();
        field54 = new int[((CallSite)Rusherhack$53.a("K", (long)5544188853514140404L, (long)l)).length];
        try {
            Rusherhack$53.a("\u00ce", (long)5544098528278331382L, (long)l)[Rusherhack$53.a("d", (Object)Rusherhack$53.a("\u00ce", (long)5544915732158558537L, (long)l), (long)5544820617360163777L, (long)l)] = (CallSite)(3 & 5);
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$53.a("\u00ce", (long)5544098528278331382L, (long)l)[Rusherhack$53.a("d", (Object)Rusherhack$53.a("\u00ce", (long)5545034471419037779L, (long)l), (long)5544820617360163777L, (long)l)] = (CallSite)2;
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
            case 0 -> 19;
            case 1 -> 20;
            case 2 -> 8;
            case 3 -> 50;
            case 4 -> 58;
            case 5 -> 48;
            case 6 -> 30;
            case 7 -> 60;
            case 8 -> 10;
            case 9 -> 22;
            case 10 -> 62;
            case 11 -> 29;
            case 12 -> 3;
            case 13 -> 15;
            case 14 -> 61;
            case 15 -> 28;
            case 16 -> 39;
            case 17 -> 53;
            case 18 -> 25;
            case 19 -> 42;
            case 20 -> 1;
            case 21 -> 4;
            case 22 -> 45;
            case 23 -> 41;
            case 24 -> 40;
            case 25 -> 37;
            case 26 -> 27;
            case 27 -> 5;
            case 28 -> 49;
            case 29 -> 59;
            case 30 -> 31;
            case 31 -> 2;
            case 32 -> 54;
            case 33 -> 9;
            case 34 -> 33;
            case 35 -> 55;
            case 36 -> 13;
            case 37 -> 36;
            case 38 -> 47;
            case 39 -> 23;
            case 40 -> 24;
            case 41 -> 26;
            case 42 -> 34;
            case 43 -> 32;
            case 44 -> 57;
            case 45 -> 7;
            case 46 -> 12;
            case 47 -> 52;
            case 48 -> 14;
            case 49 -> 56;
            case 50 -> 46;
            case 51 -> 38;
            case 52 -> 18;
            case 53 -> 0;
            case 54 -> 44;
            case 55 -> 11;
            case 56 -> 17;
            case 57 -> 63;
            case 58 -> 16;
            case 59 -> 35;
            case 60 -> 21;
            case 61 -> 43;
            case 62 -> 6;
            default -> 51;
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
        Rusherhack$53.b[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = a;
        a[0] = "`\u0006pKf=|\u001cr\u0017|)l\u001f9\u0006{:jZr\u0013q&{Zd\u0011u/jZD\u0011u/j";
        objectArray[1] = Integer.TYPE;
        Rusherhack$53.b[1] = "java/lang/Integer";
        objectArray[2] = "\u0012S^\u000bU{;jB\u0011W'!~R\u0012\u001c6&mTWW#,qEWA!(xTWa!(xTB";
        objectArray[3] = "C&X\u0011O\u001c_<ZMU\bO?\u0011\\Q\u0000I:K\u0011T\u0004\\8\u0011\u0171";
        objectArray[4] = "cn";
        objectArray[5] = "\u000f`V_iL\u0004oG\u0010\bB\u000fdCJ";
        objectArray[6] = "e\u0007\u0019h,\u0005n\u001d\fQ=\u0005`\n\u000f*CV>\f\u001c,/Ph\u0012\u0012Q";
        objectArray[7] = "R`\u0002:\n6\u0011`Qfh\u00f2h`\nb\u0004jW5\u001bb\u0006";
        objectArray[8] = ";\u00069$X\u001d0\u001c,\u001do.\u0017v#mLM5\u001f(wY";
        objectArray[9] = "\f\u001f|Pbv\u0007\u0005iije\u0001\u000ea\u0000i\u001fTVvY\u007f&UTv\u0004\r";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "\u0004\u001c3J\u000f`\u000f\u0006&s8N>0H\u0012\u0010r\\\u0003!\u0019\ng";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$53.a(l, l2);
            object = a[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$53.a[n] = clazz = Class.forName(b[n]);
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
        Field field = Rusherhack$53.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$53.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$53.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            String string = b[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$53.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$53.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$53.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$53.a[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$53.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$53.a[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$53.b(357149796269653L, 0L);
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
        Method method = Rusherhack$53.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$53.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$53.a(l, l2);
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
                clazz3 = Rusherhack$53.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$53.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$53.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$53.a[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$53.b(357149796269653L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$53.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$53.a[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$53.b(357149796269653L, 0L);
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
            if (c == 'h' || c == 'I' || c == '\u00ce' || c == '\u00d1') {
                field = Rusherhack$53.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'h' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'I' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ce' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$53.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$53.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$53" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$53.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

