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
import org.rusherhack.client.impl.IRusherhack2;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl44
implements IRusherhack2 {
    public static IRusherhack2 string72;
    private static Setting[] decode9;
    private static final Object[] a;
    private static final String[] b;

    static {
        long l = RusherhackImpl47.a(7477132043225484031L, -5863031757591189427L, MethodHandles.lookup().lookupClass()).a(250641186762424L) ^ 0x2BD1FD6A46BCL;
        a = new Object[7];
        b = new String[7];
        RusherhackImpl44.a();
        Setting[] settingArray = new Setting[5];
        RusherhackImpl44.a("\u00ce", (IRusherhack2)new RusherhackImpl44(), (long)7535941318423138347L, (long)l);
        RusherhackImpl44.a("\u00e5", (Object)settingArray, (long)7536172954421366972L, (long)l);
    }

    public static void invoke97(Setting[] settingArray) {
        decode9 = settingArray;
    }

    public static Setting[] field246() {
        return decode9;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (b[n3] != null) {
            return n3;
        }
        Object object = a[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 62;
            case 1 -> 37;
            case 2 -> 28;
            case 3 -> 16;
            case 4 -> 60;
            case 5 -> 15;
            case 6 -> 26;
            case 7 -> 9;
            case 8 -> 10;
            case 9 -> 56;
            case 10 -> 19;
            case 11 -> 61;
            case 12 -> 23;
            case 13 -> 7;
            case 14 -> 11;
            case 15 -> 21;
            case 16 -> 43;
            case 17 -> 13;
            case 18 -> 22;
            case 19 -> 47;
            case 20 -> 57;
            case 21 -> 45;
            case 22 -> 14;
            case 23 -> 31;
            case 24 -> 29;
            case 25 -> 5;
            case 26 -> 17;
            case 27 -> 53;
            case 28 -> 35;
            case 29 -> 2;
            case 30 -> 52;
            case 31 -> 38;
            case 32 -> 54;
            case 33 -> 30;
            case 34 -> 46;
            case 35 -> 50;
            case 36 -> 34;
            case 37 -> 32;
            case 38 -> 18;
            case 39 -> 4;
            case 40 -> 59;
            case 41 -> 58;
            case 42 -> 48;
            case 43 -> 1;
            case 44 -> 55;
            case 45 -> 36;
            case 46 -> 51;
            case 47 -> 6;
            case 48 -> 49;
            case 49 -> 40;
            case 50 -> 33;
            case 51 -> 42;
            case 52 -> 44;
            case 53 -> 25;
            case 54 -> 39;
            case 55 -> 27;
            case 56 -> 8;
            case 57 -> 3;
            case 58 -> 63;
            case 59 -> 12;
            case 60 -> 0;
            case 61 -> 24;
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
        RusherhackImpl44.b[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = a;
        a[0] = "Nm~\u007f&3Rw|#<'Bt728/Dqm\u007f=+Qs7\u0394";
        objectArray[1] = "\u000bf]|B2\"_Af@n8KQe\u000b\u007f?XW Vy$^[`B2\u0003OFzLr7\u0011";
        objectArray[2] = Void.TYPE;
        RusherhackImpl44.b[2] = "java/lang/Void";
        objectArray[3] = "C%_\f\u0007\f_?]P\u001d\u0018O<\u0016A\u0019\u0010I9L\f\u001c\u0014\\;\u0016\u01d1";
        objectArray[4] = "7B8HM}<M)\u0007,s7F-]";
        objectArray[5] = "8\fGs/n`\u000bBK\u0287\u001c=^\\ wui\u0004Q6";
        Object[] objectArray2 = objectArray;
        objectArray[6] = "\u0010VmI9rHQhq\u043a\u0000\u0016\u00061\u00105{A_r\u0011X9@\u0001n\u00132aJ@wq";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl44.a(l, l2);
            object = a[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl44.a[n] = clazz = Class.forName(b[n]);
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
        Field field = RusherhackImpl44.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl44.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RusherhackImpl44.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            String string = b[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl44.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl44.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl44.a(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl44.a[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl44.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl44.a[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl44.b(321803391618505L, 0L);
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
        Method method = RusherhackImpl44.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl44.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RusherhackImpl44.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = b[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl44.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl44.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl44.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl44.a[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl44.b(321803391618505L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl44.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl44.a[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl44.b(321803391618505L, 0L);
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
            if (c == 'U' || c == '\u00ea' || c == '\u00d1' || c == '\u00ce') {
                field = RusherhackImpl44.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'U' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ea' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl44.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00b5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl44.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl44" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl44.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

