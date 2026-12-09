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
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class EventRenderScreen$Background
extends EventCancellable {
    private final class_332 string125;
    private final class_437 field247;
    private static final long a = RusherhackImpl47.a(-8531081498008002228L, 4155603090669830044L, MethodHandles.lookup().lookupClass()).a(11592577356824L);
    private static final Object[] b = new Object[6];
    private static final String[] e = new String[6];

    public EventRenderScreen$Background(class_437 class_4372, class_332 object) {
        EventRenderScreen$Background eventRenderScreen$Background = object2;
        Object object2 = object;
        Object object3 = object = eventRenderScreen$Background;
        ((EventRenderScreen$Background)object3).field247 = class_4372;
        ((EventRenderScreen$Background)object3).string125 = object2;
    }

    public class_332 getGraphics() {
        long l = a ^ 0x19F672B7D063L;
        return this.string125;
    }

    public class_437 getScreen() {
        long l = a ^ 0x3D7E84465737L;
        return this.field247;
    }

    static {
        EventRenderScreen$Background.c();
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (e[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 0;
            case 1 -> 48;
            case 2 -> 53;
            case 3 -> 46;
            case 4 -> 58;
            case 5 -> 52;
            case 6 -> 21;
            case 7 -> 7;
            case 8 -> 31;
            case 9 -> 63;
            case 10 -> 39;
            case 11 -> 49;
            case 12 -> 27;
            case 13 -> 50;
            case 14 -> 19;
            case 15 -> 20;
            case 16 -> 35;
            case 17 -> 22;
            case 18 -> 6;
            case 19 -> 18;
            case 20 -> 51;
            case 21 -> 3;
            case 22 -> 40;
            case 23 -> 43;
            case 24 -> 16;
            case 25 -> 36;
            case 26 -> 62;
            case 27 -> 28;
            case 28 -> 26;
            case 29 -> 23;
            case 30 -> 32;
            case 31 -> 29;
            case 32 -> 44;
            case 33 -> 60;
            case 34 -> 41;
            case 35 -> 54;
            case 36 -> 15;
            case 37 -> 8;
            case 38 -> 25;
            case 39 -> 38;
            case 40 -> 9;
            case 41 -> 12;
            case 42 -> 10;
            case 43 -> 17;
            case 44 -> 57;
            case 45 -> 14;
            case 46 -> 5;
            case 47 -> 4;
            case 48 -> 24;
            case 49 -> 1;
            case 50 -> 11;
            case 51 -> 2;
            case 52 -> 30;
            case 53 -> 56;
            case 54 -> 42;
            case 55 -> 45;
            case 56 -> 55;
            case 57 -> 37;
            case 58 -> 47;
            case 59 -> 61;
            case 60 -> 33;
            case 61 -> 59;
            case 62 -> 13;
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
        EventRenderScreen$Background.e[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "w1k\u001ax\tk+iFb\u001d{(\"Wf\u0015}-x\u001ak\fqmiBo\u0012l0\"Fo\u0012|&~\u001aO\n}-xfo\u0012|&~gi\u000e}&b\u0010H\u001d{(kFe\tv'";
        objectArray[1] = "\u0016\n\u0011S6[\u0016\n\u0006\u000f:T\fA\u0006\u0011:A\u000b0VNi";
        objectArray[2] = "\rUX95\u0010\rUOe9\u001f\u0017\u001eO{9\n\u0010o\u0018$o";
        objectArray[3] = "'`\u0007z8\u001b,o\u00165Y\u0015'd\u0012o";
        objectArray[4] = "\u0016\u0006W\u0001T\u0011YULb\u04f2,WNG\u0004\tPDY\u0014";
        Object[] objectArray2 = objectArray;
        objectArray[5] = "[K)\u0006h&\u0014\u00182e\u0261\u001b]\u0016m\u0018bjU\u000b&\t";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventRenderScreen$Background.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventRenderScreen$Background.b[n] = clazz = Class.forName(e[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = EventRenderScreen$Background.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventRenderScreen$Background.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventRenderScreen$Background.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventRenderScreen$Background.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventRenderScreen$Background.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventRenderScreen$Background.e(clazz3, string2, clazz2)) != null) {
                    EventRenderScreen$Background.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventRenderScreen$Background.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventRenderScreen$Background.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventRenderScreen$Background.j(246096858325412L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = EventRenderScreen$Background.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventRenderScreen$Background.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventRenderScreen$Background.i(l, l2);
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
                String string2 = e[n];
                int n3 = string2.indexOf(8);
                clazz3 = EventRenderScreen$Background.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventRenderScreen$Background.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventRenderScreen$Background.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventRenderScreen$Background.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventRenderScreen$Background.j(246096858325412L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventRenderScreen$Background.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventRenderScreen$Background.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventRenderScreen$Background.j(246096858325412L, 0L);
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

    private static MethodHandle c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00dd' || c == '\u00d0' || c == 'j' || c == '\u00df') {
                field = EventRenderScreen$Background.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d0' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'j' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventRenderScreen$Background.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventRenderScreen$Background.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/render/EventRenderScreen$Background" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventRenderScreen$Background.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

