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

public final class Rusherhack$316
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$316 OFF;
    private static final /* synthetic */ Rusherhack$316[] field380;
    public static final /* enum */ Rusherhack$316 HUD;
    public static final /* enum */ Rusherhack$316 CHAT;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$316[] values() {
        long l = a ^ 0x58BD63A6EDA4L;
        return (Rusherhack$316[])field380.clone();
    }

    private static /* synthetic */ Rusherhack$316[] string120() {
        long l = a ^ 0x682F56AD2D11L;
        Rusherhack$316[] enum_FF29F7Array = new Rusherhack$316[3];
        enum_FF29F7Array[3 >> 2] = OFF;
        enum_FF29F7Array[3 >> 1] = CHAT;
        enum_FF29F7Array[2] = HUD;
        return enum_FF29F7Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-7542448116734614481L, 4779346760620725454L, MethodHandles.lookup().lookupClass()).a(82512315274990L);
        long l = a ^ 0x192E40AE7222L;
        b = new Object[17];
        c = new String[17];
        Rusherhack$316.a();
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
        String string = "\u00a7\u0007\u0085\u00af_1\u0090\u00f7\b\u0088\n3\u00e6\u00fc$\u00e8f\b\u00f2\u0011\u0002\u0096\u00cb\u00f5\u00f5\u00ef";
        int n2 = "\u00a7\u0007\u0085\u00af_1\u0090\u00f7\b\u0088\n3\u00e6\u00fc$\u00e8f\b\u00f2\u0011\u0002\u0096\u00cb\u00f5\u00f5\u00ef".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$316.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                OFF = new Rusherhack$316();
                CHAT = new Rusherhack$316();
                HUD = new Rusherhack$316();
                field380 = Rusherhack$316.string120();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private Rusherhack$316() {
        int n2 = n;
        Rusherhack$316 enum_FF29F7 = this;
    }

    public static Rusherhack$316 valueOf(String string) {
        long l = a ^ 0x225FD8D67C43L;
        return (Rusherhack$316)((Object)Rusherhack$316.a("\u00e0", Rusherhack$316.class, (Object)string, (long)2196892193849904513L, (long)l));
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
            case 0 -> 37;
            case 1 -> 17;
            case 2 -> 3;
            case 3 -> 49;
            case 4 -> 48;
            case 5 -> 1;
            case 6 -> 33;
            case 7 -> 56;
            case 8 -> 24;
            case 9 -> 19;
            case 10 -> 10;
            case 11 -> 20;
            case 12 -> 62;
            case 13 -> 0;
            case 14 -> 55;
            case 15 -> 21;
            case 16 -> 22;
            case 17 -> 63;
            case 18 -> 52;
            case 19 -> 41;
            case 20 -> 36;
            case 21 -> 50;
            case 22 -> 32;
            case 23 -> 9;
            case 24 -> 26;
            case 25 -> 18;
            case 26 -> 61;
            case 27 -> 5;
            case 28 -> 25;
            case 29 -> 4;
            case 30 -> 6;
            case 31 -> 8;
            case 32 -> 13;
            case 33 -> 35;
            case 34 -> 14;
            case 35 -> 34;
            case 36 -> 43;
            case 37 -> 29;
            case 38 -> 42;
            case 39 -> 16;
            case 40 -> 40;
            case 41 -> 59;
            case 42 -> 44;
            case 43 -> 46;
            case 44 -> 23;
            case 45 -> 2;
            case 46 -> 15;
            case 47 -> 28;
            case 48 -> 38;
            case 49 -> 31;
            case 50 -> 12;
            case 51 -> 7;
            case 52 -> 39;
            case 53 -> 57;
            case 54 -> 11;
            case 55 -> 45;
            case 56 -> 47;
            case 57 -> 27;
            case 58 -> 51;
            case 59 -> 58;
            case 60 -> 60;
            case 61 -> 53;
            case 62 -> 30;
            default -> 54;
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
        Rusherhack$316.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u0006L\u0016j\u001e*\u001aV\u00146\u0004>\nU_'\u00006\fP\u0005j\u00052\u0019R_\u0410";
        objectArray[1] = "\bqN\u0013[R!HR\tY\u000e;\\B\n\u0012\u001f?TD\u000fHR:PQ\r\u0012\u0428h";
        objectArray[2] = "\t<qZ1e\u00023`\u0015Zg\u00160";
        objectArray[3] = "\u007f|?W\u001f#ts.\u0018r#tn:";
        objectArray[4] = "}\u0003F\u0005#\u0003v\fWJ^\u001be\u000b^\u0003";
        objectArray[5] = "P\u001cm6\"6y%q, jc1a/k{g9g*16b=r(k\u044c0";
        objectArray[6] = "\u000f9r\u0011vZ\u0013#pMlN\u0003 ;\\k]\u0005e{PpF\u0006\"v^pF\u000f%;K}_\u0005e[PpF\u0006\"v^pF\u000f%";
        objectArray[7] = "p)h\u001b\u001aTl3jG\u0000@|0!V\u0004Hz5{\u001b\tQvuzA\u0001Mlu`W\u0002D|/|\u001b;Bm4cY\n@m";
        objectArray[8] = "}Z2U\u001bxvU#\u001azv}^'@";
        objectArray[9] = "6Qa1~Ab\n#_\u03a4y7Pb5qD2\u0004<8";
        objectArray[10] = "M\fu\u000e|\u0001O\u001c}J\u0012\u0004\u001d\u00168\u0018U\u0014tHxL+\u001e\u0011\u001b4\u000f(zN\u0003;\u0016q\u0004\bB)\u001f\u0012C\nB>\u001biA\u001aJzu";
        objectArray[11] = "S)\u000etSY\fyN{o\u0005o,Nl\fJ\u0011j\u000f~\u0005)UgAq\fW\u0013&Sxo";
        objectArray[12] = "R#rwGJ\u0006x0\u0019`2&GO$\u0013O\u0001wwpH\r";
        objectArray[13] = "I\u001eP\br?\u001dE\u0012fYI:&P^#i\u0018\u001e\u0004\u0005a";
        objectArray[14] = "-9NK>Dyb\f%\u042f|,8MO1A)l\u0013BR";
        objectArray[15] = "3*\u000fp3xgqM\u001e\u001f\u001dB\u0012\u000f&b.b*[} ";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "eVTD\u0007Mb\u0003N@nQX\u0002ZS\r\u001e&D\u001bA\u0004}bIUN\r\u0003$\bGGn";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$316.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$316.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$316.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$316.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$316.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$316.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$316.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$316.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$316.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$316.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$316.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$316.b(585781071403797L, 0L);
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
        Method method = Rusherhack$316.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$316.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$316.a(l, l2);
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
                clazz3 = Rusherhack$316.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$316.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$316.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$316.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$316.b(585781071403797L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$316.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$316.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$316.b(585781071403797L, 0L);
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
            if (c == 'E' || c == '\u00f3' || c == 'a' || c == '\u00ff') {
                field = Rusherhack$316.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'E' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'a' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$316.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$316.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$316" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$316.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

