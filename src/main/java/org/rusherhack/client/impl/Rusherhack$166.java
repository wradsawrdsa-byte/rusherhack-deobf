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

public final class Rusherhack$166
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$166[] field624;
    public static final /* enum */ Rusherhack$166 CRYSTAL_DISTANCE;
    public static final /* enum */ Rusherhack$166 DAMAGE;
    public static final /* enum */ Rusherhack$166 HEALTH;
    public static final /* enum */ Rusherhack$166 DAMAGE_RATIO;
    public static final /* enum */ Rusherhack$166 ANGLE;
    public static final /* enum */ Rusherhack$166 DISTANCE;
    private static final long a;
    private static final long b;
    private static final Object[] c;
    private static final String[] d;

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static Rusherhack$166[] values() {
        long l = a ^ 0x2012E0152749L;
        return (Rusherhack$166[])field624.clone();
    }

    private static /* synthetic */ Rusherhack$166[] string126() {
        long l = a ^ 0x16E17D3107FCL;
        Rusherhack$166[] enum_05CC1FArray = new Rusherhack$166[(int)b];
        enum_05CC1FArray[3 >> 2] = ANGLE;
        enum_05CC1FArray[2 ^ 3] = DAMAGE;
        enum_05CC1FArray[2] = DAMAGE_RATIO;
        enum_05CC1FArray[3] = CRYSTAL_DISTANCE;
        enum_05CC1FArray[4] = DISTANCE;
        enum_05CC1FArray[5] = HEALTH;
        return enum_05CC1FArray;
    }

    public static Rusherhack$166 valueOf(String string) {
        long l = a ^ 0x1AF0895FB29FL;
        return (Rusherhack$166)((Object)Rusherhack$166.a("\u00db", Rusherhack$166.class, (Object)string, (long)6036928893553172498L, (long)l));
    }

    private Rusherhack$166() {
        int n2 = n;
        Rusherhack$166 enum_05CC1F = this;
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
            case 0 -> 48;
            case 1 -> 54;
            case 2 -> 5;
            case 3 -> 50;
            case 4 -> 59;
            case 5 -> 3;
            case 6 -> 12;
            case 7 -> 37;
            case 8 -> 47;
            case 9 -> 22;
            case 10 -> 39;
            case 11 -> 18;
            case 12 -> 34;
            case 13 -> 30;
            case 14 -> 51;
            case 15 -> 26;
            case 16 -> 21;
            case 17 -> 60;
            case 18 -> 53;
            case 19 -> 7;
            case 20 -> 27;
            case 21 -> 63;
            case 22 -> 36;
            case 23 -> 10;
            case 24 -> 16;
            case 25 -> 23;
            case 26 -> 57;
            case 27 -> 1;
            case 28 -> 31;
            case 29 -> 6;
            case 30 -> 38;
            case 31 -> 29;
            case 32 -> 46;
            case 33 -> 41;
            case 34 -> 42;
            case 35 -> 17;
            case 36 -> 58;
            case 37 -> 0;
            case 38 -> 52;
            case 39 -> 9;
            case 40 -> 43;
            case 41 -> 45;
            case 42 -> 14;
            case 43 -> 49;
            case 44 -> 40;
            case 45 -> 4;
            case 46 -> 33;
            case 47 -> 44;
            case 48 -> 56;
            case 49 -> 15;
            case 50 -> 28;
            case 51 -> 8;
            case 52 -> 11;
            case 53 -> 61;
            case 54 -> 62;
            case 55 -> 19;
            case 56 -> 2;
            case 57 -> 20;
            case 58 -> 35;
            case 59 -> 13;
            case 60 -> 32;
            case 61 -> 55;
            case 62 -> 25;
            default -> 24;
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
        Rusherhack$166.d[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = c;
        c[0] = "7v f\u0013^+l\":\tJ;oi+\rB=j3f\bF(hi\u0554";
        objectArray[1] = ":R}=*\u0017\u0013ka'(K\t\u007fq$cZ\rww!9\u0017\bsb#c\u0525Z";
        objectArray[2] = "i/9-z\u0016u5;q`\u0002e6p`g\u0011cs=le\u000eg3:-i\u0011a(3ff\u0017(\u000e*qa\ra\u001e?s|\u0016t8";
        objectArray[3] = "YVal:vRYp#GnA^yj";
        objectArray[4] = "bs'\\sQ~i%\u0000iEnjn\u0011mMho4\\`Td/2\u0017o@hsn6sEzL/\u0016d";
        objectArray[5] = "b\u001c38NVi\u0013\"w%T}\u0010";
        objectArray[6] = "n5s\u0015MXe:bZ Xe'v";
        objectArray[7] = "l-\u0018$\u0014xE\u0014\u0004>\u0016$_\u0000\u0014=]5[\b\u00128\u0007x^\f\u0007:]\u054a\f";
        objectArray[8] = "]\u0000fQ>LV\u000fw\u001e_B]\u0004sD";
        objectArray[9] = "\t\u000b{'l+\u0006\f\u007f\u001bB\u001a%!RV\u000e:\u0003\u000e!yv5\u0004\n";
        objectArray[10] = "J\u0011NDt\u0017E\u0016Jx\u0573o\u001e\u0012F@r\tXBR\n";
        objectArray[11] = "hs,?H^gt(\u0003fgZL\u0003Eak\u0001y)e\u0016Dyv.a";
        objectArray[12] = "TTu\u0011K&S\u0003j\u000eqtm\u0003)UN\"S\u0004\u007f\u0013HXW\u0004+U\u000bfPRmSq";
        objectArray[13] = "W-1R8V\\=jRBO\u00055,R\u0005_lm(\u0006rP\n7m\u0002~1Vln\u00008\u000fQ:(\u0006B\n\u00101<E%\u0001\u0000j<?";
        objectArray[14] = "[JbD\u001e<TMfx7\u001ecrX18\u0013~h_$5\u0002yd\u0004\u0011\u001f\"\u000eK|\u001e\u0018&";
        objectArray[15] = "xVke3BwQoY\u0018|^q@Y8Yw\to!7^s";
        objectArray[16] = "\u0012\u001acTh@\u0011\u001b1N\u0010\u001d)\u00190\u000e/K\u0017\u001efH)1\u0013\u001e2\u000ej\u000f\u0014Ht\b\u0010";
        objectArray[17] = "\u001f&\u0016W\u0001w\u0010!\u0012k#B?\u0001,+cf\u0015#L\t\u001bi\u0012'";
        objectArray[18] = "0\u0005upqv?\u0002qL\u04b9\u000ed\u0006}twh\"Vi>\u0013";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "tE_\t)\u0002{B[5\u00073Xovx\u001c TzxrK\u0013~@\u0005W3\u001cyD";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$166.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$166.c[n] = clazz = Class.forName(d[n]);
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
        Field field = Rusherhack$166.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$166.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$166.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$166.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$166.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$166.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$166.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$166.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$166.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$166.b(584466824881627L, 0L);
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
        Method method = Rusherhack$166.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$166.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$166.a(l, l2);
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
                clazz3 = Rusherhack$166.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$166.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$166.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$166.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$166.b(584466824881627L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$166.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$166.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$166.b(584466824881627L, 0L);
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
            if (c == '\u00d4' || c == 'U' || c == '\u00df' || c == 'n') {
                field = Rusherhack$166.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d4' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'U' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00df' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$166.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00db' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$166.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$166" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$166.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

