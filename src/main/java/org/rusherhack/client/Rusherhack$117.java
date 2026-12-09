/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$117 {
    public static final /* synthetic */ int[] field308;
    private static final Object[] a;
    private static final String[] b;

    static {
        long l = RusherhackImpl47.a(5780538935037959098L, 5438009465315406717L, MethodHandles.lookup().lookupClass()).a(204838305871596L) ^ 0x2725459DA0EFL;
        a = new Object[13];
        b = new String[13];
        Rusherhack$117.a();
        field308 = new int[((CallSite)Rusherhack$117.a("\u00ca", (long)-465892869667820212L, (long)l)).length];
        try {
            Rusherhack$117.a("e", (long)-465942249826956660L, (long)l)[Rusherhack$117.a("R", (Object)Rusherhack$117.a("e", (long)-466122277793437488L, (long)l), (long)-465799860202190799L, (long)l)] = (CallSite)(3 & 5);
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$117.a("e", (long)-465942249826956660L, (long)l)[Rusherhack$117.a("R", (Object)Rusherhack$117.a("e", (long)-465064869797870304L, (long)l), (long)-465799860202190799L, (long)l)] = (CallSite)2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$117.a("e", (long)-465942249826956660L, (long)l)[Rusherhack$117.a("R", (Object)Rusherhack$117.a("e", (long)-465081494183531203L, (long)l), (long)-465799860202190799L, (long)l)] = (CallSite)3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$117.a("e", (long)-465942249826956660L, (long)l)[Rusherhack$117.a("R", (Object)Rusherhack$117.a("e", (long)-465988957897238338L, (long)l), (long)-465799860202190799L, (long)l)] = (CallSite)4;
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
            case 0 -> 15;
            case 1 -> 39;
            case 2 -> 59;
            case 3 -> 57;
            case 4 -> 29;
            case 5 -> 35;
            case 6 -> 4;
            case 7 -> 43;
            case 8 -> 0;
            case 9 -> 25;
            case 10 -> 45;
            case 11 -> 52;
            case 12 -> 23;
            case 13 -> 63;
            case 14 -> 8;
            case 15 -> 58;
            case 16 -> 14;
            case 17 -> 55;
            case 18 -> 34;
            case 19 -> 61;
            case 20 -> 12;
            case 21 -> 13;
            case 22 -> 37;
            case 23 -> 19;
            case 24 -> 3;
            case 25 -> 21;
            case 26 -> 38;
            case 27 -> 51;
            case 28 -> 31;
            case 29 -> 24;
            case 30 -> 5;
            case 31 -> 7;
            case 32 -> 16;
            case 33 -> 2;
            case 34 -> 50;
            case 35 -> 20;
            case 36 -> 49;
            case 37 -> 53;
            case 38 -> 26;
            case 39 -> 36;
            case 40 -> 6;
            case 41 -> 18;
            case 42 -> 17;
            case 43 -> 40;
            case 44 -> 27;
            case 45 -> 48;
            case 46 -> 42;
            case 47 -> 30;
            case 48 -> 32;
            case 49 -> 44;
            case 50 -> 1;
            case 51 -> 62;
            case 52 -> 56;
            case 53 -> 11;
            case 54 -> 22;
            case 55 -> 33;
            case 56 -> 9;
            case 57 -> 60;
            case 58 -> 46;
            case 59 -> 28;
            case 60 -> 41;
            case 61 -> 54;
            case 62 -> 47;
            default -> 10;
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
        Rusherhack$117.b[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = a;
        a[0] = "Ar\u0004P\u001fNAr\u0013\f\u0013A[9\u0013\u0012\u0013T\\HALD\u0010";
        objectArray[1] = Integer.TYPE;
        Rusherhack$117.b[1] = "java/lang/Integer";
        objectArray[2] = "\u000ea%%6|\u0012{'y,h\u0002xlh(`\u0004}6%\u0423";
        objectArray[3] = "3\\";
        objectArray[4] = "D.H^Qur\u000bH^F)~\u0004R\u0015F7~\u0011Ud\u0014i)U\u001d";
        objectArray[5] = "\u000b|z3u\u000f\u0000sk|\u0014\u0001\u000bxo&";
        objectArray[6] = "G>\u0005^Kf\u001d6T;\u001fnN?UlL?\u001bb9_\u00143FaP\u0005\u001cb";
        objectArray[7] = "~'T3\u007f\u001f$/\u0005V+\u0017w&\u0004\u0001xF\"xh2 J\u007fx\u0001h(\u001b";
        objectArray[8] = "\r\u0012qDIRW\u001a !\u001dZ\u0004\u0013!vN\u000bQJME\u0016\u0007\fM$\u001f\u001eV";
        objectArray[9] = "EOtL\tL\u001fG%)]DLN$~\u000e\u0015\u0019\u0015HMV\u0019D\u0010!\u0017^H";
        objectArray[10] = "\\9[17C\u0006>M#\\\u02e5egIgb\u0001Y#C28";
        objectArray[11] = "}\nF\u0010,Z'\u0002\u0017uhZ}\u0012\u0017\u000e\u0016\tb\u0004\u0014\nzVv\f\u0003u";
        Object[] objectArray2 = objectArray;
        objectArray[12] = "C\u0000h9QZ\u0019\b9\\\fIK\u000425\u000f3\u001eY/`\u001aHA\u00011?k";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$117.a(l, l2);
            object = a[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$117.a[n] = clazz = Class.forName(b[n]);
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
        Field field = Rusherhack$117.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$117.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$117.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            String string = b[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$117.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$117.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$117.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$117.a[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$117.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$117.a[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$117.b(386628727699318L, 0L);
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
        Method method = Rusherhack$117.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$117.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$117.a(l, l2);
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
                clazz3 = Rusherhack$117.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$117.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$117.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$117.a[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$117.b(386628727699318L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$117.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$117.a[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$117.b(386628727699318L, 0L);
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
            if (c == 'd' || c == 'k' || c == 'e' || c == '\u00ee') {
                field = Rusherhack$117.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'd' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'k' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'e' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$117.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'R' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ca' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$117.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/Rusherhack$117" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$117.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

