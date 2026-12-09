/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.events.game.render;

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
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl11;
import org.rusherhack.local.LocalAccess;

public final class Render$30
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Render$30 BOSS_HEALTH;
    public static final /* enum */ Render$30 PORTAL;
    public static final /* enum */ Render$30 POTION_EFFECTS_INVENTORY;
    public static final /* enum */ Render$30 SCREEN_EFFECT;
    public static final /* enum */ Render$30 TEXTURE;
    public static final /* enum */ Render$30 CROSSHAIR;
    public static final /* enum */ Render$30 SCOREBOARD;
    public static final /* enum */ Render$30 TOAST_NOTIFICATION;
    private static final /* synthetic */ Render$30[] N;
    private final int field223;
    public static final /* enum */ Render$30 POTION_EFFECTS;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public static Render$30 decode8(int n) {
        long l = a ^ 0x2DBCBF23DACDL;
        int n2 = n;
        Render$30[] enum_9629E1Array = Render$30.values();
        int n3 = enum_9629E1Array.length;
        String[] stringArray = EventCancellableImpl11.invoke5();
        int n4 = n = 3 >> 2;
        while (n4 < n3) {
            block5: {
                Render$30 enum_9629E1 = enum_9629E1Array[n];
                try {
                    try {
                        n4 = enum_9629E1.field223;
                        if (stringArray == null) continue;
                        if (n4 != n2) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Render$30.a(class_1512);
                    }
                    return enum_9629E1;
                }
                catch (class_151 class_1513) {
                    throw Render$30.a(class_1513);
                }
            }
            n4 = ++n;
        }
        return null;
    }

    private Render$30(int n2) {
        int n3 = n2;
        Render$30 enum_9629E1 = this;
        enum_9629E1.field223 = n3;
    }

    private static /* synthetic */ Render$30[] invoke67() {
        long l = a ^ 0x3A6292E04306L;
        Render$30[] enum_9629E1Array = new Render$30[9];
        enum_9629E1Array[3 ^ 3] = TEXTURE;
        enum_9629E1Array[3 >> 1] = PORTAL;
        enum_9629E1Array[2] = SCREEN_EFFECT;
        enum_9629E1Array[3] = POTION_EFFECTS;
        enum_9629E1Array[4] = SCOREBOARD;
        enum_9629E1Array[5] = CROSSHAIR;
        enum_9629E1Array[6] = BOSS_HEALTH;
        enum_9629E1Array[7] = TOAST_NOTIFICATION;
        enum_9629E1Array[8] = POTION_EFFECTS_INVENTORY;
        return enum_9629E1Array;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static Render$30 valueOf(String string) {
        long l = a ^ 0x1CB46C9DE19FL;
        return (Render$30)((Object)Render$30.b("\u00ba", Render$30.class, (Object)string, (long)-4688721311252773221L, (long)l));
    }

    public static Render$30[] values() {
        long l = a ^ 0x503C736B1E36L;
        return (Render$30[])N.clone();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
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

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x468;
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/events/game/render/Render$30", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Render$30.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Render$30.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/events/game/render/Render$30" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 26;
            case 1 -> 11;
            case 2 -> 49;
            case 3 -> 63;
            case 4 -> 20;
            case 5 -> 42;
            case 6 -> 59;
            case 7 -> 37;
            case 8 -> 60;
            case 9 -> 19;
            case 10 -> 21;
            case 11 -> 39;
            case 12 -> 1;
            case 13 -> 46;
            case 14 -> 18;
            case 15 -> 13;
            case 16 -> 36;
            case 17 -> 15;
            case 18 -> 54;
            case 19 -> 38;
            case 20 -> 53;
            case 21 -> 62;
            case 22 -> 35;
            case 23 -> 23;
            case 24 -> 3;
            case 25 -> 32;
            case 26 -> 6;
            case 27 -> 33;
            case 28 -> 48;
            case 29 -> 24;
            case 30 -> 30;
            case 31 -> 17;
            case 32 -> 25;
            case 33 -> 12;
            case 34 -> 43;
            case 35 -> 45;
            case 36 -> 2;
            case 37 -> 4;
            case 38 -> 9;
            case 39 -> 34;
            case 40 -> 5;
            case 41 -> 10;
            case 42 -> 7;
            case 43 -> 22;
            case 44 -> 57;
            case 45 -> 55;
            case 46 -> 47;
            case 47 -> 41;
            case 48 -> 27;
            case 49 -> 0;
            case 50 -> 44;
            case 51 -> 50;
            case 52 -> 51;
            case 53 -> 40;
            case 54 -> 56;
            case 55 -> 58;
            case 56 -> 8;
            case 57 -> 16;
            case 58 -> 52;
            case 59 -> 28;
            case 60 -> 61;
            case 61 -> 29;
            case 62 -> 31;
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
        Render$30.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = ":Wn5+Q&Mli1E6N'x5M0K}50I%I'~/A;Qz5>E8@'i<J1@{5\u051a";
        objectArray[1] = "{\u0011\u0006\tCQR(\u001a\u0013A\rH<\n\u0010\n\u001cL4\f\u0015PQI0\u0019\u0017\n\u001aV8\u0007\u000fWQG<\u0004\u001e\n\rE3\r\u001eVQ\u0563f";
        objectArray[2] = "*g!L\\n6}#\u0010Fz&~h\u0001Br {2LOk,; \u0007Oo0g#LMt(x'\fJ5$g!Lgo x\u0014\u0007H~7p(\u0001K";
        objectArray[3] = "&r~#\u0019:-}old\">zf%";
        objectArray[4] = "+8hH:\b7\"j\u0014 \u001c'!!\u0005'\u000f!dl\t%\u0010%$kH-\u0005'/\u007f\u0012!\u0012*9!%'\u0010)+a\u0002\r\u0005'/\u007f\u0012!\u0012*";
        objectArray[5] = ",\u0005QF+m'\n@\t@o3\t";
        objectArray[6] = "\u0006Ug7KJ\rZvx&J\rGb";
        objectArray[7] = "M\u000eq\t&'d7m\u0013${~#}\u0010ojz+{\u00155'\u007f/n\u0017ol`'p\u000f2'q#s\u001eo{s,z\u001e3'\u0555y";
        objectArray[8] = Integer.TYPE;
        Render$30.f[8] = "java/lang/Integer";
        objectArray[9] = "Xc}3\u000b:Xcjo\u00075B(jq\u0007 EY8(W";
        objectArray[10] = "=-}Tob\u0014\u0014aNm>\u000e\u0000qM&/\n\bwH|b\u000f\fbJ&)\u0010\u0004|R{b\u0001\u0000\u007fC&>\u0003\u000fvCzb\u0525Z";
        objectArray[11] = "\r{ \u001f\u001d,\u0011a\"C\u00078\u0001biR\u00030\u0007g3\u001f\u00064\u0012eiT\u0019<\f}4\u001f\b8\u000fliC\n7\u0006l5\u001f\u0219";
        objectArray[12] = "d9\u0012\u0012Sr\u0011\u0019\u0019\u001dB=l\u0001\n\u001aKt\u0004";
        objectArray[13] = "r\"-h{\ry-<'\u001a\u0003r&8}";
        objectArray[14] = "\u00074Ixy\u0017\u0006r\u001bHV4{P,\bT/f\u000bLw#^XrM1q";
        objectArray[15] = "zP\u001f\u0011;o{\u0016M!\u0003[\u00113|{\u0012\u0016zP\u001f\u0011;o{\u0016M";
        objectArray[16] = "SC/L\u001c\u000bR\u0005}|#921\\:/?&2\\7$rSC/L\u001c\u000bR\u0005}";
        objectArray[17] = "o(+\u000bO*nny;\u0226Sj-v\\Kc,hl[";
        objectArray[18] = " (|\u000ev\u0005!n.>J;AK\u000bz\u0012G$)rZkFb{";
        objectArray[19] = "E\u0004Sl\u0007]DB\u0001\\8o9a \u0016$m$wmg\\\u001aN_\u0014f\u001aH";
        objectArray[20] = "\u0010|\u0010\u0018|J\u0011:B(^3\u0014(SA{\u0002\u001azJI";
        objectArray[21] = "\u0019\u0013<{E\u0012\u0018UnKHk\u001cHd2QSBP{6!UFJ{;\u0019\u000b^U\u007fK";
        objectArray[22] = "LR9\u001a\u001d9M\u0014k*\u02ed@H\u0006zC\u001aqFTcKy";
        objectArray[23] = "\ng'2G/\u000b!u\u0002\u007f\u0011x\u0003EUe\u0011m\u0019WCh\u001fm\u0019^D#m\u000ef)fZlH4";
        objectArray[24] = "\u0004\u0002!\u001bq7\u0006\u00180\u0017\u0017`=Yr\u0017e4Y\u0004?KzL\u0007\\ \bo(Z\u0011|\u0017\u0017";
        objectArray[25] = "\u001f5\u001a\u0018Y\u001cEn\t\u001be\u0006M4\u001f\u0010\"\u0016$lSG\u0005\u0016\u001d7\u0001E\u0005x\u001eo\u000f\u000f\u001d\u001cC\"S\u0010eCA(\u0007A\u0001\u0019\u001a;\u0004}";
        objectArray[26] = "HV^ om\u001c\u0015P`\u00160r\u0011\b=dd\u0016LEa{\u001cH\u0014Z\"nx\u0015Y\u0006=\u0016";
        objectArray[27] = "\u000fjc9Lt\u000e,1\tpJh\u0014\u001aO\u007f@z\u001b\u0010BtVc\u0014\u001bWeKh\u0012\u0007X(6\u000bkmmQ7M9";
        objectArray[28] = "DEJ.K\u0015E\u0003\u0018\u001eQ\u0005\u001b\u0007\u0019e/S\u0014\u0007\u001d}\u001e]F\u001e\u0015\u001e";
        objectArray[29] = "4\u0005C 0G5C\u0011\u0010\u001eyTa*P\u0019wKf=\u0010o\u00011\n\u0019inGc";
        objectArray[30] = "!\u0018\nX6O ^Xh\nqFfs.\u0005{Tiy#\u000em\u001a\u001c\u000bVbRc\u001dM\u0004";
        Object[] objectArray2 = objectArray;
        objectArray[31] = "hZLz)H9\u0019\u001fkU\u00a7XW\no)\tg\u0005\u0017&0s";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Render$30.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                Render$30.e[n] = clazz = Class.forName(f[n]);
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
        Field field = Render$30.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Render$30.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Render$30.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = Render$30.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Render$30.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Render$30.a(clazz3, string2, clazz2)) != null) {
                    Render$30.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Render$30.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Render$30.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Render$30.b(956327072004737L, 0L);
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
        Method method = Render$30.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Render$30.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Render$30.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = Render$30.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Render$30.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Render$30.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Render$30.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Render$30.b(956327072004737L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Render$30.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Render$30.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Render$30.b(956327072004737L, 0L);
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
            if (c == '\u00f0' || c == 'i' || c == '\u00de' || c == '\u00f1') {
                field = Render$30.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f0' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'i' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00de' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Render$30.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'E' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ba' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Render$30.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/events/game/render/Render$30" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Render$30.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Render$30.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

