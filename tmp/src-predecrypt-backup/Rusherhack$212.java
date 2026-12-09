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

public final class Rusherhack$212
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$212 BRACKETS;
    public static final /* enum */ Rusherhack$212 OFF;
    private static final /* synthetic */ Rusherhack$212[] E;
    public static final /* enum */ Rusherhack$212 NORMAL;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$212 valueOf(String string) {
        long l = a ^ 0x677F37A9FFF3L;
        return (Rusherhack$212)((Object)Rusherhack$212.a("J", Rusherhack$212.class, (Object)string, (long)8551739520971028836L, (long)l));
    }

    private static /* synthetic */ Rusherhack$212[] field324() {
        long l = a ^ 0x5302BEFC7F96L;
        Rusherhack$212[] enum_6284EFArray = new Rusherhack$212[3];
        enum_6284EFArray[2 & 5] = BRACKETS;
        enum_6284EFArray[5 >> 2] = NORMAL;
        enum_6284EFArray[2] = OFF;
        return enum_6284EFArray;
    }

    private Rusherhack$212() {
        int n2 = n;
        Rusherhack$212 enum_6284EF = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(463270354093959067L, 7172358329300824023L, MethodHandles.lookup().lookupClass()).a(33168485056950L);
        long l = a ^ 0x4D8AA6F8F24CL;
        b = new Object[17];
        c = new String[17];
        Rusherhack$212.a();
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
        String string = "x\u00e0<+LBN\u00cd\u0010\u00fe\u00b1S\u0019f\u00e4Y`\u00e7g,\u009d\u00f0\u00c3z\u0087\bfVI)\u00aa\u00ed\u00df2";
        int n2 = "x\u00e0<+LBN\u00cd\u0010\u00fe\u00b1S\u0019f\u00e4Y`\u00e7g,\u009d\u00f0\u00c3z\u0087\bfVI)\u00aa\u00ed\u00df2".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$212.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                BRACKETS = new Rusherhack$212();
                NORMAL = new Rusherhack$212();
                OFF = new Rusherhack$212();
                E = Rusherhack$212.field324();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$212[] values() {
        long l = a ^ 0x7E4A91229EDBL;
        return (Rusherhack$212[])E.clone();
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
            case 0 -> 24;
            case 1 -> 22;
            case 2 -> 32;
            case 3 -> 30;
            case 4 -> 11;
            case 5 -> 15;
            case 6 -> 43;
            case 7 -> 50;
            case 8 -> 17;
            case 9 -> 36;
            case 10 -> 48;
            case 11 -> 2;
            case 12 -> 59;
            case 13 -> 49;
            case 14 -> 42;
            case 15 -> 33;
            case 16 -> 61;
            case 17 -> 45;
            case 18 -> 31;
            case 19 -> 16;
            case 20 -> 8;
            case 21 -> 4;
            case 22 -> 47;
            case 23 -> 39;
            case 24 -> 29;
            case 25 -> 25;
            case 26 -> 19;
            case 27 -> 58;
            case 28 -> 18;
            case 29 -> 57;
            case 30 -> 27;
            case 31 -> 35;
            case 32 -> 0;
            case 33 -> 46;
            case 34 -> 34;
            case 35 -> 55;
            case 36 -> 38;
            case 37 -> 40;
            case 38 -> 28;
            case 39 -> 9;
            case 40 -> 6;
            case 41 -> 52;
            case 42 -> 62;
            case 43 -> 21;
            case 44 -> 12;
            case 45 -> 13;
            case 46 -> 1;
            case 47 -> 53;
            case 48 -> 60;
            case 49 -> 56;
            case 50 -> 41;
            case 51 -> 51;
            case 52 -> 54;
            case 53 -> 5;
            case 54 -> 3;
            case 55 -> 20;
            case 56 -> 63;
            case 57 -> 23;
            case 58 -> 10;
            case 59 -> 44;
            case 60 -> 7;
            case 61 -> 37;
            case 62 -> 26;
            default -> 14;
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
        Rusherhack$212.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "Ke|tE\u001aW\u007f~(_\u000eG|59[\u0006Ayot^\u0002T{5(R\u0001@rit\u012e";
        objectArray[1] = "{\u0014\u0012bjyp\u001b\u0003-\u0017ac\u001c\nd";
        objectArray[2] = ">X\"+sJ\"B wi^2AkfmV4D1+hR!Fk\u0137";
        objectArray[3] = "O<QA\u0001Nf\u0005M[\u0003\u0012|\u0011]XH\u0003x\u0019[]\u0012N}\u001dN_H\u0152/";
        objectArray[4] = "f \u0005e.\u001ez:\u000794\nj9L(0\u0002l<\u0016e5\u0006y>L\u0137";
        objectArray[5] = "<Rbs\u00032\u0015k~i\u0001n\u000f\u007fnjJ\u007f\u000bwho\u00102\u000es}mJ\u012e\\";
        objectArray[6] = "}\tS&Ryv\u0006Bi9{b\u0005";
        objectArray[7] = "y\u007fWJ\u0003{rpF\u0005n{rmR";
        objectArray[8] = "\t+t\u0007pN\u0002$eH\u0011@\t/a\u0012";
        objectArray[9] = "\u000e\u001b6\u007f\u0015\u001aI\fjio\u02c17G%|\u0016\u0012\n\u0004,e\u001db";
        objectArray[10] = "S\"cA~\u0017\u00145?W\u0004\"j~pB}\u001fW=y[v";
        objectArray[11] = "Jc\u0004-S&\rtX;)\u00184^\"\u001cm^Jc\u0004-S&\rtX;";
        objectArray[12] = "5:N[\u0016|r-\u0012MlCB\u0013-\u001a\u000bgt'U]\u001c;b";
        objectArray[13] = "`\b\\,*U`\u0002\u0005I\u04aed>\u0000W)&\u000blW^\"K]?ZU$$\u000fhS^I";
        objectArray[14] = "\u0019RJBaZ\u0018Q\\F\u001bHLQK\u0016\\X%\b\f\u0003!\u000fEH\u000f\u0003+6\u001c\rT\u001bvYNZ]\u0010\u001b\nBI\u000f\u0001w\u000bA_\u000b{";
        objectArray[15] = "-=,lOUxn!vw\u0119\u00168wk\u0017]yj b\u001c0/9-i\u001a_}n$bw";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "wYc1>\u00120N?'D \u0014wK\n\t6\u0015>9.'\u00124F~9{\u0004";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$212.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$212.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$212.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$212.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$212.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$212.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$212.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$212.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$212.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$212.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$212.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$212.b(625000512226380L, 0L);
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
        Method method = Rusherhack$212.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$212.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$212.a(l, l2);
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
                clazz3 = Rusherhack$212.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$212.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$212.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$212.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$212.b(625000512226380L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$212.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$212.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$212.b(625000512226380L, 0L);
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
            if (c == '\u00c3' || c == 't' || c == 'P' || c == 'o') {
                field = Rusherhack$212.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c3' ? lookup.findGetter(clazz, string2, clazz2) : (c == 't' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'P' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$212.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ea' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'J' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$212.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$212" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$212.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

