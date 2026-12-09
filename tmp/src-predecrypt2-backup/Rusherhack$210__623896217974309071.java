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

public final class Rusherhack$210
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$210 ALL;
    public static final /* enum */ Rusherhack$210 BLACKLIST;
    private static final /* synthetic */ Rusherhack$210[] field27;
    public static final /* enum */ Rusherhack$210 WHITELIST;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$210[] values() {
        long l = a ^ 0x3111A7F1F776L;
        return (Rusherhack$210[])field27.clone();
    }

    private static /* synthetic */ Rusherhack$210[] method55() {
        long l = a ^ 0x469D0E9B4E52L;
        Rusherhack$210[] enum_5FCB9AArray = new Rusherhack$210[3];
        enum_5FCB9AArray[3 ^ 3] = ALL;
        enum_5FCB9AArray[4 ^ 5] = BLACKLIST;
        enum_5FCB9AArray[2] = WHITELIST;
        return enum_5FCB9AArray;
    }

    public static Rusherhack$210 valueOf(String string) {
        long l = a ^ 0x63B794E7A94AL;
        return (Rusherhack$210)((Object)Rusherhack$210.a("T", Rusherhack$210.class, (Object)string, (long)-9073086689505598562L, (long)l));
    }

    private Rusherhack$210() {
        int n2 = n;
        Rusherhack$210 enum_5FCB9A = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-7872165762463653210L, 4753562354475837236L, MethodHandles.lookup().lookupClass()).a(38590534480725L);
        long l = a ^ 0x6DD8843DEBFCL;
        b = new Object[17];
        c = new String[17];
        Rusherhack$210.a();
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
        String string = "\u0082\u00b8d\u0090w!\u00da\u00ab\u0010u\tEc\u0083\u000e^ip\u00c5\u00e6\u001bgD\u0004\u001e\u0010\u00d7\u0003=\u0007\u00a1\u0098\u009dT\u001b|\u0099\u00e5\u00e1\u00fb\u00aek";
        int n2 = "\u0082\u00b8d\u0090w!\u00da\u00ab\u0010u\tEc\u0083\u000e^ip\u00c5\u00e6\u001bgD\u0004\u001e\u0010\u00d7\u0003=\u0007\u00a1\u0098\u009dT\u001b|\u0099\u00e5\u00e1\u00fb\u00aek".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$210.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                ALL = new Rusherhack$210();
                BLACKLIST = new Rusherhack$210();
                WHITELIST = new Rusherhack$210();
                field27 = Rusherhack$210.method55();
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
            case 0 -> 17;
            case 1 -> 47;
            case 2 -> 63;
            case 3 -> 18;
            case 4 -> 33;
            case 5 -> 43;
            case 6 -> 9;
            case 7 -> 42;
            case 8 -> 30;
            case 9 -> 29;
            case 10 -> 8;
            case 11 -> 25;
            case 12 -> 21;
            case 13 -> 2;
            case 14 -> 23;
            case 15 -> 53;
            case 16 -> 37;
            case 17 -> 24;
            case 18 -> 48;
            case 19 -> 51;
            case 20 -> 12;
            case 21 -> 1;
            case 22 -> 62;
            case 23 -> 31;
            case 24 -> 39;
            case 25 -> 58;
            case 26 -> 10;
            case 27 -> 60;
            case 28 -> 59;
            case 29 -> 11;
            case 30 -> 32;
            case 31 -> 45;
            case 32 -> 13;
            case 33 -> 49;
            case 34 -> 35;
            case 35 -> 15;
            case 36 -> 0;
            case 37 -> 7;
            case 38 -> 56;
            case 39 -> 6;
            case 40 -> 27;
            case 41 -> 28;
            case 42 -> 40;
            case 43 -> 38;
            case 44 -> 36;
            case 45 -> 50;
            case 46 -> 16;
            case 47 -> 34;
            case 48 -> 22;
            case 49 -> 57;
            case 50 -> 46;
            case 51 -> 44;
            case 52 -> 3;
            case 53 -> 55;
            case 54 -> 54;
            case 55 -> 61;
            case 56 -> 52;
            case 57 -> 4;
            case 58 -> 19;
            case 59 -> 14;
            case 60 -> 41;
            case 61 -> 20;
            case 62 -> 5;
            default -> 26;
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
        Rusherhack$210.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "J\u0013T\u001bzbV\tVG`vF\n\u001dVd~@\u000fG\u001bazU\r\u001d\u03d9";
        objectArray[1] = "^\u0013\u0019d~\u0005w*\u0005~|Ym>\u0015}7Hi6\u0013xm\u0005l2\u0006z7\u03c7>";
        objectArray[2] = "\u0005\u000f@,jx\u000e\u0000Qc\u0001z\u001a\u0003";
        objectArray[3] = "Zsnf\u0018\\Q|\u007f)u\\Qak";
        objectArray[4] = "Ys%q\b\u000bR|4>u\u0013A{=w";
        objectArray[5] = "\u0000l\u0006?s>)U\u001a%qb3A\n&:s7I\f#`>2M\u0019!:\u03fc`";
        objectArray[6] = "\r4l\u0019^\u000f\u0011.nED\u001b\u0001-%T@\u0013\u0007(\u007f\u0019M\n\u000bh~^\u0002\r\u000b(oX[T5/eSC\r!)eCI\u0014\u0016\u000ejYH\u0016\u00074IV_\u001f";
        objectArray[7] = "[Jj\u000bvtGPhWl`WS#FhhQVy\u000beq]\u0016\u007f@jeQJ#av`CubAa";
        objectArray[8] = "R#9sw]Y,(<\u0016SR',f";
        objectArray[9] = "jx~\u0010&#d2=q\u001a\u0013\u001b^J5\u0004\b\u0006\u00027\u000b<29r9A\u007f";
        objectArray[10] = "[`L}\u000eKU*\u000f\u001c$\u007f/\u001a\u0005f\u0014Z\bj\u000b,W";
        objectArray[11] = "]W22r?\rT/&\u000e:\u000e\n/6I*gT*2\u007f)\n\u001e80jD\\U.\"e=\u0001\u000f7#\u000e~^\u000e;'u.]\u0013/[";
        objectArray[12] = "e9R',<ks\u0011F\u0005\b\u001c\bh\u0002\u000e\u0017\tC\u001b<6-63\u0015vu";
        objectArray[13] = ":\f\u000049\u00104FCU\u051f`1\u0019\u0000n3\u0018:KC)Z";
        objectArray[14] = ";*0P\u001f\u001d5`s1\u00bem0?0\n\u0015\u0015;msM";
        objectArray[15] = "\u0016h_sr\u0013[\u007f\u000b{\u0019\u000e*=\u000fb`IS`U{a\"\u0011=Hgr[LgQf\u0019";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "W-w\t:\u000fZ'f]\nNjx6Es\t\u0013%l\\rbQxq@a\u001b\f\"hA\n";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$210.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$210.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$210.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$210.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$210.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$210.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$210.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$210.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$210.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$210.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$210.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$210.b(565480696378690L, 0L);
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
        Method method = Rusherhack$210.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$210.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$210.a(l, l2);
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
                clazz3 = Rusherhack$210.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$210.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$210.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$210.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$210.b(565480696378690L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$210.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$210.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$210.b(565480696378690L, 0L);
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
            if (c == 'O' || c == 'j' || c == '\u00cf' || c == '\u00c1') {
                field = Rusherhack$210.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'O' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'j' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cf' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$210.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'T' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$210.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$210" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$210.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

