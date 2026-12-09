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

public final class Rusherhack$240
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$240[] field568;
    public static final /* enum */ Rusherhack$240 BLACKLIST;
    public static final /* enum */ Rusherhack$240 ALL;
    public static final /* enum */ Rusherhack$240 WHITELIST;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$240[] values() {
        long l = a ^ 0x580BE4399B1L;
        return (Rusherhack$240[])field568.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(6689268251135238170L, -8544172296215640493L, MethodHandles.lookup().lookupClass()).a(198832265915943L);
        long l = a ^ 0x712937D6B4A9L;
        b = new Object[17];
        c = new String[17];
        Rusherhack$240.a();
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
        String string = "Y\u009bQ\u00ea'{\u00ae\u0088\u0082SF\u00db?5z%\b\u00b6\u00c4\u0016\u00a2\u008d'\u00e2\u00df\u0010\u00e7?.c\u00beU\u00c3a\r\u0086nq\u00d5d\u00ef\t";
        int n2 = "Y\u009bQ\u00ea'{\u00ae\u0088\u0082SF\u00db?5z%\b\u00b6\u00c4\u0016\u00a2\u008d'\u00e2\u00df\u0010\u00e7?.c\u00beU\u00c3a\r\u0086nq\u00d5d\u00ef\t".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$240.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                ALL = new Rusherhack$240();
                BLACKLIST = new Rusherhack$240();
                WHITELIST = new Rusherhack$240();
                field568 = Rusherhack$240.field108();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$240 valueOf(String string) {
        long l = a ^ 0x1CEBC054562L;
        return (Rusherhack$240)((Object)Rusherhack$240.a("\u00dc", Rusherhack$240.class, (Object)string, (long)-1684196597752327305L, (long)l));
    }

    private Rusherhack$240() {
        int n2 = n;
        Rusherhack$240 enum_9ABEBC = this;
    }

    private static /* synthetic */ Rusherhack$240[] field108() {
        long l = a ^ 0x515627C53959L;
        Rusherhack$240[] enum_9ABEBCArray = new Rusherhack$240[3];
        enum_9ABEBCArray[2 & 5] = ALL;
        enum_9ABEBCArray[4 ^ 5] = BLACKLIST;
        enum_9ABEBCArray[2] = WHITELIST;
        return enum_9ABEBCArray;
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
            case 0 -> 48;
            case 1 -> 51;
            case 2 -> 53;
            case 3 -> 15;
            case 4 -> 10;
            case 5 -> 56;
            case 6 -> 6;
            case 7 -> 62;
            case 8 -> 40;
            case 9 -> 24;
            case 10 -> 36;
            case 11 -> 45;
            case 12 -> 22;
            case 13 -> 29;
            case 14 -> 35;
            case 15 -> 63;
            case 16 -> 47;
            case 17 -> 41;
            case 18 -> 55;
            case 19 -> 38;
            case 20 -> 32;
            case 21 -> 52;
            case 22 -> 57;
            case 23 -> 11;
            case 24 -> 20;
            case 25 -> 54;
            case 26 -> 3;
            case 27 -> 46;
            case 28 -> 18;
            case 29 -> 37;
            case 30 -> 17;
            case 31 -> 44;
            case 32 -> 4;
            case 33 -> 8;
            case 34 -> 33;
            case 35 -> 58;
            case 36 -> 14;
            case 37 -> 1;
            case 38 -> 9;
            case 39 -> 2;
            case 40 -> 16;
            case 41 -> 61;
            case 42 -> 7;
            case 43 -> 30;
            case 44 -> 26;
            case 45 -> 59;
            case 46 -> 19;
            case 47 -> 21;
            case 48 -> 39;
            case 49 -> 12;
            case 50 -> 43;
            case 51 -> 50;
            case 52 -> 0;
            case 53 -> 34;
            case 54 -> 42;
            case 55 -> 28;
            case 56 -> 31;
            case 57 -> 25;
            case 58 -> 23;
            case 59 -> 5;
            case 60 -> 49;
            case 61 -> 27;
            case 62 -> 60;
            default -> 13;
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
        Rusherhack$240.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "+l5\u0015Z:7v7I@.'u|XD&!p&\u0015A\"4r|\u01ef";
        objectArray[1] = "^\u007fEU\u0014eUpT\u001a\u007fgAs";
        objectArray[2] = "\u0016A&P@\u000f\u001dN7\u001f-\u000f\u001dS#";
        objectArray[3] = "~@\u0015\u0013\u0019IuO\u0004\\dQfH\r\u0015";
        objectArray[4] = "N\u00173 bBg./:`\u001e}:?9+\u000fy29<qB|6,>+\u01b8.";
        objectArray[5] = "\u0000|r4\u0019A\u001cfph\u0003U\fe;y\u0007]\n`a4\nD\u0006 `n\u0002X\u001c \\t\u001bA\u001bL`s\u0007P\n|";
        objectArray[6] = "QN\nXhNMT\b\u0004rZ]WC\u0015vR[R\u0019X{KW\u0012\u0018\u001f4LWR\t\u0019m\u0015iU\u0003\u0012uLhU\b\u0001RZPX\u0001\u0013hy_O\b";
        objectArray[7] = "BC4y\u000f\\kz(c\r\u0000qn8`F\u0011uf>e\u001c\\pb+gF\u01a6\"";
        objectArray[8] = ";\u0001_\r:q0\u000eNB[\u007f;\u0005J\u0018";
        objectArray[9] = "pih#\u0005*un(\u001c%\u0001V\\\u0011X.\u001eC\u0017=bUzux8e\u0015";
        objectArray[10] = "\bh\u0015y'2\roUF\u010d]Z{\u001063m\u0000z\u00128M";
        objectArray[11] = "\u0016/U\u001ciND(W\u0018TLFqA\t\u0013\\//\u0005\u0004:_OzP\u0001;2\u0015+E]6LVg]\u0003T\u000b\u0015|DY(Y\u0012~@d";
        objectArray[12] = "`2dW\nSe5$h\u0491<2!a\u0018\u001e\fh c\u0016";
        objectArray[13] = "K\u0000HkkVN\u0007\bT^ye\"?\u0010@bx~\u001d*;\u0006N\u0011\u0018-{";
        objectArray[14] = "V\u00157\u00017MS\u0012w>\u0014f}kb@g\u001dS\u0004gG'";
        objectArray[15] = "\u0004-t.p\u000f\u000f#wdIA?t op\u000fA7lw.m\u0005pg/+\u0013F<\u007fqI";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "U<\u0013\u0015@(\r5\f[+iimQ\u0013\u0012'\u0017.\u001d\u000bLESi\u0016SI;\u0010%\u000e\r+";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$240.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$240.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$240.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$240.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$240.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$240.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$240.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$240.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$240.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$240.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$240.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$240.b(579472543633836L, 0L);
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
        Method method = Rusherhack$240.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$240.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$240.a(l, l2);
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
                clazz3 = Rusherhack$240.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$240.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$240.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$240.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$240.b(579472543633836L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$240.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$240.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$240.b(579472543633836L, 0L);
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
            if (c == '\u00c4' || c == 'C' || c == '\u00a2' || c == '\u00aa') {
                field = Rusherhack$240.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c4' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'C' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$240.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$240.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$240" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$240.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

