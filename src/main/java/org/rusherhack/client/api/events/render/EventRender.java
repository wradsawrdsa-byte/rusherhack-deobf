/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.local.LocalAccess;

public abstract class EventRender
extends Event {
    private final float field549;
    private static int[] method37;
    private static final long a;
    private static final Object[] d;
    private static final String[] e;

    public float getPartialTicks() {
        long l = a ^ 0x3A4514613C15L;
        return this.field549;
    }

    public EventRender(float f) {
        float f2 = f;
        EventRender eventRender = this;
        eventRender.field549 = f2;
    }

    public static void field496(int[] nArray) {
        method37 = nArray;
    }

    public static int[] invoke100() {
        return method37;
    }

    static {
        a = RusherhackImpl47.a(-6989068042122698547L, -1761182734774717526L, MethodHandles.lookup().lookupClass()).a(29053255843054L);
        long l = a ^ 0x2A0993DC1E2BL;
        d = new Object[9];
        e = new String[9];
        EventRender.b();
        if (EventRender.invoke100() != null) {
            EventRender.b("\u00c8", (Object)new int[1], (long)-2307669357475663948L, (long)l);
        }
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
            case 0 -> 60;
            case 1 -> 21;
            case 2 -> 5;
            case 3 -> 51;
            case 4 -> 34;
            case 5 -> 11;
            case 6 -> 59;
            case 7 -> 19;
            case 8 -> 20;
            case 9 -> 0;
            case 10 -> 54;
            case 11 -> 42;
            case 12 -> 47;
            case 13 -> 13;
            case 14 -> 30;
            case 15 -> 22;
            case 16 -> 8;
            case 17 -> 55;
            case 18 -> 57;
            case 19 -> 26;
            case 20 -> 6;
            case 21 -> 31;
            case 22 -> 52;
            case 23 -> 61;
            case 24 -> 48;
            case 25 -> 2;
            case 26 -> 14;
            case 27 -> 24;
            case 28 -> 58;
            case 29 -> 15;
            case 30 -> 45;
            case 31 -> 62;
            case 32 -> 25;
            case 33 -> 37;
            case 34 -> 63;
            case 35 -> 43;
            case 36 -> 49;
            case 37 -> 53;
            case 38 -> 41;
            case 39 -> 29;
            case 40 -> 7;
            case 41 -> 28;
            case 42 -> 18;
            case 43 -> 17;
            case 44 -> 10;
            case 45 -> 4;
            case 46 -> 46;
            case 47 -> 3;
            case 48 -> 12;
            case 49 -> 9;
            case 50 -> 38;
            case 51 -> 1;
            case 52 -> 56;
            case 53 -> 27;
            case 54 -> 32;
            case 55 -> 23;
            case 56 -> 36;
            case 57 -> 35;
            case 58 -> 16;
            case 59 -> 33;
            case 60 -> 39;
            case 61 -> 40;
            case 62 -> 50;
            default -> 44;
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
        EventRender.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] = "'0@g,w;*B;6c+)\t*2k-,Sg?r!lB?;l<1\t;;l,'Ug\u001bt-,S\u001b;l,'U";
        objectArray[1] = "oC";
        objectArray[2] = Void.TYPE;
        EventRender.e[2] = "java/lang/Void";
        objectArray[3] = "vi";
        objectArray[4] = Float.TYPE;
        EventRender.e[4] = "java/lang/Float";
        objectArray[5] = "!E\u0005v>\u0013*J\u00149_\u001d!A\u0010c";
        objectArray[6] = "N,QH \u001a\u0011*D\"\u049b\"J'\u000bH.K\u001b?TG";
        objectArray[7] = ";=-j^\u0018d;8\u0000\u0443 >o}c_R;$=e4\u0019t:\u007fn_Lm?-\u0000";
        Object[] objectArray2 = objectArray;
        objectArray[8] = "4\u0018\"&o\u001ck\u001e7L\u0473$1Jr/nV4\u00012)\u0005";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventRender.e(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                EventRender.d[n] = clazz = Class.forName(e[n]);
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
        Field field = EventRender.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventRender.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = EventRender.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventRender.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventRender.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventRender.c(clazz3, string2, clazz2)) != null) {
                    EventRender.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventRender.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventRender.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventRender.f(360802310956216L, 0L);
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
        Method method = EventRender.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventRender.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = EventRender.e(l, l2);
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
                clazz3 = EventRender.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventRender.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventRender.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventRender.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventRender.f(360802310956216L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventRender.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventRender.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventRender.f(360802310956216L, 0L);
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
            if (c == '\u00c5' || c == 'Q' || c == 'B' || c == 'X') {
                field = EventRender.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'Q' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'B' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventRender.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'w' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventRender.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/render/EventRender" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventRender.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
}

