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

public final class Rusherhack$200
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$200[] method52;
    public static final /* enum */ Rusherhack$200 SELF;
    public static final /* enum */ Rusherhack$200 HOLES;
    public static final /* enum */ Rusherhack$200 PLAYERS;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private static /* synthetic */ Rusherhack$200[] method41() {
        long l = a ^ 0x557B6CFB202DL;
        Rusherhack$200[] enum_4F45C5Array = new Rusherhack$200[3];
        enum_4F45C5Array[3 & 4] = PLAYERS;
        enum_4F45C5Array[5 >> 2] = HOLES;
        enum_4F45C5Array[2] = SELF;
        return enum_4F45C5Array;
    }

    public static Rusherhack$200[] values() {
        long l = a ^ 0x677B8D255F48L;
        return (Rusherhack$200[])method52.clone();
    }

    private Rusherhack$200() {
        int n2 = n;
        Rusherhack$200 enum_4F45C5 = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-3538861372085186871L, 7945031853246006617L, MethodHandles.lookup().lookupClass()).a(80697942297443L);
        long l = a ^ 0x39B06C948E03L;
        b = new Object[17];
        c = new String[17];
        Rusherhack$200.a();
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
        String string = "kTU=\u0001\u000e[\u00d0\b\u00bd%\u0092\u00cf\u00f9\u00121\u00c9\b\u00e2\u0096\"KS|\u00fc\u001f";
        int n2 = "kTU=\u0001\u000e[\u00d0\b\u00bd%\u0092\u00cf\u00f9\u00121\u00c9\b\u00e2\u0096\"KS|\u00fc\u001f".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$200.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                PLAYERS = new Rusherhack$200();
                HOLES = new Rusherhack$200();
                SELF = new Rusherhack$200();
                method52 = Rusherhack$200.method41();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$200 valueOf(String string) {
        long l = a ^ 0x644F884D1E69L;
        return (Rusherhack$200)((Object)Rusherhack$200.a("\u00de", Rusherhack$200.class, (Object)string, (long)1545370835058749209L, (long)l));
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
            case 0 -> 51;
            case 1 -> 32;
            case 2 -> 30;
            case 3 -> 62;
            case 4 -> 9;
            case 5 -> 0;
            case 6 -> 59;
            case 7 -> 44;
            case 8 -> 45;
            case 9 -> 29;
            case 10 -> 18;
            case 11 -> 39;
            case 12 -> 63;
            case 13 -> 15;
            case 14 -> 24;
            case 15 -> 40;
            case 16 -> 33;
            case 17 -> 36;
            case 18 -> 25;
            case 19 -> 54;
            case 20 -> 61;
            case 21 -> 1;
            case 22 -> 17;
            case 23 -> 57;
            case 24 -> 37;
            case 25 -> 2;
            case 26 -> 22;
            case 27 -> 23;
            case 28 -> 16;
            case 29 -> 13;
            case 30 -> 55;
            case 31 -> 8;
            case 32 -> 38;
            case 33 -> 7;
            case 34 -> 41;
            case 35 -> 56;
            case 36 -> 5;
            case 37 -> 53;
            case 38 -> 31;
            case 39 -> 20;
            case 40 -> 28;
            case 41 -> 60;
            case 42 -> 14;
            case 43 -> 11;
            case 44 -> 50;
            case 45 -> 27;
            case 46 -> 21;
            case 47 -> 12;
            case 48 -> 52;
            case 49 -> 48;
            case 50 -> 4;
            case 51 -> 43;
            case 52 -> 34;
            case 53 -> 42;
            case 54 -> 46;
            case 55 -> 47;
            case 56 -> 6;
            case 57 -> 3;
            case 58 -> 19;
            case 59 -> 58;
            case 60 -> 26;
            case 61 -> 35;
            case 62 -> 49;
            default -> 10;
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
        Rusherhack$200.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u000fyr\r>g\u0013cpQ$s\u0003`;@ {\u0005ea\r%\u007f\u0010g;\u0430";
        objectArray[1] = "\u000b\r<U\u0000\f\"4 O\u0002P8 0LIA<(6I\u0013\f9,#KI\u0431k";
        objectArray[2] = "\u0018l%i\u0001X\u0004v'5\u001bL\u0014ul$\u001c_\u00120'1\u0016C\u0003012\u0011^\u0014l+%\u0016\u0003$k 4\u0010_\u001e|'51L\u0004{";
        objectArray[3] = "Rx4/m\u0004Yw%`\u0010\u001cJp,)";
        objectArray[4] = "\u0001&^kNY\u001d<\\7TM\r?\u0017&PE\u000b:Mk]\\\u0007z_ ]X\u001b&\\k_C\u00039X+X\u0002\u000f&^kyB\r<X+H~\u000b2\\7YB\r1";
        objectArray[5] = "\u0005J|&@R,s`<B\u000e6gp?\t\u001f2ov:SR7kc8\t\u046fe";
        objectArray[6] = "\u000eK`9m%\u0005Dqv\u0006'\u0011G";
        objectArray[7] = "Z1tJT Q>e\u00059 Q#q";
        objectArray[8] = "8J\u000f3)d3E\u001e|Hj8N\u001a&";
        objectArray[9] = "*H\u00121\u0019=(S\u0003\\9K\u0001tx3\u0010l(AC1\u000b}";
        objectArray[10] = "DOLE*\u001dFT](\u0011aop}(>TAP]\u0013<OP";
        objectArray[11] = "\u0015\u0011<k(9\u0017\n-\u0006\u0543\u0002A\u0005?hji\u0003\r/v";
        objectArray[12] = "W\u0000tY\u0007xU\u001be4\u0475C\u0003\u0014wZE(A\u001cgD|";
        objectArray[13] = "hkhN\t</es\rl.=hs\u0012+>T1dG\u0015,+itC\u0012Pnfr\u0006\u0005,jhe\u001ell3j?\u001a\u0000+=q|\u007f";
        objectArray[14] = "N\u001e,\u0013M>L\u0005=~nAh=\u000b$m\u0005N\u001e,\u0013M>L\u0005=";
        objectArray[15] = "nsM\tv%d0C\\OdTpMD6!(tCS.Hn [A&4j.LYO";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "2LlE\u0016=4O=Cj\u007f\tIjV\u0013:uMdA\u000bS3\u0019|S\u0003/7\u0017kKj";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$200.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$200.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$200.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$200.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$200.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$200.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$200.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$200.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$200.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$200.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$200.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$200.b(587769482347400L, 0L);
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
        Method method = Rusherhack$200.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$200.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$200.a(l, l2);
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
                clazz3 = Rusherhack$200.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$200.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$200.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$200.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$200.b(587769482347400L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$200.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$200.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$200.b(587769482347400L, 0L);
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
            if (c == 'J' || c == '\u00fa' || c == '\u00d9' || c == 'U') {
                field = Rusherhack$200.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'J' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fa' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$200.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'W' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00de' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$200.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$200" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$200.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

