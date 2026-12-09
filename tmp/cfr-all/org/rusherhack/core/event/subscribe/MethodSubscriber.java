/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.event.subscribe;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.function.Consumer;
import org.rusherhack.client.impl.db;
import org.rusherhack.client.impl.ż_0;
import org.rusherhack.core.event.subscribe.MethodSubscriber$LegacyLookupHandler;
import org.rusherhack.core.event.subscribe.MethodSubscriber$LookupHandler;
import org.rusherhack.core.event.subscribe.MethodSubscriber$ModernLookupHandler;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class MethodSubscriber
extends SubscriberBase {
    private static MethodSubscriber$LookupHandler н;
    private final Consumer<Object> Օ;
    private static final long a;
    private static final Object[] f;
    private static final String[] g;

    @Override
    public void invoke(Event object) {
        MethodSubscriber methodSubscriber = object2;
        Object object2 = object;
        object = methodSubscriber;
        Consumer<Object> consumer = ((MethodSubscriber)object).Օ;
        Consumer.accept(object2);
    }

    static {
        a = 81350456907543L;
        try {
            н = new MethodSubscriber$ModernLookupHandler();
        }
        catch (Exception exception) {
            н = new MethodSubscriber$LegacyLookupHandler();
        }
    }

    public MethodSubscriber(Object object, Subscribe object2, Method object3) {
        Consumer consumer;
        MethodHandle methodHandle;
        Object object4;
        Object object5;
        MethodType methodType;
        MethodHandle methodHandle2;
        Object object6;
        MethodType methodType2;
        Class clazz;
        long l = a ^ 0x1F0CCD58B7BAL;
        Setting[] settingArray = SubscriberBase.ҭ();
        MethodSubscriber methodSubscriber = object7;
        Object object7 = object2;
        object2 = methodSubscriber;
        Object object8 = object;
        ((SubscriberBase)object2)(object8, (Subscribe)object7);
        Object object9 = object8;
        object7 = object8 instanceof Class ? (clazz = (Class)object9) : object.getClass();
        Method method = object3;
        boolean bl = Modifier.isStatic(Method.getModifiers());
        MethodSubscriber$LookupHandler methodSubscriber$LookupHandler = н;
        object9 = MethodSubscriber$LookupHandler.lookup((Class)object7);
        Class<Void> clazz2 = Void.TYPE;
        try {
            methodType2 = (MethodType)LocalAccess.invoke(MethodSubscriber.h(-6870809164717677751L, l), null, MethodSubscriber.a(object3, Method.getParameterTypes()[3 ^ 3]));
        }
        catch (InvocationTargetException invocationTargetException) {
            throw invocationTargetException.getTargetException();
        }
        MethodType methodType3 = methodType2;
        if (bl) {
            object6 = object9;
            MethodType methodType4 = methodType3;
            Method method2 = object3;
            try {
                methodHandle2 = (MethodHandle)LocalAccess.invoke(MethodSubscriber.h(-6870360986922514153L, l), object7, MethodSubscriber.a(method2, db.b(Method.getName(), (Class)((Object)method2), methodType4.parameterArray()), methodType4));
            }
            catch (InvocationTargetException invocationTargetException) {
                throw invocationTargetException.getTargetException();
            }
        }
        object6 = object9;
        MethodType methodType5 = methodType3;
        Method method3 = object3;
        try {
            methodHandle2 = (MethodHandle)LocalAccess.invoke(MethodSubscriber.h(-6869651841705088972L, l), object7, MethodSubscriber.a(method3, db.b(Method.getName(), (Class)((Object)method3), methodType5.parameterArray()), methodType5));
        }
        catch (InvocationTargetException invocationTargetException) {
            throw invocationTargetException.getTargetException();
        }
        MethodHandle methodHandle3 = methodHandle2;
        if (bl) {
            try {
                methodType = (MethodType)LocalAccess.invoke(MethodSubscriber.h(-6869460086421451433L, l), null, MethodSubscriber.a(Consumer.class));
            }
            catch (InvocationTargetException invocationTargetException) {
                throw invocationTargetException.getTargetException();
            }
        }
        try {
            methodType = (MethodType)LocalAccess.invoke(MethodSubscriber.h(-6870809164717677751L, l), null, MethodSubscriber.a(Consumer.class, object7));
        }
        catch (InvocationTargetException invocationTargetException) {
            throw invocationTargetException.getTargetException();
        }
        object3 = methodType;
        try {
            object5 = LocalAccess.invoke(MethodSubscriber.h(-6870809164717677751L, l), null, MethodSubscriber.a(Void.TYPE, Object.class));
        }
        catch (InvocationTargetException invocationTargetException) {
            throw invocationTargetException.getTargetException();
        }
        try {
            object4 = LocalAccess.invoke(MethodSubscriber.h(-6869269555975282793L, l), null, MethodSubscriber.a(object9, ż_0.ġ("4d6b%s"), object3, object5, methodHandle3, methodType3));
        }
        catch (InvocationTargetException invocationTargetException) {
            throw invocationTargetException.getTargetException();
        }
        try {
            methodHandle = (MethodHandle)LocalAccess.invoke(MethodSubscriber.h(-6869121145518568975L, l), object4, MethodSubscriber.c());
        }
        catch (InvocationTargetException invocationTargetException) {
            throw invocationTargetException.getTargetException();
        }
        Object object10 = object7 = methodHandle;
        if (bl) {
            consumer = object10.invokeExact();
        } else {
            MethodHandle methodHandle4;
            try {
                methodHandle4 = (MethodHandle)LocalAccess.invoke(MethodSubscriber.h(-6871167528725367428L, l), object10, MethodSubscriber.a(object));
            }
            catch (InvocationTargetException invocationTargetException) {
                throw invocationTargetException.getTargetException();
            }
            consumer = methodHandle4.invokeExact();
        }
        ((MethodSubscriber)object2).Օ = consumer;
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

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 34;
            case 1 -> 38;
            case 2 -> 31;
            case 3 -> 7;
            case 4 -> 26;
            case 5 -> 25;
            case 6 -> 1;
            case 7 -> 52;
            case 8 -> 57;
            case 9 -> 3;
            case 10 -> 48;
            case 11 -> 24;
            case 12 -> 35;
            case 13 -> 17;
            case 14 -> 5;
            case 15 -> 51;
            case 16 -> 49;
            case 17 -> 53;
            case 18 -> 62;
            case 19 -> 29;
            case 20 -> 2;
            case 21 -> 18;
            case 22 -> 0;
            case 23 -> 42;
            case 24 -> 15;
            case 25 -> 32;
            case 26 -> 36;
            case 27 -> 19;
            case 28 -> 8;
            case 29 -> 39;
            case 30 -> 37;
            case 31 -> 16;
            case 32 -> 63;
            case 33 -> 60;
            case 34 -> 43;
            case 35 -> 20;
            case 36 -> 30;
            case 37 -> 46;
            case 38 -> 50;
            case 39 -> 21;
            case 40 -> 11;
            case 41 -> 40;
            case 42 -> 12;
            case 43 -> 47;
            case 44 -> 14;
            case 45 -> 54;
            case 46 -> 61;
            case 47 -> 4;
            case 48 -> 10;
            case 49 -> 6;
            case 50 -> 13;
            case 51 -> 33;
            case 52 -> 9;
            case 53 -> 41;
            case 54 -> 55;
            case 55 -> 23;
            case 56 -> 45;
            case 57 -> 56;
            case 58 -> 22;
            case 59 -> 44;
            case 60 -> 28;
            case 61 -> 58;
            case 62 -> 59;
            default -> 27;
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
        MethodSubscriber.g[n3] = new String(cArray);
        return n3;
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = MethodSubscriber.e(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                MethodSubscriber.f[n] = clazz = Class.forName(g[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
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
        Method method = MethodSubscriber.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = MethodSubscriber.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = MethodSubscriber.e(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = MethodSubscriber.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = MethodSubscriber.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = MethodSubscriber.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        MethodSubscriber.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = MethodSubscriber.f(1417911913232806L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = MethodSubscriber.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        MethodSubscriber.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = MethodSubscriber.f(1417911913232806L, 0L);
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

    private static Object[] c() {
        return new Object[0];
    }

    private static Object[] a(Object object, Object object2, Object object3) {
        return new Object[]{object, object2, object3};
    }

    private static Object[] a(Object object, Object object2) {
        return new Object[]{object, object2};
    }

    private static Object[] a(Object object, Object object2, Object object3, Object object4, Object object5, Object object6) {
        return new Object[]{object, object2, object3, object4, object5, object6};
    }

    private static Object[] a(Object object) {
        return new Object[]{object};
    }
}

