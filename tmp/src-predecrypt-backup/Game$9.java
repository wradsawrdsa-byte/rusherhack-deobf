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

public final class Game$9
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Game$9[] field230;
    public static final /* enum */ Game$9 RAINSNOW;
    public static final /* enum */ Game$9 THUNDER;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(2640406268195936260L, 8648641298594593546L, MethodHandles.lookup().lookupClass()).a(62543237841471L);
        long l = a ^ 0x3A58F238AA24L;
        b = new Object[16];
        c = new String[16];
        Game$9.a();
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
        String string = "\u00ad\u00b2\u00d2\u0013\u00fa\u00ea\u0004\u00b8\u0010@\u00a9=\u001a\u00b9\u0090\u0018\u00ad\u00aa^\u00e6\u00f9\u0090\u00ba\u009aU";
        int n2 = "\u00ad\u00b2\u00d2\u0013\u00fa\u00ea\u0004\u00b8\u0010@\u00a9=\u001a\u00b9\u0090\u0018\u00ad\u00aa^\u00e6\u00f9\u0090\u00ba\u009aU".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Game$9.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                RAINSNOW = new Game$9();
                THUNDER = new Game$9();
                field230 = Game$9.field275();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ Game$9[] field275() {
        long l = a ^ 0x206296A24E5FL;
        Game$9[] enum_E21A9EArray = new Game$9[2];
        enum_E21A9EArray[3 >> 2] = RAINSNOW;
        enum_E21A9EArray[4 ^ 5] = THUNDER;
        return enum_E21A9EArray;
    }

    private Game$9() {
        int n2 = n;
        Game$9 enum_E21A9E = this;
    }

    public static Game$9 valueOf(String string) {
        long l = a ^ 0xACEF9A5F694L;
        return (Game$9)((Object)Game$9.a("\u00f5", Game$9.class, (Object)string, (long)1052760280176076801L, (long)l));
    }

    public static Game$9[] values() {
        long l = a ^ 0x6E2485D63FBFL;
        return (Game$9[])field230.clone();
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
            case 0 -> 13;
            case 1 -> 11;
            case 2 -> 26;
            case 3 -> 58;
            case 4 -> 28;
            case 5 -> 41;
            case 6 -> 55;
            case 7 -> 54;
            case 8 -> 25;
            case 9 -> 2;
            case 10 -> 36;
            case 11 -> 22;
            case 12 -> 52;
            case 13 -> 7;
            case 14 -> 1;
            case 15 -> 3;
            case 16 -> 30;
            case 17 -> 21;
            case 18 -> 8;
            case 19 -> 34;
            case 20 -> 23;
            case 21 -> 51;
            case 22 -> 15;
            case 23 -> 38;
            case 24 -> 33;
            case 25 -> 20;
            case 26 -> 27;
            case 27 -> 57;
            case 28 -> 0;
            case 29 -> 9;
            case 30 -> 39;
            case 31 -> 53;
            case 32 -> 18;
            case 33 -> 12;
            case 34 -> 47;
            case 35 -> 45;
            case 36 -> 49;
            case 37 -> 37;
            case 38 -> 14;
            case 39 -> 60;
            case 40 -> 24;
            case 41 -> 59;
            case 42 -> 43;
            case 43 -> 4;
            case 44 -> 5;
            case 45 -> 50;
            case 46 -> 6;
            case 47 -> 63;
            case 48 -> 16;
            case 49 -> 10;
            case 50 -> 35;
            case 51 -> 48;
            case 52 -> 29;
            case 53 -> 31;
            case 54 -> 40;
            case 55 -> 44;
            case 56 -> 62;
            case 57 -> 46;
            case 58 -> 32;
            case 59 -> 56;
            case 60 -> 61;
            case 61 -> 17;
            case 62 -> 19;
            default -> 42;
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
        Game$9.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "FZz\nQJZ@xVK^JC3GOVLFi\nJRYD3AUZG\\n\nD^DM3\u0263";
        objectArray[1] = "\u0001\u0017D21N(.X(3\u00122:H+x\u000362N.\"N36[,x\u0005,>E4%N=:F%x\u0227a";
        objectArray[2] = "\f\u0007r\u0003Y;\u0007\bcL29\u0013\u000b";
        objectArray[3] = "[L-\u001a\u000b\u001aPC<Uf\u001aP^(";
        objectArray[4] = "$%t\u0014\u0003h/*e[~p<-l\u0012";
        objectArray[5] = "}F\u001d9\u00101a\\\u001fe\n%q_Tt\u000e-wZ\u000e9\u000b)bXTe\u0007*vQ\b9\u020f";
        objectArray[6] = "#olA!\u001e\nVp[#B\u0010B`XhS\u0014Jf]2\u001e\u0011Ns_hU\u000eFmG5\u001e\u001fBnVh\u0277C";
        objectArray[7] = "D,J\u0000OMX6H\\UYH5\u0003MQQN0Y\u0000\\HBpKK\\L^,H\u0000^WF3L@Y\u0016J,J\u0000\u007fTD=F|X^N,H@^]";
        objectArray[8] = "\u0002\\-_4p\tS<\u0010U~\u0002X8J";
        objectArray[9] = "\u000fYQJ2BXOPIP\u02004\u001aJ\\j\u0015\u000f[KL %\u000e[N\u0019`\u001eOZ^SP";
        objectArray[10] = "\u00005\u0019\u0012ZX\u0002!]/\u0269c\u0001-OH]\r\u0002tY\u00178";
        objectArray[11] = ".\u0017_\u001eT\f,\u0003\u001b#jwN./nl7.\u0017_\u001eT\f,\u0003\u001b";
        objectArray[12] = "x\u0003U(]7z\u0017\u0011\u0015\u0227\fy\u001b\u0003rZbzB\u0015-";
        objectArray[13] = "\b\u0012HD5gA\n\u001b\u0002EhX\t^\u0015\u0002x1WGI#w\u0000\t\u001eG4\u0016\u000b\u0016\\Bu-J\u0017L\bE/N\u0006\u001f\b4fVUYx";
        objectArray[14] = "<\u0004\"\txg>\u0010f4@\u0015@=Er]\u0003\u0001Fa\b'>:DuL";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\u001e*V\"p\u001c^wE3KK# F-qW\u0018aG=;g\u0019aBh{\\X`R\"K";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Game$9.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Game$9.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Game$9.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Game$9.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Game$9.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Game$9.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Game$9.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Game$9.a(clazz3, string2, clazz2)) != null) {
                    Game$9.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Game$9.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Game$9.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Game$9.b(580703720217400L, 0L);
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
        Method method = Game$9.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Game$9.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Game$9.a(l, l2);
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
                clazz3 = Game$9.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Game$9.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Game$9.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Game$9.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Game$9.b(580703720217400L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Game$9.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Game$9.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Game$9.b(580703720217400L, 0L);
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
            if (c == 'l' || c == '\u00fb' || c == 'C' || c == '\u00f1') {
                field = Game$9.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'l' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fb' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'C' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Game$9.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'U' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Game$9.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/events/game/Game$9" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Game$9.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

