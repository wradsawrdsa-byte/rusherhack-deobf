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

public final class Rusherhack$258
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$258[] field613;
    public static final /* enum */ Rusherhack$258 SOLID;
    public static final /* enum */ Rusherhack$258 DYNAMIC;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$258() {
        int n2 = n;
        Rusherhack$258 enum_AF7ED3 = this;
    }

    private static /* synthetic */ Rusherhack$258[] field389() {
        long l = a ^ 0x10A7FA4B73D6L;
        Rusherhack$258[] enum_AF7ED3Array = new Rusherhack$258[2];
        enum_AF7ED3Array[3 >> 2] = SOLID;
        enum_AF7ED3Array[3 >> 1] = DYNAMIC;
        return enum_AF7ED3Array;
    }

    public static Rusherhack$258[] values() {
        long l = a ^ 0x5BC71F294E97L;
        return (Rusherhack$258[])field613.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-6628974406957987287L, -2401835740203751018L, MethodHandles.lookup().lookupClass()).a(50029054628254L);
        long l = a ^ 0x57DDE477070CL;
        b = new Object[16];
        c = new String[16];
        Rusherhack$258.a();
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
        String string = "Hr`\u00d9\u008f\u00d1B\u00de\b1\u00c0\u00cbW6\u000f\u000b!";
        int n2 = "Hr`\u00d9\u008f\u00d1B\u00de\b1\u00c0\u00cbW6\u000f\u000b!".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$258.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                SOLID = new Rusherhack$258();
                DYNAMIC = new Rusherhack$258();
                field613 = Rusherhack$258.field389();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$258 valueOf(String string) {
        long l = a ^ 0x7392B40DC272L;
        return (Rusherhack$258)((Object)Rusherhack$258.a("\u00d5", Rusherhack$258.class, (Object)string, (long)8358273392981195048L, (long)l));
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
            case 0 -> 17;
            case 1 -> 57;
            case 2 -> 46;
            case 3 -> 60;
            case 4 -> 29;
            case 5 -> 31;
            case 6 -> 59;
            case 7 -> 25;
            case 8 -> 18;
            case 9 -> 4;
            case 10 -> 5;
            case 11 -> 8;
            case 12 -> 42;
            case 13 -> 19;
            case 14 -> 33;
            case 15 -> 62;
            case 16 -> 38;
            case 17 -> 44;
            case 18 -> 15;
            case 19 -> 10;
            case 20 -> 53;
            case 21 -> 37;
            case 22 -> 58;
            case 23 -> 35;
            case 24 -> 3;
            case 25 -> 56;
            case 26 -> 6;
            case 27 -> 20;
            case 28 -> 39;
            case 29 -> 2;
            case 30 -> 11;
            case 31 -> 14;
            case 32 -> 63;
            case 33 -> 9;
            case 34 -> 52;
            case 35 -> 26;
            case 36 -> 0;
            case 37 -> 47;
            case 38 -> 12;
            case 39 -> 48;
            case 40 -> 49;
            case 41 -> 16;
            case 42 -> 1;
            case 43 -> 55;
            case 44 -> 54;
            case 45 -> 23;
            case 46 -> 21;
            case 47 -> 22;
            case 48 -> 24;
            case 49 -> 40;
            case 50 -> 61;
            case 51 -> 50;
            case 52 -> 7;
            case 53 -> 30;
            case 54 -> 43;
            case 55 -> 27;
            case 56 -> 34;
            case 57 -> 13;
            case 58 -> 45;
            case 59 -> 51;
            case 60 -> 32;
            case 61 -> 36;
            case 62 -> 28;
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
        Rusherhack$258.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "a*O\u001e\u0011aj%^Qzc~&";
        objectArray[1] = ",l\u00026\u0004F'c\u0013yiF'~\u0007";
        objectArray[2] = "\u00017~}ut\n8o2\bl\u0019?f{";
        objectArray[3] = "QCA(O9MYCtU-]Z\beQ%[_R(T!N]\b\u0444";
        objectArray[4] = "'bf\u0006C$\u000e[z\u001cAx\u0014Oj\u001f\ni\u0010Gl\u001aP$\u0015Cy\u0018\n\u0448G";
        objectArray[5] = "p7\th Rl-\u000b4:F|.@%>Nz+\u001ah3Wvk\u001b2;Klk'(\"Rk\u0007\u001b/>Cz7";
        objectArray[6] = "@\u001e\u001a\u0002Dli'\u0006\u0018F0s3\u0016\u001b\r!w;\u0010\u001eWlr?\u0005\u001c\r\u0400 ";
        objectArray[7] = "-\u0014[oAQ1\u000eY3[E!\r\u0012\"_M'\bHoZI2\n\u0012\u0080";
        objectArray[8] = "\u007f%m\u0017\u00147t*|Xu9\u007f!x\u0002";
        objectArray[9] = "r[\u000f2EM~ET?=\u0483O\rOaW\u0005)LRiVuvH]eM\u00137UUd=";
        objectArray[10] = "+`C\n&\bj7Q\u0001T|@Ij~\u0015{\u00115L[eB)t\u001bIn";
        objectArray[11] = "FEn\u001a\u000bMLA5f\fXLCb!\u001c1\u0011Rd\u001f\nMSDwZr\bTPe\u0016\u0014IIXdf\u001cJIBv\u001a\u0016N\u0012>";
        objectArray[12] = "\n(0]lFK\u007f\"V\u001e%w\u0003\u0011 \u001eD_'a\u001e&\u0005\b5j";
        objectArray[13] = ">f~W&2\u007f1l\\T\u0553\u00045g\u0004,i`3#\u0007m";
        objectArray[14] = "N[n\u00117ZKK;F\u000f\u0010u\u0000-NeL\u0013A0Fd<LE?J\u007fZ\rX7K\u000f";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\u00056q'\u001f\u0006Dac,m\u03e6?eht\u0015][c,wT>";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$258.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$258.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$258.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$258.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$258.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$258.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$258.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$258.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$258.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$258.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$258.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$258.b(570061790902676L, 0L);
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
        Method method = Rusherhack$258.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$258.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$258.a(l, l2);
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
                clazz3 = Rusherhack$258.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$258.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$258.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$258.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$258.b(570061790902676L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$258.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$258.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$258.b(570061790902676L, 0L);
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
            if (c == 'Y' || c == 'M' || c == '\u00da' || c == '\u00d9') {
                field = Rusherhack$258.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Y' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'M' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00da' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$258.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'k' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$258.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$258" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$258.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

