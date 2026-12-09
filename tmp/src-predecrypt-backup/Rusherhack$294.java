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

public final class Rusherhack$294
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$294 RANDOM;
    private static final /* synthetic */ Rusherhack$294[] field288;
    public static final /* enum */ Rusherhack$294 IN_ORDER;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$294 valueOf(String string) {
        long l = a ^ 0x74AF189D6A43L;
        return (Rusherhack$294)((Object)Rusherhack$294.a("\u00fd", Rusherhack$294.class, (Object)string, (long)-5602346071970099184L, (long)l));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-6272889035223664930L, 3979566392779791969L, MethodHandles.lookup().lookupClass()).a(157960195380483L);
        long l = a ^ 0x6A5AE6C95EB2L;
        b = new Object[16];
        c = new String[16];
        Rusherhack$294.a();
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
        String string = "mH\u00fc\u008f3\u00dd\u000b}Kk\u00e5T\u0005\u00e2\u0083*\b@\u00ff_\u0086\u0000\u00a3\u00fey";
        int n2 = "mH\u00fc\u008f3\u00dd\u000b}Kk\u00e5T\u0005\u00e2\u0083*\b@\u00ff_\u0086\u0000\u00a3\u00fey".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$294.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                IN_ORDER = new Rusherhack$294();
                RANDOM = new Rusherhack$294();
                field288 = Rusherhack$294.field456();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ Rusherhack$294[] field456() {
        long l = a ^ 0x4AA633835BD1L;
        Rusherhack$294[] enum_DC1B43Array = new Rusherhack$294[2];
        enum_DC1B43Array[2 & 5] = IN_ORDER;
        enum_DC1B43Array[3 & 5] = RANDOM;
        return enum_DC1B43Array;
    }

    public static Rusherhack$294[] values() {
        long l = a ^ 0x5C7F8E12922EL;
        return (Rusherhack$294[])field288.clone();
    }

    private Rusherhack$294() {
        int n2 = n;
        Rusherhack$294 enum_DC1B43 = this;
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
            case 0 -> 52;
            case 1 -> 32;
            case 2 -> 24;
            case 3 -> 49;
            case 4 -> 8;
            case 5 -> 37;
            case 6 -> 36;
            case 7 -> 38;
            case 8 -> 1;
            case 9 -> 45;
            case 10 -> 30;
            case 11 -> 23;
            case 12 -> 31;
            case 13 -> 26;
            case 14 -> 13;
            case 15 -> 27;
            case 16 -> 17;
            case 17 -> 34;
            case 18 -> 20;
            case 19 -> 6;
            case 20 -> 9;
            case 21 -> 47;
            case 22 -> 40;
            case 23 -> 3;
            case 24 -> 48;
            case 25 -> 39;
            case 26 -> 53;
            case 27 -> 55;
            case 28 -> 54;
            case 29 -> 5;
            case 30 -> 18;
            case 31 -> 10;
            case 32 -> 4;
            case 33 -> 58;
            case 34 -> 61;
            case 35 -> 42;
            case 36 -> 46;
            case 37 -> 44;
            case 38 -> 0;
            case 39 -> 62;
            case 40 -> 51;
            case 41 -> 14;
            case 42 -> 60;
            case 43 -> 21;
            case 44 -> 15;
            case 45 -> 57;
            case 46 -> 7;
            case 47 -> 59;
            case 48 -> 50;
            case 49 -> 63;
            case 50 -> 25;
            case 51 -> 2;
            case 52 -> 35;
            case 53 -> 11;
            case 54 -> 41;
            case 55 -> 22;
            case 56 -> 28;
            case 57 -> 56;
            case 58 -> 43;
            case 59 -> 16;
            case 60 -> 29;
            case 61 -> 33;
            case 62 -> 12;
            default -> 19;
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
        Rusherhack$294.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "Nk~9T!Edov?#Qg";
        objectArray[1] = "\u001a.*\u0007\u0016~\u0011!;H{~\u0011</";
        objectArray[2] = "p\n\u0006\u001fa8{\u0005\u0017P\u001c h\u0002\u001e\u0019";
        objectArray[3] = "NL\b:\u0010>RV\nf\n*BUAw\u000e\"DP\u001b:\u000b&QRA\u0590";
        objectArray[4] = "\u0015sz/\u0013\u0000<Jf5\u0011\\&^v6ZM\"Vp3\u0000\u0000'Re1Z\u05aau";
        objectArray[5] = "\u001e|\u00057\u0012p7E\u0019-\u0010,-Q\t.[=)Y\u000f+\u0001p,]\u001a)[\u05da~";
        objectArray[6] = "N\u001f!o@\u0002R\u0005#3Z\u0016B\u0006h\"]\u0005DC(.F\u001eG\u0004% F\u001eN\u0003h5K\u0007DC\b.F\u001eG\u0004% F\u001eN\u0003";
        objectArray[7] = "'4\u0003\u0003*\f;.\u0001_0\u0018+-JN4\u0010-(\u0010\u00039\t!h\u0016H6\u001d-4Ji*\u0018?\u000b\u000bI=";
        objectArray[8] = "Y|%n8BRs4!YLYx0{";
        objectArray[9] = "\u0017\u0007&.`\f_\r&)\u001d\u0252-_?srE\u0016\u00040.`";
        objectArray[10] = "@\u00141\rU\u0016\b\u001e1\n(u31\u0019rm/@\u00141\rU\u0016\b\u001e1\n";
        objectArray[11] = "x\u0017 \u0014w\r0\u001d \u0013\n\u0407BO9IeDy\u00146\u0014w4";
        objectArray[12] = "`C}K_Zg\u0000p+PT:Dml@=gU|N\u001fM\"Y=L.\u0004<T?\u0015H\u0002fWq+\u0010G#YqL\u0017\u0004.9";
        objectArray[13] = "@a_r,I\u0003}\u001bzP\\|\"\u0004'oN\u001a$^$!pEy\u000bun\u0016C#\b;P";
        objectArray[14] = "O\u000b/T8\u000b\u0007\u0001/SEs3?\f6\t\u007f/hq\u000f!\n\bQ9\u0005!\r";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "|\b\u001emeV1X\u0019-_\u0006A\n\u0012;`\u0014'\fH8.*xQ\u001diaL~\u000b\u001e'_";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$294.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$294.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$294.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$294.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$294.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$294.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$294.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$294.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$294.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$294.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$294.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$294.b(613885267252933L, 0L);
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
        Method method = Rusherhack$294.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$294.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$294.a(l, l2);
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
                clazz3 = Rusherhack$294.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$294.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$294.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$294.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$294.b(613885267252933L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$294.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$294.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$294.b(613885267252933L, 0L);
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
            if (c == 'i' || c == '\u00c1' || c == '\u00c3' || c == '\u00e8') {
                field = Rusherhack$294.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'i' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c1' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$294.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$294.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$294" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$294.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

