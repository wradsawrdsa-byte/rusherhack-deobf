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

public final class Rusherhack$214
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$214 ALL;
    public static final /* enum */ Rusherhack$214 BLACKLIST;
    private static final /* synthetic */ Rusherhack$214[] field284;
    public static final /* enum */ Rusherhack$214 WHITELIST;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private static /* synthetic */ Rusherhack$214[] b() {
        long l = a ^ 0x3C713983CB42L;
        Rusherhack$214[] enum_68C769Array = new Rusherhack$214[3];
        enum_68C769Array[2 & 5] = ALL;
        enum_68C769Array[3 & 5] = WHITELIST;
        enum_68C769Array[2] = BLACKLIST;
        return enum_68C769Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(6542401887626205304L, -1570797210663088138L, MethodHandles.lookup().lookupClass()).a(247269747691861L);
        long l = a ^ 0x1A0424DF9F4L;
        b = new Object[17];
        c = new String[17];
        Rusherhack$214.a();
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
        String string = "i,\u00e9\u001a\u00ca/\u0096(\u00b1\u00fd\u0001\u00f4J\u0015\u00ec~\u0010/\u0080\u00fd\u00dabRD\u00be\u00c3`\u00dc\u00b8\u00c4\u0085\u0092]\b@\u00ee9\u001f\u00a5$\u00e7\u008e";
        int n2 = "i,\u00e9\u001a\u00ca/\u0096(\u00b1\u00fd\u0001\u00f4J\u0015\u00ec~\u0010/\u0080\u00fd\u00dabRD\u00be\u00c3`\u00dc\u00b8\u00c4\u0085\u0092]\b@\u00ee9\u001f\u00a5$\u00e7\u008e".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$214.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                ALL = new Rusherhack$214();
                WHITELIST = new Rusherhack$214();
                BLACKLIST = new Rusherhack$214();
                field284 = Rusherhack$214.b();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$214[] values() {
        long l = a ^ 0x3D3A63EBDFAAL;
        return (Rusherhack$214[])field284.clone();
    }

    public static Rusherhack$214 valueOf(String string) {
        long l = a ^ 0x5D76BFE94886L;
        return (Rusherhack$214)((Object)Rusherhack$214.a("C", Rusherhack$214.class, (Object)string, (long)7796969646718561389L, (long)l));
    }

    private Rusherhack$214() {
        int n2 = n;
        Rusherhack$214 enum_68C769 = this;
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
            case 0 -> 57;
            case 1 -> 27;
            case 2 -> 44;
            case 3 -> 16;
            case 4 -> 59;
            case 5 -> 23;
            case 6 -> 2;
            case 7 -> 33;
            case 8 -> 45;
            case 9 -> 41;
            case 10 -> 56;
            case 11 -> 20;
            case 12 -> 39;
            case 13 -> 4;
            case 14 -> 54;
            case 15 -> 42;
            case 16 -> 58;
            case 17 -> 30;
            case 18 -> 47;
            case 19 -> 31;
            case 20 -> 62;
            case 21 -> 35;
            case 22 -> 25;
            case 23 -> 10;
            case 24 -> 29;
            case 25 -> 26;
            case 26 -> 7;
            case 27 -> 36;
            case 28 -> 51;
            case 29 -> 3;
            case 30 -> 22;
            case 31 -> 55;
            case 32 -> 53;
            case 33 -> 1;
            case 34 -> 43;
            case 35 -> 11;
            case 36 -> 19;
            case 37 -> 14;
            case 38 -> 12;
            case 39 -> 63;
            case 40 -> 8;
            case 41 -> 5;
            case 42 -> 9;
            case 43 -> 61;
            case 44 -> 28;
            case 45 -> 46;
            case 46 -> 18;
            case 47 -> 6;
            case 48 -> 32;
            case 49 -> 48;
            case 50 -> 38;
            case 51 -> 24;
            case 52 -> 50;
            case 53 -> 40;
            case 54 -> 34;
            case 55 -> 0;
            case 56 -> 52;
            case 57 -> 49;
            case 58 -> 37;
            case 59 -> 17;
            case 60 -> 15;
            case 61 -> 13;
            case 62 -> 60;
            default -> 21;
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
        Rusherhack$214.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = ".\u0005q\u000fju%\n`@\u0001w1\t";
        objectArray[1] = "S\u001a','!X\u00156cJ!X\b\"";
        objectArray[2] = "bcmp\"[il|?_Czkuv";
        objectArray[3] = "kN#)#~wT!u9jgWjd=baR0)8ftPj\u00d7";
        objectArray[4] = "\u001f2<\u0003f 6\u000b \u0019d|,\u001f0\u001a/m(\u00176\u001fu -\u0013#\u001d/\u00de\u007f";
        objectArray[5] = "',U\u0006\u0002\u0014\u000e\u0015I\u001c\u0000H\u0014\u0001Y\u001fKY\u0010\t_\u001a\u0011\u0014\u0015\rJ\u0018K\u00eaG";
        objectArray[6] = ";\u0017\u0010E\u001a\u000b'\r\u0012\u0019\u0000\u001f7\u000eY\b\u0004\u00171\u000b\u0003E\t\u000e=K\u0002\u001f\u0001\u0012'K>\u0005\u0018\u000b '\u0002\u0002\u0004\u001a1\u0017";
        objectArray[7] = "Nu:V*\u001bRo8\n0\u000fBls\u001b7\u001cD)(\f1\u0002R)\u0010\u0019,\u0006ts4\u0014+";
        objectArray[8] = "SjqPX?Xe`\u001f91SndE";
        objectArray[9] = "c\u001a~v\u0012%$\u000f.-`\u023aYL|2]di\u0010|0Y";
        objectArray[10] = "\"g\u000fq\u001b<er_*i&\u00181\r5T}(m\r7PL";
        objectArray[11] = "jObC\u0012\u0015-Z2\u0018`/\u0014l\u0017=$$\u000by\\D\n[mW,\u0003\u001f\u000b6";
        objectArray[12] = "\u0003 >6}JD5nm\u000fs}\u000e\u00001e\u0004\u00048pvpT_";
        objectArray[13] = "OX+W\t \u0011X{%\u001c%O\u0018'b\fLV\u001dr@\u000f<NX-%[4LX0G\u00063@[JA_-Y\u000e&\u001f_}+";
        objectArray[14] = "\u0018UfMZ/\u0018\\!\u001a8=$\u0017gM\u0005kFJ`A\u0006\u0011\u001dVx\u0017Bs@Qt\u00148";
        objectArray[15] = "pSf%8f7F6~JI\nx\u0004U\u000eW\u0011eX\" (wK(e5x,";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "E\")j'j\u0019/ k[-yj5gf{\u001b72ke\u0001@+*=!c\u001d,&>[";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$214.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$214.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$214.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$214.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$214.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$214.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$214.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$214.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$214.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$214.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$214.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$214.b(578659650913123L, 0L);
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
        Method method = Rusherhack$214.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$214.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$214.a(l, l2);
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
                clazz3 = Rusherhack$214.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$214.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$214.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$214.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$214.b(578659650913123L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$214.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$214.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$214.b(578659650913123L, 0L);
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
            if (c == '\u00c5' || c == 'm' || c == 'c' || c == '\u00ec') {
                field = Rusherhack$214.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'm' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'c' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$214.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ce' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'C' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$214.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$214" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$214.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

