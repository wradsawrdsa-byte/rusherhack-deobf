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
import net.minecraft.class_1934;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$236
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$236 CREATIVE;
    public final class_1934 gameType;
    public static final /* enum */ Rusherhack$236 SURVIVAL;
    public static final /* enum */ Rusherhack$236 SPECTATOR;
    public static final /* enum */ Rusherhack$236 ADVENTURE;
    private static final /* synthetic */ Rusherhack$236[] invoke89;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static Rusherhack$236 valueOf(String string) {
        long l = a ^ 0x5C7387A1843DL;
        return (Rusherhack$236)((Object)Rusherhack$236.a("\u00f1", Rusherhack$236.class, (Object)string, (long)-8841579769273676271L, (long)l));
    }

    private Rusherhack$236(class_1934 enum_) {
        Rusherhack$236 enum_940FB0 = enum_2;
        Enum enum_2 = enum_;
        enum_ = enum_940FB0;
        enum_(string, n);
        ((Rusherhack$236)enum_).gameType = enum_2;
    }

    public static Rusherhack$236[] values() {
        long l = a ^ 0x2E53997DD24AL;
        return (Rusherhack$236[])invoke89.clone();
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
            case 0 -> 25;
            case 1 -> 21;
            case 2 -> 10;
            case 3 -> 40;
            case 4 -> 49;
            case 5 -> 39;
            case 6 -> 15;
            case 7 -> 29;
            case 8 -> 27;
            case 9 -> 11;
            case 10 -> 16;
            case 11 -> 34;
            case 12 -> 63;
            case 13 -> 31;
            case 14 -> 55;
            case 15 -> 38;
            case 16 -> 52;
            case 17 -> 37;
            case 18 -> 43;
            case 19 -> 54;
            case 20 -> 19;
            case 21 -> 6;
            case 22 -> 33;
            case 23 -> 50;
            case 24 -> 28;
            case 25 -> 30;
            case 26 -> 61;
            case 27 -> 22;
            case 28 -> 45;
            case 29 -> 42;
            case 30 -> 14;
            case 31 -> 13;
            case 32 -> 2;
            case 33 -> 53;
            case 34 -> 5;
            case 35 -> 60;
            case 36 -> 32;
            case 37 -> 7;
            case 38 -> 41;
            case 39 -> 24;
            case 40 -> 8;
            case 41 -> 23;
            case 42 -> 35;
            case 43 -> 62;
            case 44 -> 36;
            case 45 -> 0;
            case 46 -> 9;
            case 47 -> 20;
            case 48 -> 1;
            case 49 -> 58;
            case 50 -> 48;
            case 51 -> 59;
            case 52 -> 46;
            case 53 -> 18;
            case 54 -> 56;
            case 55 -> 57;
            case 56 -> 51;
            case 57 -> 17;
            case 58 -> 4;
            case 59 -> 12;
            case 60 -> 44;
            case 61 -> 47;
            case 62 -> 3;
            default -> 26;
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
        Rusherhack$236.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "^y\"srwUv3<\u0019uAu";
        objectArray[1] = "r\u00055K#&y\n$\u0004N&y\u00170";
        objectArray[2] = "\u0014\u0005\u0005e N\u001f\n\u0014*]V\f\r\u001dc";
        objectArray[3] = "\u0003l\f#v-\u001fv\u000e\u007fl9\u000fuEnh1\tp\u001f#m5\u001crE\u029d";
        objectArray[4] = "-uu[p2\u0004LiArn\u001eXyB9\u007f\u001aP\u007fGc2\u001fTjE9\u028cM";
        objectArray[5] = "2\u001b;\b\u001ea\u001b\"'\u0012\u001c=\u000167\u0011W,\u0005>1\u0014\ra\u0000:$\u0016W\u02dfR";
        objectArray[6] = "4\u0000lY`\u00194\u0000{\u0005l\u0016.K{\u001bl\u0003):)N>D";
        objectArray[7] = "86\u001fN\u0011G$,\u001d\u0012\u000bS4/V\u0003\f@2j\r\u0014\n^$j.\u0005\u0011A>+\u0016";
        objectArray[8] = "AKJ{\u001bM]QH'\u0001YMR\u00036\u0006JK\u0017X!\u0000T]\u0017y<\u0004]\\";
        objectArray[9] = "]\u000b\\Z>aV\u0004M\u0015_o]\u000fIO";
        objectArray[10] = "9>\u001dvdan:\ne\u000fKO^9HS_YMt41k{k\u0017c5|h";
        objectArray[11] = "\u001a)O}~\u0007M-Xn\u0015?xZmY\\8gM&?+\rX|Eh/\u001aK";
        objectArray[12] = "8\b^+r>o\fI8\u0019\u04c0\u0002\n\u000bk\"&?\u0007Whi]";
        objectArray[13] = "\u0002.r\u001b*=U*e\bA\u0015b]R?\u0000\u0000u\u0010!](&SsvY?5";
        objectArray[14] = "\u001b={\u000b}BX.$X\u001d\u0011F*&WJN\u001d~\u007f;!\u0005\u001ew\"\u0006b\u0016A$";
        objectArray[15] = "^R+H\u0019X\u001dAt\u001by\u000b\u0003Ev\u0014.TX\u0012*xE\u001f[\u0018rE\u0006\f\u0004K";
        objectArray[16] = "!\u0001#.\u0019xv\u00054=r\u0409\u001b\u0003vnI`&\u000e*m\u0002";
        objectArray[17] = "\u000b['\rrRHHx^\u0012\u0001VLzQE^\r\u0018 =.\u0015\u000e\u0011~\u0000m\u0006QB";
        objectArray[18] = "T:\u0004G[;X=PD6{i?B\u001bQ7WmG\u0018RWP}\u0007BVi\u0002x\u0004A6";
        objectArray[19] = "+\u000f=\u0006n?|\u000b*\u0015\u0005\u0007Lk\n?[\u0015U1n@l$zR9D{7";
        objectArray[20] = "*/\u000e$B9i<Qw\"jw8Sxu5,l\u0006\u0014\u001e~/eW)]mp6";
        objectArray[21] = " \u000f)\u000e:uw\u0001(w/z+\u001cz0?\u0013vZr\r2o,\u001cl\u0010Q*4_p\u0017ox1\\sw>}q\u0018|\u0011ispa";
        Object[] objectArray2 = objectArray;
        objectArray[22] = "+=\u007f~ex{(v!\u000f/\u0016`t\"hc(2q!k\u0003/\"1{o=}'2x\u000f";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$236.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$236.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$236.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$236.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$236.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$236.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$236.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$236.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$236.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$236.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$236.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$236.b(653487187923360L, 0L);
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
        Method method = Rusherhack$236.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$236.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$236.a(l, l2);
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
                clazz3 = Rusherhack$236.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$236.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$236.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$236.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$236.b(653487187923360L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$236.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$236.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$236.b(653487187923360L, 0L);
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
            if (c == 'o' || c == '\u00f3' || c == '\u00c7' || c == '\u00fd') {
                field = Rusherhack$236.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'o' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f3' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c7' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$236.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00df' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$236.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$236" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$236.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

