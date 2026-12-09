/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.events.game;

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

public final class Game$8
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Game$8 WATER;
    public static final /* enum */ Game$8 ENTITY;
    private static final /* synthetic */ Game$8[] invoke115;
    public static final /* enum */ Game$8 BLOCK;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-3320945547045363231L, -8879405772510783861L, MethodHandles.lookup().lookupClass()).a(156676533788273L);
        long l = a ^ 0x795549AF9053L;
        b = new Object[17];
        c = new String[17];
        Game$8.a();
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
        String string = "\u00e9\u00ca\u00d2G9y\u00a2\u00de\b\u0099\u00edt\u00c5\u00f4<0o\bcj\u00bf|ao\u00ab\u009f";
        int n2 = "\u00e9\u00ca\u00d2G9y\u00a2\u00de\b\u0099\u00edt\u00c5\u00f4<0o\bcj\u00bf|ao\u00ab\u009f".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Game$8.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                ENTITY = new Game$8();
                BLOCK = new Game$8();
                WATER = new Game$8();
                invoke115 = Game$8.invoke130();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ Game$8[] invoke130() {
        long l = a ^ 0x2669C668A8EAL;
        Game$8[] enum_8A3BC9Array = new Game$8[3];
        enum_8A3BC9Array[3 & 4] = ENTITY;
        enum_8A3BC9Array[3 & 5] = BLOCK;
        enum_8A3BC9Array[2] = WATER;
        return enum_8A3BC9Array;
    }

    public static Game$8[] values() {
        long l = a ^ 0x53823C208C17L;
        return (Game$8[])invoke115.clone();
    }

    public static Game$8 valueOf(String string) {
        long l = a ^ 0x3CEAAC13626DL;
        return (Game$8)((Object)Game$8.a("\u00de", Game$8.class, (Object)string, (long)2510182929590969902L, (long)l));
    }

    private Game$8() {
        int n2 = n;
        Game$8 enum_8A3BC9 = this;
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
            case 0 -> 26;
            case 1 -> 21;
            case 2 -> 55;
            case 3 -> 54;
            case 4 -> 28;
            case 5 -> 2;
            case 6 -> 45;
            case 7 -> 43;
            case 8 -> 63;
            case 9 -> 35;
            case 10 -> 32;
            case 11 -> 44;
            case 12 -> 62;
            case 13 -> 48;
            case 14 -> 51;
            case 15 -> 40;
            case 16 -> 25;
            case 17 -> 27;
            case 18 -> 42;
            case 19 -> 17;
            case 20 -> 36;
            case 21 -> 18;
            case 22 -> 39;
            case 23 -> 11;
            case 24 -> 58;
            case 25 -> 53;
            case 26 -> 37;
            case 27 -> 31;
            case 28 -> 57;
            case 29 -> 38;
            case 30 -> 46;
            case 31 -> 60;
            case 32 -> 14;
            case 33 -> 16;
            case 34 -> 56;
            case 35 -> 59;
            case 36 -> 50;
            case 37 -> 0;
            case 38 -> 10;
            case 39 -> 22;
            case 40 -> 20;
            case 41 -> 49;
            case 42 -> 29;
            case 43 -> 33;
            case 44 -> 1;
            case 45 -> 24;
            case 46 -> 61;
            case 47 -> 7;
            case 48 -> 13;
            case 49 -> 8;
            case 50 -> 23;
            case 51 -> 6;
            case 52 -> 4;
            case 53 -> 19;
            case 54 -> 9;
            case 55 -> 30;
            case 56 -> 52;
            case 57 -> 15;
            case 58 -> 3;
            case 59 -> 34;
            case 60 -> 5;
            case 61 -> 41;
            case 62 -> 12;
            default -> 47;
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
        Game$8.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = ":\b\fnK51\u0007\u001d! 7%\u0004";
        objectArray[1] = "6\u0005\u00055+'=\n\u0014zF'=\u0017\u0000";
        objectArray[2] = "l\u000f$w1kg\u000058Lst\u0007<q";
        objectArray[3] = "\u007f\u001c%>?|c\u0006'b%hs\u0005ls!`u\u00006>$d`\u0002lu;l~\u001a1>*h}\u000bl\u02a3";
        objectArray[4] = "s5P0|MZ\fL*~\u0011@\u0018\\)5\u0000D\u0010Z,oMA\u0014O.5\u0006^\u001cQ6hMO\u0018R'5\u02d0\u0013";
        objectArray[5] = "_\u0019;~(9C\u00039\"2-S\u0000r35>UE>94(\u001e)5>>\u0001Q\u0005=7?>r\n/5";
        objectArray[6] = "64[\u0002DE*.Y^^Q:-\u0012OZY<(H\u0002W@0hZIWD,4Y\u0002U_4+]BR\u001e84[\u0002\u007fD<+nIPU+#ROS";
        objectArray[7] = "\u00021%#A\u001e+\b99CB1\u001c):\bS5\u0014/?R\u001e0\u0010:=\bU/\u0018$%U\u001e>\u001c'4\b\u0283b";
        objectArray[8] = "\u001eU?Ms=\u0015Z.\u0002\u00123\u001eQ*X";
        objectArray[9] = "H\u001fp\u0010*eI\u001avP\u0012\u001167\u0007.\u0012a\u001dL1U,`\u0018Jq";
        objectArray[10] = "B$\u001dP\u0019`C!\u001b\u0010!\u0561xwS\u0016\u001e,\u0003r\u0010I\u001a^";
        objectArray[11] = "//5\n5\u0017j)8\tMY\u0013-+\u0013&Ihx6\u0019/u*m5\u001fq\u000e\u007fp?\u0016M";
        objectArray[12] = "\u0003\u000bIl\u0016:\u0002\u000eO,.\u04ea9X\u0007*\u0011vB]Du\u0015";
        objectArray[13] = "50\u0002+-d2;\u0019\"\u001c.\tk\u00075w>r>\u001a?~\u00020+\u00199 ye6\u00130\u001c";
        objectArray[14] = "`5v+68wle\u001b'!o.c\\7H28kt015.>$Yqr4e'\"$o>l\u001b2.scak%w`S";
        objectArray[15] = "wdy!I\u000bva\u007faqj\u0004W\b\u0006q\u000f\"78dO\u000e'1x";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "4Mpp2c5Hv0\n\u0010H~\rQ[]4Mpp2c5Hv0";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Game$8.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Game$8.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Game$8.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Game$8.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Game$8.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Game$8.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Game$8.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Game$8.a(clazz3, string2, clazz2)) != null) {
                    Game$8.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Game$8.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Game$8.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Game$8.b(563452136504299L, 0L);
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
        Method method = Game$8.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Game$8.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Game$8.a(l, l2);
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
                clazz3 = Game$8.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Game$8.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Game$8.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Game$8.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Game$8.b(563452136504299L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Game$8.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Game$8.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Game$8.b(563452136504299L, 0L);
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
            if (c == '\u00eb' || c == 'a' || c == 'l' || c == 'V') {
                field = Game$8.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00eb' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'a' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'l' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Game$8.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00de' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Game$8.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/events/game/Game$8" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Game$8.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

