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

public final class Rusherhack$314
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$314 WEIRD;
    public static final /* enum */ Rusherhack$314 NORMAL;
    private static final /* synthetic */ Rusherhack$314[] field227;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private static /* synthetic */ Rusherhack$314[] field78() {
        long l = a ^ 0x4FC8824050C8L;
        Rusherhack$314[] enum_FDE626Array = new Rusherhack$314[2];
        enum_FDE626Array[3 & 4] = NORMAL;
        enum_FDE626Array[4 ^ 5] = WEIRD;
        return enum_FDE626Array;
    }

    private Rusherhack$314() {
        int n2 = n;
        Rusherhack$314 enum_FDE626 = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(2418152049751787622L, -3714846120104275759L, MethodHandles.lookup().lookupClass()).a(106509059890629L);
        long l = a ^ 0x35342D378422L;
        b = new Object[16];
        c = new String[16];
        Rusherhack$314.a();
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
        String string = "\u00c6t\u0096GNe\u00a6\u00e4\b\u00b0\u00f3[l*{\u0002c";
        int n2 = "\u00c6t\u0096GNe\u00a6\u00e4\b\u00b0\u00f3[l*{\u0002c".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$314.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NORMAL = new Rusherhack$314();
                WEIRD = new Rusherhack$314();
                field227 = Rusherhack$314.field78();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$314[] values() {
        long l = a ^ 0x133DD2C9663BL;
        return (Rusherhack$314[])field227.clone();
    }

    public static Rusherhack$314 valueOf(String string) {
        long l = a ^ 0x6A975E31DA8AL;
        return (Rusherhack$314)((Object)Rusherhack$314.a("\u00fd", Rusherhack$314.class, (Object)string, (long)5124348239958711182L, (long)l));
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
            case 0 -> 9;
            case 1 -> 19;
            case 2 -> 40;
            case 3 -> 32;
            case 4 -> 34;
            case 5 -> 7;
            case 6 -> 51;
            case 7 -> 15;
            case 8 -> 41;
            case 9 -> 17;
            case 10 -> 2;
            case 11 -> 48;
            case 12 -> 20;
            case 13 -> 22;
            case 14 -> 1;
            case 15 -> 54;
            case 16 -> 29;
            case 17 -> 42;
            case 18 -> 23;
            case 19 -> 55;
            case 20 -> 49;
            case 21 -> 5;
            case 22 -> 25;
            case 23 -> 11;
            case 24 -> 26;
            case 25 -> 47;
            case 26 -> 31;
            case 27 -> 46;
            case 28 -> 61;
            case 29 -> 58;
            case 30 -> 10;
            case 31 -> 45;
            case 32 -> 27;
            case 33 -> 53;
            case 34 -> 4;
            case 35 -> 59;
            case 36 -> 44;
            case 37 -> 35;
            case 38 -> 62;
            case 39 -> 24;
            case 40 -> 36;
            case 41 -> 6;
            case 42 -> 43;
            case 43 -> 28;
            case 44 -> 57;
            case 45 -> 18;
            case 46 -> 0;
            case 47 -> 3;
            case 48 -> 21;
            case 49 -> 63;
            case 50 -> 33;
            case 51 -> 13;
            case 52 -> 30;
            case 53 -> 37;
            case 54 -> 12;
            case 55 -> 52;
            case 56 -> 60;
            case 57 -> 16;
            case 58 -> 38;
            case 59 -> 8;
            case 60 -> 39;
            case 61 -> 50;
            case 62 -> 56;
            default -> 14;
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
        Rusherhack$314.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u000f\u000fBS\\c\u0004\u0000S\u001c7a\u0010\u0003";
        objectArray[1] = "\u0016f>\u0017V\n\u001di/X;\n\u001dt;";
        objectArray[2] = "@ \u00105B#K/\u0001z?;X(\b3";
        objectArray[3] = "5v\u0003\u0004<T)l\u0001X&@9oJI\"H?j\u0010\u0004'L*hJ\u012e";
        objectArray[4] = "f\nS[mxO3OAo$U'_B$5Q/YG~xT+LE$\u0152\u0006";
        objectArray[5] = "\u0002\u0000E??\u0015\u001e\u001aGc%\u0001\u000e\u0019\fr!\t\b\u001cV?,\u0010\u0004\\Dt,\u0014\u0018\u0000G?.\u000f\u0000\u001fC\u007f)N\f\u0000E?\u000f\f\u0002\u0011IC(\u0006\b\u0000G\u007f.\u0005";
        objectArray[6] = "S9\u0006`$Wz\u0000\u001az&\u000b`\u0014\nym\u001ad\u001c\f|7Wa\u0018\u0019~m\u017d3";
        objectArray[7] = "a\u0014t-\u000bp}\u000evq\u0011dm\r=`\u0015lk\bg-\u0018ugHuf\u0018q{\u0014v-\u001ajc\u000brm\u001d+o\u0014t-)io\u001fvq+`h\u0003af\u0017fk";
        objectArray[8] = "\u0006\b\u0013L]x\r\u0007\u0002\u0003<v\u0006\f\u0006Y";
        objectArray[9] = "I5\u001ej\u0016\u0018\u00011\u0018$(04\u000b9QlvI5\u001ej\u0016\u0018\u00011\u0018$";
        objectArray[10] = "H\u0004K\"\u0019Y\u0000\u0000Ml'\u0125r\\\u0016!Z\u0007\u0012\fS`Z7";
        objectArray[11] = "Hg0I\u0004g\u0000c6\u0007:\u020ar?mJG9\u0012o(\u000bG";
        objectArray[12] = "$?4\u0016`  d=\u007fu;~(<8eRh% \u0004e2y21\u007f2?c4<\u0016r3g4QAa7s>#E:>\u001a";
        objectArray[13] = "c4.60\u0015+0(x\u000e$\u0014\u0011\u0016\b\u000eA=2>z`\t94p";
        objectArray[14] = "]\twA<)\u0018\u0013w\u001dFdfA%\u0005'%\u000f\u0001)\u0001'H_\u00151\u001d+!\u001f\u00195\u001dF";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "-PY\u00137MhUI\u0019W\u0003\u0010PX\u000e6By\u0010T\n6/)\u0004L\u0016:Fi\bH\u0016W";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$314.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$314.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$314.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$314.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$314.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$314.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$314.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$314.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$314.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$314.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$314.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$314.b(620227627893930L, 0L);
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
        Method method = Rusherhack$314.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$314.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$314.a(l, l2);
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
                clazz3 = Rusherhack$314.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$314.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$314.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$314.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$314.b(620227627893930L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$314.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$314.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$314.b(620227627893930L, 0L);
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
            if (c == '\u00fb' || c == 'o' || c == 'L' || c == 'N') {
                field = Rusherhack$314.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fb' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'o' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'L' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$314.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$314.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$314" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$314.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

