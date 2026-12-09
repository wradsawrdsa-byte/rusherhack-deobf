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

public final class Rusherhack$291
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$291 SURVIVAL;
    private static final /* synthetic */ Rusherhack$291[] method9;
    public static final /* enum */ Rusherhack$291 CREATIVE;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$291() {
        int n2 = n;
        Rusherhack$291 enum_DA548A = this;
    }

    public static Rusherhack$291 valueOf(String string) {
        long l = a ^ 0x46D3C40E3FCEL;
        return (Rusherhack$291)((Object)Rusherhack$291.a("\u00cf", Rusherhack$291.class, (Object)string, (long)4088875544874589344L, (long)l));
    }

    private static /* synthetic */ Rusherhack$291[] field297() {
        long l = a ^ 0x17095DD003AFL;
        Rusherhack$291[] enum_DA548AArray = new Rusherhack$291[2];
        enum_DA548AArray[3 >> 2] = SURVIVAL;
        enum_DA548AArray[4 ^ 5] = CREATIVE;
        return enum_DA548AArray;
    }

    public static Rusherhack$291[] values() {
        long l = a ^ 0x333176DDB245L;
        return (Rusherhack$291[])method9.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-5404350356033413670L, -1731931617914431770L, MethodHandles.lookup().lookupClass()).a(208092359379424L);
        long l = a ^ 0x449B51FF9A46L;
        b = new Object[16];
        c = new String[16];
        Rusherhack$291.a();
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
        String string = "\u00bc\u0007(\u00f3\u00c3id\u00cf\u00f9ZI\u0001\u00df0\u00e3;\u0010\u0094\u007f\u00f7\u0094\u00e8\u00f7\u00b6\u00c7w$N\u000f\u0017\u0083\u00ee\u00ad";
        int n2 = "\u00bc\u0007(\u00f3\u00c3id\u00cf\u00f9ZI\u0001\u00df0\u00e3;\u0010\u0094\u007f\u00f7\u0094\u00e8\u00f7\u00b6\u00c7w$N\u000f\u0017\u0083\u00ee\u00ad".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$291.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                SURVIVAL = new Rusherhack$291();
                CREATIVE = new Rusherhack$291();
                method9 = Rusherhack$291.field297();
                break;
            }
            n3 = string.charAt(n4);
        }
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
            case 0 -> 33;
            case 1 -> 32;
            case 2 -> 57;
            case 3 -> 58;
            case 4 -> 43;
            case 5 -> 63;
            case 6 -> 56;
            case 7 -> 55;
            case 8 -> 46;
            case 9 -> 26;
            case 10 -> 34;
            case 11 -> 25;
            case 12 -> 3;
            case 13 -> 11;
            case 14 -> 12;
            case 15 -> 20;
            case 16 -> 9;
            case 17 -> 40;
            case 18 -> 31;
            case 19 -> 35;
            case 20 -> 21;
            case 21 -> 44;
            case 22 -> 22;
            case 23 -> 14;
            case 24 -> 10;
            case 25 -> 42;
            case 26 -> 4;
            case 27 -> 19;
            case 28 -> 39;
            case 29 -> 59;
            case 30 -> 15;
            case 31 -> 6;
            case 32 -> 38;
            case 33 -> 45;
            case 34 -> 49;
            case 35 -> 61;
            case 36 -> 23;
            case 37 -> 36;
            case 38 -> 24;
            case 39 -> 53;
            case 40 -> 18;
            case 41 -> 27;
            case 42 -> 60;
            case 43 -> 8;
            case 44 -> 48;
            case 45 -> 5;
            case 46 -> 62;
            case 47 -> 2;
            case 48 -> 29;
            case 49 -> 17;
            case 50 -> 1;
            case 51 -> 16;
            case 52 -> 50;
            case 53 -> 28;
            case 54 -> 41;
            case 55 -> 7;
            case 56 -> 51;
            case 57 -> 47;
            case 58 -> 37;
            case 59 -> 0;
            case 60 -> 13;
            case 61 -> 54;
            case 62 -> 52;
            default -> 30;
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
        Rusherhack$291.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "R\u0016(\n6qN\f*V,e^\u000faG(mX\n;\n-iM\ba\u0394";
        objectArray[1] = "pR\u0002rfC{]\u0013=\rAo^";
        objectArray[2] = "\rEE\u001c'\r\u0006JTSJ\r\u0006W@";
        objectArray[3] = "/21hmY$= '\u0010A7:)n";
        objectArray[4] = ",Um+Y-\u0005lq1[q\u001fxa2\u0010`\u001bpg7J-\u001etr5\u0010\u03b3L";
        objectArray[5] = "Ih=K\u001f&Ur?\u0017\u00052Eqt\u0006\u0002!C44\n\u0019:@s9\u0004\u0019:Itt\u0011\u0014#C4\u0014\n\u0019:@s9\u0004\u0019:It";
        objectArray[6] = ",AMg\n~0[O;\u0010j X\u0004*\u0017y&\u001d_=\u0011g0\u001d~ \u0015n1";
        objectArray[7] = ";7\u0003\u0004Im\u0012\u000e\u001f\u001eK1\b\u001a\u000f\u001d\u0000 \f\u0012\t\u0018Zm\t\u0016\u001c\u001a\u0000\u03f3[";
        objectArray[8] = "Q$\nYe>Z+\u001b\u0016\u00040Q \u001fL";
        objectArray[9] = "\\\u007fWk\u0014a\u0004|\u001fS\u0253\u0006[uAhG?\u0018\"Uo%";
        objectArray[10] = "]hl\fV%\u0005k$4<\u001f=Q]j.\u0006g5{D_s\u0000mx\f";
        objectArray[11] = "ZlU\"$\\_o\u0003Xb\tC}T\u001fr`\u001ex\u00044n\u0010_|]9\u001cZM|W(\u007f\tD{IXa\fKz\u0001dd\u000f\u001d\u0000";
        objectArray[12] = "\u001di\u001aK)\u001a\u001cwYIOV&(AQ!\nE{HV?z\u001cxWC?\u0019OqP]O";
        objectArray[13] = ")\u000bs\u001c\u001f%q\b;$e\u0018^%_ep\u000f\u0013VdT\u0016st\u000eg\u001c";
        objectArray[14] = "w\u0002\u0005ZR\u0018/\u0001Mb\u017b\u007fp\b\u0013Y\u0001F3_\u0007^";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "(\u00016\u001b2j.\u001bh\u0002O&\u0014Ze\u0001!zw\tl\u0006?\n.\ns\u0013?i}\u0003t\rO";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$291.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$291.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$291.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$291.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$291.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$291.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$291.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$291.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$291.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$291.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$291.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$291.b(626983907175390L, 0L);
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
        Method method = Rusherhack$291.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$291.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$291.a(l, l2);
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
                clazz3 = Rusherhack$291.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$291.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$291.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$291.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$291.b(626983907175390L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$291.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$291.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$291.b(626983907175390L, 0L);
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
            if (c == '\u00a3' || c == 'T' || c == 'w' || c == 'N') {
                field = Rusherhack$291.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a3' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'w' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$291.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cf' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$291.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$291" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$291.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

