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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$271
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$271 CROSSHAIR_PRIORITY;
    private static final /* synthetic */ Rusherhack$271[] field489;
    public static final /* enum */ Rusherhack$271 ENTITIES_BLOCKING;
    public static final /* enum */ Rusherhack$271 DAMAGE_PRIORITY;
    public static final /* enum */ Rusherhack$271 OUT_OF_RANGE;
    public static final /* enum */ Rusherhack$271 INVALID_BLOCK;
    public static final /* enum */ Rusherhack$271 SUCCESS;
    public static final /* enum */ Rusherhack$271 SELF_DAMAGE;
    public static final /* enum */ Rusherhack$271 DAMAGE_RATIO;
    public static final /* enum */ Rusherhack$271 ABOVE_NOT_EMPTY;
    public static final /* enum */ Rusherhack$271 INVALID_FACES;
    public static final /* enum */ Rusherhack$271 OUT_OF_WALL_RANGE;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static Rusherhack$271 valueOf(String string) {
        long l = a ^ 0x67C59AE3E963L;
        return (Rusherhack$271)((Object)Rusherhack$271.b("c", Rusherhack$271.class, (Object)string, (long)1067851588306739814L, (long)l));
    }

    private static /* synthetic */ Rusherhack$271[] method22() {
        long l = a ^ 0x38BB842F9C4DL;
        Rusherhack$271[] enum_C15DB9Array = new Rusherhack$271[11];
        enum_C15DB9Array[3 & 4] = INVALID_BLOCK;
        enum_C15DB9Array[5 >> 2] = ABOVE_NOT_EMPTY;
        enum_C15DB9Array[2] = OUT_OF_RANGE;
        enum_C15DB9Array[3] = OUT_OF_WALL_RANGE;
        enum_C15DB9Array[4] = INVALID_FACES;
        enum_C15DB9Array[5] = ENTITIES_BLOCKING;
        enum_C15DB9Array[6] = SELF_DAMAGE;
        enum_C15DB9Array[7] = DAMAGE_RATIO;
        enum_C15DB9Array[8] = CROSSHAIR_PRIORITY;
        enum_C15DB9Array[9] = DAMAGE_PRIORITY;
        enum_C15DB9Array[10] = SUCCESS;
        return enum_C15DB9Array;
    }

    public static Rusherhack$271[] values() {
        long l = a ^ 0xD3F57DC194CL;
        return (Rusherhack$271[])field489.clone();
    }

    private Rusherhack$271() {
        int n2 = n;
        Rusherhack$271 enum_C15DB9 = this;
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

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x361B;
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$271", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Rusherhack$271.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Rusherhack$271.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$271" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 12;
            case 1 -> 20;
            case 2 -> 63;
            case 3 -> 18;
            case 4 -> 62;
            case 5 -> 61;
            case 6 -> 39;
            case 7 -> 15;
            case 8 -> 32;
            case 9 -> 21;
            case 10 -> 10;
            case 11 -> 14;
            case 12 -> 24;
            case 13 -> 7;
            case 14 -> 48;
            case 15 -> 42;
            case 16 -> 46;
            case 17 -> 1;
            case 18 -> 2;
            case 19 -> 59;
            case 20 -> 54;
            case 21 -> 3;
            case 22 -> 4;
            case 23 -> 47;
            case 24 -> 51;
            case 25 -> 28;
            case 26 -> 19;
            case 27 -> 52;
            case 28 -> 40;
            case 29 -> 55;
            case 30 -> 30;
            case 31 -> 5;
            case 32 -> 35;
            case 33 -> 25;
            case 34 -> 8;
            case 35 -> 37;
            case 36 -> 58;
            case 37 -> 53;
            case 38 -> 11;
            case 39 -> 22;
            case 40 -> 60;
            case 41 -> 49;
            case 42 -> 41;
            case 43 -> 44;
            case 44 -> 26;
            case 45 -> 33;
            case 46 -> 27;
            case 47 -> 45;
            case 48 -> 57;
            case 49 -> 13;
            case 50 -> 0;
            case 51 -> 43;
            case 52 -> 38;
            case 53 -> 17;
            case 54 -> 29;
            case 55 -> 36;
            case 56 -> 56;
            case 57 -> 31;
            case 58 -> 34;
            case 59 -> 23;
            case 60 -> 6;
            case 61 -> 16;
            case 62 -> 9;
            default -> 50;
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
        Rusherhack$271.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "zK|MA\nfQ~\u0011[\u001evR5\u0000_\u0016pWoMZ\u0012eU5\u04af";
        objectArray[1] = "$e@}F?\r\\\\gDc\u0017HLd\u000fr\u0013@JaU?\u0016D_c\u000f\u04ddD";
        objectArray[2] = "\u0019j{\f\u001e\r\u0005pyP\u0004\u0019\u0015s2A\u0003\n\u00136iV\u0005\u0014\u00056OV\u001e\u0011\u0018\u007fIV\u0005\u0014\u0005";
        objectArray[3] = "<D\u0003 8g7K\u0012oE\u007f$L\u001b&";
        objectArray[4] = "?\u001dZ\u001d\u0012}#\u0007XA\bi3\u0004\u0013P\u000fz5A^\\\re1\u0001Y\u001d\u0005p3\nMG\tg>\u001c\u0013p\u000fe=\u000eSW%p3\nMG\tg>";
        objectArray[5] = "d[t#\u0003\bMbh9\u0001TWvx:JES~~?\u0010\bVzk=J\u04ea\u0004";
        objectArray[6] = "\u001365LT^\u00189$\u0003?\\\f:";
        objectArray[7] = "o6U,S#d9Dc>#d$P";
        objectArray[8] = "mXGC\u001aqfWV\f{\u007fm\\RV";
        objectArray[9] = "iNu\u000f#f?LxkGBD;N'UJI:Tku4l\u0011&\u0002#6a";
        objectArray[10] = ",\rJaP3z\u000fG\u00054\u0007\u000e}k^4Z,\rJaP3z\u000fG";
        objectArray[11] = "&,Y r\u0007p.TD\u01bfns-[+5\np+D M";
        objectArray[12] = "mG\u001e\u0000\u0011r;E\u0013dgQC\"?3h\\X+?!vGU|\u001b_B\u007f;\u0015M]O";
        objectArray[13] = "=W!\u0018!\u0006kU,|U5\u00137\u0016<W.\u000e;\u0015&_(\u000e-\u0011-\u001e\u0006o\u0000)CwPm\r";
        objectArray[14] = "\u0007\u000eM\u0003{dQ\f@g\u0003P2bf)\u0013R'qe0\u001eD(zlg-6\u0002Q\u001e\u000e{4\u000f";
        objectArray[15] = "b#V\u0001Mg4![e>GNQu(%VQY}?3RZ\u0018S^\u001ej4q\u0005\\\u0013";
        objectArray[16] = "'|3]P\u001dq~>9\u0413tr}1V\u0017\u0010q{.]";
        objectArray[17] = "Af2iiD\u0012 rw\u000f\u0016x 7g`S\u0011qt|3:Bb3tfS\u0013!('\u000f";
        objectArray[18] = "](ao <\u000b*l\u000b^\u0013jZIJS\u0002~WJ@\\U](ao <\u000b*l";
        objectArray[19] = "hk\u001dEQa8xMC4`=aZNspT8FEO|*l\\\u001aH\u001en}[L]w?>@\u001f4\":?AFKr)oG#";
        objectArray[20] = "I:U\u0005M\u0002\u001f8Xa?-|@e ?0wK}&9(aGva\u001bPLe\u0006\bMRA";
        objectArray[21] = "tQN]ml.\u000fLTQ\u007fOVS\u0018>:&\u0007\u0010\u0003mSu\u0014W\u000b8:$WLXQ";
        objectArray[22] = "X!1vu2\u000e#<\u0012\r\u0006mM\u001a\\\u001d\u0001x\\\u0012_J2\nv9-#d\b{";
        objectArray[23] = "8--\u007f\u0014:n/ \u001bg\u001a\u0014_\u000eV|\t\u0018J\u0000\\+:jz%$Blhw";
        Object[] objectArray2 = objectArray;
        objectArray[24] = "@R\u0000YA\u0003\u0016P\r=?,w (|2=g 'p%j@R\u0000YA\u0003\u0016P\r";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$271.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$271.e[n] = clazz = Class.forName(f[n]);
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
        Field field = Rusherhack$271.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$271.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$271.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$271.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$271.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$271.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$271.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$271.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$271.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$271.b(599498417023549L, 0L);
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
        Method method = Rusherhack$271.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$271.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$271.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$271.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$271.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$271.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$271.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$271.b(599498417023549L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$271.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$271.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$271.b(599498417023549L, 0L);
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
            if (c == '\u00f5' || c == 'T' || c == 'I' || c == 'M') {
                field = Rusherhack$271.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f5' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'I' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$271.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'c' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$271.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$271" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$271.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle1() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$271.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

