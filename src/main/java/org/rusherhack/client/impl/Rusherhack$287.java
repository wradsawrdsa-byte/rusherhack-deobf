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

public final class Rusherhack$287
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$287 DYNAMIC;
    private static final /* synthetic */ Rusherhack$287[] field314;
    public static final /* enum */ Rusherhack$287 STATIC;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-151000345978690999L, 2293888829096388044L, MethodHandles.lookup().lookupClass()).a(242457446687663L);
        long l = a ^ 0x3260EA60C8BFL;
        b = new Object[16];
        c = new String[16];
        Rusherhack$287.a();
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
        String string = "=\u00e9\u00d0_f\u0007\u00f3\u00bb\b\u001fd\u00a6\u008c\u0005\u0002C\u00c8";
        int n2 = "=\u00e9\u00d0_f\u0007\u00f3\u00bb\b\u001fd\u00a6\u008c\u0005\u0002C\u00c8".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$287.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                DYNAMIC = new Rusherhack$287();
                STATIC = new Rusherhack$287();
                field314 = Rusherhack$287.field439();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$287 valueOf(String string) {
        long l = a ^ 0xE28B3378933L;
        return (Rusherhack$287)((Object)Rusherhack$287.a("T", Rusherhack$287.class, (Object)string, (long)7777397812842467464L, (long)l));
    }

    public static Rusherhack$287[] values() {
        long l = a ^ 0x4998DBF923DEL;
        return (Rusherhack$287[])field314.clone();
    }

    private static /* synthetic */ Rusherhack$287[] field439() {
        long l = a ^ 0x12AE2F2B940FL;
        Rusherhack$287[] enum_D3F810Array = new Rusherhack$287[2];
        enum_D3F810Array[3 >> 2] = DYNAMIC;
        enum_D3F810Array[2 ^ 3] = STATIC;
        return enum_D3F810Array;
    }

    private Rusherhack$287() {
        int n2 = n;
        Rusherhack$287 enum_D3F810 = this;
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
            case 0 -> 16;
            case 1 -> 2;
            case 2 -> 44;
            case 3 -> 54;
            case 4 -> 31;
            case 5 -> 61;
            case 6 -> 24;
            case 7 -> 26;
            case 8 -> 13;
            case 9 -> 20;
            case 10 -> 4;
            case 11 -> 37;
            case 12 -> 46;
            case 13 -> 51;
            case 14 -> 39;
            case 15 -> 10;
            case 16 -> 29;
            case 17 -> 50;
            case 18 -> 45;
            case 19 -> 47;
            case 20 -> 15;
            case 21 -> 63;
            case 22 -> 36;
            case 23 -> 33;
            case 24 -> 12;
            case 25 -> 53;
            case 26 -> 58;
            case 27 -> 22;
            case 28 -> 0;
            case 29 -> 1;
            case 30 -> 40;
            case 31 -> 23;
            case 32 -> 34;
            case 33 -> 42;
            case 34 -> 38;
            case 35 -> 14;
            case 36 -> 56;
            case 37 -> 6;
            case 38 -> 17;
            case 39 -> 49;
            case 40 -> 7;
            case 41 -> 11;
            case 42 -> 48;
            case 43 -> 60;
            case 44 -> 62;
            case 45 -> 57;
            case 46 -> 35;
            case 47 -> 25;
            case 48 -> 21;
            case 49 -> 28;
            case 50 -> 3;
            case 51 -> 32;
            case 52 -> 59;
            case 53 -> 5;
            case 54 -> 52;
            case 55 -> 55;
            case 56 -> 19;
            case 57 -> 27;
            case 58 -> 8;
            case 59 -> 41;
            case 60 -> 43;
            case 61 -> 30;
            case 62 -> 9;
            default -> 18;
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
        Rusherhack$287.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u001agi&y<\u0006}kzc(\u0016~ kg \u0010{z&b$\u0005y \u01d7";
        objectArray[1] = "J5=2\r7c\f!(\u000fky\u00181+Dz}\u00107.\u001e7x\u0014\",D\u01c6*";
        objectArray[2] = "\"\u0017E`tK>\rG<n_.\u000e\f-iL(KC oS,\u0011K!h\u0010\f\u000bK#gJ$\nL";
        objectArray[3] = "pZ\re@s{U\u001c*=khR\u0015c";
        objectArray[4] = "**\bGim60\n\u001bsy&3A\ntj v\u0001\u0006oq#1\f\boq*6A\u001dbh v!\u0006oq#1\f\boq*6";
        objectArray[5] = "\u0002\u000fOzA[+6S`C\u00071\"Cc\b\u00165*EfR[0.Pd\b\u01aab";
        objectArray[6] = "\u0013\u001eEMaK\u0018\u0011T\u0002\nI\f\u0012";
        objectArray[7] = "\u0018XWX(\u0015\u0013WF\u0017E\u0015\u0013JR";
        objectArray[8] = "r\u0017U*Xay\u0018De9or\u0013@?";
        objectArray[9] = "5I`m[#7V!\u0010.\u0017HaUQ)F5I`m[#7V!";
        objectArray[10] = "\u000f}&IMX\rbg4\u0460=\u000f`jV\u0004GKrjQt";
        objectArray[11] = "Zn~W2\u0011Xq?*\u0298tZs2H{\u000e\u001ea2O";
        objectArray[12] = "O\"\"e\u0007{\f9#9a3vbq3Z.Ii)g\u0018\u001fLf%bP G>q a";
        objectArray[13] = "W6d\tGCR=%\u0002?\u000bm~j\u0006\u0004\u0016Ru2RF'Wz>W\u000e\u0018\\\"j\u0015?";
        objectArray[14] = "i\u00147^\u0001.)\u0019b\u0014x)<\u0010q\u0002?9UI<\u0014\u0007h2E0W\u001bWoJfTIhd\u00122\u0016xk5O=\u0016\u0001+8\u001awo";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "zk\u0002}h\u0014xtC\u0000\n-\bV3KQJ z\u000f94H?;";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$287.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$287.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$287.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$287.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$287.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$287.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$287.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$287.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$287.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$287.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$287.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$287.b(578836150376003L, 0L);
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
        Method method = Rusherhack$287.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$287.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$287.a(l, l2);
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
                clazz3 = Rusherhack$287.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$287.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$287.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$287.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$287.b(578836150376003L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$287.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$287.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$287.b(578836150376003L, 0L);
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
            if (c == '\u00e4' || c == 'y' || c == 'h' || c == '\u00a3') {
                field = Rusherhack$287.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e4' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'y' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'h' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$287.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'T' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$287.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$287" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$287.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

