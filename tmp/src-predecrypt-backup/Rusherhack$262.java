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

public final class Rusherhack$262
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$262[] field37;
    public static final /* enum */ Rusherhack$262 WHOLE;
    public static final /* enum */ Rusherhack$262 PERCENTAGE;
    public static final /* enum */ Rusherhack$262 OFF;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$262[] values() {
        long l = a ^ 0x47BE56D6DE0CL;
        return (Rusherhack$262[])field37.clone();
    }

    public static Rusherhack$262 valueOf(String string) {
        long l = a ^ 0x7B6D57565EC5L;
        return (Rusherhack$262)((Object)Rusherhack$262.a("\u00d9", Rusherhack$262.class, (Object)string, (long)-2593678697453084268L, (long)l));
    }

    private Rusherhack$262() {
        int n2 = n;
        Rusherhack$262 enum_B25411 = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-3082984664663190336L, -3173924315606814541L, MethodHandles.lookup().lookupClass()).a(113328175637320L);
        long l = a ^ 0x12A0F06824DEL;
        b = new Object[17];
        c = new String[17];
        Rusherhack$262.a();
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
        String string = "\u00b4\u00b6\u0080\u0098j'gU\u0010\u00a8\u00b0\u00f7x\u00d0\u0092Y\u001fiO\u00aa\u00e6\u0082\u00c1\u008e\u00e0\b\u0012^\b\u00eaO\u00ce\u00cb\u0006";
        int n2 = "\u00b4\u00b6\u0080\u0098j'gU\u0010\u00a8\u00b0\u00f7x\u00d0\u0092Y\u001fiO\u00aa\u00e6\u0082\u00c1\u008e\u00e0\b\u0012^\b\u00eaO\u00ce\u00cb\u0006".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$262.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                OFF = new Rusherhack$262();
                PERCENTAGE = new Rusherhack$262();
                WHOLE = new Rusherhack$262();
                field37 = Rusherhack$262.invoke15();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ Rusherhack$262[] invoke15() {
        long l = a ^ 0x6444BDA1BBA3L;
        Rusherhack$262[] enum_B25411Array = new Rusherhack$262[3];
        enum_B25411Array[3 & 4] = OFF;
        enum_B25411Array[2 ^ 3] = PERCENTAGE;
        enum_B25411Array[2] = WHOLE;
        return enum_B25411Array;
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
            case 0 -> 1;
            case 1 -> 14;
            case 2 -> 45;
            case 3 -> 18;
            case 4 -> 42;
            case 5 -> 20;
            case 6 -> 2;
            case 7 -> 28;
            case 8 -> 57;
            case 9 -> 22;
            case 10 -> 27;
            case 11 -> 39;
            case 12 -> 61;
            case 13 -> 50;
            case 14 -> 54;
            case 15 -> 40;
            case 16 -> 56;
            case 17 -> 21;
            case 18 -> 37;
            case 19 -> 4;
            case 20 -> 9;
            case 21 -> 0;
            case 22 -> 24;
            case 23 -> 25;
            case 24 -> 13;
            case 25 -> 48;
            case 26 -> 3;
            case 27 -> 49;
            case 28 -> 53;
            case 29 -> 31;
            case 30 -> 34;
            case 31 -> 29;
            case 32 -> 17;
            case 33 -> 11;
            case 34 -> 26;
            case 35 -> 30;
            case 36 -> 46;
            case 37 -> 19;
            case 38 -> 43;
            case 39 -> 51;
            case 40 -> 6;
            case 41 -> 15;
            case 42 -> 23;
            case 43 -> 35;
            case 44 -> 16;
            case 45 -> 41;
            case 46 -> 63;
            case 47 -> 36;
            case 48 -> 7;
            case 49 -> 52;
            case 50 -> 8;
            case 51 -> 5;
            case 52 -> 47;
            case 53 -> 12;
            case 54 -> 38;
            case 55 -> 32;
            case 56 -> 62;
            case 57 -> 44;
            case 58 -> 33;
            case 59 -> 60;
            case 60 -> 10;
            case 61 -> 55;
            case 62 -> 58;
            default -> 59;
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
        Rusherhack$262.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "nzwM\u000f\u0015r`u\u0011\u0015\u0001bc>\u0000\u0011\tdfdM\u0014\rqd>\u0245";
        objectArray[1] = "\tm\f\u0013\nQ T\u0010\t\b\r:@\u0000\nC\u001c>H\u0006\u000f\u0019Q;L\u0013\rC\u0259i";
        objectArray[2] = ":i\u0001\u0003`{\u0013P\u001d\u0019b'\tD\r\u001a)6\rL\u000b\u001fs{\bH\u001e\u001d)\u0273Z";
        objectArray[3] = "gnK\u0016\bM{tIJ\u0012Ykw\u0002[\u0016QmrX\u0016\u001bHa2YL\u0013T{2CZ\u0010]kh_\u0016*TieIJ7]{oM_\u001f";
        objectArray[4] = "TV.Mr\u0011_Y?\u0002\u000f\tL^6K";
        objectArray[5] = "Zb~ioGFx|5uSV{7$r@P>l3t^F>J3o[[wL3t^F";
        objectArray[6] = "]Pp\\;\\V_a\u0013P^B\\";
        objectArray[7] = "\u0011M#\u0001\u0010V\u001aB2N}V\u001a_&";
        objectArray[8] = "\u0013M\r2\rq\u0018B\u001c}l\u007f\u0013I\u0018'";
        objectArray[9] = "\u0006@j1]\u0000\u0017ImVh\u007f/tBVYO\rWeiHF\n";
        objectArray[10] = "0\u001f\"\u0014\u0013!!\u0016%s\u00aa\u001edV,C\u0015s.\u0006\"J";
        objectArray[11] = "CO\u0006_0R\u0003H\u0006OY\u0006x\u0011Q[(@DDMY'*CFPG3\u0016\u0016ZRHY";
        objectArray[12] = "\u000e\rhv\u001fz\\Zsjqb[Xof6r2\u0001-pMn\u000eBun\u000e\u001c\tP\u007fz\u001b \\L}uq \u0003Foe\u0017rT]s\u000b";
        objectArray[13] = "j8rhmt{1u\u000f\u0116K>q|?k&t!r6\u0007";
        objectArray[14] = "\u0012\u001dCiA0\u0003\u0014D\u000esB&&kHwF3 &`[j\u001b\u0007\u0019qRm";
        objectArray[15] = "\u0005!\u0017Yq+\u0014(\u0010>\\Z%Q\u001cN~s\u0001n\rGy";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "\fbC\u0014yH[6\u0013\u001a\u0002\\6g\u0012\u0010s\u001a\n2\u000e\u0012|p\r0\u0013\fhLX,\u0011\u0003\u0002";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$262.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$262.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$262.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$262.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$262.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$262.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$262.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$262.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$262.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$262.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$262.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$262.b(607636720164664L, 0L);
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
        Method method = Rusherhack$262.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$262.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$262.a(l, l2);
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
                clazz3 = Rusherhack$262.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$262.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$262.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$262.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$262.b(607636720164664L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$262.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$262.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$262.b(607636720164664L, 0L);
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
            if (c == 'b' || c == '\u00cd' || c == '\u00aa' || c == 'l') {
                field = Rusherhack$262.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'b' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cd' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00aa' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$262.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ed' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$262.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$262" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$262.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

