/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils.objects;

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

public final class PlayerRelation$State
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ PlayerRelation$State NEUTRAL;
    public static final /* enum */ PlayerRelation$State ENEMY;
    private static final /* synthetic */ PlayerRelation$State[] invoke7;
    public static final /* enum */ PlayerRelation$State FRIEND;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private static /* synthetic */ PlayerRelation$State[] invoke83() {
        long l = a ^ 0x64B9D9BDEF36L;
        PlayerRelation$State[] playerRelation$StateArray = new PlayerRelation$State[3];
        playerRelation$StateArray[3 ^ 3] = FRIEND;
        playerRelation$StateArray[3 & 5] = ENEMY;
        playerRelation$StateArray[2] = NEUTRAL;
        return playerRelation$StateArray;
    }

    public static PlayerRelation$State valueOf(String string) {
        long l = a ^ 0x8A78B7CE0BL;
        return (PlayerRelation$State)((Object)PlayerRelation$State.a("$", PlayerRelation$State.class, (Object)string, (long)5569795897641012458L, (long)l));
    }

    private PlayerRelation$State() {
        int n2 = n;
        PlayerRelation$State playerRelation$State = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(6965096223966268906L, -8344126810047337805L, MethodHandles.lookup().lookupClass()).a(25380960321967L);
        long l = a ^ 0x41192F3FFF48L;
        b = new Object[17];
        c = new String[17];
        PlayerRelation$State.a();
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
        String string = "\r\u00a3\u0007\u00ebR\u00d4\u0092n\b\u0088;\u001e\u00c4\u00eev\u00a0a\bC\u00db\u00e9\u00e1\u00de\u001ea\u00d9";
        int n2 = "\r\u00a3\u0007\u00ebR\u00d4\u0092n\b\u0088;\u001e\u00c4\u00eev\u00a0a\bC\u00db\u00e9\u00e1\u00de\u001ea\u00d9".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = PlayerRelation$State.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                FRIEND = new PlayerRelation$State();
                ENEMY = new PlayerRelation$State();
                NEUTRAL = new PlayerRelation$State();
                invoke7 = PlayerRelation$State.invoke83();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static PlayerRelation$State[] values() {
        long l = a ^ 0x242CFF8C7EBFL;
        return (PlayerRelation$State[])invoke7.clone();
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
            case 0 -> 48;
            case 1 -> 21;
            case 2 -> 49;
            case 3 -> 4;
            case 4 -> 53;
            case 5 -> 50;
            case 6 -> 45;
            case 7 -> 35;
            case 8 -> 47;
            case 9 -> 0;
            case 10 -> 56;
            case 11 -> 51;
            case 12 -> 29;
            case 13 -> 7;
            case 14 -> 11;
            case 15 -> 31;
            case 16 -> 61;
            case 17 -> 32;
            case 18 -> 6;
            case 19 -> 27;
            case 20 -> 16;
            case 21 -> 46;
            case 22 -> 10;
            case 23 -> 23;
            case 24 -> 33;
            case 25 -> 15;
            case 26 -> 52;
            case 27 -> 37;
            case 28 -> 2;
            case 29 -> 62;
            case 30 -> 59;
            case 31 -> 9;
            case 32 -> 5;
            case 33 -> 60;
            case 34 -> 24;
            case 35 -> 41;
            case 36 -> 57;
            case 37 -> 22;
            case 38 -> 19;
            case 39 -> 14;
            case 40 -> 54;
            case 41 -> 43;
            case 42 -> 17;
            case 43 -> 58;
            case 44 -> 13;
            case 45 -> 44;
            case 46 -> 8;
            case 47 -> 20;
            case 48 -> 63;
            case 49 -> 25;
            case 50 -> 42;
            case 51 -> 40;
            case 52 -> 1;
            case 53 -> 12;
            case 54 -> 26;
            case 55 -> 30;
            case 56 -> 55;
            case 57 -> 39;
            case 58 -> 36;
            case 59 -> 38;
            case 60 -> 18;
            case 61 -> 3;
            case 62 -> 34;
            default -> 28;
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
        PlayerRelation$State.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "J/\t*\u007f?V5\u000bve+F6@ga#@3\u001a*l:Ls\u001bpd&Vs'j}?Q\u001f\u001bma.@/";
        objectArray[1] = "&\u001e\u0002(hV-\u0011\u0013g\u0015N>\u0016\u001a.";
        objectArray[2] = "~$U\u0019W'b>WEM3r=\u001cTI;t8F\u0019D\"xxGCL>bx]UO7r\"A\u0019u>p/WEw7}7F^J<5\u0005FVQ7";
        objectArray[3] = "-7/1y\b\u0004\u000e3+{T\u001e\u001a#(0E\u001a\u0012%-j\b\u0017\u000b)mkR\u001f\u00173mqD\u001c\u001e#7m\b&\u0017!:{T$\u001e,\"jO\u0019\u0015d\u0010jG\u0002\u001e{";
        objectArray[4] = "M\u000b(~1\u0010Q\u0011*\"+\u0004A\u0012a3/\fG\u0017;~\"\u0015KW:$*\tQW 2)\u0000A\r<~\u0010\u0006P\u0016#<!\u0004P";
        objectArray[5] = "\nMUc_!\u0001BD,4#\u0015A";
        objectArray[6] = "pA;|\u0010o{N*3}o{S>";
        objectArray[7] = "=\u0006`F'\u0019\u0014?|\\%E\u000e+l_nT\n#jZ4\u0019\u0007:f\u001a5C\u000f&|\u001a/U\f/l@3\u00196&nM%E4/cU4^\t$+g4V\u0012/4";
        objectArray[8] = "O1\u001ajQDD>\u000b%0JO5\u000f\u007f";
        objectArray[9] = "|\u001596m\u001a \u000f/2\u0015d\u001f(\u000b\u001eY*|\u001596m\u001a \u000f/2";
        objectArray[10] = "0\u0007_\u00071\u0015{\n\u001eNO\u0011b\u0007\u0018\u0018\b\u0001\u000b_\u000fH3\u0017{\u001a\u0004J oq\u001f\u0007\u0007u\u000fa\u0004\fut\u000b1\u0011\u001b\u000f?\u0006pXe";
        objectArray[11] = "\u001e4NqW<B.Xu/Aa\u0005tN/5[7_g\u001fiA![";
        objectArray[12] = "\u0014{\u00008\u007fLHa\u0016<\u0007:`Z#\fN8->\u0003)i\u0004\u001db\u0019?m";
        objectArray[13] = "<\u001a-1|\u001b`\u0000;5\u0004\u03dc\u0005[=b|\u001be_(4}+";
        objectArray[14] = "m?a,JE9ej\u0013\u0007/~(za\u0011On3q\u0013QSf&\"sAHmT";
        objectArray[15] = ":${\t8{f>m\r@\u00a3\u0003ekZ8{ca~\f9";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "/,Xet`wd@l\ru\u0014gUa\u007fctwNj\r#h\u007f[9m3st)";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = PlayerRelation$State.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                PlayerRelation$State.b[n] = clazz = Class.forName(c[n]);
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
        Field field = PlayerRelation$State.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = PlayerRelation$State.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = PlayerRelation$State.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = PlayerRelation$State.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PlayerRelation$State.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PlayerRelation$State.a(clazz3, string2, clazz2)) != null) {
                    PlayerRelation$State.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PlayerRelation$State.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PlayerRelation$State.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PlayerRelation$State.b(603825383866280L, 0L);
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
        Method method = PlayerRelation$State.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = PlayerRelation$State.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = PlayerRelation$State.a(l, l2);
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
                clazz3 = PlayerRelation$State.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PlayerRelation$State.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PlayerRelation$State.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        PlayerRelation$State.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PlayerRelation$State.b(603825383866280L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PlayerRelation$State.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PlayerRelation$State.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PlayerRelation$State.b(603825383866280L, 0L);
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
            if (c == '\u00e6' || c == 'S' || c == '\u00ea' || c == '\u00d3') {
                field = PlayerRelation$State.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e6' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'S' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ea' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = PlayerRelation$State.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'W' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '$' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = PlayerRelation$State.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/utils/objects/PlayerRelation$State" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(PlayerRelation$State.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

