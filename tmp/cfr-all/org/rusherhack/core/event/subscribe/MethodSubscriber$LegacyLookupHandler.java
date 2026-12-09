/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.event.subscribe;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.core.event.subscribe.MethodSubscriber$LookupHandler;
import org.rusherhack.local.LocalAccess;

public final class MethodSubscriber$LegacyLookupHandler
extends MethodSubscriber$LookupHandler {
    private static final long a = 65298847157468L;
    private static final Object[] c;
    private static final String[] d;

    @Override
    public MethodHandles.Lookup lookup(Class<?> object) {
        MethodHandles.Lookup lookup;
        Object object2;
        long l = a ^ 0x6EFA8D4A74F4L;
        MethodSubscriber$LegacyLookupHandler methodSubscriber$LegacyLookupHandler = object3;
        Object object3 = object;
        object = methodSubscriber$LegacyLookupHandler;
        try {
            object2 = LocalAccess.invoke(MethodSubscriber$LegacyLookupHandler.d(-5175836627371964188L, l), null, MethodSubscriber$LegacyLookupHandler.b());
        }
        catch (InvocationTargetException invocationTargetException) {
            throw invocationTargetException.getTargetException();
        }
        try {
            lookup = (MethodHandles.Lookup)LocalAccess.invoke(MethodSubscriber$LegacyLookupHandler.d(-5175806241611100300L, l), object2, MethodSubscriber$LegacyLookupHandler.a(object3));
        }
        catch (InvocationTargetException invocationTargetException) {
            throw invocationTargetException.getTargetException();
        }
        object3 = lookup;
        Class<MethodHandles.Lookup> clazz = MethodHandles.Lookup.class;
        Field field = Class.getDeclaredField(ContextAction.$("HE^M<FL"));
        Object object4 = object3;
        Field field2 = field;
        Object object5 = object4;
        Field.setAccessible((3 & 5) != 0);
        Field.setInt(-1, (int)field);
        return object4;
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
        if (d[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 12;
            case 1 -> 2;
            case 2 -> 48;
            case 3 -> 25;
            case 4 -> 22;
            case 5 -> 44;
            case 6 -> 50;
            case 7 -> 18;
            case 8 -> 34;
            case 9 -> 53;
            case 10 -> 0;
            case 11 -> 56;
            case 12 -> 32;
            case 13 -> 15;
            case 14 -> 1;
            case 15 -> 37;
            case 16 -> 49;
            case 17 -> 31;
            case 18 -> 28;
            case 19 -> 10;
            case 20 -> 4;
            case 21 -> 33;
            case 22 -> 9;
            case 23 -> 42;
            case 24 -> 39;
            case 25 -> 14;
            case 26 -> 11;
            case 27 -> 8;
            case 28 -> 24;
            case 29 -> 35;
            case 30 -> 63;
            case 31 -> 21;
            case 32 -> 17;
            case 33 -> 23;
            case 34 -> 29;
            case 35 -> 43;
            case 36 -> 60;
            case 37 -> 62;
            case 38 -> 26;
            case 39 -> 46;
            case 40 -> 38;
            case 41 -> 55;
            case 42 -> 19;
            case 43 -> 47;
            case 44 -> 52;
            case 45 -> 7;
            case 46 -> 59;
            case 47 -> 3;
            case 48 -> 36;
            case 49 -> 16;
            case 50 -> 45;
            case 51 -> 30;
            case 52 -> 13;
            case 53 -> 57;
            case 54 -> 51;
            case 55 -> 61;
            case 56 -> 54;
            case 57 -> 40;
            case 58 -> 6;
            case 59 -> 20;
            case 60 -> 58;
            case 61 -> 41;
            case 62 -> 27;
            default -> 5;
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
        MethodSubscriber$LegacyLookupHandler.d[n3] = new String(cArray);
        return n3;
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = MethodSubscriber$LegacyLookupHandler.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                MethodSubscriber$LegacyLookupHandler.c[n] = clazz = Class.forName(d[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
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
        Method method = MethodSubscriber$LegacyLookupHandler.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = MethodSubscriber$LegacyLookupHandler.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = MethodSubscriber$LegacyLookupHandler.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = d[n];
                int n3 = string2.indexOf(8);
                clazz3 = MethodSubscriber$LegacyLookupHandler.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = MethodSubscriber$LegacyLookupHandler.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = MethodSubscriber$LegacyLookupHandler.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        MethodSubscriber$LegacyLookupHandler.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = MethodSubscriber$LegacyLookupHandler.b(435224180859432L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = MethodSubscriber$LegacyLookupHandler.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        MethodSubscriber$LegacyLookupHandler.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = MethodSubscriber$LegacyLookupHandler.b(435224180859432L, 0L);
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

    private static Object[] b() {
        return new Object[0];
    }

    private static Object[] a(Object object) {
        return new Object[]{object};
    }
}

