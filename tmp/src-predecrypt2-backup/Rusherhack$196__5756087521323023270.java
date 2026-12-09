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

public final class Rusherhack$196
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$196 JITTER;
    public static final /* enum */ Rusherhack$196 SIDEWAYS;
    public static final /* enum */ Rusherhack$196 CUSTOM;
    public static final /* enum */ Rusherhack$196 SPIN;
    public static final /* enum */ Rusherhack$196 OFF;
    private static final /* synthetic */ Rusherhack$196[] decode5;
    public static final /* enum */ Rusherhack$196 REVERSE;
    private static final long a;
    private static final long b;
    private static final Object[] c;
    private static final String[] d;

    public static Rusherhack$196 valueOf(String string) {
        long l = a ^ 0x557102CB2E46L;
        return (Rusherhack$196)((Object)Rusherhack$196.a("\u00c4", Rusherhack$196.class, (Object)string, (long)7582641803362863830L, (long)l));
    }

    private static /* synthetic */ Rusherhack$196[] field326() {
        long l = a ^ 0x27C025DF11AL;
        Rusherhack$196[] enum_45FC7EArray = new Rusherhack$196[(int)b];
        enum_45FC7EArray[3 >> 2] = REVERSE;
        enum_45FC7EArray[5 >> 2] = CUSTOM;
        enum_45FC7EArray[2] = SPIN;
        enum_45FC7EArray[3] = JITTER;
        enum_45FC7EArray[4] = SIDEWAYS;
        enum_45FC7EArray[5] = OFF;
        return enum_45FC7EArray;
    }

    public static Rusherhack$196[] values() {
        long l = a ^ 0x41A112C7106CL;
        return (Rusherhack$196[])decode5.clone();
    }

    private Rusherhack$196() {
        int n2 = n;
        Rusherhack$196 enum_45FC7E = this;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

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
            case 0 -> 59;
            case 1 -> 15;
            case 2 -> 11;
            case 3 -> 26;
            case 4 -> 42;
            case 5 -> 29;
            case 6 -> 10;
            case 7 -> 32;
            case 8 -> 40;
            case 9 -> 55;
            case 10 -> 31;
            case 11 -> 52;
            case 12 -> 19;
            case 13 -> 36;
            case 14 -> 21;
            case 15 -> 18;
            case 16 -> 43;
            case 17 -> 30;
            case 18 -> 0;
            case 19 -> 61;
            case 20 -> 14;
            case 21 -> 34;
            case 22 -> 33;
            case 23 -> 38;
            case 24 -> 41;
            case 25 -> 12;
            case 26 -> 53;
            case 27 -> 60;
            case 28 -> 56;
            case 29 -> 45;
            case 30 -> 2;
            case 31 -> 7;
            case 32 -> 6;
            case 33 -> 49;
            case 34 -> 54;
            case 35 -> 63;
            case 36 -> 24;
            case 37 -> 44;
            case 38 -> 4;
            case 39 -> 51;
            case 40 -> 50;
            case 41 -> 1;
            case 42 -> 9;
            case 43 -> 62;
            case 44 -> 39;
            case 45 -> 47;
            case 46 -> 3;
            case 47 -> 25;
            case 48 -> 37;
            case 49 -> 5;
            case 50 -> 17;
            case 51 -> 20;
            case 52 -> 16;
            case 53 -> 28;
            case 54 -> 58;
            case 55 -> 27;
            case 56 -> 35;
            case 57 -> 13;
            case 58 -> 57;
            case 59 -> 46;
            case 60 -> 23;
            case 61 -> 22;
            case 62 -> 8;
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
        Rusherhack$196.d[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = c;
        c[0] = "#iS|f,?sQ |8/p\u001a1x0)u@|}4<w\u001a\u02e2";
        objectArray[1] = "Q~\u00173'=xG\u000b)%abS\u001b*npf[\u001d/4=c_\b-n\u02a31";
        objectArray[2] = "'.SW}3;4Q\u000bg'+7\u001a\u001ac/-2@Wf+80\u001a\u000bj(,9FW\u0116";
        objectArray[3] = "4n\u0006\u0001ha?a\u0017N\u0015y,f\u001e\u0007";
        objectArray[4] = "\t&o]B\u0001\u0015<m\u0001X\u0015\u0005?&\u0010_\u0006\u0003zk\u001c]\u0019\u0007:l]s\u001b\u000b9i\u001dT!\u0012=d\u0000";
        objectArray[5] = "M6fe%fd\u000fz\u007f':~\u001bj|l+z\u0013ly6f\u007f\u0017y{l\u02f8-";
        objectArray[6] = "=.\u000e\u0011j*6!\u001f^\u0001(\"\"";
        objectArray[7] = "\u0000CSWh,\u000bLB\u0018\u0005,\u000bQV";
        objectArray[8] = "M1\u0007)-nF>\u0016fL`M5\u0012<";
        objectArray[9] = "\u001eq\u0001beaL,A\u0002DZ(\u0017>G\u000fjI3\u0019hi8\u0014s";
        objectArray[10] = "\u0004t_|\u000e{V)\u001f\u001c&\\5\u0012jFdpS6Gv\u0002\"\u000ev";
        objectArray[11] = "WvY\u0007.a\u0005+\u0019g\u01f5\u0007\u0006v\\\u00066}\u00033E\u0002";
        objectArray[12] = "m\u00103B\u0005Y-TvJu\u04c7TP%\u0011K\u0018*\u0000'O\t\"n\u0001r\u0013O\\>\u0003,Qu";
        objectArray[13] = "j1?\u0015|\u001a8l\u007fuQ2I\u000b*On\u001cmmx\u0012.";
        objectArray[14] = " z^\u0011q\u0015r'\u001eqA>\u0013\r|*Vs z^\u0011q\u0015r'\u001e";
        objectArray[15] = "s3aP\u0011,.11O*<&8 Gm,OaaGO0r<;\u0017OBu7a\u0014\u0010<%5?V*~ `'\u0011D#\"08*";
        objectArray[16] = "!O *\u0018Es\u0012`J)b\u00008\u0007\u0003#xL\u0018b2\u0012I*J?r";
        objectArray[17] = "W=wY\u0014r\u0005`79%L{A\u000fTDlZmi\u0006\u0019,";
        objectArray[18] = "\u001cd&5t\u001eN9fU\u02b8xMd#4l\u0002H!:0\u001e";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "~:F\u001fY\u00125|\n\u0004&_E>\u0010Z\u0018I;n\u0012\u0004Zs\u007foGX\u001c\r/m\u0019\u001a&";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$196.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$196.c[n] = clazz = Class.forName(d[n]);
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
        Field field = Rusherhack$196.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$196.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$196.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$196.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$196.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$196.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$196.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$196.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$196.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$196.b(566320252903229L, 0L);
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
        Method method = Rusherhack$196.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$196.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$196.a(l, l2);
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
                clazz3 = Rusherhack$196.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$196.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$196.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$196.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$196.b(566320252903229L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$196.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$196.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$196.b(566320252903229L, 0L);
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
            if (c == '\u00db' || c == '\u00ce' || c == 'W' || c == 'p') {
                field = Rusherhack$196.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00db' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ce' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'W' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$196.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$196.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$196" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$196.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

