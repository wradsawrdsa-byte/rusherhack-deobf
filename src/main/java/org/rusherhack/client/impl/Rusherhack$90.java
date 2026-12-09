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
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.Rusherhack$6;
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.RichPresence;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$90
extends Rusherhack$6 {
    private static final long a = RusherhackImpl47.a(8507477280029817661L, 7545229379072199713L, MethodHandles.lookup().lookupClass()).a(269224007818127L);
    private static final String c;
    private static final Object[] d;
    private static final String[] e;

    public Rusherhack$90(RichPresence module_17DEAA, String object) {
        Rusherhack$90 c_814FD0 = object2;
        Object object2 = object;
        object = c_814FD0;
    }

    @Override
    public String field275() {
        Object object;
        block5: {
            block6: {
                long l = a ^ 0xE604ABA8DD5L;
                Setting[] settingArray = Rusherhack$6.invoke63();
                Rusherhack$90 c_814FD0 = object2;
                Object object2 = Dimension.getLoaded();
                object = object2;
                try {
                    try {
                        if (settingArray == null) break block5;
                        if (object == null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$90.a(class_1512);
                    }
                    return RusherhackImpl26.field571(c);
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$90.a(class_1513);
                }
            }
            object = object2;
        }
        return ((Dimension)((Object)object)).getDisplayName();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = new Object[13];
        e = new String[13];
        Rusherhack$90.b();
        long l = a ^ 0x71616CB36AD4L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("^\u0001%t}\u00d4\u0019L".getBytes("ISO-8859-1"));
                c = Rusherhack$90.a(byArray3).intern();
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
            case 0 -> 43;
            case 1 -> 56;
            case 2 -> 47;
            case 3 -> 40;
            case 4 -> 29;
            case 5 -> 9;
            case 6 -> 12;
            case 7 -> 2;
            case 8 -> 37;
            case 9 -> 49;
            case 10 -> 17;
            case 11 -> 31;
            case 12 -> 1;
            case 13 -> 28;
            case 14 -> 11;
            case 15 -> 27;
            case 16 -> 38;
            case 17 -> 7;
            case 18 -> 14;
            case 19 -> 13;
            case 20 -> 22;
            case 21 -> 44;
            case 22 -> 54;
            case 23 -> 5;
            case 24 -> 48;
            case 25 -> 45;
            case 26 -> 3;
            case 27 -> 36;
            case 28 -> 4;
            case 29 -> 63;
            case 30 -> 50;
            case 31 -> 62;
            case 32 -> 18;
            case 33 -> 33;
            case 34 -> 35;
            case 35 -> 51;
            case 36 -> 8;
            case 37 -> 57;
            case 38 -> 55;
            case 39 -> 52;
            case 40 -> 42;
            case 41 -> 61;
            case 42 -> 41;
            case 43 -> 15;
            case 44 -> 25;
            case 45 -> 16;
            case 46 -> 10;
            case 47 -> 24;
            case 48 -> 19;
            case 49 -> 60;
            case 50 -> 46;
            case 51 -> 30;
            case 52 -> 23;
            case 53 -> 20;
            case 54 -> 59;
            case 55 -> 21;
            case 56 -> 58;
            case 57 -> 53;
            case 58 -> 39;
            case 59 -> 26;
            case 60 -> 0;
            case 61 -> 32;
            case 62 -> 6;
            default -> 34;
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
        Rusherhack$90.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] = "8\r\"I\b\u000f$\u0017 \u0015\u0012\u001b4\u0014k\u0004\u0016\u00132\u00111I\u001b\n>Q0\u0013\u0013\u0016$Q*\u0005\u0010\u001f4\u000b6I>\u0013:\u001a+\u0014\u0013\u00159";
        objectArray[1] = "j\u0013pb\u000f@v\tr>\u0015Tf\n9/\u0011\\`\u000fcb\u0014Xu\r9\u04d1";
        objectArray[2] = "CAaf.HCAv:\"GY\nv$\"R^{$}r";
        objectArray[3] = "lE\u0006v!.p_\u0004*;:`\\O;?2fY\u0015v:6s[O\u0201";
        objectArray[4] = "\u0016^\u0018\u0007\"v?g\u0004\u001d *%s\u0014\u001ek;\"`\u0012[6=9f\u001e\u001b\"v\u001ew\u0003\u0001,6*)";
        objectArray[5] = "\"+\u0013\u0004N4>1\u0011XT .2ZIP((7\u0000\u0004U,=5Z\u00eb";
        objectArray[6] = "FFWG*7MIF\bW/^NOA";
        objectArray[7] = "9g\u0014TEJ2h\u0005\u001b$D9c\u0001A";
        objectArray[8] = "W\u0002xR[\u0017\u0011\u000ft\u0004a\u0498l\\w\u0006\u0005\u0016\f_}\u001f\u001enP\u0005{\u000b\u0019\u000eS\u000fb\u0010a";
        objectArray[9] = ">\u0014w\u001b{$b\u0005#qf2 +*\u0018e20o/\n35.\u0014s\u001bg_";
        objectArray[10] = "\u0017\u001ff-\u001de\u0002Zs_\u0018\u0000R\u0013}0\u000fm\u0015\u0006z#q9\u001a\u001dm!\u001c~\u000f\u001a~_";
        objectArray[11] = "UoyVl\u001bW;y\u0011\u001c\u02e7oi\u007f\nu\u001f\u0010m \u0001!d";
        Object[] objectArray2 = objectArray;
        objectArray[12] = "\tr]k\u000exUc\t\u0001\u0013n\u0017E\u0006z\u0004g\u0002x!h\u0019nk5\u0002h\u0018{\u000b6\bq\u0003\u0003";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$90.e(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$90.d[n] = clazz = Class.forName(e[n]);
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
        Field field = Rusherhack$90.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$90.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Rusherhack$90.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$90.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$90.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$90.c(clazz3, string2, clazz2)) != null) {
                    Rusherhack$90.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$90.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$90.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$90.f(544713783624384L, 0L);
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
        Method method = Rusherhack$90.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$90.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Rusherhack$90.e(l, l2);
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
                clazz3 = Rusherhack$90.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$90.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$90.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$90.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$90.f(544713783624384L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$90.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$90.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$90.f(544713783624384L, 0L);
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
            if (c == 'O' || c == '\u00ce' || c == '\u00a3' || c == 'E') {
                field = Rusherhack$90.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'O' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ce' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$90.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'G' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'M' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$90.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$90" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$90.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

