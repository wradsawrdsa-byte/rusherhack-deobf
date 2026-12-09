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

public final class Rusherhack$308
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$308 DOWN;
    public static final /* enum */ Rusherhack$308 STUTTER;
    public static final /* enum */ Rusherhack$308 UP;
    public static final /* enum */ Rusherhack$308 REVERSE;
    private static final /* synthetic */ Rusherhack$308[] invoke101;
    public static final /* enum */ Rusherhack$308 CUSTOM;
    public static final /* enum */ Rusherhack$308 OFF;
    private static final long a;
    private static final long b;
    private static final Object[] c;
    private static final String[] d;

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private Rusherhack$308() {
        int n2 = n;
        Rusherhack$308 enum_F2B657 = this;
    }

    public static Rusherhack$308[] values() {
        long l = a ^ 0x3ADE74AFE594L;
        return (Rusherhack$308[])invoke101.clone();
    }

    public static Rusherhack$308 valueOf(String string) {
        long l = a ^ 0x2FC5FFA8C2B9L;
        return (Rusherhack$308)((Object)Rusherhack$308.a("J", Rusherhack$308.class, (Object)string, (long)3752744239901494505L, (long)l));
    }

    private static /* synthetic */ Rusherhack$308[] field417() {
        long l = a ^ 0x7EC7329B09FDL;
        Rusherhack$308[] enum_F2B657Array = new Rusherhack$308[(int)b];
        enum_F2B657Array[3 >> 2] = CUSTOM;
        enum_F2B657Array[2 ^ 3] = REVERSE;
        enum_F2B657Array[2] = DOWN;
        enum_F2B657Array[3] = UP;
        enum_F2B657Array[4] = STUTTER;
        enum_F2B657Array[5] = OFF;
        return enum_F2B657Array;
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
        if (d[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 8;
            case 1 -> 43;
            case 2 -> 38;
            case 3 -> 36;
            case 4 -> 46;
            case 5 -> 22;
            case 6 -> 44;
            case 7 -> 19;
            case 8 -> 42;
            case 9 -> 16;
            case 10 -> 32;
            case 11 -> 56;
            case 12 -> 39;
            case 13 -> 47;
            case 14 -> 29;
            case 15 -> 33;
            case 16 -> 10;
            case 17 -> 51;
            case 18 -> 7;
            case 19 -> 18;
            case 20 -> 60;
            case 21 -> 6;
            case 22 -> 23;
            case 23 -> 31;
            case 24 -> 57;
            case 25 -> 59;
            case 26 -> 34;
            case 27 -> 63;
            case 28 -> 58;
            case 29 -> 0;
            case 30 -> 11;
            case 31 -> 5;
            case 32 -> 61;
            case 33 -> 55;
            case 34 -> 2;
            case 35 -> 12;
            case 36 -> 40;
            case 37 -> 17;
            case 38 -> 24;
            case 39 -> 9;
            case 40 -> 25;
            case 41 -> 45;
            case 42 -> 41;
            case 43 -> 30;
            case 44 -> 53;
            case 45 -> 26;
            case 46 -> 28;
            case 47 -> 50;
            case 48 -> 35;
            case 49 -> 14;
            case 50 -> 48;
            case 51 -> 21;
            case 52 -> 20;
            case 53 -> 15;
            case 54 -> 62;
            case 55 -> 27;
            case 56 -> 1;
            case 57 -> 13;
            case 58 -> 37;
            case 59 -> 54;
            case 60 -> 49;
            case 61 -> 4;
            case 62 -> 3;
            default -> 52;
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
        Rusherhack$308.d[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = c;
        c[0] = "\r@7qL`\u0011Z5-Vt\u0001Y~<R|\u0007\\$qWx\u0012^~\u0269";
        objectArray[1] = "mkDl\u000fdDRXv\r8^FHuF)ZNNp\u001cd_J[rF\u027c\r";
        objectArray[2] = "#\u000euO]\u0015?\u0014w\u0013G\u0001/\u0017<\u0002@\u0012)Rs\u000fF\r-\b{\u000eAN\r\u0012{\fN\u0014%\u0013|";
        objectArray[3] = "\\8jNu\u0012W7{\u0001\b\nD0rH";
        objectArray[4] = "b&y\u0005p~~<{Yjjn?0Hmyhzk_kg~zJBon\u007f";
        objectArray[5] = "\r\u000f\\l\t\u0017\u0006\u0000M#b\u0015\u0012\u0003";
        objectArray[6] = "|?Je[Dw0[*6Dw-O";
        objectArray[7] = "q\u0004Ht\u00121X=Tn\u0010mB)Dm[|F!Bh\u00011C%Wj[\u0229\u0011";
        objectArray[8] = "\u007f'r<\u0001vt(cs`x\u007f#g)";
        objectArray[9] = "]hG\u000f(\u0005UhJ0\u03a6tY \u0010Z3K\rs\u001dKZ";
        objectArray[10] = "`~L<9^h~A\u0003\u0010s\u0004[-N\u0011/`~L<9^h~A";
        objectArray[11] = "sPj\b^W{Pg7g{\u0011u\u0010r,\u001f3\u0014hE]\u00173\u0019";
        objectArray[12] = "\u0003\u0005&^!3H\u00068EAz:X)]8'A[.\u0000zV\u0000\u0002.C0-\u0003\u0005s\u0001A";
        objectArray[13] = "\u0005$[\u0015\f?U%K\f6=W%X\u0011q->}\u0014FF)E0K\u0019GC\u0004!B\u0005G8\u0007&\u001fG6x[?LFJ(Z/U|";
        objectArray[14] = "P\b7\u000e~cX\b:1\u0484\u0012T@`[e-\u0000\u0013mJ";
        objectArray[15] = "S;J\"\u0014)[;G\u001d*\u001f5\u0004w$\u001feU0\u0006,\u001fh";
        objectArray[16] = "<\u001cJ9mh4\u001cG\u0006BA\u0005\\\u000e; ktT\u000e6";
        objectArray[17] = "?jL\u0011#\b7jA.\u00167H\u0013HWlFtb@Wa";
        objectArray[18] = "\"xnZln*xceDREL\t>S\u001f\"xnZln*xc";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "5P\f,[cw\u001f\fq2>\u000e[\u0016)KcuX\u0011t\t\u00124\u0001\u00117Ci7\u0006Lu2";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$308.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$308.c[n] = clazz = Class.forName(d[n]);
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
        Field field = Rusherhack$308.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$308.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$308.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$308.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$308.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$308.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$308.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$308.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$308.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$308.b(617817445575489L, 0L);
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
        Method method = Rusherhack$308.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$308.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$308.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = d[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$308.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$308.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$308.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$308.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$308.b(617817445575489L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$308.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$308.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$308.b(617817445575489L, 0L);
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
            if (c == '\u00d1' || c == 'M' || c == 'V' || c == 'p') {
                field = Rusherhack$308.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d1' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'M' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'V' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$308.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'J' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$308.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$308" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$308.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

