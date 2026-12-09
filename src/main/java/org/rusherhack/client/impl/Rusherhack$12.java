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
import net.minecraft.class_151;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.Rusherhack$6;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.RichPresence;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$12
extends Rusherhack$6 {
    private static final long a = RusherhackImpl47.a(3296008235086080915L, 4356973339057002849L, MethodHandles.lookup().lookupClass()).a(193428833705975L);
    private static final String c;
    private static final Object[] d;
    private static final String[] e;

    @Override
    public String field275() {
        class_746 class_7462;
        block5: {
            block6: {
                long l = a ^ 0x271A79C6F43DL;
                Setting[] settingArray = Rusherhack$6.invoke63();
                try {
                    try {
                        class_7462 = Globals.mc.field_1724;
                        if (settingArray == null) break block5;
                        if (class_7462 == null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$12.a(class_1512);
                    }
                    return PlayerInput.$(c);
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$12.a(class_1513);
                }
            }
            class_7462 = Globals.mc.field_1724;
        }
        return class_7462.method_5477().getString();
    }

    public Rusherhack$12(RichPresence module_17DEAA, String object) {
        Rusherhack$12 c_1027B9 = object2;
        Object object2 = object;
        object = c_1027B9;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = new Object[18];
        e = new String[18];
        Rusherhack$12.b();
        long l = a ^ 0x36409B54CE1AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u0007\u0005b\u00dbr\u00de\u0015\u00d5".getBytes("ISO-8859-1"));
                c = Rusherhack$12.a(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (e[n3] != null) {
            return n3;
        }
        Object object = d[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 59;
            case 1 -> 6;
            case 2 -> 52;
            case 3 -> 12;
            case 4 -> 16;
            case 5 -> 51;
            case 6 -> 24;
            case 7 -> 15;
            case 8 -> 4;
            case 9 -> 40;
            case 10 -> 57;
            case 11 -> 3;
            case 12 -> 37;
            case 13 -> 42;
            case 14 -> 5;
            case 15 -> 36;
            case 16 -> 2;
            case 17 -> 26;
            case 18 -> 38;
            case 19 -> 50;
            case 20 -> 17;
            case 21 -> 13;
            case 22 -> 31;
            case 23 -> 39;
            case 24 -> 22;
            case 25 -> 63;
            case 26 -> 43;
            case 27 -> 10;
            case 28 -> 53;
            case 29 -> 8;
            case 30 -> 35;
            case 31 -> 48;
            case 32 -> 23;
            case 33 -> 21;
            case 34 -> 55;
            case 35 -> 7;
            case 36 -> 33;
            case 37 -> 1;
            case 38 -> 29;
            case 39 -> 27;
            case 40 -> 47;
            case 41 -> 58;
            case 42 -> 0;
            case 43 -> 19;
            case 44 -> 62;
            case 45 -> 34;
            case 46 -> 54;
            case 47 -> 44;
            case 48 -> 28;
            case 49 -> 30;
            case 50 -> 9;
            case 51 -> 61;
            case 52 -> 32;
            case 53 -> 45;
            case 54 -> 25;
            case 55 -> 14;
            case 56 -> 11;
            case 57 -> 18;
            case 58 -> 46;
            case 59 -> 60;
            case 60 -> 49;
            case 61 -> 56;
            case 62 -> 20;
            default -> 41;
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
        Rusherhack$12.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] = "U\u0005quZhU\u0005f)VgONf7VrH?6j\u0007";
        objectArray[1] = "?kE\u0014G\t?kRHK\u0006% RVK\u0013\"Q\u0006\u000e\u001c";
        objectArray[2] = "n36v|6r)4*f\"b*\u007f;b*d/%vo3ho$,g/ro>:d&b5\"v^/`84*G-q4%";
        objectArray[3] = "_}\u0011_^xTr\u0000\u0010#`Gu\tY";
        objectArray[4] = "0#V\u001d~n0#AAra*hA_rt-\u0019\u0010\u0006%6";
        objectArray[5] = "\n\u0000:Kg=\u0016\u001a8\u0017})\u0006\u0019s\u0006y!\u0000\u001c)K|%\u0015\u001es\u023c";
        objectArray[6] = "_e!\u0018;Yv\\=\u00029\u0005lH-\u0001r\u0014k[+D/\u0012p]'\u0004;YWL:\u001e5\u0019c\u0012";
        objectArray[7] = "n#S&<\"r9Qz&6b:\u001ak\">d?@&':q=\u001a\u0453";
        objectArray[8] = "\u0014\r\"|\u0001N\u0014\r5 \rA\u000eF5>\rT\t7gg]";
        objectArray[9] = "ln?z;5pt=&!!`wv7%)fr,z(0j2\u001f8&\"bp+";
        objectArray[10] = "6&Hn\u0013\u000f=)Y!r\u00016\"]{";
        objectArray[11] = "z|(7\u0019K?:~bd\u001cG}3$\u0004N|\"0aXuz2;>_N%1~bd";
        objectArray[12] = "5'6mrs:/z\\%v4s+\u000br(c+Getn3'!l-yh";
        objectArray[13] = "X#cF.)\u0006\"~^\u001ekaikJ\"xZ/4EqG[7c\u001a!|\u001dhlI\u001e";
        objectArray[14] = "\u0014\u0014V\u007f\u001dt\u001dMA$-w@WOrAE\u0010\u0017\u0010*-)\u0011\u0013Se\u0014kJ\u0013J\u0015";
        objectArray[15] = "~\n\u0015\u00170\u00112\u001aU\u001fJL+p\u0006\u001e;\u0018y\u0014\t\u0016w";
        objectArray[16] = "s\u0001;Y)&9\u0003\"\u0018T\u02d7H@%O?67\u001f:H(T";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "qLzv;_3\u0017zoK\t'\f\u0019v1\u0007,\u001fB0/\nvOyvp\u0005%p";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$12.e(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$12.d[n] = clazz = Class.forName(e[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = Rusherhack$12.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$12.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Rusherhack$12.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$12.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$12.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$12.c(clazz3, string2, clazz2)) != null) {
                    Rusherhack$12.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$12.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$12.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$12.f(725602712432388L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Rusherhack$12.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$12.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Rusherhack$12.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = e[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$12.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$12.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$12.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$12.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$12.f(725602712432388L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$12.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$12.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$12.f(725602712432388L, 0L);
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

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'M' || c == 'u' || c == 'o' || c == '\u00cf') {
                field = Rusherhack$12.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'M' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'u' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'o' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$12.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'x' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00db' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Rusherhack$12.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$12" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$12.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

