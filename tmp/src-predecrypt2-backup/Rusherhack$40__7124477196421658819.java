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

public final class Rusherhack$40 {
    public static final /* synthetic */ int[] invoke82;
    private static final Object[] a;
    private static final String[] b;

    static {
        long l = RusherhackImpl47.a(-2991688623534381388L, 2903149216437233856L, MethodHandles.lookup().lookupClass()).a(140200097992359L) ^ 0xFF19807B0E7L;
        a = new Object[13];
        b = new String[13];
        Rusherhack$40.a();
        invoke82 = new int[((CallSite)Rusherhack$40.a("\u00d3", (long)4762258521067009902L, (long)l)).length];
        try {
            Rusherhack$40.a("\u00ed", (long)4762028636120542936L, (long)l)[Rusherhack$40.a("\u00d9", (Object)Rusherhack$40.a("\u00ed", (long)4761932469302991409L, (long)l), (long)4762187666025975009L, (long)l)] = (CallSite)(4 ^ 5);
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$40.a("\u00ed", (long)4762028636120542936L, (long)l)[Rusherhack$40.a("\u00d9", (Object)Rusherhack$40.a("\u00ed", (long)4762064733463394490L, (long)l), (long)4762187666025975009L, (long)l)] = (CallSite)2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$40.a("\u00ed", (long)4762028636120542936L, (long)l)[Rusherhack$40.a("\u00d9", (Object)Rusherhack$40.a("\u00ed", (long)4762291805225838131L, (long)l), (long)4762187666025975009L, (long)l)] = (CallSite)3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$40.a("\u00ed", (long)4762028636120542936L, (long)l)[Rusherhack$40.a("\u00d9", (Object)Rusherhack$40.a("\u00ed", (long)4761855547021878752L, (long)l), (long)4762187666025975009L, (long)l)] = (CallSite)4;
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
            case 0 -> 34;
            case 1 -> 57;
            case 2 -> 62;
            case 3 -> 46;
            case 4 -> 0;
            case 5 -> 28;
            case 6 -> 8;
            case 7 -> 60;
            case 8 -> 53;
            case 9 -> 44;
            case 10 -> 3;
            case 11 -> 4;
            case 12 -> 31;
            case 13 -> 63;
            case 14 -> 37;
            case 15 -> 55;
            case 16 -> 52;
            case 17 -> 42;
            case 18 -> 1;
            case 19 -> 26;
            case 20 -> 17;
            case 21 -> 30;
            case 22 -> 25;
            case 23 -> 13;
            case 24 -> 33;
            case 25 -> 41;
            case 26 -> 2;
            case 27 -> 58;
            case 28 -> 59;
            case 29 -> 51;
            case 30 -> 61;
            case 31 -> 18;
            case 32 -> 9;
            case 33 -> 36;
            case 34 -> 23;
            case 35 -> 24;
            case 36 -> 29;
            case 37 -> 50;
            case 38 -> 6;
            case 39 -> 10;
            case 40 -> 12;
            case 41 -> 38;
            case 42 -> 45;
            case 43 -> 40;
            case 44 -> 11;
            case 45 -> 20;
            case 46 -> 43;
            case 47 -> 22;
            case 48 -> 47;
            case 49 -> 49;
            case 50 -> 7;
            case 51 -> 39;
            case 52 -> 15;
            case 53 -> 56;
            case 54 -> 14;
            case 55 -> 27;
            case 56 -> 35;
            case 57 -> 5;
            case 58 -> 54;
            case 59 -> 21;
            case 60 -> 16;
            case 61 -> 48;
            case 62 -> 32;
            default -> 19;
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
        Rusherhack$40.b[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = a;
        a[0] = "\u007f\"\u0014i\b>\u007f\"\u00035\u00041ei\u0003+\u0004$b\u0018Q~Vc";
        objectArray[1] = "S\u001fy5 !O\u0005{i:5_\u00060x>=Y\u0003j5;9L\u00010\u011d";
        objectArray[2] = "Da";
        objectArray[3] = Integer.TYPE;
        Rusherhack$40.b[3] = "java/lang/Integer";
        objectArray[4] = "k\u0007?V|9]\"?VkeQ-%\u001dk{Q8\"l9.\u0003\u007fj";
        objectArray[5] = "'\n+MA-,\u0005:\u0002 #'\u000e>X";
        objectArray[6] = "c\u001d3\u0005zYj\u000fq~/\u0007k\u0019%)p\\?LI\u001b!\u001c}Fv\u00123^";
        objectArray[7] = ")\"0\u0015\u0012! 0rnG\u007f!&&9\u0018$u\u007fJ\u000bId7yu\u0002[&";
        objectArray[8] = "X>GWWq\u001de\u0005\u0004(\u03eaa;\u001a\tNr[>\u001dAQ";
        objectArray[9] = "^\u0013y\u007fo\"W\u0001;\u0004:|V\u0017oSe'\u0001K\u0003a4g@H<h&%";
        objectArray[10] = "D.FeC\u007fM<\u0004\u001e\u001f:M/Zw\u001c@\u001b+\rnI>\u001b/N.x";
        objectArray[11] = "c1\u001az\u0007sj#X\u0001B%b,\rz<w>0^oXpk`\u000e\u0001";
        Object[] objectArray2 = objectArray;
        objectArray[12] = "L,\u0017G\u001f<E>U<JbD(\u0001k\u00159\u0010rmYDyRwRPV;";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$40.a(l, l2);
            object = a[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$40.a[n] = clazz = Class.forName(b[n]);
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
        Field field = Rusherhack$40.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$40.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$40.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            String string = b[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$40.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$40.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$40.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$40.a[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$40.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$40.a[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$40.b(363349062416450L, 0L);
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
        Method method = Rusherhack$40.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$40.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$40.a(l, l2);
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
                clazz3 = Rusherhack$40.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$40.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$40.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$40.a[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$40.b(363349062416450L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$40.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$40.a[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$40.b(363349062416450L, 0L);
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
            if (c == '\u00dd' || c == '\u00c1' || c == '\u00ed' || c == '\u00fa') {
                field = Rusherhack$40.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c1' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ed' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$40.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$40.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$40" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$40.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

