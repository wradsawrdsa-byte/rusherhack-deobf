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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class LagReducer
extends ToggleableModule {
    public static LagReducer field254;
    public static final NumberSetting<Integer> method31;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(7910992954110459909L, -11313965795640571L, MethodHandles.lookup().lookupClass()).a(28423196336762L);
        long l = a ^ 0x357ACBFC26B5L;
        f = new Object[18];
        g = new String[18];
        LagReducer.b();
        e = new HashMap(13);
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
        String string = "\u00a99\u00d6\u0097\u00d9\u00fd Y\u0097\u00b9\th\u00f4T\u0016d \u009d\u00a4\u00b2U\u001b\u00ae\t|\u00e3\u00ee\u00d3\u00983\u00de\u00ae\u0002\u00bb\u00d2L\u0003}\u00f4\u001f\u0014\u0091\u00d2\u00d2\u00ab\u00c3QO XK\u0005c\u00e68\u0000i\u00e8\u00ec\u00ce\u008d+\u0094\u0019Ht\u0092-Wv\\h\u000b\u00c1q\u008f\u0091\u00d0\u00f6`[\u00f8\u0005X%G\u0082#R\u009cbHp\u009f-\u00d88\u0088\u00eb\r=\u00e5\u00d6Y\u0014\u00ed\u0087{\u00af\u00a8`\u00b5Vor9\u001e\u00aa<\u00be&\u00ab#\u00b7\u0093%o\u00bb;\u00cc\u0087\u0091I\u00d9\u00d1\u00c9|\u0017";
        int n2 = "\u00a99\u00d6\u0097\u00d9\u00fd Y\u0097\u00b9\th\u00f4T\u0016d \u009d\u00a4\u00b2U\u001b\u00ae\t|\u00e3\u00ee\u00d3\u00983\u00de\u00ae\u0002\u00bb\u00d2L\u0003}\u00f4\u001f\u0014\u0091\u00d2\u00d2\u00ab\u00c3QO XK\u0005c\u00e68\u0000i\u00e8\u00ec\u00ce\u008d+\u0094\u0019Ht\u0092-Wv\\h\u000b\u00c1q\u008f\u0091\u00d0\u00f6`[\u00f8\u0005X%G\u0082#R\u009cbHp\u009f-\u00d88\u0088\u00eb\r=\u00e5\u00d6Y\u0014\u00ed\u0087{\u00af\u00a8`\u00b5Vor9\u001e\u00aa<\u00be&\u00ab#\u00b7\u0093%o\u00bb;\u00cc\u0087\u0091I\u00d9\u00d1\u00c9|\u0017".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = LagReducer.a(byArray3).intern();
            if ((n4 += n3) >= n2) break;
            n3 = string.charAt(n4);
        }
        b = stringArray;
        c = new String[3];
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray5 = byArray5;
            byArray5[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n6 = 0;
        String string2 = "A\u00e9\u0001}17\u00bd\u0012]n2\u00c8\u00b6\u00f9\u00e6\u008e";
        int n7 = "A\u00e9\u0001}17\u00bd\u0012]n2\u00c8\u00b6\u00f9\u00e6\u008e".length();
        int n8 = 0;
        do {
            byte[] byArray6 = string2.substring(n8, n8 += 8).getBytes("ISO-8859-1");
            int n9 = n6++;
            long l2 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n9] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[2] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n8 < n7);
        long unused0 = 0x31350AF3F5FA2F4L ^ l;
        method31 = new NumberSetting<Integer>("FpsCap", (int)lArray[0], 5, (int)lArray[1]).clampMin();
    }

    public LagReducer() {
        super("LagReducer", "Limits your FPS when you are not tabbed into the game", ModuleCategory.MISC);
        long l = a ^ 0x5DFD4AC1B70DL;
        LagReducer module_8F57E9 = this;
        long unused0 = 0x1F80B564EC5A8FFEL ^ l;
        long unused1 = 0x3EF7A8EC4320641AL ^ l;
        field254 = module_8F57E9;
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[3 ^ 3] = method31;
        module_8F57E9.registerSettings(settingArray);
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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1073;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/LagReducer", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes("ISO-8859-1");
            LagReducer.c[n2] = LagReducer.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = LagReducer.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/LagReducer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 57;
            case 1 -> 9;
            case 2 -> 63;
            case 3 -> 40;
            case 4 -> 45;
            case 5 -> 53;
            case 6 -> 51;
            case 7 -> 17;
            case 8 -> 44;
            case 9 -> 49;
            case 10 -> 15;
            case 11 -> 46;
            case 12 -> 61;
            case 13 -> 12;
            case 14 -> 5;
            case 15 -> 25;
            case 16 -> 33;
            case 17 -> 31;
            case 18 -> 48;
            case 19 -> 42;
            case 20 -> 10;
            case 21 -> 7;
            case 22 -> 50;
            case 23 -> 37;
            case 24 -> 2;
            case 25 -> 52;
            case 26 -> 11;
            case 27 -> 27;
            case 28 -> 41;
            case 29 -> 54;
            case 30 -> 59;
            case 31 -> 3;
            case 32 -> 21;
            case 33 -> 34;
            case 34 -> 4;
            case 35 -> 29;
            case 36 -> 35;
            case 37 -> 56;
            case 38 -> 8;
            case 39 -> 60;
            case 40 -> 24;
            case 41 -> 18;
            case 42 -> 20;
            case 43 -> 43;
            case 44 -> 58;
            case 45 -> 30;
            case 46 -> 47;
            case 47 -> 22;
            case 48 -> 23;
            case 49 -> 36;
            case 50 -> 14;
            case 51 -> 62;
            case 52 -> 1;
            case 53 -> 55;
            case 54 -> 32;
            case 55 -> 6;
            case 56 -> 38;
            case 57 -> 0;
            case 58 -> 19;
            case 59 -> 16;
            case 60 -> 39;
            case 61 -> 13;
            case 62 -> 28;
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
        LagReducer.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "\u0017\r3Ipy\u000b\u00171\u0015jm\u001b\u0014z\u0004ne\u001d\u0011 Ic|\u0011Q2\u0002cx\r\r1Ioc\u001c\n8\u0002,A\u0017\u001b!\u000bgO\u0019\u000b1\u0000m~\u0001";
        objectArray[1] = "8Ik80\u0016$Sid*\u00024P\"u.\n2Ux8+\u000e'W\"\u0104";
        objectArray[2] = "\u0013RjAY1\u000fHh\u001dC%\u001fK#\fG-\u0019NyAJ4\u0015\u000ek\nJ0\tRhAF+\u0018Ua\n\u0005\t\u0013Dx\u0003N";
        objectArray[3] = "}&\u0001b}|T\u001f\u001dx\u007f N\u000b\r{41I\u0018\u000b>i7R\u001e\u0007~}|u\u000f\u001ads<AQ";
        objectArray[4] = Void.TYPE;
        LagReducer.g[4] = "java/lang/Void";
        objectArray[5] = "z@\u0018;EofZ\u001ag_{vYQvXhp\u001c\fpCn|\\\u0018;yoxP\u001agd\u007faF\u0016{P";
        objectArray[6] = "Qf\u0018\u0000P\u0019Zi\tO7\u001bOb\t\u0004\f";
        objectArray[7] = Integer.TYPE;
        LagReducer.g[7] = "java/lang/Integer";
        objectArray[8] = "\b\\EMT\u0000\u0014FG\u0011N\u0014\u0004E\f\u0000J\u001c\u0002@VMG\u0005\u000e\u0000W\n\b\u0002\u000e@F\fQ[0GL\u0007I\u0002$AL\u0017C\u001b\u0013fC\rB\u0019\u0002\\`\u0002U\u0010";
        objectArray[9] = "irtE%,b}e\nX4qzlC";
        objectArray[10] = " /(\u0000\u0010b+ 9Oql +=\u0015";
        objectArray[11] = "c\u0001jO?\u0003b\u0015o-\u0277>c\u0001jO?\u0003b\u0015o";
        objectArray[12] = "D7SD%uG+\u0018CYa\u00105\t\\%v\u0007\u0001\u0005[%z\u001b5\u0013'cc\u0012>\bF0}\u001d#h\u001cbq\u0012(\u0005M2$DZ";
        objectArray[13] = "anz\u007fGW3?}p6F44b`qV]m \u007fJG;<}q[8anz\u007fGW3?}p6";
        objectArray[14] = "\n\u001eaQ7]\u000b\nd3\u0233`M\u001dc\u000e5QL\u0002<X";
        objectArray[15] = "%!:G7Xu&g.\u0015!G\t^\u00173\u0004u%fG4Y";
        objectArray[16] = "\u0004\u0017x]&\bYD7^DN9K`\u000f4\u001d[\u00165_6b\u0007\u001cf\u0010;\u0000ZI6\u0012D";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "\"hV)J\b#w\t\u007f5R}d\rlpX\u007f\rSq\u000b\u0004f<RnTR\u0019";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = LagReducer.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                LagReducer.f[n] = clazz = Class.forName(g[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field o(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field p(Class clazz, String string, Class clazz2) {
        Field field = LagReducer.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = LagReducer.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = LagReducer.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = LagReducer.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = LagReducer.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = LagReducer.o(clazz3, string2, clazz2)) != null) {
                    LagReducer.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = LagReducer.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        LagReducer.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = LagReducer.D(764464712379948L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method o(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method p(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = LagReducer.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = LagReducer.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = LagReducer.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = LagReducer.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = LagReducer.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = LagReducer.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        LagReducer.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = LagReducer.D(764464712379948L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = LagReducer.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        LagReducer.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = LagReducer.D(764464712379948L, 0L);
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

    private static MethodHandle h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e6' || c == '\u00ea' || c == 'a' || c == '\u00d4') {
                field = LagReducer.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e6' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ea' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'a' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = LagReducer.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fe' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = LagReducer.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/LagReducer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(LagReducer.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle1() {
        try {
            return MethodHandles.lookup().findStatic(LagReducer.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

