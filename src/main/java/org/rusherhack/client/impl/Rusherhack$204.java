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

public final class Rusherhack$204
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$204 ACTIVE;
    public static final /* enum */ Rusherhack$204 UNTIL_MOVE;
    private static final /* synthetic */ Rusherhack$204[] field258;
    public static final /* enum */ Rusherhack$204 MACRO;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$204() {
        int n2 = n;
        Rusherhack$204 enum_5AB7D2 = this;
    }

    public static Rusherhack$204[] values() {
        long l = a ^ 0x15FA5C3A182L;
        return (Rusherhack$204[])field258.clone();
    }

    public static Rusherhack$204 valueOf(String string) {
        long l = a ^ 0xCF410A3641DL;
        return (Rusherhack$204)((Object)Rusherhack$204.a("\u00fc", Rusherhack$204.class, (Object)string, (long)2379775965511198779L, (long)l));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-8170804037097998752L, -6173221571237037523L, MethodHandles.lookup().lookupClass()).a(208252737733019L);
        long l = a ^ 0x6EF2A97AA790L;
        b = new Object[17];
        c = new String[17];
        Rusherhack$204.a();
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
        String string = "\u00a2<\u00cd\u00eb\u00b4\t\u00a9v\u0010\\\tU7z\u009d\u00da\u009c\u000b\u00a7C\u0098\u001cd28\b\u00e5\u0095\u00b2\u0000\u00feY.\u0005";
        int n2 = "\u00a2<\u00cd\u00eb\u00b4\t\u00a9v\u0010\\\tU7z\u009d\u00da\u009c\u000b\u00a7C\u0098\u001cd28\b\u00e5\u0095\u00b2\u0000\u00feY.\u0005".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$204.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                ACTIVE = new Rusherhack$204();
                UNTIL_MOVE = new Rusherhack$204();
                MACRO = new Rusherhack$204();
                field258 = Rusherhack$204.R();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ Rusherhack$204[] R() {
        long l = a ^ 0x4B9E7AE7225CL;
        Rusherhack$204[] enum_5AB7D2Array = new Rusherhack$204[3];
        enum_5AB7D2Array[2 & 5] = ACTIVE;
        enum_5AB7D2Array[3 & 5] = UNTIL_MOVE;
        enum_5AB7D2Array[2] = MACRO;
        return enum_5AB7D2Array;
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
            case 0 -> 51;
            case 1 -> 8;
            case 2 -> 29;
            case 3 -> 9;
            case 4 -> 33;
            case 5 -> 18;
            case 6 -> 60;
            case 7 -> 39;
            case 8 -> 21;
            case 9 -> 61;
            case 10 -> 11;
            case 11 -> 16;
            case 12 -> 40;
            case 13 -> 12;
            case 14 -> 24;
            case 15 -> 53;
            case 16 -> 13;
            case 17 -> 1;
            case 18 -> 43;
            case 19 -> 32;
            case 20 -> 19;
            case 21 -> 36;
            case 22 -> 0;
            case 23 -> 48;
            case 24 -> 62;
            case 25 -> 14;
            case 26 -> 34;
            case 27 -> 3;
            case 28 -> 27;
            case 29 -> 50;
            case 30 -> 58;
            case 31 -> 57;
            case 32 -> 20;
            case 33 -> 28;
            case 34 -> 47;
            case 35 -> 25;
            case 36 -> 44;
            case 37 -> 45;
            case 38 -> 49;
            case 39 -> 35;
            case 40 -> 63;
            case 41 -> 22;
            case 42 -> 4;
            case 43 -> 30;
            case 44 -> 10;
            case 45 -> 52;
            case 46 -> 15;
            case 47 -> 6;
            case 48 -> 59;
            case 49 -> 17;
            case 50 -> 7;
            case 51 -> 54;
            case 52 -> 37;
            case 53 -> 26;
            case 54 -> 31;
            case 55 -> 56;
            case 56 -> 46;
            case 57 -> 42;
            case 58 -> 5;
            case 59 -> 41;
            case 60 -> 55;
            case 61 -> 2;
            case 62 -> 23;
            default -> 38;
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
        Rusherhack$204.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u001a:\u0011\u0000_\u0013\u0006 \u0013\\E\u0007\u0016#XMA\u000f\u0010&\u0002\u0000D\u000b\u0005$XC";
        objectArray[1] = "\b7xD\u000f3!\u000ed^\ro;\u001at]F~?\u0012rX\u001c3:\u0016gZFph";
        objectArray[2] = "\f)\btY\u0012\u0007&\u0019;2\u0010\u0013%";
        objectArray[3] = "\u0013\u001cc\u001e\u0001b\u0018\u0013rQlb\u0018\u000ef";
        objectArray[4] = "<\u0016GU2=7\u0019V\u001aO%$\u001e_S";
        objectArray[5] = "l\n/5)RE33/+\u000e_'#,`\u001f[/%):R^+0+`\u0011\f";
        objectArray[6] = "t\u0005Z\u001bm\fh\u001fXGw\u0018x\u001c\u0013Vs\u0010~\u0019I\u001b~\trYHAv\u0015hYtAz\u0014N\u0003TYl";
        objectArray[7] = "G/\u0019U|D[5\u001b\tfPK6P\u0018aCMs\u001d\u0014c\\I3\u001aU~CG>\u001b\b}XF:P8a\\E<\u0010\u001f^CG>\u001b\b}XF:-\u0012`Z";
        objectArray[8] = "f\u001f*\u000b0-m\u0010;DQ#f\u001b?\u001e";
        objectArray[9] = "/3\u0005S\fL9-\f(&&\u007f.\u001bYLM\"=\u0019S|";
        objectArray[10] = "@kDg\u0017*@vVane\u0010sWs)uy-Cc\u001eg\u0002jGq^\u001bBzZaRd\u0001vNzn\"\u0005ySg_\"\u0018kU\u001e";
        objectArray[11] = "\u000bVwhc5R]?(\u001c#7\u0004h!c3HGd5x\u000f\fRu. pO^a5\u001c";
        objectArray[12] = "_/p\u0001\u0019LI1yz,o\u007f\u0011Pz\u0002BS0g\u0010\u0014\\Z";
        objectArray[13] = "0w\u0015\u0001A\u001e&i\u001czx?\u0007R,71\u001f?t\t\n[\t!}";
        objectArray[14] = "\u000b\u0016u\u0002q/\u001d\b|y\\\u0003<3V.D\u0002>?\u0012\u0012e\"\u001b\u0002x\u0004{+";
        objectArray[15] = "%NW>\n03P^E\u0234ZuSI4J1(@K>";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "\u0013gq\u00032\u0011\u0016m`\u0010N\u0002.=l\u000e1\u0012Q~`\u001a*.\u0015kq\u0001rQVge\u001aN";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$204.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$204.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$204.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$204.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$204.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$204.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$204.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$204.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$204.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$204.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$204.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$204.b(595498564346600L, 0L);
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
        Method method = Rusherhack$204.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$204.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$204.a(l, l2);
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
                clazz3 = Rusherhack$204.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$204.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$204.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$204.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$204.b(595498564346600L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$204.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$204.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$204.b(595498564346600L, 0L);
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
            if (c == 'T' || c == 'w' || c == 'W' || c == 'A') {
                field = Rusherhack$204.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'T' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'w' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'W' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$204.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'p' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$204.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$204" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$204.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

