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

public final class Rusherhack$306
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$306[] field605;
    public static final /* enum */ Rusherhack$306 WHITELIST;
    public static final /* enum */ Rusherhack$306 ALL;
    public static final /* enum */ Rusherhack$306 BLACKLIST;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(8260051108861361286L, 7223242174291754893L, MethodHandles.lookup().lookupClass()).a(235513662988758L);
        long l = a ^ 0x55EFBD354621L;
        b = new Object[17];
        c = new String[17];
        Rusherhack$306.a();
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
        String string = "\u0093/\u00a8\u00c4\u0099K\r\u0086W\u0087\u00aa\u00fao$d\u00ee\b-yO}KeT\u0019\u0010#\u00c7riR\u00a5\u00e7\u00c5\u00f0@\u001d\u00e8\u008a\u00e9\u00e3\n";
        int n2 = "\u0093/\u00a8\u00c4\u0099K\r\u0086W\u0087\u00aa\u00fao$d\u00ee\b-yO}KeT\u0019\u0010#\u00c7riR\u00a5\u00e7\u00c5\u00f0@\u001d\u00e8\u008a\u00e9\u00e3\n".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$306.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                BLACKLIST = new Rusherhack$306();
                WHITELIST = new Rusherhack$306();
                ALL = new Rusherhack$306();
                field605 = Rusherhack$306.invoke20();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private Rusherhack$306() {
        int n2 = n;
        Rusherhack$306 enum_EE204D = this;
    }

    public static Rusherhack$306[] values() {
        long l = a ^ 0x29B7D90630DFL;
        return (Rusherhack$306[])field605.clone();
    }

    private static /* synthetic */ Rusherhack$306[] invoke20() {
        long l = a ^ 0xAA1B46328BEL;
        Rusherhack$306[] enum_EE204DArray = new Rusherhack$306[3];
        enum_EE204DArray[3 ^ 3] = BLACKLIST;
        enum_EE204DArray[3 >> 1] = WHITELIST;
        enum_EE204DArray[2] = ALL;
        return enum_EE204DArray;
    }

    public static Rusherhack$306 valueOf(String string) {
        long l = a ^ 0x476C0E374CBFL;
        return (Rusherhack$306)((Object)Rusherhack$306.a("A", Rusherhack$306.class, (Object)string, (long)-6041335532569736096L, (long)l));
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
            case 0 -> 39;
            case 1 -> 22;
            case 2 -> 59;
            case 3 -> 17;
            case 4 -> 14;
            case 5 -> 42;
            case 6 -> 52;
            case 7 -> 4;
            case 8 -> 58;
            case 9 -> 27;
            case 10 -> 6;
            case 11 -> 12;
            case 12 -> 62;
            case 13 -> 30;
            case 14 -> 53;
            case 15 -> 31;
            case 16 -> 20;
            case 17 -> 33;
            case 18 -> 19;
            case 19 -> 55;
            case 20 -> 21;
            case 21 -> 40;
            case 22 -> 45;
            case 23 -> 15;
            case 24 -> 49;
            case 25 -> 8;
            case 26 -> 2;
            case 27 -> 63;
            case 28 -> 7;
            case 29 -> 25;
            case 30 -> 60;
            case 31 -> 57;
            case 32 -> 10;
            case 33 -> 23;
            case 34 -> 48;
            case 35 -> 35;
            case 36 -> 43;
            case 37 -> 5;
            case 38 -> 16;
            case 39 -> 18;
            case 40 -> 51;
            case 41 -> 61;
            case 42 -> 9;
            case 43 -> 28;
            case 44 -> 38;
            case 45 -> 36;
            case 46 -> 41;
            case 47 -> 3;
            case 48 -> 13;
            case 49 -> 54;
            case 50 -> 11;
            case 51 -> 26;
            case 52 -> 56;
            case 53 -> 34;
            case 54 -> 44;
            case 55 -> 0;
            case 56 -> 50;
            case 57 -> 1;
            case 58 -> 32;
            case 59 -> 29;
            case 60 -> 46;
            case 61 -> 37;
            case 62 -> 24;
            default -> 47;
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
        Rusherhack$306.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u007f@&v\u0000PcZ$*\u001aDsYo;\u001eLu\\5v\u001bH`^o\u01c1";
        objectArray[1] = ":tZ|\u0013k\u0013MFf\u00117\tYVeZ&\rQP`\u0000k\bUEbZ\u01dcZ";
        objectArray[2] = "H\u0016WZ7TT\fU\u0006-@D\u000f\u001e\u0017*SBJS\u001b(LF\nTZ5SH\u0007U\u00076HI\u0003\u001e7*LJ\u0005^\u0010\u0015SH\u0007U\u00076HI\u0003c\u001d+J";
        objectArray[3] = "R*x d{Y%io\u0019cJ\"`&";
        objectArray[4] = "\b-$3c\u0011\u00147&oy\u0005\u00044m~~\u0016\u0002q6ix\b\u0014q\u0017t|\u0001\u0015";
        objectArray[5] = "\u001cllE5%5Up_7y/A`\\|h+IfY&%.Ms[|\u0192|";
        objectArray[6] = "):\u001e\u0002W'\"5\u000fM<%66";
        objectArray[7] = "Y\u001cw)H\\R\u0013ff%\\R\u000er";
        objectArray[8] = "\u0000/tV\u0018|\u000b e\u0019yr\u0000+aC";
        objectArray[9] = "?\u000f9_\u0013\u001ee\u0006\t\u0109wN=\u0011sMG\u001b1\u001f74";
        objectArray[10] = "\u0014Iu\n\bQN@E>,{/j\u0001 7fs@+Q\u0007^\u0018\u001a\"";
        objectArray[11] = "?~5\u0003ypg 7\b\u0000dj|:^Gt\u0003%*Sqqsw(M:\u001a9q)Rp$`r&U\u0000&ejwJj~;h|3";
        objectArray[12] = "\\D=\u0010C`\u0006M\r2cO;McKLoP\u0017j";
        objectArray[13] = "Gelb\u0000n\u001dl\\\u0541d>E{&pTkIub";
        objectArray[14] = "!zj=d\u0019{sZ\u001cD;\rW\u001e\u0017[.Fs4fk\u0016-)=";
        objectArray[15] = "k\u0017~F\r=)\u0016}W\u007f!R@wS\u001e}l\u0019t\\\u0019\rh\u0013p\\\u000f31\u0010\u007f[\u007f";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "GvAKdwBvZ\u001c\u00022}6Y\u001ccnCoZ\u0013d\u001eGe^\u0013r \u001efQ\u0014\u0002";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$306.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$306.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$306.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$306.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$306.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$306.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$306.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$306.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$306.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$306.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$306.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$306.b(585659686875194L, 0L);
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
        Method method = Rusherhack$306.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$306.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$306.a(l, l2);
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
                clazz3 = Rusherhack$306.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$306.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$306.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$306.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$306.b(585659686875194L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$306.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$306.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$306.b(585659686875194L, 0L);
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
            if (c == '\u00fa' || c == '\u00cf' || c == 'c' || c == 'i') {
                field = Rusherhack$306.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cf' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'c' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$306.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'l' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'A' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$306.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$306" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$306.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

