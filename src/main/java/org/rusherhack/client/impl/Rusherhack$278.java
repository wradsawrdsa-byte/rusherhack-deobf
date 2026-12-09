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

public final class Rusherhack$278
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$278 VANILLA;
    public static final /* enum */ Rusherhack$278 SEQUENTIAL;
    private static final /* synthetic */ Rusherhack$278[] field165;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(4476191106713429341L, -3110615537089053693L, MethodHandles.lookup().lookupClass()).a(206974382588033L);
        long l = a ^ 0x603D4337DE0FL;
        b = new Object[16];
        c = new String[16];
        Rusherhack$278.a();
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
        String string = ":z\u00c9\u0093\bE\u00a5\u00d5\u0010]\"@e\u00b9\u00e4\u0092#,\u0002\u00b1\u00eck0:h";
        int n2 = ":z\u00c9\u0093\bE\u00a5\u00d5\u0010]\"@e\u00b9\u00e4\u0092#,\u0002\u00b1\u00eck0:h".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$278.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                VANILLA = new Rusherhack$278();
                SEQUENTIAL = new Rusherhack$278();
                field165 = Rusherhack$278.field22();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ Rusherhack$278[] field22() {
        long l = a ^ 0x58A9AAE6782EL;
        Rusherhack$278[] enum_CC051FArray = new Rusherhack$278[2];
        enum_CC051FArray[5 >> 3] = VANILLA;
        enum_CC051FArray[5 >> 2] = SEQUENTIAL;
        return enum_CC051FArray;
    }

    public static Rusherhack$278[] values() {
        long l = a ^ 0x57124160D09L;
        return (Rusherhack$278[])field165.clone();
    }

    public static Rusherhack$278 valueOf(String string) {
        long l = a ^ 0x721EF7CCBEEL;
        return (Rusherhack$278)((Object)Rusherhack$278.a("T", Rusherhack$278.class, (Object)string, (long)5091464390874796291L, (long)l));
    }

    private Rusherhack$278() {
        int n2 = n;
        Rusherhack$278 enum_CC051F = this;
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
            case 0 -> 11;
            case 1 -> 28;
            case 2 -> 61;
            case 3 -> 36;
            case 4 -> 33;
            case 5 -> 17;
            case 6 -> 23;
            case 7 -> 52;
            case 8 -> 26;
            case 9 -> 4;
            case 10 -> 58;
            case 11 -> 13;
            case 12 -> 21;
            case 13 -> 49;
            case 14 -> 15;
            case 15 -> 32;
            case 16 -> 55;
            case 17 -> 62;
            case 18 -> 20;
            case 19 -> 5;
            case 20 -> 43;
            case 21 -> 38;
            case 22 -> 22;
            case 23 -> 57;
            case 24 -> 46;
            case 25 -> 30;
            case 26 -> 44;
            case 27 -> 37;
            case 28 -> 34;
            case 29 -> 27;
            case 30 -> 63;
            case 31 -> 54;
            case 32 -> 41;
            case 33 -> 51;
            case 34 -> 1;
            case 35 -> 29;
            case 36 -> 56;
            case 37 -> 24;
            case 38 -> 12;
            case 39 -> 39;
            case 40 -> 16;
            case 41 -> 7;
            case 42 -> 19;
            case 43 -> 10;
            case 44 -> 35;
            case 45 -> 42;
            case 46 -> 25;
            case 47 -> 50;
            case 48 -> 3;
            case 49 -> 6;
            case 50 -> 45;
            case 51 -> 40;
            case 52 -> 18;
            case 53 -> 2;
            case 54 -> 59;
            case 55 -> 14;
            case 56 -> 47;
            case 57 -> 31;
            case 58 -> 60;
            case 59 -> 9;
            case 60 -> 8;
            case 61 -> 53;
            case 62 -> 0;
            default -> 48;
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
        Rusherhack$278.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "l@\u007f<&RgOnsMPsL";
        objectArray[1] = "vfz0z;}ik\u007f\u0017;}t\u007f";
        objectArray[2] = "\u0001r\u0003\u0019\u0015\u0003\n}\u0012Vh\u001b\u0019z\u001b\u001f";
        objectArray[3] = "\u0007\u0014\u00014Sy\u001b\u000e\u0003hIm\u000b\rHyMe\r\b\u00124Ha\u0018\nH\u0423";
        objectArray[4] = "$t:O 6\rM&U\"j\u0017Y6Vi{\u0013Q0S36\u0016U%Qi\u0421D";
        objectArray[5] = "yG`L\u0003[P~|V\u0001\u0007JjlUJ\u0016NbjP\u0010[Kf\u007fRJ\u044c\u0019";
        objectArray[6] = "\u007fh\t4'\u0015cr\u000bh=\u0001sq@y9\tut\u001a44\u0010y4\u001bn<\fc4't%\u0015dX\u001bs9\u0004uh";
        objectArray[7] = "\u0012/C\u000bw)\u000e5AWm=\u001e6\nFj.\u0018sQQl0\u000esr@w/\u00142J";
        objectArray[8] = "@\u000e\u0015mC)K\u0001\u0004\"\"'@\n\u0000x";
        objectArray[9] = "*]\u0000Y\u001fVo@I\r/\u00ac\u0010\u0019M\u0003N\t{\u001d\u001c[Qg";
        objectArray[10] = "?+\rwB\u0010z6D#rzH\n ^4}D\u001a9\u0013HYu7M\"\rD<c";
        objectArray[11] = "o_xp@NeK\u007f\r[FdNqJK/9\tvi\u001e\u0011\u007fZb<%\u0016|Y iD]1Vq\rJCdNyl@Wc3";
        objectArray[12] = "\ta%4.zL|l`\u001e\u0015z_\u0014\u0014Z\u00023#- z{\u0002f0i.";
        objectArray[13] = "n$C\u000fIQ+yX]7\u0017R\u007fMY\u000b_34\u0000VZ;k:[\u000fSZ wT^7";
        objectArray[14] = "J\r\u0002E!A\u000f\u0010K\u0011\u0011\u01d8pIO\u001fp\u001e\u001bM\u001eGo";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\u0011ED\u0015%kNWI\u0011Y&-\r\b\u001fenLFE\u00104\n\u0014H\u001eI=k_\u0005\u0011\u0018Y";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$278.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$278.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$278.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$278.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$278.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$278.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$278.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$278.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$278.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$278.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$278.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$278.b(583123423938406L, 0L);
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
        Method method = Rusherhack$278.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$278.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$278.a(l, l2);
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
                clazz3 = Rusherhack$278.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$278.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$278.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$278.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$278.b(583123423938406L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$278.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$278.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$278.b(583123423938406L, 0L);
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
            if (c == '\u00c7' || c == 'R' || c == '\u00ba' || c == '$') {
                field = Rusherhack$278.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c7' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'R' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ba' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$278.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00b5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'T' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$278.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$278" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$278.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

