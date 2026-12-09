/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.utils;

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
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Timer {
    private long field538;
    private static int field409;
    private static final long a;
    private static final long[] b;
    private static final Long[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public void reset() {
        long l = a ^ 0x436DF5AF6451L;
        this.field538 = System.currentTimeMillis();
    }

    public long getTime() {
        long l = a ^ 0x434D2837A0CCL;
        return System.currentTimeMillis() - this.field538;
    }

    public boolean ticksPassed(int n) {
        long l;
        block5: {
            block6: {
                long l2 = a ^ 0x1AC4B414761BL;
                int n2 = Timer.field169();
                int n3 = n;
                Timer timer = this;
                try {
                    try {
                        long l3 = System.currentTimeMillis() - timer.field538 - (long)n3 * Timer.a("x", (int)10056, (long)(0x6E3B326167D3903BL ^ l2));
                        l = l3 == 0L ? 0 : (l3 < 0L ? -1 : 1);
                        if (n2 != 0) break block5;
                        if (l >= 0) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Timer.a(class_1512);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_1513) {
                    throw Timer.a(class_1513);
                }
            }
            l = 0;
        }
        return (boolean)l;
    }

    public void setTime(long l) {
        long l2 = a ^ 0x5EA192061204L;
        this.field538 = l;
    }

    public Timer() {
        this(System.currentTimeMillis());
    }

    public int getTicksPassed() {
        long l = a ^ 0x45C8250C961FL;
        return (int)((System.currentTimeMillis() - this.field538) / Timer.a("x", (int)9403, (long)(0x7987EEED934BF3CDL ^ l)));
    }

    public boolean passed(double d) {
        double d2;
        block5: {
            block6: {
                long l = a ^ 0x3920333A9357L;
                int n = Timer.field169();
                try {
                    try {
                        double d3 = (double)(System.currentTimeMillis() - this.field538) - d;
                        d2 = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                        if (n != 0) break block5;
                        if (d2 >= 0) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Timer.a(class_1512);
                    }
                    return 5 >> 2;
                }
                catch (class_151 class_1513) {
                    throw Timer.a(class_1513);
                }
            }
            d2 = 0.0;
        }
        return (boolean)d2;
    }

    public Timer(long l) {
        long l2 = a ^ 0xF4F0D148A1L;
        this.field538 = l;
    }

    public static String $(String string) {
        long l = a ^ 0x66AF25410BC8L;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (3 >> 1);
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ 5 << (3 & 5);
        int unused0 = 2 ^ 5;
        int n4 = n2;
        int n5 = (2 ^ 5) << 3;
        try {
            while (true) {
                try {
                    if (n4 < 0) break;
                    int n6 = n2--;
                    cArray[n6] = (char)(string2.charAt(n6) ^ n5);
                    if (n2 < 0) break;
                }
                catch (class_151 class_1512) {
                    throw Timer.a(class_1512);
                }
                int n7 = n2--;
                cArray[n7] = (char)(string2.charAt(n7) ^ n3);
                n4 = n2;
            }
        }
        catch (class_151 class_1513) {
            throw Timer.a(class_1513);
        }
        return new String(cArray);
    }

    public static void field495(int n) {
        field409 = n;
    }

    public static int string97() {
        return field409;
    }

    public static int field169() {
        int n = Timer.string97();
        try {
            if (n == 0) {
                return 56;
            }
        }
        catch (class_151 class_1512) {
            throw Timer.a(class_1512);
        }
        return 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-2363612283887309037L, 6632359119311428035L, MethodHandles.lookup().lookupClass()).a(172704952707021L);
        long l = a ^ 0x12181FF37002L;
        e = new Object[16];
        f = new String[16];
        Timer.a();
        d = new HashMap(13);
        Timer.field495(95);
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n = 0;
        String string = "\u00cd\u00ce\u00b9\u00c8\u0092f\t\u00b4\u001a\bO\u00d7\u00df\u000f\r\u008b";
        int n2 = "\u00cd\u00ce\u00b9\u00c8\u0092f\t\u00b4\u001a\bO\u00d7\u00df\u000f\r\u008b".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        b = lArray;
        c = new Long[2];
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static long a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5266;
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
                throw new RuntimeException("org/rusherhack/core/utils/Timer", exception);
            }
            long l4 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[2] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            Timer.c[n2] = l4;
        }
        return c[n2];
    }

    private static long a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = Timer.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/utils/Timer" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 16;
            case 1 -> 30;
            case 2 -> 38;
            case 3 -> 60;
            case 4 -> 61;
            case 5 -> 59;
            case 6 -> 23;
            case 7 -> 26;
            case 8 -> 37;
            case 9 -> 18;
            case 10 -> 21;
            case 11 -> 8;
            case 12 -> 25;
            case 13 -> 62;
            case 14 -> 33;
            case 15 -> 53;
            case 16 -> 36;
            case 17 -> 35;
            case 18 -> 40;
            case 19 -> 31;
            case 20 -> 45;
            case 21 -> 54;
            case 22 -> 1;
            case 23 -> 49;
            case 24 -> 3;
            case 25 -> 46;
            case 26 -> 12;
            case 27 -> 5;
            case 28 -> 27;
            case 29 -> 17;
            case 30 -> 24;
            case 31 -> 6;
            case 32 -> 63;
            case 33 -> 34;
            case 34 -> 55;
            case 35 -> 7;
            case 36 -> 48;
            case 37 -> 43;
            case 38 -> 15;
            case 39 -> 13;
            case 40 -> 41;
            case 41 -> 0;
            case 42 -> 42;
            case 43 -> 50;
            case 44 -> 19;
            case 45 -> 52;
            case 46 -> 28;
            case 47 -> 14;
            case 48 -> 58;
            case 49 -> 9;
            case 50 -> 57;
            case 51 -> 20;
            case 52 -> 47;
            case 53 -> 2;
            case 54 -> 32;
            case 55 -> 11;
            case 56 -> 39;
            case 57 -> 56;
            case 58 -> 29;
            case 59 -> 22;
            case 60 -> 44;
            case 61 -> 51;
            case 62 -> 4;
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
        Timer.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "X\u000e\"+\u0001MD\u0014 w\u001bYT\u0017kf\u001cJRR0q\u001aTDR\u0011l\u001e]E";
        objectArray[1] = Integer.TYPE;
        Timer.f[1] = "java/lang/Integer";
        objectArray[2] = Void.TYPE;
        Timer.f[2] = "java/lang/Void";
        objectArray[3] = Long.TYPE;
        Timer.f[3] = "java/lang/Long";
        objectArray[4] = "7JJ\"Y\u0002<E[m$\u0017._Y.";
        objectArray[5] = "\u001dOF{!\u0001\u001dOQ'-\u000e\u0007\u0004Q9-\u001b\u0000u\u0003`}";
        objectArray[6] = "uu>Y/)~z/\u0016R1m}&_";
        objectArray[7] = Character.TYPE;
        Timer.f[7] = "java/lang/Character";
        objectArray[8] = "fND\u000b~,mAUD\u001f\"fJQ\u001e";
        objectArray[9] = "Rjh\u001b\u001a\u0014Nezf\u0453y@0v\u001fZ\u0017Dvkf\u001cCZs9\u0002\u0016\u0018\u0007?\u0006";
        objectArray[10] = "(U\u0004v\u0014\u001c4Z\u0016\u000b\u04e9q~[\nj\u0016\u000b\u007f_Pw";
        objectArray[11] = ":F!l\u0011\b}\u00175i~]f\u001e&\u001c\u00026xI,,\u0002X|\u000f1UC\u000f9J=(BTj\u0006\\";
        objectArray[12] = "\u0011F<V^\u0005V\u0017(S1_@\u0011.\u0013Q;SI1\u0016MUW\u000f,o";
        objectArray[13] = "\"h5\u0018w0&'v\f\u0013gd\"5\u001fupE9*\u001fVm}<.\t\u00136s8.Li7wb3r";
        objectArray[14] = "2o{\u001dK\u001a.`i`\u01d4w 5e\u0019\u000b\u0019$sx`";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "YyW'E\tEvEZ\u0010d\u000emD+\u0019\u0002TcB9y_E`H:\u001f\u0005KfZZ";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Timer.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                Timer.e[n] = clazz = Class.forName(f[n]);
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
        Field field = Timer.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Timer.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Timer.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = Timer.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Timer.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Timer.a(clazz3, string2, clazz2)) != null) {
                    Timer.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Timer.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Timer.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Timer.b(563929077952592L, 0L);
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
        Method method = Timer.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Timer.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Timer.a(l, l2);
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
                clazz3 = Timer.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Timer.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Timer.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Timer.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Timer.b(563929077952592L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Timer.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Timer.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Timer.b(563929077952592L, 0L);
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
            if (c == '\u00e4' || c == '\u00cc' || c == '\u00ec' || c == 'L') {
                field = Timer.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cc' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ec' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Timer.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 't' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'k' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Timer.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/utils/Timer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Timer.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(Timer.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

