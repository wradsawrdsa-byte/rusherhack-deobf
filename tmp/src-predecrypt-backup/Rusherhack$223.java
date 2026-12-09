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

public final class Rusherhack$223
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$223 HIGHEST;
    public static final /* enum */ Rusherhack$223 CLOSEST;
    public static final /* enum */ Rusherhack$223 FASTEST;
    private static final /* synthetic */ Rusherhack$223[] string37;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$223() {
        int n2 = n;
        Rusherhack$223 enum_7D3A8B = this;
    }

    public static Rusherhack$223[] values() {
        long l = a ^ 0x68503B5280A9L;
        return (Rusherhack$223[])string37.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-1753992932746091323L, -3081764576029667203L, MethodHandles.lookup().lookupClass()).a(49074348347841L);
        long l = a ^ 0x702DE1EF53C2L;
        b = new Object[17];
        c = new String[17];
        Rusherhack$223.a();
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
        String string = "\u00cf\u0090f/\u00fc}\u00b6\u00de\b[\u00c1\u00f9X\n\u00b1\u00d6\u00dc\b\u00ab\u00d5\u0083\u00dd(q\u0084\u001b";
        int n2 = "\u00cf\u0090f/\u00fc}\u00b6\u00de\b[\u00c1\u00f9X\n\u00b1\u00d6\u00dc\b\u00ab\u00d5\u0083\u00dd(q\u0084\u001b".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$223.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                CLOSEST = new Rusherhack$223();
                HIGHEST = new Rusherhack$223();
                FASTEST = new Rusherhack$223();
                string37 = Rusherhack$223.field346();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$223 valueOf(String string) {
        long l = a ^ 0x4D8240DDA652L;
        return (Rusherhack$223)((Object)Rusherhack$223.a("b", Rusherhack$223.class, (Object)string, (long)240633046079540111L, (long)l));
    }

    private static /* synthetic */ Rusherhack$223[] field346() {
        long l = a ^ 0x4AE3F52D018EL;
        Rusherhack$223[] enum_7D3A8BArray = new Rusherhack$223[3];
        enum_7D3A8BArray[5 >> 3] = CLOSEST;
        enum_7D3A8BArray[3 >> 1] = HIGHEST;
        enum_7D3A8BArray[2] = FASTEST;
        return enum_7D3A8BArray;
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
            case 1 -> 45;
            case 2 -> 23;
            case 3 -> 48;
            case 4 -> 40;
            case 5 -> 34;
            case 6 -> 22;
            case 7 -> 56;
            case 8 -> 18;
            case 9 -> 61;
            case 10 -> 41;
            case 11 -> 59;
            case 12 -> 52;
            case 13 -> 9;
            case 14 -> 54;
            case 15 -> 42;
            case 16 -> 12;
            case 17 -> 21;
            case 18 -> 53;
            case 19 -> 44;
            case 20 -> 28;
            case 21 -> 62;
            case 22 -> 63;
            case 23 -> 10;
            case 24 -> 5;
            case 25 -> 20;
            case 26 -> 43;
            case 27 -> 2;
            case 28 -> 55;
            case 29 -> 3;
            case 30 -> 11;
            case 31 -> 50;
            case 32 -> 38;
            case 33 -> 6;
            case 34 -> 57;
            case 35 -> 32;
            case 36 -> 13;
            case 37 -> 60;
            case 38 -> 37;
            case 39 -> 8;
            case 40 -> 39;
            case 41 -> 1;
            case 42 -> 19;
            case 43 -> 24;
            case 44 -> 7;
            case 45 -> 35;
            case 46 -> 31;
            case 47 -> 33;
            case 48 -> 16;
            case 49 -> 26;
            case 50 -> 47;
            case 51 -> 49;
            case 52 -> 30;
            case 53 -> 14;
            case 54 -> 58;
            case 55 -> 15;
            case 56 -> 29;
            case 57 -> 4;
            case 58 -> 17;
            case 59 -> 46;
            case 60 -> 27;
            case 61 -> 51;
            case 62 -> 36;
            default -> 0;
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
        Rusherhack$223.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "@3vSzw\\)t\u000f`cL*?\u001edkJ/eSao_-?\u056a";
        objectArray[1] = "YkR^\u001f\u0018pRND\u001dDjF^GVUnNXB\f\u0018kJM@V\u05219";
        objectArray[2] = "u'@T1\u0000~(Q\u001bZ\u0002j+";
        objectArray[3] = "\u007f29\u0004-\u0015t=(K@\u0015t <";
        objectArray[4] = "\u0013E$\u0015MO\u0018J5Z0W\u000bM<\u0013";
        objectArray[5] = "\u0019l\u000f;U&0U\u0013!Wz*A\u0003\"\u001ck.I\u0005'F&+M\u0010%\u001c\u051fy";
        objectArray[6] = "Ss\tlyNOi\u000b0cZ_j@!dIY/\r-fV]o\nl{ISb\u000b1xRRf@\u0001dVQ`\u0000&[ISb\u000b1xRRf=+eP";
        objectArray[7] = "'MV]\u0015\u0016;WT\u0001\u000f\u0002+T\u001f\u0010\u000b\n-QE]\u0006\u0013!\u0011W\u0016\u0006\u0017=MT]\u0004\f%RP\u001d\u0003M)MV]\"\r+WP\u001d\u00131-YT\u0001\u0002\r+Z";
        objectArray[8] = "\u0001\u0014\u000b=\u0000\u0003\n\u001b\u001ara\r\u0001\u0010\u001e(";
        objectArray[9] = ";=V\u001d2\n1f\u0002`\u01e42ks^\\4Uh\u007fB\u0006";
        objectArray[10] = "dBl\u000fcjgUm]\u0001%4[*\u000fF5]\u0005f\u001a<='V3_c[fUn\u000f>24\u00068]\u0001b \u0004:\u00000a7\u0005hb";
        objectArray[11] = "\u0017\u000fe1r/\u001dT1LKV3qF\u0017W\u0017\u0017\u000fe1r/\u001dT1";
        objectArray[12] = "0h4r\u0015\u0002:3`\u000f\"s\u0000\n\u0017T0:0h4r\u0015\u0002:3`";
        objectArray[13] = "y}>\u000f<\u001es&jr\u000ebU\u0018\u001d)\u0019&y}>\u000f<\u001es&j";
        objectArray[14] = "\u001bE\u001a-4d\u0011\u001eNP\u03cb\\K\u000b\u0012l2;H\u0007\u000e6M";
        objectArray[15] = "n\u000b\bp6\u0014-\b\th_HRZ\r/2[;\b^y`di\u000b^{`\r;X\b)_";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "yN\u001e\u0003RG{\u0004JY6SE\u0007J^[@,U\u0019\b\t\u007f~V\u0019\n\t\u0016,\u0005OX6";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$223.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$223.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$223.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$223.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$223.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$223.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$223.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$223.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$223.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$223.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$223.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$223.b(616802772332835L, 0L);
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
        Method method = Rusherhack$223.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$223.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$223.a(l, l2);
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
                clazz3 = Rusherhack$223.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$223.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$223.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$223.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$223.b(616802772332835L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$223.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$223.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$223.b(616802772332835L, 0L);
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
            if (c == '\u00c1' || c == '\u00db' || c == 'C' || c == '\u00d4') {
                field = Rusherhack$223.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c1' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00db' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'C' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$223.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'F' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'b' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$223.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$223" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$223.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

