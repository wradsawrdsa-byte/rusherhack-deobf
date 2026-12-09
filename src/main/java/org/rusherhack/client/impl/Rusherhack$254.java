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

public final class Rusherhack$254
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$254 CIRCLE;
    public static final /* enum */ Rusherhack$254 DIRECTION;
    public static final /* enum */ Rusherhack$254 OFF;
    private static final /* synthetic */ Rusherhack$254[] method20;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$254 valueOf(String string) {
        long l = a ^ 0x281F0D59E12DL;
        return (Rusherhack$254)((Object)Rusherhack$254.a("\u00e2", Rusherhack$254.class, (Object)string, (long)-5621451064647235464L, (long)l));
    }

    public static Rusherhack$254[] values() {
        long l = a ^ 0x4DC2FE50F820L;
        return (Rusherhack$254[])method20.clone();
    }

    private static /* synthetic */ Rusherhack$254[] field41() {
        long l = a ^ 0x2B0558CD5C4FL;
        Rusherhack$254[] enum_AB6EC6Array = new Rusherhack$254[3];
        enum_AB6EC6Array[3 ^ 3] = OFF;
        enum_AB6EC6Array[3 & 5] = CIRCLE;
        enum_AB6EC6Array[2] = DIRECTION;
        return enum_AB6EC6Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(7798979678131569163L, -5140263878932389266L, MethodHandles.lookup().lookupClass()).a(169195398961805L);
        long l = a ^ 0x7C16A3DD26DEL;
        b = new Object[17];
        c = new String[17];
        Rusherhack$254.a();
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
        String string = "'\u0010Zd#|C\u001a\u0010r=x\u00f1\u0094m\u00aa\u0011\u001d\u00927J\u00f7\u0098\u008d\u00d3\b\u0087}\u00ff\u00ady~\u0095\u00c4";
        int n2 = "'\u0010Zd#|C\u001a\u0010r=x\u00f1\u0094m\u00aa\u0011\u001d\u00927J\u00f7\u0098\u008d\u00d3\b\u0087}\u00ff\u00ady~\u0095\u00c4".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$254.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                OFF = new Rusherhack$254();
                CIRCLE = new Rusherhack$254();
                DIRECTION = new Rusherhack$254();
                method20 = Rusherhack$254.field41();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private Rusherhack$254() {
        int n2 = n;
        Rusherhack$254 enum_AB6EC6 = this;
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
            case 0 -> 19;
            case 1 -> 22;
            case 2 -> 59;
            case 3 -> 13;
            case 4 -> 60;
            case 5 -> 27;
            case 6 -> 15;
            case 7 -> 5;
            case 8 -> 61;
            case 9 -> 47;
            case 10 -> 33;
            case 11 -> 11;
            case 12 -> 31;
            case 13 -> 36;
            case 14 -> 42;
            case 15 -> 17;
            case 16 -> 45;
            case 17 -> 38;
            case 18 -> 25;
            case 19 -> 57;
            case 20 -> 35;
            case 21 -> 52;
            case 22 -> 53;
            case 23 -> 12;
            case 24 -> 20;
            case 25 -> 39;
            case 26 -> 7;
            case 27 -> 4;
            case 28 -> 18;
            case 29 -> 16;
            case 30 -> 10;
            case 31 -> 50;
            case 32 -> 26;
            case 33 -> 58;
            case 34 -> 51;
            case 35 -> 56;
            case 36 -> 48;
            case 37 -> 55;
            case 38 -> 1;
            case 39 -> 49;
            case 40 -> 34;
            case 41 -> 62;
            case 42 -> 46;
            case 43 -> 30;
            case 44 -> 6;
            case 45 -> 54;
            case 46 -> 32;
            case 47 -> 29;
            case 48 -> 0;
            case 49 -> 23;
            case 50 -> 14;
            case 51 -> 43;
            case 52 -> 9;
            case 53 -> 8;
            case 54 -> 40;
            case 55 -> 28;
            case 56 -> 21;
            case 57 -> 3;
            case 58 -> 37;
            case 59 -> 44;
            case 60 -> 63;
            case 61 -> 2;
            case 62 -> 24;
            default -> 41;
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
        Rusherhack$254.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u001e\u000bF\u007fdV\u0002\u0011D#~B\u0012\u0012\u000f2zJ\u0014\u0017U\u007f\u007fN\u0001\u0015\u000f\u047a";
        objectArray[1] = "\fk\u001cx\t\u0004\u0007d\r7b\u0006\u0013g";
        objectArray[2] = "\t\u0000,j\u0005W\u0002\u000f=%hW\u0002\u0012)";
        objectArray[3] = "R)0\u000f}sY&!@\u0000kJ!(\t";
        objectArray[4] = "U\u001e\u001cyKgI\u0004\u001e%QsY\u0007U4U{_\u0002\u000fyP\u007fJ\u0000U%\\|^\t\ty\u0518";
        objectArray[5] = "wdx\u0014S ^]d\u000eQ|DIt\r\u001am@Ar\b@ EEg\n\u001a\u0425\u0017";
        objectArray[6] = "\u0001\u0012}z'\u0011\u001d\b\u007f&=\u0005\r\u000b479\r\u000b\u000enz4\u0014\u0007N|14\u0010\u001b\u0012\u007fz6\u000b\u0003\r{:1J\u000f\u0012}z\u0017\b\u0001\u0003q\u00060\u0002\u000b\u0012\u007f:6\u0001";
        objectArray[7] = "l\b@>JzE1\\$H&_%L'\u00037[-J\"Yz^)_ \u0003\u047f\f";
        objectArray[8] = "\bk0M3[\u0003d!\u0002RU\bo%X";
        objectArray[9] = "t\rE\u0003:p$\u0019^eJ^\u001f-{(\u0001..\u001cY^n~:\u0007";
        objectArray[10] = "7JI\u0005r^g^Rc\u0005p\\lx?\bv@!\u0002\b3W=NR\u001c(";
        objectArray[11] = "Lh0O\t\u0016Vllp\u001c\u001cX/b7\fu\u0005\"q\f\bOM>q\u0014bO\u0002.2\u001b\r\u0016C8\u007fp\u0012O\u0003md\u0013\bK_R";
        objectArray[12] = "\u00179\u0013((dG-\bN\u01c0\u000b\u001a#\n-m6\u001e3\u0002/";
        objectArray[13] = "\u001dR,\ne\u000bMF7l\u0019*b9g\u0007$\u0002\u0017V7\u0013?";
        objectArray[14] = "D\nFfoD\u0005RO?\u0011\u01d5\u007f\nA#,R\u0010S\u00005a9E\u000e\u0003bzV\u001cO\u0015/\u0011";
        objectArray[15] = "\u001d{n+\u000f=MouM\u00d8R\u0010aw.Jo\u0014q\u007f,4";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "sNC!+).\u0014\u001b<VlO\u0010\u00191k+ IX'&@u\u0014[p=/,UM=V";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$254.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$254.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$254.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$254.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$254.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$254.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$254.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$254.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$254.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$254.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$254.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$254.b(572761004698738L, 0L);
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
        Method method = Rusherhack$254.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$254.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$254.a(l, l2);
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
                clazz3 = Rusherhack$254.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$254.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$254.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$254.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$254.b(572761004698738L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$254.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$254.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$254.b(572761004698738L, 0L);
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
            if (c == 'D' || c == 'T' || c == '\u00c9' || c == '\u00db') {
                field = Rusherhack$254.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'D' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$254.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$254.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$254" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$254.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

