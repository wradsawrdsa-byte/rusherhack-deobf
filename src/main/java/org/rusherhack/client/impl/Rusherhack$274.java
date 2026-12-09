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

public final class Rusherhack$274
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$274 JUMP;
    public static final /* enum */ Rusherhack$274 NEW_GRIM;
    public static final /* enum */ Rusherhack$274 VANILLA;
    private static final /* synthetic */ Rusherhack$274[] string129;
    public static final /* enum */ Rusherhack$274 GRIM;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static Rusherhack$274 valueOf(String string) {
        long l = a ^ 0x4975B71E22ABL;
        return (Rusherhack$274)((Object)Rusherhack$274.a("F", Rusherhack$274.class, (Object)string, (long)3583018406577613590L, (long)l));
    }

    public static Rusherhack$274[] values() {
        long l = a ^ 0x55A0AC8BF08DL;
        return (Rusherhack$274[])string129.clone();
    }

    private Rusherhack$274() {
        int n2 = n;
        Rusherhack$274 enum_C7FBF9 = this;
    }

    private static /* synthetic */ Rusherhack$274[] string76() {
        long l = a ^ 0x24C5BE67CBF3L;
        Rusherhack$274[] enum_C7FBF9Array = new Rusherhack$274[4];
        enum_C7FBF9Array[3 >> 2] = VANILLA;
        enum_C7FBF9Array[5 >> 2] = GRIM;
        enum_C7FBF9Array[2] = NEW_GRIM;
        enum_C7FBF9Array[3] = JUMP;
        return enum_C7FBF9Array;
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
            case 0 -> 39;
            case 1 -> 61;
            case 2 -> 36;
            case 3 -> 15;
            case 4 -> 26;
            case 5 -> 49;
            case 6 -> 44;
            case 7 -> 9;
            case 8 -> 30;
            case 9 -> 28;
            case 10 -> 20;
            case 11 -> 42;
            case 12 -> 57;
            case 13 -> 25;
            case 14 -> 38;
            case 15 -> 63;
            case 16 -> 13;
            case 17 -> 37;
            case 18 -> 4;
            case 19 -> 16;
            case 20 -> 11;
            case 21 -> 5;
            case 22 -> 0;
            case 23 -> 60;
            case 24 -> 54;
            case 25 -> 55;
            case 26 -> 27;
            case 27 -> 32;
            case 28 -> 6;
            case 29 -> 14;
            case 30 -> 48;
            case 31 -> 31;
            case 32 -> 33;
            case 33 -> 1;
            case 34 -> 2;
            case 35 -> 41;
            case 36 -> 29;
            case 37 -> 10;
            case 38 -> 12;
            case 39 -> 50;
            case 40 -> 52;
            case 41 -> 19;
            case 42 -> 43;
            case 43 -> 23;
            case 44 -> 24;
            case 45 -> 3;
            case 46 -> 58;
            case 47 -> 18;
            case 48 -> 62;
            case 49 -> 56;
            case 50 -> 53;
            case 51 -> 47;
            case 52 -> 59;
            case 53 -> 51;
            case 54 -> 7;
            case 55 -> 35;
            case 56 -> 45;
            case 57 -> 46;
            case 58 -> 17;
            case 59 -> 22;
            case 60 -> 8;
            case 61 -> 21;
            case 62 -> 40;
            default -> 34;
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
        Rusherhack$274.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\t@HUo8\u0002OY\u001a\u0004:\u0016L";
        objectArray[1] = "\u0012\u00186xcC\u0019\u0017'7\u000eC\u0019\n3";
        objectArray[2] = "\u0002[O{o\u0002\tT^4\u0012\u001a\u001aSW}";
        objectArray[3] = "\u0019\u0003%8\u0018\"\u0005\u0019'd\u00026\u0015\u001alu\u0005%\u0013_!y\u0007:\u0017\u001f&8\u000f/\u0015\u00142b\u00038\u0018\u0002lU\u0005:\u001b\u0010,r//\u0015\u00142b\u00038\u0018";
        objectArray[4] = "'h\u001bbC\u0018;r\u0019>Y\f+qR/^\u001f-4\u0019:T\u0003<4\u000f9S\u001e+h\u0015.TC\u001bo\u001e?R\u001f!x\u0019>s\f;\u007f";
        objectArray[5] = "\u00147\u00102aY\b-\u0012n{M\u0018.Y\u007f\u007fE\u001e+\u00032zA\u000b)Y\u0390";
        objectArray[6] = "$1z$&d\r\bf>$8\u0017\u001cv=o)\u0013\u0014p85d\u0016\u0010e:o\u03c6D";
        objectArray[7] = "d+Pv\u0000oM\u0012Ll\u00023W\u0006\\oI\"S\u000eZj\u0013oV\nOhI\u03cd\u0004";
        objectArray[8] = "M]\u0003\u001fRIFR\u0012P3GMY\u0016\n";
        objectArray[9] = "7f\u000b'_As\u007f\u001c\"2qVC#\u001e\tZa;\u000baMCv>";
        objectArray[10] = "O5:;o'\u000b,->\u0002\u001a)\u0014\u000f\u00029<\u0019h:}}%\u000em";
        objectArray[11] = "Rd^K>X\u0016}INSa$_d=\tf,\u0000\b\u0016>\u001e\u0004\u007fL\u000f)\u001b";
        objectArray[12] = "w(Ww8kz(PL}c#l]\u000bm\n6 L0je'!\fL:k.o]+>1 n0|:m|*Qq:jG";
        objectArray[13] = "\u0017\nVsn~K\u0003O5\u001f>-S^ea\u007fJW\u0004k`\u0012\u0014\u000bVrru\u0010QXs\u001f";
        objectArray[14] = "wp\u0001#Mz3i\u0016& [\u0005R-^dLL/\bw\u0019h3k\u0011`\u001c";
        objectArray[15] = "D\u0004 &\u00118\u0018X'7 z\u007f\u0000!4^;\u0018\u0004{:_VFX)#M1B\u0002'\" ";
        objectArray[16] = "Q/\u001b\r$n\u00156\f\bI\u0364jv\u001b\n2}T3M[1\u0011";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "f]G)g \"DP,\n\u04ee]\u0004G.q3cA\u0011\u007fr";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$274.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$274.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$274.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$274.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$274.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$274.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$274.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$274.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$274.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$274.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$274.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$274.b(627194668323147L, 0L);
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
        Method method = Rusherhack$274.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$274.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$274.a(l, l2);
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
                clazz3 = Rusherhack$274.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$274.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$274.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$274.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$274.b(627194668323147L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$274.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$274.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$274.b(627194668323147L, 0L);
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
            if (c == '\u00cd' || c == '\u00c7' || c == '\u00ed' || c == 'O') {
                field = Rusherhack$274.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c7' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ed' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$274.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'H' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'F' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$274.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$274" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$274.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

