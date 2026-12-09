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

public final class Rusherhack$269
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$269 OFF;
    private static final /* synthetic */ Rusherhack$269[] invoke112;
    public static final /* enum */ Rusherhack$269 JUMP;
    public static final /* enum */ Rusherhack$269 AIM;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$269() {
        int n2 = n;
        Rusherhack$269 enum_BDC584 = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(1451593610202670731L, 3306823364874437522L, MethodHandles.lookup().lookupClass()).a(79799423818338L);
        long l = a ^ 0x54FCD226A38DL;
        b = new Object[17];
        c = new String[17];
        Rusherhack$269.a();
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
        String string = "\f-6\u00fc\u00fc\u001b\u00ed\u0018\b\u009e\r\u00db\u00ea\u0098g\u0099\u00d9\bZ\u0019\u0007\u0098{\u00d5e\u00d2";
        int n2 = "\f-6\u00fc\u00fc\u001b\u00ed\u0018\b\u009e\r\u00db\u00ea\u0098g\u0099\u00d9\bZ\u0019\u0007\u0098{\u00d5e\u00d2".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$269.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                AIM = new Rusherhack$269();
                JUMP = new Rusherhack$269();
                OFF = new Rusherhack$269();
                invoke112 = Rusherhack$269.field351();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$269 valueOf(String string) {
        long l = a ^ 0x193090471DC6L;
        return (Rusherhack$269)((Object)Rusherhack$269.a("f", Rusherhack$269.class, (Object)string, (long)-8548822638236754295L, (long)l));
    }

    public static Rusherhack$269[] values() {
        long l = a ^ 0x7311E5AFEBC6L;
        return (Rusherhack$269[])invoke112.clone();
    }

    private static /* synthetic */ Rusherhack$269[] field351() {
        long l = a ^ 0xFF176BDE64DL;
        Rusherhack$269[] enum_BDC584Array = new Rusherhack$269[3];
        enum_BDC584Array[5 >> 3] = AIM;
        enum_BDC584Array[3 >> 1] = JUMP;
        enum_BDC584Array[2] = OFF;
        return enum_BDC584Array;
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
            case 0 -> 2;
            case 1 -> 6;
            case 2 -> 1;
            case 3 -> 8;
            case 4 -> 32;
            case 5 -> 43;
            case 6 -> 19;
            case 7 -> 16;
            case 8 -> 49;
            case 9 -> 54;
            case 10 -> 37;
            case 11 -> 63;
            case 12 -> 21;
            case 13 -> 36;
            case 14 -> 34;
            case 15 -> 17;
            case 16 -> 47;
            case 17 -> 35;
            case 18 -> 58;
            case 19 -> 12;
            case 20 -> 40;
            case 21 -> 27;
            case 22 -> 48;
            case 23 -> 28;
            case 24 -> 38;
            case 25 -> 57;
            case 26 -> 50;
            case 27 -> 62;
            case 28 -> 4;
            case 29 -> 13;
            case 30 -> 52;
            case 31 -> 20;
            case 32 -> 14;
            case 33 -> 9;
            case 34 -> 0;
            case 35 -> 7;
            case 36 -> 15;
            case 37 -> 24;
            case 38 -> 3;
            case 39 -> 59;
            case 40 -> 56;
            case 41 -> 45;
            case 42 -> 11;
            case 43 -> 39;
            case 44 -> 60;
            case 45 -> 41;
            case 46 -> 10;
            case 47 -> 44;
            case 48 -> 22;
            case 49 -> 25;
            case 50 -> 18;
            case 51 -> 33;
            case 52 -> 51;
            case 53 -> 23;
            case 54 -> 42;
            case 55 -> 46;
            case 56 -> 31;
            case 57 -> 53;
            case 58 -> 26;
            case 59 -> 5;
            case 60 -> 55;
            case 61 -> 61;
            case 62 -> 30;
            default -> 29;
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
        Rusherhack$269.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "C[,c@e_A.?ZqOBe.^yIG?c[}\\Ee\u001a";
        objectArray[1] = "b8,=@rK\u00010'B.Q\u0015 $\t?U\u001d&!SrP\u00193#\t\u000b\u0002";
        objectArray[2] = ";AX\u001b&H'[ZG<\\7X\u0011V8T1]K\u001b5M=\u001dJ\\zJ=][Z#\u0013\u0003ZQQ;J\u0002ZZB\u001c\\:WSP&\u007f5@Z";
        objectArray[3] = "\u001b\u0013z'%0\u0010\u001ckhX(\u0003\u001bb!";
        objectArray[4] = "|6; HL`,9|RXp/rmVPv*( STc(r\u0172";
        objectArray[5] = ":\u0012;dB\u001e1\u001d*+)\u001c%\u001e";
        objectArray[6] = "Z;W\u0017g\nQ4FX\n\nQ)R";
        objectArray[7] = ":T0=dv\u0013m,'f*\ty<$-;\rq:!wv\bu/#-\u000fZ";
        objectArray[8] = "\u0010uVN\u0016\u0013\u001bzG\u0001w\u001d\u0010qC[";
        objectArray[9] = "\"x\\S\"[j&Y1\u000bg]FY\u000f}Dx;\u0011Qx";
        objectArray[10] = "4gg=}c|9b_\u0380\u001e3`c5qg?ec!\u001d";
        objectArray[11] = "e7c[\u0014X-if93k\u0011\tf\u0007KG?t.YN";
        objectArray[12] = "\u001b@3h\u0019f\u001fZ#/%\"IC ?b2 \u001b l\u001cm\u0018Y2(\u001b\\\u001aC3?U6[\u00171>%gGIgn\u001fc]Y R";
        objectArray[13] = "GpFr]D\u001fv\u001e#&\u0106|q\u001epK_\u00160JrJ/F/\u0014sVE\u0007{\u0016r&";
        objectArray[14] = "NT&*xc\u0006\n#HZC12\u0019r&!\u0016\nd:x$";
        objectArray[15] = ":H.[E\b9@9\u001e.J\u0000J4\u000eC\u0016j\u000b`\fBf:\u0014>\r^\f{@<\f.";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "UaRZ\u000eF\u001d?W8\u04bb;RfVR\u0002B^cVF";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$269.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$269.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$269.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$269.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$269.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$269.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$269.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$269.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$269.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$269.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$269.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$269.b(586228566503850L, 0L);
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
        Method method = Rusherhack$269.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$269.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$269.a(l, l2);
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
                clazz3 = Rusherhack$269.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$269.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$269.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$269.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$269.b(586228566503850L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$269.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$269.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$269.b(586228566503850L, 0L);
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
            if (c == 'i' || c == 'x' || c == 'L' || c == 't') {
                field = Rusherhack$269.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'i' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'x' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'L' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$269.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00de' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'f' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$269.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$269" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$269.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

