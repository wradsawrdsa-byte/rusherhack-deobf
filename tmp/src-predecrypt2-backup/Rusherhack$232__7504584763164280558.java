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

public final class Rusherhack$232
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$232 PLACE;
    private static final /* synthetic */ Rusherhack$232[] field43;
    public static final /* enum */ Rusherhack$232 EXPLODE;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-1135911137918617660L, -9040410371142319661L, MethodHandles.lookup().lookupClass()).a(10767822722316L);
        long l = a ^ 0x301DA2311517L;
        b = new Object[16];
        c = new String[16];
        Rusherhack$232.a();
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
        String string = "v\u00de{\rC\u0099\u00b9\u00e5\b\u00ee\u00d5\u008d\u00c0\u0081Ja\t";
        int n2 = "v\u00de{\rC\u0099\u00b9\u00e5\b\u00ee\u00d5\u008d\u00c0\u0081Ja\t".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$232.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                EXPLODE = new Rusherhack$232();
                PLACE = new Rusherhack$232();
                field43 = Rusherhack$232.field325();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$232 valueOf(String string) {
        long l = a ^ 0x1D24444C7470L;
        return (Rusherhack$232)((Object)Rusherhack$232.a("A", Rusherhack$232.class, (Object)string, (long)-7559909182985427326L, (long)l));
    }

    private static /* synthetic */ Rusherhack$232[] field325() {
        long l = a ^ 0x60F199537CF2L;
        Rusherhack$232[] enum_8EF8BAArray = new Rusherhack$232[2];
        enum_8EF8BAArray[3 & 4] = EXPLODE;
        enum_8EF8BAArray[4 ^ 5] = PLACE;
        return enum_8EF8BAArray;
    }

    private Rusherhack$232() {
        int n2 = n;
        Rusherhack$232 enum_8EF8BA = this;
    }

    public static Rusherhack$232[] values() {
        long l = a ^ 0x1D22E365B5CAL;
        return (Rusherhack$232[])field43.clone();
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
            case 0 -> 32;
            case 1 -> 55;
            case 2 -> 35;
            case 3 -> 24;
            case 4 -> 26;
            case 5 -> 56;
            case 6 -> 60;
            case 7 -> 50;
            case 8 -> 9;
            case 9 -> 5;
            case 10 -> 51;
            case 11 -> 22;
            case 12 -> 39;
            case 13 -> 46;
            case 14 -> 12;
            case 15 -> 0;
            case 16 -> 58;
            case 17 -> 16;
            case 18 -> 57;
            case 19 -> 34;
            case 20 -> 28;
            case 21 -> 62;
            case 22 -> 40;
            case 23 -> 23;
            case 24 -> 29;
            case 25 -> 48;
            case 26 -> 37;
            case 27 -> 10;
            case 28 -> 38;
            case 29 -> 59;
            case 30 -> 21;
            case 31 -> 43;
            case 32 -> 18;
            case 33 -> 7;
            case 34 -> 11;
            case 35 -> 1;
            case 36 -> 15;
            case 37 -> 17;
            case 38 -> 53;
            case 39 -> 6;
            case 40 -> 63;
            case 41 -> 45;
            case 42 -> 31;
            case 43 -> 47;
            case 44 -> 19;
            case 45 -> 13;
            case 46 -> 30;
            case 47 -> 61;
            case 48 -> 42;
            case 49 -> 27;
            case 50 -> 41;
            case 51 -> 25;
            case 52 -> 49;
            case 53 -> 2;
            case 54 -> 8;
            case 55 -> 20;
            case 56 -> 36;
            case 57 -> 52;
            case 58 -> 3;
            case 59 -> 44;
            case 60 -> 14;
            case 61 -> 4;
            case 62 -> 54;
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
        Rusherhack$232.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u0011>@\u0005{2\r$BYa&\u001d'\tHe.\u001b\"S\u0005`*\u000e \t\u010b";
        objectArray[1] = "xTIFn\u0010QmU\\lLKyE_']OqCZ}\u0010JuVX'\u011e\u0018";
        objectArray[2] = "\u000e\u000f#69\u007f\u0005\u00002yR}\u0011\u0003";
        objectArray[3] = "z\u0012fx-Jq\u001dw7@Jq\u0000c";
        objectArray[4] = "oY?V1+dV.\u0019L3wQ'P";
        objectArray[5] = "/M\u001dp\tt\u0006t\u0001j\u000b(\u001c`\u0011i@9\u0018h\u0017l\u001at\u001dl\u0002n@\u017aO";
        objectArray[6] = "\u001f;Q'~\u0003\u0003!S{d\u0017\u0013\"\u0018j`\u001f\u0015'B'm\u0006\u0019gC`\"\u0001\u0019'Rf{X' Xmc\u00013&X}i\u0018\u0004\u0001Wgh\u001a\u0015;th\u007f\u0013";
        objectArray[7] = "BX\u007f$w~^B}xmjNA6iibHDl$d{D\u0004~od\u007fXX}$fd@Gyda%LX\u007f$UgLS}xWnKOjokhH";
        objectArray[8] = " \u0013','|+\u001c6cFr \u001729";
        objectArray[9] = "3o.\u007fJ\u001b,jb\u001de4\u0004\u0014TQed3o.\u007fJ\u001b,jb";
        objectArray[10] = "\u001f\u0010Q\u0018B\t]\u001fDB&\u0016O\u001aF\u0012a\u0006&DR\u0002Z\f[\u0005\n\u0003\u001ah\u001dCK\u001b\u0018\u0002A\u000eU\u0000&QH\u0014\\\u001bG\u0013G\u0001\u0006\u007f";
        objectArray[11] = "Km!8+\"ThmZ\u00a6]\u0018hz>/gT;x ";
        objectArray[12] = "qr\u0000\u0019IknwL{sPW\u0006p{D+#/_\u0004[.o";
        objectArray[13] = "+@,S(54E`1\u02efJxEwU,p4\u0016uKJ";
        objectArray[14] = "\u0018fQv\u0006P\u001bd\\sd@$4\u0005o\u0000RNhHq\u001bl\u001f2H{Z\u0006C\u007fV`d";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "U%/u.]\n48<BKh~t4&Y\u0002\"9*=gSx9 |\r\u000f5';B";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$232.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$232.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$232.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$232.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$232.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$232.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$232.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$232.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$232.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$232.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$232.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$232.b(575497140180531L, 0L);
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
        Method method = Rusherhack$232.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$232.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$232.a(l, l2);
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
                clazz3 = Rusherhack$232.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$232.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$232.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$232.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$232.b(575497140180531L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$232.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$232.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$232.b(575497140180531L, 0L);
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
            if (c == '\u00f2' || c == 'L' || c == 's' || c == 'S') {
                field = Rusherhack$232.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f2' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'L' ? lookup.findSetter(clazz, string2, clazz2) : (c == 's' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$232.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'A' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$232.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$232" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$232.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

