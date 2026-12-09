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

public final class Rusherhack$303
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$303[] field452;
    public static final /* enum */ Rusherhack$303 EXACT;
    public static final /* enum */ Rusherhack$303 COLOR;
    public static final /* enum */ Rusherhack$303 ITEM;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$303() {
        int n2 = n;
        Rusherhack$303 enum_E871E5 = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(7672247452123063199L, 7934725734942312581L, MethodHandles.lookup().lookupClass()).a(43179282026838L);
        long l = a ^ 0x2C6663D93036L;
        b = new Object[17];
        c = new String[17];
        Rusherhack$303.a();
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n = 0;
        String string = "i\u0086\u00cbJF\u00ed\u00b9%\bQ\u00ab\u00e5%\u0083\u00cfB\u000e\b\u00f7bG\u0002\u00e9\u0013\u00f0\u00a8";
        int n2 = "i\u0086\u00cbJF\u00ed\u00b9%\bQ\u00ab\u00e5%\u0083\u00cfB\u000e\b\u00f7bG\u0002\u00e9\u0013\u00f0\u00a8".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$303.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                COLOR = new Rusherhack$303();
                ITEM = new Rusherhack$303();
                EXACT = new Rusherhack$303();
                field452 = Rusherhack$303.field509();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$303[] values() {
        long l = a ^ 0x2AD60F0A00B1L;
        return (Rusherhack$303[])field452.clone();
    }

    public static Rusherhack$303 valueOf(String string) {
        long l = a ^ 0x1090C4F5D5E1L;
        return (Rusherhack$303)((Object)Rusherhack$303.a("\u00d1", Rusherhack$303.class, (Object)string, (long)-913482244110123044L, (long)l));
    }

    private static /* synthetic */ Rusherhack$303[] field509() {
        long l = a ^ 0x491DA3B1D9EBL;
        Rusherhack$303[] enum_E871E5Array = new Rusherhack$303[3];
        enum_E871E5Array[3 ^ 3] = COLOR;
        enum_E871E5Array[5 >> 2] = ITEM;
        enum_E871E5Array[2] = EXACT;
        return enum_E871E5Array;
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
            case 0 -> 4;
            case 1 -> 8;
            case 2 -> 31;
            case 3 -> 38;
            case 4 -> 10;
            case 5 -> 21;
            case 6 -> 63;
            case 7 -> 44;
            case 8 -> 18;
            case 9 -> 46;
            case 10 -> 61;
            case 11 -> 39;
            case 12 -> 37;
            case 13 -> 12;
            case 14 -> 47;
            case 15 -> 24;
            case 16 -> 60;
            case 17 -> 15;
            case 18 -> 51;
            case 19 -> 22;
            case 20 -> 32;
            case 21 -> 53;
            case 22 -> 0;
            case 23 -> 27;
            case 24 -> 26;
            case 25 -> 50;
            case 26 -> 56;
            case 27 -> 42;
            case 28 -> 20;
            case 29 -> 29;
            case 30 -> 14;
            case 31 -> 28;
            case 32 -> 45;
            case 33 -> 59;
            case 34 -> 23;
            case 35 -> 43;
            case 36 -> 49;
            case 37 -> 58;
            case 38 -> 19;
            case 39 -> 16;
            case 40 -> 6;
            case 41 -> 17;
            case 42 -> 30;
            case 43 -> 5;
            case 44 -> 35;
            case 45 -> 11;
            case 46 -> 36;
            case 47 -> 54;
            case 48 -> 34;
            case 49 -> 9;
            case 50 -> 52;
            case 51 -> 2;
            case 52 -> 57;
            case 53 -> 41;
            case 54 -> 1;
            case 55 -> 55;
            case 56 -> 62;
            case 57 -> 48;
            case 58 -> 25;
            case 59 -> 40;
            case 60 -> 33;
            case 61 -> 3;
            case 62 -> 7;
            default -> 13;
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
        Rusherhack$303.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "P\u001eBRb{L\u0004@\u000exo\\\u0007\u000b\u001f\u007f|ZBP\bybLBu\u001dy|";
        objectArray[1] = "\u0004$UpDw\u000f+D?9o\u001c,Mv";
        objectArray[2] = "nx\u0006OaMrb\u0004\u0013{YbaO\u0002\u007fQdd\u0015OzUqfO\u0451";
        objectArray[3] = "K \u0013VK\u0013b\u0019\u000fLIOx\r\u001fO\u0002^|\u0005\u0019JX\u0013y\u0001\fH\u0002\u040d+";
        objectArray[4] = "x\u0017Tu\u0019\"d\rV)\u00036t\u000e\u001d8\u0007>r\u000bGu\u0002:g\t\u001d\u0127";
        objectArray[5] = "\u0001y%C\u001dV\nv4\fvT\u001eu";
        objectArray[6] = "\u00068\u0000J\u0016[\r7\u0011\u0005{[\r*\u0005";
        objectArray[7] = "6fwb\f6\u001f_kx\u000ej\u0005K{{E{\u0001C}~\u001f6\u0004Gh|E\u0428V";
        objectArray[8] = "V`\u0014\u0011\u0018V]o\u0005^yXVd\u0001\u0004";
        objectArray[9] = "N\u001bP,\u0001l\u0010\u001eU\u001dB\u0017G\fP\u007f\u0005zE\u0002[on.\u0015\b]v\u0003,\u001b\u0003M\u001d";
        objectArray[10] = "tR\u0003F%[(Z]\u001fZ\u049cM\b\u001e_?I4Q\u000e\u001e;7";
        objectArray[11] = "u\u000e\u0010^\u0002r)\u0006N\u0007}\u0439LT\rG\u0018`5\r\u001d\u0006\u001c";
        objectArray[12] = "CH \u0005|b\u001f@~\\\u0003C*g\u000b;\u00037\u001cN\"\u0018ok\u0014\u0010{";
        objectArray[13] = "\u0017<^\r\u0004fK4\u0000T{Kr\u0017{oBlN8A\u0003\u001ed\u0010a";
        objectArray[14] = ".[\u0003Y\u0019^{\rM\u0012s\u0019{\u0003@E4\t\u0012[\rT\t\u001dc\u0005EV\u0002g+\fRJ\u0018\n)\u0002YZs[.YLBJ\u000ex\u0017\u0007(";
        objectArray[15] = "\u0012t\u001b]c\u0007[%\u0018\r\u0006\u0157)uL\rd\u0015DwB\u0006t~\u0010'H\u0000m\u0013\u0012)C\u0010\u0006";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "}\u0001)cy`!\tw:\u0006G\u0003#\u000e[\u00065\"\u0007+~ji*Yr";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$303.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$303.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$303.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$303.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$303.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$303.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$303.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$303.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$303.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$303.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$303.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$303.b(579521833447008L, 0L);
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
        Method method = Rusherhack$303.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$303.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$303.a(l, l2);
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
                clazz3 = Rusherhack$303.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$303.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$303.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$303.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$303.b(579521833447008L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$303.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$303.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$303.b(579521833447008L, 0L);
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
            if (c == '\u00d3' || c == '\u00d2' || c == 'C' || c == '\u00c3') {
                field = Rusherhack$303.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d2' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'C' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$303.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'i' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$303.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$303" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$303.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

