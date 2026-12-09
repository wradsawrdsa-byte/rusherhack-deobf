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

public final class Rusherhack$161 {
    public static final /* synthetic */ int[] string94;
    private static final Object[] a;
    private static final String[] b;

    static {
        long l = RusherhackImpl47.a(8760599988143652645L, 1396988278526913002L, MethodHandles.lookup().lookupClass()).a(98940804773077L) ^ 0x7B597DD62A72L;
        a = new Object[12];
        b = new String[12];
        Rusherhack$161.a();
        string94 = new int[((CallSite)Rusherhack$161.a("\u00ee", (long)-3571673196369721645L, (long)l)).length];
        try {
            Rusherhack$161.a("\u00e9", (long)-3571941144764501032L, (long)l)[Rusherhack$161.a("\u00d6", (Object)Rusherhack$161.a("\u00e9", (long)-3571760942599740186L, (long)l), (long)-3571893281905728560L, (long)l)] = (CallSite)(5 >> 2);
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$161.a("\u00e9", (long)-3571941144764501032L, (long)l)[Rusherhack$161.a("\u00d6", (Object)Rusherhack$161.a("\u00e9", (long)-3571783166473976140L, (long)l), (long)-3571893281905728560L, (long)l)] = (CallSite)2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$161.a("\u00e9", (long)-3571941144764501032L, (long)l)[Rusherhack$161.a("\u00d6", (Object)Rusherhack$161.a("\u00e9", (long)-3572044191424163153L, (long)l), (long)-3571893281905728560L, (long)l)] = (CallSite)3;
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
            case 0 -> 17;
            case 1 -> 29;
            case 2 -> 8;
            case 3 -> 12;
            case 4 -> 20;
            case 5 -> 13;
            case 6 -> 54;
            case 7 -> 25;
            case 8 -> 51;
            case 9 -> 57;
            case 10 -> 27;
            case 11 -> 22;
            case 12 -> 3;
            case 13 -> 55;
            case 14 -> 35;
            case 15 -> 45;
            case 16 -> 63;
            case 17 -> 34;
            case 18 -> 10;
            case 19 -> 9;
            case 20 -> 52;
            case 21 -> 5;
            case 22 -> 38;
            case 23 -> 0;
            case 24 -> 47;
            case 25 -> 58;
            case 26 -> 21;
            case 27 -> 16;
            case 28 -> 1;
            case 29 -> 19;
            case 30 -> 15;
            case 31 -> 32;
            case 32 -> 41;
            case 33 -> 23;
            case 34 -> 48;
            case 35 -> 50;
            case 36 -> 33;
            case 37 -> 49;
            case 38 -> 7;
            case 39 -> 62;
            case 40 -> 53;
            case 41 -> 46;
            case 42 -> 43;
            case 43 -> 30;
            case 44 -> 44;
            case 45 -> 39;
            case 46 -> 26;
            case 47 -> 42;
            case 48 -> 36;
            case 49 -> 37;
            case 50 -> 18;
            case 51 -> 40;
            case 52 -> 6;
            case 53 -> 4;
            case 54 -> 59;
            case 55 -> 11;
            case 56 -> 31;
            case 57 -> 60;
            case 58 -> 28;
            case 59 -> 24;
            case 60 -> 61;
            case 61 -> 56;
            case 62 -> 2;
            default -> 14;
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
        Rusherhack$161.b[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = a;
        a[0] = "|\u001c @,@`\u0006\"\u001c6Tp\u0005i\r2\\v\u00003@7Xc\u0002i\u02ed";
        objectArray[1] = "c&";
        objectArray[2] = "\n\nb\u0014i.\n\nuHe!\u0010AuVe4\u00170'\t6u@\fz[w4;^%\b7";
        objectArray[3] = Integer.TYPE;
        Rusherhack$161.b[3] = "java/lang/Integer";
        objectArray[4] = "\"3gP\u000b/\u0014\u0016gP\u001cs\u0018\u0019}\u001b\u001cm\u0018\fzjN2KM-V\u0013`\n\fV\u0004L3JD";
        objectArray[5] = "\u001d|Q\u0015e\u0016\u0016s@Z\u0004\u0018\u001dxD\u0000";
        objectArray[6] = "D`m#|k\u0010\"|E\u044b\f\u0012`l7)3G<a%";
        objectArray[7] = "@R(ZJ\u001e\u0005\u000b9_)M\u001b\u0006#\u000e~\u001dAP~b\u0013\u001a\u0015S$_VC\u0004V";
        objectArray[8] = "\u0011\u001dc(0\u0017TDr-SDJIh|\u0004\u0014\u0010\u001f4\u0010i\u0013D\u001co-,JU\u0019";
        objectArray[9] = "=B\u0015\u0012#\u001cx\u001b\u0004\u0017@F}\u0017\u001bL)E\u0007A\u001eZ-B<E\u0000\u001b !";
        objectArray[10] = "\u001d0\u007f\u0014\f Xin\u0011ocNmmA\u0014\u001d\u001c5kGVxWk-Co";
        Object[] objectArray2 = objectArray;
        objectArray[11] = "\f\u00024\u001aVGI[%\u001f5\u0014WV?NbD\r\u0001k\"\u000fCY\u00038\u001fJ\u001aH\u0006";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$161.a(l, l2);
            object = a[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$161.a[n] = clazz = Class.forName(b[n]);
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
        Field field = Rusherhack$161.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$161.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$161.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            String string = b[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$161.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$161.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$161.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$161.a[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$161.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$161.a[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$161.b(370935310466990L, 0L);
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
        Method method = Rusherhack$161.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$161.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$161.a(l, l2);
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
                clazz3 = Rusherhack$161.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$161.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$161.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$161.a[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$161.b(370935310466990L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$161.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$161.a[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$161.b(370935310466990L, 0L);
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
            if (c == '\u00c5' || c == '\u00f0' || c == '\u00e9' || c == 'w') {
                field = Rusherhack$161.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f0' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$161.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ee' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$161.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$161" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$161.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

