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

public final class Rusherhack$170
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$170 NONE;
    private static final /* synthetic */ Rusherhack$170[] field60;
    public static final /* enum */ Rusherhack$170 COORDS;
    public static final /* enum */ Rusherhack$170 DISTANCE;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$170() {
        int n2 = n;
        Rusherhack$170 enum_0B538F = this;
    }

    public static Rusherhack$170[] values() {
        long l = a ^ 0x756DBDF87D56L;
        return (Rusherhack$170[])field60.clone();
    }

    private static /* synthetic */ Rusherhack$170[] field133() {
        long l = a ^ 0x695AEC0670FL;
        Rusherhack$170[] enum_0B538FArray = new Rusherhack$170[3];
        enum_0B538FArray[3 >> 2] = COORDS;
        enum_0B538FArray[3 >> 1] = DISTANCE;
        enum_0B538FArray[2] = NONE;
        return enum_0B538FArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-2361331107126714954L, -4412734920245004126L, MethodHandles.lookup().lookupClass()).a(198186066404407L);
        long l = a ^ 0x6CADFBBA7AA0L;
        b = new Object[17];
        c = new String[17];
        Rusherhack$170.a();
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
        String string = "\u00196t^\u00d1y\u001as\u00c5?\u00fd^i6~\u0012\bV\u00b7H\u008b\u001c\u00a5\u00a8\u0019\be\u008eRAuq,\u00b4";
        int n2 = "\u00196t^\u00d1y\u001as\u00c5?\u00fd^i6~\u0012\bV\u00b7H\u008b\u001c\u00a5\u00a8\u0019\be\u008eRAuq,\u00b4".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$170.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                COORDS = new Rusherhack$170();
                DISTANCE = new Rusherhack$170();
                NONE = new Rusherhack$170();
                field60 = Rusherhack$170.field133();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$170 valueOf(String string) {
        long l = a ^ 0xB039F999969L;
        return (Rusherhack$170)((Object)Rusherhack$170.a("O", Rusherhack$170.class, (Object)string, (long)-423629617597935198L, (long)l));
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
            case 0 -> 56;
            case 1 -> 47;
            case 2 -> 32;
            case 3 -> 34;
            case 4 -> 20;
            case 5 -> 38;
            case 6 -> 25;
            case 7 -> 15;
            case 8 -> 3;
            case 9 -> 4;
            case 10 -> 7;
            case 11 -> 23;
            case 12 -> 45;
            case 13 -> 5;
            case 14 -> 13;
            case 15 -> 55;
            case 16 -> 46;
            case 17 -> 51;
            case 18 -> 62;
            case 19 -> 14;
            case 20 -> 60;
            case 21 -> 53;
            case 22 -> 27;
            case 23 -> 30;
            case 24 -> 29;
            case 25 -> 31;
            case 26 -> 49;
            case 27 -> 16;
            case 28 -> 44;
            case 29 -> 40;
            case 30 -> 63;
            case 31 -> 48;
            case 32 -> 52;
            case 33 -> 17;
            case 34 -> 18;
            case 35 -> 54;
            case 36 -> 11;
            case 37 -> 28;
            case 38 -> 61;
            case 39 -> 12;
            case 40 -> 42;
            case 41 -> 24;
            case 42 -> 26;
            case 43 -> 2;
            case 44 -> 1;
            case 45 -> 10;
            case 46 -> 59;
            case 47 -> 36;
            case 48 -> 58;
            case 49 -> 37;
            case 50 -> 57;
            case 51 -> 21;
            case 52 -> 50;
            case 53 -> 8;
            case 54 -> 19;
            case 55 -> 9;
            case 56 -> 0;
            case 57 -> 22;
            case 58 -> 6;
            case 59 -> 41;
            case 60 -> 43;
            case 61 -> 33;
            case 62 -> 35;
            default -> 39;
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
        Rusherhack$170.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\"d- \u00071>~/|\u001d%.}dm\u0019-(x> \u001c)=zd\u0569";
        objectArray[1] = "8\ts*]\u0000\u00110o0_\\\u000b$\u007f3\u0014M\u000f,y6N\u0000\n(l4\u0014\u0549X";
        objectArray[2] = "\nj}E\u0017n#Sa_\u001529Gq\\^#=OwY\u0004n8Kb[^\u0527j";
        objectArray[3] = "H\u0000\u007f\np=T\u001a}Vj)D\u00196Gn!B\u001cl\nc8N\\mM,\rK\u0017uAl<e\u0013kA";
        objectArray[4] = "P\u001a\u0013\u00067[[\u0015\u0002IJCH\u0012\u000b\u0000";
        objectArray[5] = "%&v\u0002+_9<t^1K)??O6X/zdX0F9zEE4O8";
        objectArray[6] = "\u0003~\u0006`'x\bq\u0017/Lz\u001cr";
        objectArray[7] = "~j1<[Cue s6Cux4";
        objectArray[8] = "n5\u0019|$Qe:\b3E_n1\fi";
        objectArray[9] = ">a\"-R\u000648yG\u0157<d&m=\fVf;-,0";
        objectArray[10] = ":g`\u0013LEe#d\u00107Poyw\fp@\u0006 0\u0018M\u001ey$j\u0001\f.=ws\u0007L^ta{\n7\u0012|wx\u001a\\M8s{a";
        objectArray[11] = "\fRZ\u000e/D\u0006\u000b\u0001d\u00069(7)?M\u001dPR\u000f\u0006w\u0017\t\t";
        objectArray[12] = "ALRl;1K\u0015\t\u0006\u0015Jy/$@\u0012F\"\u0010R93i\u0018\u001a\u000bb";
        objectArray[13] = "\u0005\u0006A`Nf\u000f_\u001a\nj\u001b t~i\u0013c\f[DcJ8";
        objectArray[14] = "x\u0016VKp6 \u001f\u0001T\u0001&BD\u0001Pgq2\r\u0017Xj\ny\u0015\u0012Ozz0\u0003\u001aB\u0001";
        objectArray[15] = "\u0003v\r.#c\t/VD\u00b4YY1B>}3[,\u0002/";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "\u0001!$L$[S~?HO\u001d= (Q)JMi>Y$1\u0006q;N4AOg3CO";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$170.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$170.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$170.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$170.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$170.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$170.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$170.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$170.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$170.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$170.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$170.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$170.b(598398437164736L, 0L);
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
        Method method = Rusherhack$170.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$170.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$170.a(l, l2);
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
                clazz3 = Rusherhack$170.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$170.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$170.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$170.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$170.b(598398437164736L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$170.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$170.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$170.b(598398437164736L, 0L);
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
            if (c == 'V' || c == '\u00f4' || c == '\u00c0' || c == '\u00e5') {
                field = Rusherhack$170.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'V' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f4' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$170.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'O' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$170.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$170" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$170.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

