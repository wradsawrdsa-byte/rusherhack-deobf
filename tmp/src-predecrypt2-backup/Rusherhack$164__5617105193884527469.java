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

public final class Rusherhack$164
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$164[] invoke119;
    public static final /* enum */ Rusherhack$164 RAINBOW;
    public static final /* enum */ Rusherhack$164 GRADIENT;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$164() {
        int n2 = n;
        Rusherhack$164 enum_01F42B = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-8344840648003811159L, 1161203613080219393L, MethodHandles.lookup().lookupClass()).a(257600999213633L);
        long l = a ^ 0x2A0A23184B22L;
        b = new Object[16];
        c = new String[16];
        Rusherhack$164.a();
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
        String string = "B9\u008a\u0018\u00b6\u00dc\u00e8\u00df\u0010H\u0088\u00e7V.\u00da\u00c3Z\"G9\u00db*\u0011\u00f1|";
        int n2 = "B9\u008a\u0018\u00b6\u00dc\u00e8\u00df\u0010H\u0088\u00e7V.\u00da\u00c3Z\"G9\u00db*\u0011\u00f1|".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$164.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                RAINBOW = new Rusherhack$164();
                GRADIENT = new Rusherhack$164();
                invoke119 = Rusherhack$164.string143();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$164 valueOf(String string) {
        long l = a ^ 0x15025CCF9834L;
        return (Rusherhack$164)((Object)Rusherhack$164.a("\u00da", Rusherhack$164.class, (Object)string, (long)6281659037907181238L, (long)l));
    }

    private static /* synthetic */ Rusherhack$164[] string143() {
        long l = a ^ 0x6ABE0EA83227L;
        Rusherhack$164[] enum_01F42BArray = new Rusherhack$164[2];
        enum_01F42BArray[3 >> 2] = RAINBOW;
        enum_01F42BArray[3 >> 1] = GRADIENT;
        return enum_01F42BArray;
    }

    public static Rusherhack$164[] values() {
        long l = a ^ 0x6707190D8BA8L;
        return (Rusherhack$164[])invoke119.clone();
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
            case 0 -> 20;
            case 1 -> 23;
            case 2 -> 19;
            case 3 -> 51;
            case 4 -> 41;
            case 5 -> 57;
            case 6 -> 12;
            case 7 -> 55;
            case 8 -> 36;
            case 9 -> 16;
            case 10 -> 45;
            case 11 -> 25;
            case 12 -> 52;
            case 13 -> 56;
            case 14 -> 61;
            case 15 -> 50;
            case 16 -> 6;
            case 17 -> 3;
            case 18 -> 38;
            case 19 -> 48;
            case 20 -> 5;
            case 21 -> 4;
            case 22 -> 59;
            case 23 -> 35;
            case 24 -> 62;
            case 25 -> 58;
            case 26 -> 9;
            case 27 -> 14;
            case 28 -> 22;
            case 29 -> 24;
            case 30 -> 46;
            case 31 -> 21;
            case 32 -> 34;
            case 33 -> 27;
            case 34 -> 26;
            case 35 -> 15;
            case 36 -> 44;
            case 37 -> 8;
            case 38 -> 54;
            case 39 -> 13;
            case 40 -> 2;
            case 41 -> 30;
            case 42 -> 47;
            case 43 -> 37;
            case 44 -> 63;
            case 45 -> 28;
            case 46 -> 0;
            case 47 -> 29;
            case 48 -> 42;
            case 49 -> 40;
            case 50 -> 43;
            case 51 -> 18;
            case 52 -> 11;
            case 53 -> 17;
            case 54 -> 49;
            case 55 -> 53;
            case 56 -> 39;
            case 57 -> 1;
            case 58 -> 7;
            case 59 -> 10;
            case 60 -> 60;
            case 61 -> 32;
            case 62 -> 31;
            default -> 33;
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
        Rusherhack$164.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u0019w\u007f\u0014Av\u0005m}H[b\u0015n6Y_j\u0013kl\u0014Zn\u0006i6\u0146";
        objectArray[1] = "\u0017\u001e\u007fY4\u0001\u001c\u0011n\u0016I\u0019\u000f\u0016g_";
        objectArray[2] = "s\u0007\u000b\u007fE7o\u001d\t#_#\u007f\u001eB2[+y\u001b\u0018\u007f^/l\u0019B\u04e7";
        objectArray[3] = ".+B4Pi\u0007\u0012^.R5\u001d\u0006N-\u0019$\u0019\u000eH(Ci\u001c\n]*\u0019\u04f1N";
        objectArray[4] = "ZbBZ\u0005xFx@\u0006\u001flV{\u000b\u0017\u0018\u007fP>F\u001b\u001a`T~AZ\u0007\u007fZs@\u0007\u0004d[w\u000b7\u0018`XqK\u0010'\u007fZs@\u0007\u0004d[wv\u001d\u0019f";
        objectArray[5] = "\u00052\b\u0001\u0014m,\u000b\u0014\u001b\u001616\u001f\u0004\u0018] 2\u0017\u0002\u001d\u0007m7\u0013\u0017\u001f]\u04f5e";
        objectArray[6] = ".oRrn%%`C=\u0005'1c";
        objectArray[7] = "_\nl\u0003T\u0017T\u0005}L9\u0017T\u0018i";
        objectArray[8] = "\u000f,.\u001e`\u0007\u0004#?Q\u0001\t\u000f(;\u000b";
        objectArray[9] = "\r\f8\u0001n5XG*\\\u001c\u04a04G9\rfc\nMq\u0018\"";
        objectArray[10] = "9(|\u0003\u0004D>xsX\u007f\nl&j\t8\u001a\u0005\u007f)\u0018O\u00048=.\u000e\u001ct<yq\tCKd.*\u0016\u007fHo)p\u001fOO?&+d";
        objectArray[11] = "HL:\n,@D\u0015\u007f;\u017b$\u0013GgVn\u001bK\u0010<IR\u001d\u0011\u001al\u0007mEFAs;";
        objectArray[12] = "n_\u001a\f*I;\u0014\bQX\u0532W\u0014\u001b\u0000\"\u001fi\u001eS\u0015f%";
        objectArray[13] = " \u0003|Q$juHn\fVIC:Hp\u001b@Es=A.fk\u001fh\n<;";
        objectArray[14] = "\b\u0000$6e\u0011UP5d\tE3VqldU\f\u000e&7{i\nT,g5VR\u0003wx\t";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\n\u001eiI<\u0001_U{\u0014N7z/Wc\t23WaQ.\u001f_\u0002*Cs";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$164.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$164.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$164.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$164.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$164.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$164.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$164.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$164.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$164.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$164.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$164.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$164.b(571635684192898L, 0L);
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
        Method method = Rusherhack$164.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$164.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$164.a(l, l2);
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
                clazz3 = Rusherhack$164.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$164.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$164.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$164.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$164.b(571635684192898L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$164.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$164.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$164.b(571635684192898L, 0L);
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
            if (c == '\u00e6' || c == '\u00a3' || c == 't' || c == '\u00f8') {
                field = Rusherhack$164.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e6' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 't' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$164.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00da' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$164.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$164" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$164.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

