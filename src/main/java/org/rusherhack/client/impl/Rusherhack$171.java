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
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$171
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$171 THREE;
    public static final /* enum */ Rusherhack$171 TWO;
    public static final /* enum */ Rusherhack$171 ONE;
    private static final /* synthetic */ Rusherhack$171[] field628;
    private static boolean decode9;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private static /* synthetic */ Rusherhack$171[] decrypt6() {
        long l = a ^ 0x2D893ED266CAL;
        Rusherhack$171[] enum_1306B5Array = new Rusherhack$171[3];
        enum_1306B5Array[5 >> 3] = ONE;
        enum_1306B5Array[2 ^ 3] = TWO;
        enum_1306B5Array[2] = THREE;
        return enum_1306B5Array;
    }

    private Rusherhack$171() {
        int n2 = n;
        Rusherhack$171 enum_1306B5 = this;
    }

    public static Rusherhack$171 valueOf(String string) {
        long l = a ^ 0x2E6EF3909445L;
        return (Rusherhack$171)((Object)Rusherhack$171.a("u", Rusherhack$171.class, (Object)string, (long)8752553133977519049L, (long)l));
    }

    public static Rusherhack$171[] values() {
        long l = a ^ 0x37869E49B5EBL;
        return (Rusherhack$171[])field628.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(2276980889437480914L, 6219911758221490900L, MethodHandles.lookup().lookupClass()).a(69854788006188L);
        long l = a ^ 0x3F2ABBD7DA7FL;
        b = new Object[21];
        c = new String[21];
        Rusherhack$171.a();
        if (!Rusherhack$171.string83()) {
            Rusherhack$171.field110(true);
        }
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
        String string = "\u00d7\u00d8\u00c3\u009f\u00af\u009e\u0090\u00a1\b\u0082M*9\u0090\u00c4$\u0089\bedt5y,\u00a6\u00bb";
        int n2 = "\u00d7\u00d8\u00c3\u009f\u00af\u009e\u0090\u00a1\b\u0082M*9\u0090\u00c4$\u0089\bedt5y,\u00a6\u00bb".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$171.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                ONE = new Rusherhack$171();
                TWO = new Rusherhack$171();
                THREE = new Rusherhack$171();
                field628 = Rusherhack$171.decrypt6();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static void field110(boolean bl) {
        decode9 = bl;
    }

    public static boolean string83() {
        return decode9;
    }

    public static boolean field300() {
        boolean bl = Rusherhack$171.string83();
        try {
            if (!bl) {
                return true;
            }
        }
        catch (class_151 class_1512) {
            throw Rusherhack$171.a(class_1512);
        }
        return false;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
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
            case 0 -> 44;
            case 1 -> 52;
            case 2 -> 4;
            case 3 -> 15;
            case 4 -> 1;
            case 5 -> 61;
            case 6 -> 60;
            case 7 -> 7;
            case 8 -> 50;
            case 9 -> 40;
            case 10 -> 0;
            case 11 -> 48;
            case 12 -> 53;
            case 13 -> 42;
            case 14 -> 54;
            case 15 -> 34;
            case 16 -> 56;
            case 17 -> 31;
            case 18 -> 49;
            case 19 -> 13;
            case 20 -> 8;
            case 21 -> 9;
            case 22 -> 5;
            case 23 -> 59;
            case 24 -> 36;
            case 25 -> 32;
            case 26 -> 39;
            case 27 -> 41;
            case 28 -> 25;
            case 29 -> 35;
            case 30 -> 6;
            case 31 -> 29;
            case 32 -> 46;
            case 33 -> 2;
            case 34 -> 47;
            case 35 -> 18;
            case 36 -> 51;
            case 37 -> 37;
            case 38 -> 38;
            case 39 -> 23;
            case 40 -> 63;
            case 41 -> 27;
            case 42 -> 21;
            case 43 -> 45;
            case 44 -> 3;
            case 45 -> 20;
            case 46 -> 28;
            case 47 -> 55;
            case 48 -> 14;
            case 49 -> 12;
            case 50 -> 26;
            case 51 -> 43;
            case 52 -> 11;
            case 53 -> 17;
            case 54 -> 62;
            case 55 -> 30;
            case 56 -> 10;
            case 57 -> 16;
            case 58 -> 24;
            case 59 -> 33;
            case 60 -> 22;
            case 61 -> 57;
            case 62 -> 58;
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
        Rusherhack$171.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\t/'!j\u0018\u0002 6n\u0001\u001a\u0016#";
        objectArray[1] = "M\u001eqN4\u0014F\u0011`\u0001Y\u0014F\ft";
        objectArray[2] = "DLZo\u0007DOCK z\\\\DBi";
        objectArray[3] = "CPqC;e_Js\u001f!qOI8\u000e%yILbC }\\N8\u052a";
        objectArray[4] = "\u0010nj2_L9Wv(]\u0010#Cf+\u0016\u0001'K`.LL\"Ou,\u0016\u0525p";
        objectArray[5] = "\\-bjyo@7`6c{P4+'dhVqd*bwR+l+e4r1l)jnZ0k";
        objectArray[6] = "2G#\u0007VO.]![L[>^jJKH8\u001b'FIW<[ \u0007gU0X%G@o)\\(Z";
        objectArray[7] = Boolean.TYPE;
        Rusherhack$171.c[7] = "java/lang/Boolean";
        objectArray[8] = Void.TYPE;
        Rusherhack$171.c[8] = "java/lang/Void";
        objectArray[9] = "'V\u001a8R`\u000eo\u0006\"P<\u0014{\u0016!\u001b-\u0010s\u0010$A`\u0015w\u0005&\u001b\u0509G";
        objectArray[10] = "v\tt|%\u001c}\u0006e3D\u0012v\rai";
        objectArray[11] = "\u0006mB\u001dx7\u00021LJC\u0011c\u0014>\u001d}1\u0006hD\u0019!?Q";
        objectArray[12] = "&\u00142f4!\"H<1\u000f\u0119\u001c\u0017r!v0eQt>0[!V1\"q6d\u0014<>\u000f";
        objectArray[13] = "3q\u0017PF\u00077-\u0019\u0007}\u03ce\trW\u0017\u0004\u0016p4Q\bB}";
        objectArray[14] = "\b\u0011>EK\u0004\fM0\u0012p9tbBEN\u0002\b\u00148A\u0012\f_";
        objectArray[15] = "N\u001bW$;W\u0007\u001c\r*Z\u0001uDA6\"C\u001cBAyf-L\fA?4DJ\f\u000e{Z";
        objectArray[16] = "?x\u0007Rupix\f>5i=j\u0004y%\u0000`}\u0003P90;h\u0010[K9(f\u0011P\"?()U>-o7{WN{o<\u0017";
        objectArray[17] = "O\u0003#\n\u000fJK_-]4l5g\u0012}4\nKAe\u000bN\u000e\u0017O2";
        objectArray[18] = "I\u000f\u0013 [\\MS\u001dw`\u055ds\u000f\u0004'\u0012\u001cH\n\u0006\u007f_";
        objectArray[19] = "\u0006\u0004j{_J_\u0001h|8X:Q{o@\u001aSW{ \u0004t\u0003\u0019{fV\u001d\u0005\u00194\"8";
        Object[] objectArray2 = objectArray;
        objectArray[20] = ":x}(\u0003\u001e>$s\u007f8\u0201\u0000xj/J^;}hw\u0007d";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$171.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$171.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$171.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$171.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$171.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$171.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$171.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$171.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$171.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$171.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$171.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$171.b(772518440149287L, 0L);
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
        Method method = Rusherhack$171.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$171.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$171.a(l, l2);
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
                clazz3 = Rusherhack$171.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$171.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$171.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$171.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$171.b(772518440149287L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$171.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$171.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$171.b(772518440149287L, 0L);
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
            if (c == '\u00a4' || c == '\u00d1' || c == 'v' || c == 'W') {
                field = Rusherhack$171.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d1' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'v' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$171.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'u' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$171.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$171" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$171.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

