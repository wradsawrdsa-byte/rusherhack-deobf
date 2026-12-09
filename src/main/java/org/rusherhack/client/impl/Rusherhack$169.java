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

public final class Rusherhack$169
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$169 SLIDE_RIGHT;
    public static final /* enum */ Rusherhack$169 SLIDE_UP;
    public static final /* enum */ Rusherhack$169 OFF;
    private static final /* synthetic */ Rusherhack$169[] field386;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$169() {
        int n2 = n;
        Rusherhack$169 enum_0A3DE3 = this;
    }

    private static /* synthetic */ Rusherhack$169[] field78() {
        long l = a ^ 0x11F49B2D2550L;
        Rusherhack$169[] enum_0A3DE3Array = new Rusherhack$169[3];
        enum_0A3DE3Array[2 & 5] = OFF;
        enum_0A3DE3Array[5 >> 2] = SLIDE_UP;
        enum_0A3DE3Array[2] = SLIDE_RIGHT;
        return enum_0A3DE3Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-2846320121601197540L, 8779954059323937072L, MethodHandles.lookup().lookupClass()).a(161911006512803L);
        long l = a ^ 0x721CF3A1161BL;
        b = new Object[17];
        c = new String[17];
        Rusherhack$169.a();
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
        String string = "\u0088g\u00ce\u0085\u00cb\u0011\u001e\u000e=J\u00f3\u00e50\u0093P\u00fd\b\u00c7\u00fb\u0085\u0001{\u008c\u0093\u009b\u0010nA\u00ce}\r\u009c\u0093\u0000\u00dd9\u00a2\u00f1\u00ba\u0098\u0084\u0082";
        int n2 = "\u0088g\u00ce\u0085\u00cb\u0011\u001e\u000e=J\u00f3\u00e50\u0093P\u00fd\b\u00c7\u00fb\u0085\u0001{\u008c\u0093\u009b\u0010nA\u00ce}\r\u009c\u0093\u0000\u00dd9\u00a2\u00f1\u00ba\u0098\u0084\u0082".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$169.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                OFF = new Rusherhack$169();
                SLIDE_UP = new Rusherhack$169();
                SLIDE_RIGHT = new Rusherhack$169();
                field386 = Rusherhack$169.field78();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$169 valueOf(String string) {
        long l = a ^ 0x7FE0B1E690D4L;
        return (Rusherhack$169)((Object)Rusherhack$169.a("v", Rusherhack$169.class, (Object)string, (long)6133082868298299858L, (long)l));
    }

    public static Rusherhack$169[] values() {
        long l = a ^ 0x64AE34BF4978L;
        return (Rusherhack$169[])field386.clone();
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
            case 0 -> 31;
            case 1 -> 26;
            case 2 -> 57;
            case 3 -> 18;
            case 4 -> 2;
            case 5 -> 53;
            case 6 -> 55;
            case 7 -> 6;
            case 8 -> 50;
            case 9 -> 46;
            case 10 -> 11;
            case 11 -> 13;
            case 12 -> 17;
            case 13 -> 62;
            case 14 -> 37;
            case 15 -> 58;
            case 16 -> 0;
            case 17 -> 34;
            case 18 -> 52;
            case 19 -> 35;
            case 20 -> 51;
            case 21 -> 60;
            case 22 -> 19;
            case 23 -> 56;
            case 24 -> 9;
            case 25 -> 4;
            case 26 -> 43;
            case 27 -> 38;
            case 28 -> 15;
            case 29 -> 49;
            case 30 -> 22;
            case 31 -> 44;
            case 32 -> 33;
            case 33 -> 5;
            case 34 -> 10;
            case 35 -> 23;
            case 36 -> 40;
            case 37 -> 30;
            case 38 -> 61;
            case 39 -> 48;
            case 40 -> 32;
            case 41 -> 14;
            case 42 -> 29;
            case 43 -> 28;
            case 44 -> 20;
            case 45 -> 42;
            case 46 -> 63;
            case 47 -> 54;
            case 48 -> 24;
            case 49 -> 16;
            case 50 -> 36;
            case 51 -> 39;
            case 52 -> 45;
            case 53 -> 7;
            case 54 -> 59;
            case 55 -> 3;
            case 56 -> 1;
            case 57 -> 41;
            case 58 -> 8;
            case 59 -> 12;
            case 60 -> 25;
            case 61 -> 27;
            case 62 -> 47;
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
        Rusherhack$169.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "bw\u0011iqw~m\u00135kcnnX$okhk\u0002ibrd+\u00033jn~+?3foXq\u001f+p";
        objectArray[1] = "i5\u0019t\u0016Kb:\b;kSq=\u0001r";
        objectArray[2] = "\u0016{\u0012\u0002J\u0001\na\u0010^P\u0015\u001ab[OT\u001d\u001cg\u0001\u0002Q\u0019\te[\u0465";
        objectArray[3] = "i71nfq@\u000e-td-Z\u001a=w/<^\u0012;ruq[\u0016.p/\u0416\t";
        objectArray[4] = "\u001dYNr\u0010p\u0001CL.\nd\u0011@\u0007?\u000el\u0017E]r\u0003u\u001b\u0005\\5Lr\u001bEM3\u0015+%BG8\rr1DG(\u0007k\u0006cH2\u0006i\u0017Yk=\u0011`";
        objectArray[5] = "\u0000\rLs\u00166\u000b\u0002]<}4\u001f\u0001";
        objectArray[6] = "+6CgSs 9R(>s $F";
        objectArray[7] = "3}%^o\u001a\u001aD9DmF\u0000P)G&W\u0004X/B|\u001a\u0001\\:@&\u047dS";
        objectArray[8] = "%\u001b\u0016J\u0000*.\u0014\u0007\u0005a$%\u001f\u0003_";
        objectArray[9] = "!\"l^{pt=n_K\u015a\u0018cyE:7|\")@'H";
        objectArray[10] = "9\"4\u001cO\u0006l=6\u001d\u007fyN\u0010MT\u0003Gqnu\u0001\u001cEp";
        objectArray[11] = "v\u0016[\u001b&8%\u0006P{i\u00059\u001b\u0018\u0019|f2\u001c\u0005{4f0\u001aY\u0018?a-x";
        objectArray[12] = "\u000fv\u000f\n53\u000f&\u0004\u0000[0]s\u001c\u000e\u001c 4+\u001c\u0003$$HqP\u001bbNEt\u0019\u0001b-Ns\u0004c`/Z~\u000f\u001e`\u007fQta";
        objectArray[13] = "{ShT)V.LjU\u00195\u0006n]hN4\u0003`Qy\u0019W>V`\u0015!\u0002!Ta";
        objectArray[14] = "OI.`$H\u001aV,a\u0014+2t\u001b\\C-.5nmm\u0001F\r;ro\u0000";
        objectArray[15] = "\u001a\bDp@2O\u0017Fqp\u03ca#IQk\u0001uG\b\u0001n\u001c";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "\u000e\u0000\u0014%\u0012-\u000b\u0005Dh-c5\u0018\u0017aOvV\u0013\u0010|->V\u0011\u0016 N5Q\ft";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$169.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$169.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$169.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$169.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$169.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$169.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$169.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$169.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$169.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$169.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$169.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$169.b(579480448884824L, 0L);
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
        Method method = Rusherhack$169.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$169.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$169.a(l, l2);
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
                clazz3 = Rusherhack$169.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$169.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$169.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$169.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$169.b(579480448884824L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$169.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$169.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$169.b(579480448884824L, 0L);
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
            if (c == '\u00ed' || c == '$' || c == 'b' || c == 'x') {
                field = Rusherhack$169.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ed' ? lookup.findGetter(clazz, string2, clazz2) : (c == '$' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'b' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$169.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'v' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$169.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$169" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$169.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

