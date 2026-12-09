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

public final class Rusherhack$235
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$235 X;
    private static final /* synthetic */ Rusherhack$235[] method40;
    public static final /* enum */ Rusherhack$235 Y;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private static /* synthetic */ Rusherhack$235[] string130() {
        long l = a ^ 0x5B881A25F7E6L;
        Rusherhack$235[] enum_913DA8Array = new Rusherhack$235[2];
        enum_913DA8Array[2 & 5] = X;
        enum_913DA8Array[4 ^ 5] = Y;
        return enum_913DA8Array;
    }

    static {
        a = RusherhackImpl47.a(-1125312781164389453L, -286459559796010887L, MethodHandles.lookup().lookupClass()).a(257124840808225L);
        long l = a ^ 0x31F237AED7E5L;
        b = new Object[16];
        c = new String[16];
        Rusherhack$235.a();
        X = new Rusherhack$235();
        Y = new Rusherhack$235();
        method40 = Rusherhack$235.string130();
    }

    private Rusherhack$235() {
        int n2 = n;
        Rusherhack$235 enum_913DA8 = this;
    }

    public static Rusherhack$235 valueOf(String string) {
        long l = a ^ 0x65DFAE59B70BL;
        return (Rusherhack$235)((Object)Rusherhack$235.a("E", Rusherhack$235.class, (Object)string, (long)77906050528139000L, (long)l));
    }

    public static Rusherhack$235[] values() {
        long l = a ^ 0x4609B7ADDE62L;
        return (Rusherhack$235[])method40.clone();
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
            case 0 -> 48;
            case 1 -> 14;
            case 2 -> 44;
            case 3 -> 63;
            case 4 -> 38;
            case 5 -> 15;
            case 6 -> 25;
            case 7 -> 24;
            case 8 -> 58;
            case 9 -> 12;
            case 10 -> 55;
            case 11 -> 2;
            case 12 -> 30;
            case 13 -> 57;
            case 14 -> 56;
            case 15 -> 18;
            case 16 -> 59;
            case 17 -> 46;
            case 18 -> 34;
            case 19 -> 32;
            case 20 -> 41;
            case 21 -> 29;
            case 22 -> 1;
            case 23 -> 21;
            case 24 -> 19;
            case 25 -> 26;
            case 26 -> 4;
            case 27 -> 5;
            case 28 -> 8;
            case 29 -> 61;
            case 30 -> 35;
            case 31 -> 39;
            case 32 -> 0;
            case 33 -> 42;
            case 34 -> 13;
            case 35 -> 47;
            case 36 -> 11;
            case 37 -> 50;
            case 38 -> 52;
            case 39 -> 6;
            case 40 -> 10;
            case 41 -> 23;
            case 42 -> 3;
            case 43 -> 37;
            case 44 -> 40;
            case 45 -> 51;
            case 46 -> 62;
            case 47 -> 49;
            case 48 -> 43;
            case 49 -> 16;
            case 50 -> 60;
            case 51 -> 28;
            case 52 -> 27;
            case 53 -> 31;
            case 54 -> 9;
            case 55 -> 45;
            case 56 -> 17;
            case 57 -> 53;
            case 58 -> 54;
            case 59 -> 33;
            case 60 -> 36;
            case 61 -> 7;
            case 62 -> 22;
            default -> 20;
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
        Rusherhack$235.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "3\bV4\u0014~/\u0012Th\u000ej?\u0011\u001fy\nb9\u0014E4\u000ff,\u0016\u001f\u00f9";
        objectArray[1] = "\u0014H.Ink=q2Sl7'e\"P'&#m$U}k&i1W'\u00a6t";
        objectArray[2] = ".`G\u0016\u0019\u0016%oVYr\u00141l";
        objectArray[3] = "+&`S\u000fT )q\u001cbT 4e";
        objectArray[4] = "\u001d\fx'\u007fN\u0016\u0003ih\u0002V\u0005\u0004`!";
        objectArray[5] = "/\u0004^n)b3\u001e\\23v#\u001d\u0017#7~%\u0018Mn:g)XL)u`)\u0018]/,9#\u0019W4>o4Xz/5c%\u000eM\u00018c)\u0019W";
        objectArray[6] = "Uq2j~#|H.p|\u007ff\\>s7nbT8vm#gP-t7\u00ee5";
        objectArray[7] = "e*PY(\u001by0R\u00052\u000fi3\u0019\u00145\u001covB\u00033\u0002yvc\u001e7\u000bx";
        objectArray[8] = "\u0000C5\u001b\u0007:\u000bL$Tf4\u0000G \u000e";
        objectArray[9] = "\u0010q~/p$[\"b_\u038bX\u0017!|83<S$a%";
        objectArray[10] = "_Z$&K\u0005\u0002K( *\u0017\u000fC2!m\u0007f\u001d\u007f*G\u0004\fJprAi]\u0018?!P\r\nE#(*P\u001bL%-F\r\n@#L";
        objectArray[11] = "\u0019\u001f?B\u001bERL#2t9\u0019\u001f?B\u001bERL#";
        objectArray[12] = "@\u000b\u0017\u0011Ki\u000bX\u000ba\u04be\u0015G[\u0015\u0006\bq\u0003^\b\u001bt";
        objectArray[13] = "\u001cH>E(\rW\u001b\"5Fq\u001cH>E(\rW\u001b\"";
        objectArray[14] = "y\u000e!|mts\u00126rQeBL`m<3&\u001b=q5IyH/p+-.\u00153yQ";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "KcD\u001bos\u0016`\u001dN_fvdDT20\u00123\u0019H;JM`\u000bI%.\u001a=\u0017@_";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$235.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$235.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$235.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$235.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$235.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$235.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$235.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$235.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$235.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$235.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$235.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$235.b(606599334959842L, 0L);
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
        Method method = Rusherhack$235.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$235.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$235.a(l, l2);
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
                clazz3 = Rusherhack$235.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$235.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$235.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$235.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$235.b(606599334959842L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$235.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$235.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$235.b(606599334959842L, 0L);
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
            if (c == '\u00e9' || c == 'v' || c == '\u00d5' || c == 'C') {
                field = Rusherhack$235.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e9' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'v' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$235.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'T' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'E' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$235.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$235" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$235.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

