/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.event.subscribe;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.event.subscribe.MethodSubscriber$LookupHandler;
import org.rusherhack.local.LocalAccess;
import sun.misc.Unsafe;

public final class MethodSubscriber$ModernLookupHandler
extends MethodSubscriber$LookupHandler {
    private static final long a = 120182677796216L;
    private static final Map d = new HashMap(13);
    private static final Object[] e;
    private static final String[] f;

    @Override
    public MethodHandles.Lookup lookup(Class<?> clazz) {
        MethodHandles.Lookup lookup;
        long l = a ^ 0x38D72A0DCD50L;
        MethodSubscriber$ModernLookupHandler methodSubscriber$ModernLookupHandler = object3;
        Class<Unsafe> clazz2 = Unsafe.class;
        Object object = object3 = Class.getDeclaredField(RenderContext.$("~-od6k#o"));
        Object v2 = null;
        Object object2 = object;
        Field.setAccessible((4 ^ 5) != 0);
        Object object3 = (Unsafe)Field.get(object);
        Class<MethodHandles.Lookup> clazz3 = MethodHandles.Lookup.class;
        Field field = Class.getDeclaredField(ItemUtils.$(";{\"z-z=y9c\""));
        Object object4 = object3;
        Object object5 = object3;
        Object object6 = Unsafe.staticFieldBase(field);
        Object object7 = object5;
        try {
            lookup = (MethodHandles.Lookup)LocalAccess.invoke(MethodSubscriber$ModernLookupHandler.d(-5175502650211583284L, l), (MethodHandles.Lookup)Unsafe.getObject(object5, Unsafe.staticFieldOffset(field)), MethodSubscriber$ModernLookupHandler.a(clazz));
        }
        catch (InvocationTargetException invocationTargetException) {
            throw invocationTargetException.getTargetException();
        }
        return lookup;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c2;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c2 = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c2 = (char)(c2 | (char)(n3 & 0x3F));
                cArray[n++] = c2;
                continue;
            }
            if (i >= n2 - 2) continue;
            c2 = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F));
            cArray[n++] = c2;
        }
        return new String(cArray, 0, n);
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
            case 0 -> 54;
            case 1 -> 38;
            case 2 -> 53;
            case 3 -> 2;
            case 4 -> 33;
            case 5 -> 20;
            case 6 -> 57;
            case 7 -> 34;
            case 8 -> 52;
            case 9 -> 58;
            case 10 -> 44;
            case 11 -> 10;
            case 12 -> 63;
            case 13 -> 15;
            case 14 -> 62;
            case 15 -> 5;
            case 16 -> 55;
            case 17 -> 56;
            case 18 -> 32;
            case 19 -> 59;
            case 20 -> 61;
            case 21 -> 25;
            case 22 -> 41;
            case 23 -> 29;
            case 24 -> 28;
            case 25 -> 27;
            case 26 -> 9;
            case 27 -> 16;
            case 28 -> 60;
            case 29 -> 51;
            case 30 -> 26;
            case 31 -> 42;
            case 32 -> 35;
            case 33 -> 24;
            case 34 -> 19;
            case 35 -> 37;
            case 36 -> 11;
            case 37 -> 1;
            case 38 -> 0;
            case 39 -> 6;
            case 40 -> 30;
            case 41 -> 48;
            case 42 -> 49;
            case 43 -> 43;
            case 44 -> 36;
            case 45 -> 31;
            case 46 -> 3;
            case 47 -> 40;
            case 48 -> 39;
            case 49 -> 12;
            case 50 -> 18;
            case 51 -> 4;
            case 52 -> 46;
            case 53 -> 47;
            case 54 -> 17;
            case 55 -> 50;
            case 56 -> 21;
            case 57 -> 8;
            case 58 -> 7;
            case 59 -> 23;
            case 60 -> 45;
            case 61 -> 14;
            case 62 -> 13;
            default -> 22;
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
        MethodSubscriber$ModernLookupHandler.f[n3] = new String(cArray);
        return n3;
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = MethodSubscriber$ModernLookupHandler.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                MethodSubscriber$ModernLookupHandler.e[n] = clazz = Class.forName(f[n]);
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
        Method method = MethodSubscriber$ModernLookupHandler.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = MethodSubscriber$ModernLookupHandler.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = MethodSubscriber$ModernLookupHandler.a(l, l2);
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
                clazz3 = MethodSubscriber$ModernLookupHandler.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = MethodSubscriber$ModernLookupHandler.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = MethodSubscriber$ModernLookupHandler.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        MethodSubscriber$ModernLookupHandler.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = MethodSubscriber$ModernLookupHandler.b(654027361635087L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = MethodSubscriber$ModernLookupHandler.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        MethodSubscriber$ModernLookupHandler.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = MethodSubscriber$ModernLookupHandler.b(654027361635087L, 0L);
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

    private static Object[] a(Object object) {
        return new Object[]{object};
    }
}

