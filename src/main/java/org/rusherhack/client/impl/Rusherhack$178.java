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

public final class Rusherhack$178
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$178 BARITONE;
    private static final /* synthetic */ Rusherhack$178[] invoke101;
    public static final /* enum */ Rusherhack$178 NORMAL;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$178() {
        int n2 = n;
        Rusherhack$178 enum_202A75 = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-1412610677599414080L, -775496314195506538L, MethodHandles.lookup().lookupClass()).a(227277009096124L);
        long l = a ^ 0x324F77D2DB9EL;
        b = new Object[16];
        c = new String[16];
        Rusherhack$178.a();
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
        String string = "jfQ8\u00d9\u00bf\u0094\u0098\u00105\u001dk\u00ca\u00fa\u00f1w\"?\u00fc\u009b%\u00f1\u001b\u00c9\u00a5";
        int n2 = "jfQ8\u00d9\u00bf\u0094\u0098\u00105\u001dk\u00ca\u00fa\u00f1w\"?\u00fc\u009b%\u00f1\u001b\u00c9\u00a5".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$178.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NORMAL = new Rusherhack$178();
                BARITONE = new Rusherhack$178();
                invoke101 = Rusherhack$178.string116();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ Rusherhack$178[] string116() {
        long l = a ^ 0x759FCA6D9418L;
        Rusherhack$178[] enum_202A75Array = new Rusherhack$178[2];
        enum_202A75Array[3 >> 2] = NORMAL;
        enum_202A75Array[3 >> 1] = BARITONE;
        return enum_202A75Array;
    }

    public static Rusherhack$178[] values() {
        long l = a ^ 0x7B601D336886L;
        return (Rusherhack$178[])invoke101.clone();
    }

    public static Rusherhack$178 valueOf(String string) {
        long l = a ^ 0xEAE57ACAD35L;
        return (Rusherhack$178)((Object)Rusherhack$178.a("\u00e8", Rusherhack$178.class, (Object)string, (long)-398300183838393211L, (long)l));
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
            case 0 -> 22;
            case 1 -> 42;
            case 2 -> 39;
            case 3 -> 47;
            case 4 -> 61;
            case 5 -> 4;
            case 6 -> 30;
            case 7 -> 28;
            case 8 -> 34;
            case 9 -> 1;
            case 10 -> 11;
            case 11 -> 41;
            case 12 -> 10;
            case 13 -> 46;
            case 14 -> 49;
            case 15 -> 48;
            case 16 -> 0;
            case 17 -> 31;
            case 18 -> 12;
            case 19 -> 23;
            case 20 -> 32;
            case 21 -> 2;
            case 22 -> 36;
            case 23 -> 9;
            case 24 -> 25;
            case 25 -> 56;
            case 26 -> 26;
            case 27 -> 16;
            case 28 -> 40;
            case 29 -> 53;
            case 30 -> 5;
            case 31 -> 17;
            case 32 -> 3;
            case 33 -> 38;
            case 34 -> 54;
            case 35 -> 58;
            case 36 -> 45;
            case 37 -> 62;
            case 38 -> 50;
            case 39 -> 15;
            case 40 -> 37;
            case 41 -> 19;
            case 42 -> 24;
            case 43 -> 18;
            case 44 -> 8;
            case 45 -> 20;
            case 46 -> 44;
            case 47 -> 29;
            case 48 -> 27;
            case 49 -> 59;
            case 50 -> 51;
            case 51 -> 6;
            case 52 -> 33;
            case 53 -> 7;
            case 54 -> 35;
            case 55 -> 13;
            case 56 -> 57;
            case 57 -> 52;
            case 58 -> 21;
            case 59 -> 60;
            case 60 -> 63;
            case 61 -> 14;
            case 62 -> 55;
            default -> 43;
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
        Rusherhack$178.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u000fR;<*\u0006\u0013H9`0\u0012\u0003Krq4\u001a\u0005N(<1\u001e\u0010Lr\u00ff";
        objectArray[1] = "\u001e4I\u0012Xl7\rU\bZ0-\u0019E\u000b\u0011!)\u0011C\u000eKl,\u0015V\f\u0011\u00af~";
        objectArray[2] = "y\u000bmH\u0007fr\u0004|\u0007ldf\u0007";
        objectArray[3] = "Q\bi9l4Z\u0007xv\u00014Z\u001al";
        objectArray[4] = "k@\u0005\u001b\t7`O\u0014Tt/sH\u001d\u001d";
        objectArray[5] = "F\u001a\u0005QB,Z\u0000\u0007\rX8J\u0003L\u001c\\0L\u0006\u0016QQ)@F\u0017\u000bY5ZF\r\u001dZ<J\u001c\u0011Q`5H\u0011\u0007\ry7Y\u001d\u0016";
        objectArray[6] = ";|=9 \f'f?e:\u00187ett>\u00101`.9;\u0014$bte7\u00170k(9\u0573";
        objectArray[7] = "Rc\u0016B\u0018+{Z\nX\u001awaN\u001a[QfeF\u001c^\u000b+`B\t\\Q\u00e82";
        objectArray[8] = "GJyg*ILEh(KGGNlr";
        objectArray[9] = "Teeq\u0006[\u0016{g\u0003-u0@XD!qj?`b\u0015]\r}~`";
        objectArray[10] = "mJ\b&\u001c\u0002)\r\u001c=q\u001d=Q\u0005-6\rT\u000f\u001a-\u0017\u00007GH0@cnD\u0002>\f\u000e9Y\u001a;qZ+E\u001e-\u0010\u001elQ\u0005@";
        objectArray[11] = "\u001a\u0012\u0007Q\u0016\u0012B\u0000KMuP!JKH\u000b\u0001L\u001dVP\u000e|\u001b\u0001@L\b\u0011L\u001cXIu";
        objectArray[12] = "&r`\nhYdlbxOyBSH<\t\u0000|ws\u0019nBbu";
        objectArray[13] = "p\f\u0002G\u0004\u001b,\u0007\u0005Aj\u01c9LZ\u0014Y\u0014X!\r\tA\u0011%v\u0011\u001f]\u0017H!\f\u0007Xj";
        objectArray[14] = "e\u0019P\u0003Th'\u0007Rq\u04bd\u000ff\u001cT\u000b\b74GU\n";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "K\u0011PQ{\u0014\t\u000fR#\u0474sH\u0014TY'K\u001aOUX\u001a";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$178.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$178.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$178.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$178.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$178.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$178.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$178.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$178.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$178.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$178.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$178.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$178.b(584212349509858L, 0L);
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
        Method method = Rusherhack$178.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$178.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$178.a(l, l2);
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
                clazz3 = Rusherhack$178.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$178.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$178.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$178.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$178.b(584212349509858L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$178.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$178.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$178.b(584212349509858L, 0L);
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
            if (c == '\u00d1' || c == 'r' || c == '\u00e7' || c == 'b') {
                field = Rusherhack$178.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d1' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'r' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e7' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$178.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$178.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$178" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$178.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

