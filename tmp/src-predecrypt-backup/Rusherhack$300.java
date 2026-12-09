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

public final class Rusherhack$300
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$300[] field614;
    public static final /* enum */ Rusherhack$300 NORMAL;
    public static final /* enum */ Rusherhack$300 HEALTH;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$300() {
        int n2 = n;
        Rusherhack$300 enum_DFAC05 = this;
    }

    private static /* synthetic */ Rusherhack$300[] invoke11() {
        long l = a ^ 0x1332CF588797L;
        Rusherhack$300[] enum_DFAC05Array = new Rusherhack$300[2];
        enum_DFAC05Array[3 & 4] = NORMAL;
        enum_DFAC05Array[2 ^ 3] = HEALTH;
        return enum_DFAC05Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-5108147005482589187L, -1363052707339800081L, MethodHandles.lookup().lookupClass()).a(171210215643027L);
        long l = a ^ 0x2FE857ECD200L;
        b = new Object[16];
        c = new String[16];
        Rusherhack$300.a();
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
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u00c0I\u00e3j\u00c4C\u0092d\b\u00e5\u0013\u001f\u00c9\u00ef\u0098B\u0004";
        int n2 = "\u00c0I\u00e3j\u00c4C\u0092d\b\u00e5\u0013\u001f\u00c9\u00ef\u0098B\u0004".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$300.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NORMAL = new Rusherhack$300();
                HEALTH = new Rusherhack$300();
                field614 = Rusherhack$300.invoke11();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$300[] values() {
        long l = a ^ 0x512755991241L;
        return (Rusherhack$300[])field614.clone();
    }

    public static Rusherhack$300 valueOf(String string) {
        long l = a ^ 0x1FD2C0231F99L;
        return (Rusherhack$300)((Object)Rusherhack$300.a("Y", Rusherhack$300.class, (Object)string, (long)3673326529994375697L, (long)l));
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
            case 0 -> 57;
            case 1 -> 32;
            case 2 -> 43;
            case 3 -> 50;
            case 4 -> 27;
            case 5 -> 47;
            case 6 -> 53;
            case 7 -> 22;
            case 8 -> 38;
            case 9 -> 14;
            case 10 -> 12;
            case 11 -> 18;
            case 12 -> 4;
            case 13 -> 29;
            case 14 -> 42;
            case 15 -> 51;
            case 16 -> 62;
            case 17 -> 24;
            case 18 -> 45;
            case 19 -> 37;
            case 20 -> 40;
            case 21 -> 56;
            case 22 -> 0;
            case 23 -> 15;
            case 24 -> 7;
            case 25 -> 26;
            case 26 -> 34;
            case 27 -> 2;
            case 28 -> 10;
            case 29 -> 6;
            case 30 -> 11;
            case 31 -> 21;
            case 32 -> 59;
            case 33 -> 52;
            case 34 -> 9;
            case 35 -> 49;
            case 36 -> 48;
            case 37 -> 54;
            case 38 -> 39;
            case 39 -> 63;
            case 40 -> 25;
            case 41 -> 30;
            case 42 -> 16;
            case 43 -> 17;
            case 44 -> 28;
            case 45 -> 31;
            case 46 -> 60;
            case 47 -> 41;
            case 48 -> 33;
            case 49 -> 46;
            case 50 -> 5;
            case 51 -> 58;
            case 52 -> 55;
            case 53 -> 3;
            case 54 -> 20;
            case 55 -> 23;
            case 56 -> 1;
            case 57 -> 8;
            case 58 -> 35;
            case 59 -> 36;
            case 60 -> 13;
            case 61 -> 61;
            case 62 -> 19;
            default -> 44;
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
        Rusherhack$300.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "Dq\u0002\u0014?BXk\u0000H%VHhKY!^Nm\u0011\u0014$Z[oK\u0239";
        objectArray[1] = "\u001aFA\bN\u00133\u007f]\u0012LO)kM\u0011\u0007^-cK\u0014]\u0013(g^\u0016\u0007\u023ez";
        objectArray[2] = "a\u0006\\(#Wj\tMgHU~\n";
        objectArray[3] = ">bM)xK5m\\f\u0015K5pH";
        objectArray[4] = "V,\u0001b$W]#\u0010-YON$\u0019d";
        objectArray[5] = "\b>Y\\<<\u0014$[\u0000&(\u0004'\u0010\u0011!;\u0002bK\u0006'%\u0014bn\u0013';";
        objectArray[6] = "vm[>\u00116_TG$\u0013jE@W'X{AHQ\"\u00026DLD X\u021b\u0016";
        objectArray[7] = "}\u001d\u001f&kRa\u0007\u001dzqFq\u0004VkvUwA\u0019fpJs\u001b\u0011gw\tS\u0001\u0011exS{\u0000\u0016";
        objectArray[8] = "\u0005<\u0006+bA\u000e3\u0017d\u0003O\u00058\u0013>";
        objectArray[9] = "]l\u001a\\!\n\u001dp\bW\\\u0016f(\u001e\u0000$Q\u0017}\u001d@::]yEI7K\bz\u0005W\\";
        objectArray[10] = "\u0017\u0003#<u3P^tP\u00baN\u0014R*7<<QGpiN";
        objectArray[11] = "yB6^\u001f!>\u001fa2d\u0011\u000f=\u0003r$c}\u00103\tY$ G";
        objectArray[12] = "F\\47w\u001d\u001dZ/j\u0016\\{]9>n\u001b\n\b:~pp@\fbw}\u0001\u0015\u000f\"i\u0016";
        objectArray[13] = ",a[I4'n{\u0015A^+|e\u0017O\u0019;\u0015;\u000eMf-yx\u0010\u001d U.k[Z5${h\u001bD^lu0\u0001H,.o~\t\"";
        objectArray[14] = "<>y''n{c.K\u0546\u0013?op,nazz*r";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "DQzn%7\u0003\f-\u0002X\r!/ZF\u001eu@\u0003\u007f9c2\u001dT";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$300.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$300.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$300.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$300.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$300.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$300.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$300.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$300.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$300.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$300.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$300.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$300.b(580917973840840L, 0L);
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
        Method method = Rusherhack$300.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$300.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$300.a(l, l2);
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
                clazz3 = Rusherhack$300.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$300.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$300.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$300.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$300.b(580917973840840L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$300.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$300.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$300.b(580917973840840L, 0L);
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
            if (c == '\u00c5' || c == '\u00aa' || c == '\u00d2' || c == '\u00ff') {
                field = Rusherhack$300.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00aa' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$300.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'r' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Y' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$300.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$300" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$300.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

