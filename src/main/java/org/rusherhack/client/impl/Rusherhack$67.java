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
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.Rusherhack$6;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.RichPresence;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$67
extends Rusherhack$6 {
    private static final long a = RusherhackImpl47.a(2240429813147257876L, 3219210867222656559L, MethodHandles.lookup().lookupClass()).a(211508005244554L);
    private static final String c;
    private static final Object[] d;
    private static final String[] e;

    @Override
    public String field275() {
        class_746 class_7462;
        block5: {
            block6: {
                long l = a ^ 0x62BCF17BEC8EL;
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
                        throw Rusherhack$67.a(class_1512);
                    }
                    return Scrollbar.$(c);
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$67.a(class_1513);
                }
            }
            class_7462 = Globals.mc.field_1724;
        }
        return String.valueOf(class_7462.method_7344().method_7589());
    }

    public Rusherhack$67(RichPresence module_17DEAA, String object) {
        Rusherhack$67 c_5F1AD5 = object2;
        Object object2 = object;
        object = c_5F1AD5;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = new Object[20];
        e = new String[20];
        Rusherhack$67.b();
        long l = a ^ 0x19A24928B64AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00d3=M\u00f2\u0081\u009b)#".getBytes("ISO-8859-1"));
                c = Rusherhack$67.a(byArray3).intern();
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
            case 0 -> 58;
            case 1 -> 38;
            case 2 -> 14;
            case 3 -> 43;
            case 4 -> 40;
            case 5 -> 32;
            case 6 -> 59;
            case 7 -> 44;
            case 8 -> 25;
            case 9 -> 26;
            case 10 -> 11;
            case 11 -> 7;
            case 12 -> 3;
            case 13 -> 1;
            case 14 -> 16;
            case 15 -> 23;
            case 16 -> 35;
            case 17 -> 29;
            case 18 -> 54;
            case 19 -> 0;
            case 20 -> 52;
            case 21 -> 50;
            case 22 -> 30;
            case 23 -> 27;
            case 24 -> 28;
            case 25 -> 19;
            case 26 -> 37;
            case 27 -> 53;
            case 28 -> 46;
            case 29 -> 22;
            case 30 -> 49;
            case 31 -> 20;
            case 32 -> 17;
            case 33 -> 12;
            case 34 -> 61;
            case 35 -> 34;
            case 36 -> 18;
            case 37 -> 5;
            case 38 -> 48;
            case 39 -> 45;
            case 40 -> 60;
            case 41 -> 6;
            case 42 -> 33;
            case 43 -> 42;
            case 44 -> 51;
            case 45 -> 31;
            case 46 -> 56;
            case 47 -> 8;
            case 48 -> 24;
            case 49 -> 2;
            case 50 -> 39;
            case 51 -> 55;
            case 52 -> 47;
            case 53 -> 10;
            case 54 -> 36;
            case 55 -> 21;
            case 56 -> 15;
            case 57 -> 13;
            case 58 -> 4;
            case 59 -> 57;
            case 60 -> 63;
            case 61 -> 62;
            case 62 -> 9;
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
        Rusherhack$67.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] = "\\\u0004K-N5\\\u0004\\qB:FO\\oB/A>\u000e4\u0013n";
        objectArray[1] = Float.TYPE;
        Rusherhack$67.e[1] = "java/lang/Float";
        objectArray[2] = "gEA>(.gEVb$!}\u000eV|$4z\u007f\u0006!u";
        objectArray[3] = "+\u000elFU/+\u000e{\u001aY 1E{\u0004Y564/\\\u000e";
        objectArray[4] = "W\u0014\u0001\u0017R\tK\u000e\u0003KH\u001d[\rHZL\u0015]\b\u0012\u0017I\u0011H\nH\u0260";
        objectArray[5] = "?,\u0001\b\u0013c\u0016\u0015\u001d\u0012\u0011?\f\u0001\r\u0011Z.\u000b\u0012\u000bT\u0007(\u0010\u0014\u0007\u0014\u0013c7\u0005\u001a\u000e\u001d#\u0003[";
        objectArray[6] = "&5lkH\u0012-:}$5\n>=tm";
        objectArray[7] = "\rqs\u0016_\u007f\u0011kqJEk\u0001h:[Ac\u0007m`\u0016Dg\u0012o:\u016f";
        objectArray[8] = "pcSiB\u000fpcD5N\u0000j(D+N\u0015mY\u0016r\u001e";
        objectArray[9] = "GXTVOV[BV\nUBKA\u001d\u001bQJMDGV\\SA\u0004t\u0014RAIF@";
        objectArray[10] = "\u0010@~t(\u000b\fZ|(2\u001f\u001cY796\u0017\u001a\\mt;\u000e\u0016\u001cl.3\u0012\f\u001cv80\u001b\u001cFjt\t\u001d\r]u68\u001f\r";
        objectArray[11] = "rP4\u007f\u0017\u001ay_%0v\u0014rT!j";
        objectArray[12] = "\u0017\u001a\u000e}W+N\u0001\u0004}7/@\f\ny[\u001d\u0012KV\"7(AJU\"\u00072O\u0002j";
        objectArray[13] = "PeO&3rJk\u0007\u0019j/Ni\u0012uX}\u000f9D\u00196yLiI}i<\u00039u";
        objectArray[14] = ",8\u0019g\u0019'i`\u0019v'\"t7Ffpu*`\u001e\n\u001d&q9BkD={9";
        objectArray[15] = "M\u0011\u0002\\q,\t\u0010\u001cY\f#q\\\r\u00065#\r\u001d\u0007\u001f|JL\u0013\u0019Ye6\r\u0019\u0000\u0010\f";
        objectArray[16] = "3c\u0012TVR}\u007f\u0005UjJf\u0007PMQB3l\u0015\u0015QS";
        objectArray[17] = "Kc\u000fJ\u001d`\u001er\u0000\u001a|\u02d8q%\u001eEL \u0014f\u0003@B[";
        objectArray[18] = "\u000b[.\u0000\u00039[\b-\u0019~)^Sj\u0013997\u000e,\u0000\u001ekSQiONW\u000b[.\u0000\u00039[\b-\u0019~";
        Object[] objectArray2 = objectArray;
        objectArray[19] = ">{\u0004\u0006\u0014H:>\u0011\u000e*\u0019\u0001x\u0004RTHo(WQM5=(Q\u0015W[m{R\f*";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$67.e(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$67.d[n] = clazz = Class.forName(e[n]);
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
        Field field = Rusherhack$67.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$67.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Rusherhack$67.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$67.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$67.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$67.c(clazz3, string2, clazz2)) != null) {
                    Rusherhack$67.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$67.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$67.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$67.f(834215525956532L, 0L);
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
        Method method = Rusherhack$67.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$67.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Rusherhack$67.e(l, l2);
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
                clazz3 = Rusherhack$67.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$67.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$67.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$67.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$67.f(834215525956532L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$67.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$67.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$67.f(834215525956532L, 0L);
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
            if (c == 'R' || c == 'P' || c == '\u00e0' || c == 'p') {
                field = Rusherhack$67.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'R' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'P' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$67.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fe' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$67.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$67" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$67.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

