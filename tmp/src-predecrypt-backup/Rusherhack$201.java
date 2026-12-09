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

public final class Rusherhack$201
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$201 ANGLE;
    public static final /* enum */ Rusherhack$201 HEALTH;
    private static final /* synthetic */ Rusherhack$201[] s;
    public static final /* enum */ Rusherhack$201 DISTANCE;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$201() {
        int n2 = n;
        Rusherhack$201 enum_516789 = this;
    }

    private static /* synthetic */ Rusherhack$201[] field202() {
        long l = a ^ 0x36EA40D70800L;
        Rusherhack$201[] enum_516789Array = new Rusherhack$201[3];
        enum_516789Array[3 ^ 3] = ANGLE;
        enum_516789Array[3 & 5] = DISTANCE;
        enum_516789Array[2] = HEALTH;
        return enum_516789Array;
    }

    public static Rusherhack$201[] values() {
        long l = a ^ 0x619F2AEBD856L;
        return (Rusherhack$201[])s.clone();
    }

    public static Rusherhack$201 valueOf(String string) {
        long l = a ^ 0x85901AA96DBL;
        return (Rusherhack$201)((Object)Rusherhack$201.a("E", Rusherhack$201.class, (Object)string, (long)5101050090180200251L, (long)l));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(7755275395941148494L, 3882360921645788723L, MethodHandles.lookup().lookupClass()).a(136338837963745L);
        long l = a ^ 0x58F1E1B2692AL;
        b = new Object[17];
        c = new String[17];
        Rusherhack$201.a();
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
        String string = "<ME\u00d0F\u00b7\u00b2\u00aa\b\u008fmn\u00d7s3\u00a4F\u0010\u00cc\u009e\u0019j\u00e8\r\u00cb\u00fc\u00e04M5\u00e2\u0011\u00e5n";
        int n2 = "<ME\u00d0F\u00b7\u00b2\u00aa\b\u008fmn\u00d7s3\u00a4F\u0010\u00cc\u009e\u0019j\u00e8\r\u00cb\u00fc\u00e04M5\u00e2\u0011\u00e5n".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$201.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                ANGLE = new Rusherhack$201();
                DISTANCE = new Rusherhack$201();
                HEALTH = new Rusherhack$201();
                s = Rusherhack$201.field202();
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
            case 0 -> 19;
            case 1 -> 55;
            case 2 -> 17;
            case 3 -> 43;
            case 4 -> 42;
            case 5 -> 39;
            case 6 -> 23;
            case 7 -> 52;
            case 8 -> 15;
            case 9 -> 27;
            case 10 -> 10;
            case 11 -> 29;
            case 12 -> 47;
            case 13 -> 38;
            case 14 -> 34;
            case 15 -> 5;
            case 16 -> 35;
            case 17 -> 60;
            case 18 -> 12;
            case 19 -> 1;
            case 20 -> 33;
            case 21 -> 8;
            case 22 -> 18;
            case 23 -> 25;
            case 24 -> 7;
            case 25 -> 14;
            case 26 -> 6;
            case 27 -> 16;
            case 28 -> 63;
            case 29 -> 41;
            case 30 -> 61;
            case 31 -> 24;
            case 32 -> 28;
            case 33 -> 45;
            case 34 -> 4;
            case 35 -> 22;
            case 36 -> 26;
            case 37 -> 9;
            case 38 -> 59;
            case 39 -> 2;
            case 40 -> 44;
            case 41 -> 0;
            case 42 -> 50;
            case 43 -> 32;
            case 44 -> 13;
            case 45 -> 37;
            case 46 -> 51;
            case 47 -> 40;
            case 48 -> 11;
            case 49 -> 53;
            case 50 -> 57;
            case 51 -> 58;
            case 52 -> 62;
            case 53 -> 31;
            case 54 -> 3;
            case 55 -> 48;
            case 56 -> 46;
            case 57 -> 21;
            case 58 -> 30;
            case 59 -> 54;
            case 60 -> 56;
            case 61 -> 20;
            case 62 -> 49;
            default -> 36;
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
        Rusherhack$201.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "^N\f{\u0013[BT\u000e'\tORWE6\rGTR\u001f{\bCAPE\u040a";
        objectArray[1] = "-s\u00032Ry\u0004J\u001f(P%\u001e^\u000f+\u001b4\u001aV\t.Ay\u001fR\u001c,\u001b\u0408M";
        objectArray[2] = "nG:\u000f\u0003\u001deH+@h\u001fqK";
        objectArray[3] = "<v7|p\"7y&3\u001d\"7d2";
        objectArray[4] = "\"\u0012IKY\t)\u001dX\u0004$\u0011:\u001aQM";
        objectArray[5] = "<0\u0005O\bm\u0015\t\u0019U\n1\u000f\u001d\tVA \u000b\u0015\u000fS\u001bm\u000e\u0011\u001aQA\u041c\\";
        objectArray[6] = "S\bQ6*~O\u0012Sj0j_\u0011\u0018{4bY\u0014B61fL\u0016\u0018\u00d9";
        objectArray[7] = "0R~\u001b\u0018\u0007,H|G\u0002\u0013<K7V\u0006\u001b:Nm\u001b\u000b\u00026\u000el\\D\u00056N}Z\u001d\\\bIwQ\u0005\u0005\u001cOwA\u000f\u001c+hx[\u000e\u001e:R[T\u0019\u0017";
        objectArray[8] = "T\"@E\u001b\u0017_-Q\nz\u0019T&UP";
        objectArray[9] = ", VWpWu4\u000eU\u000f\u04df\u0010~\u000fS7Wk.JU`)+xX\u0001qR{=^V\u000f";
        objectArray[10] = "\u0003M\u001b\u0015\u001fd\u000bU@\u000bo!SN^\u001d(1:\u0010D\t\u001e1XGAA\u0005_\u0001\u0017IH\u0011$QRO\u001fof]\u0012F\u0000TnEIXp";
        objectArray[11] = "\u0001\b\u0006IodD\rLvl\u001f\u0007\u000b\u0002\u001fj V\u0010\u0001\u001a";
        objectArray[12] = "\u001c\r$]/zY\bnb\u001b@z-W$\u001cL!LbXhyZ\tg\u0012";
        objectArray[13] = "\u000bTq4/%NQ;\u000b\u0017\u0013\u007fl\u0017KWcJ\u0012ts,&OX";
        objectArray[14] = "\u0010\u001eWO\f\u007fIQRWb/,TR[Z}W\u0004\u0017]\r\u0003\u0017R\u0005\t\u001cxG\u0017\u0003^b";
        objectArray[15] = "r:BY4\t7?\bf\u01a1rt9F\u000f1M%\"E\nL";
        Object[] objectArray2 = objectArray;
        objectArray[16] = ")w3<@\u0001lry\u0003q<[OD\u0003\u0005\u0006.4qx@\u0003d";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$201.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$201.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$201.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$201.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$201.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$201.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$201.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$201.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$201.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$201.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$201.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$201.b(605615792580630L, 0L);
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
        Method method = Rusherhack$201.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$201.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$201.a(l, l2);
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
                clazz3 = Rusherhack$201.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$201.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$201.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$201.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$201.b(605615792580630L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$201.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$201.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$201.b(605615792580630L, 0L);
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
            if (c == '\u00e4' || c == 'w' || c == '\u00d0' || c == 'T') {
                field = Rusherhack$201.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e4' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'w' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$201.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'E' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$201.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$201" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$201.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

