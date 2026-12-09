/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.events.game.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_11659;
import net.minecraft.class_4587;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class EventCancellableImpl
extends EventCancellable {
    private final float field545;
    private final class_4587 field425;
    private class_11659 field443;
    private static final long a = RusherhackImpl47.a(1474192838737310500L, 3041371441435811791L, MethodHandles.lookup().lookupClass()).a(262641650923763L);
    private static final Object[] b = new Object[10];
    private static final String[] e = new String[10];

    public void field575(class_11659 object) {
        long l = a ^ 0xC1AC827F73EL;
        EventCancellableImpl c_2E2A31 = object2;
        Object object2 = object;
        object = c_2E2A31;
        ((EventCancellableImpl)object).field443 = object2;
    }

    @Override
    public Stage getPreferredStage() {
        long l = a ^ 0x77DCBE4C3C05L;
        return Stage.PRE;
    }

    public class_11659 invoke4() {
        long l = a ^ 0x2D4E21F0BE8AL;
        return this.field443;
    }

    public class_4587 field20() {
        long l = a ^ 0x7D6567BE9169L;
        return this.field425;
    }

    public float field212() {
        long l = a ^ 0x3D1FB4BF13BBL;
        return this.field545;
    }

    public EventCancellableImpl(class_4587 class_45872, float f, class_11659 object) {
        long l = a ^ 0x2C06B9F031A0L;
        EventCancellableImpl c_2E2A31 = object2;
        Object object2 = object;
        Object object3 = object = c_2E2A31;
        ((EventCancellableImpl)object).field425 = class_45872;
        ((EventCancellableImpl)object3).field545 = f;
        ((EventCancellableImpl)object3).field443 = object2;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    static {
        EventCancellableImpl.c();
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
            case 0 -> 37;
            case 1 -> 40;
            case 2 -> 26;
            case 3 -> 19;
            case 4 -> 5;
            case 5 -> 58;
            case 6 -> 15;
            case 7 -> 8;
            case 8 -> 16;
            case 9 -> 7;
            case 10 -> 42;
            case 11 -> 10;
            case 12 -> 2;
            case 13 -> 56;
            case 14 -> 48;
            case 15 -> 3;
            case 16 -> 30;
            case 17 -> 31;
            case 18 -> 1;
            case 19 -> 28;
            case 20 -> 50;
            case 21 -> 47;
            case 22 -> 38;
            case 23 -> 17;
            case 24 -> 9;
            case 25 -> 52;
            case 26 -> 34;
            case 27 -> 46;
            case 28 -> 49;
            case 29 -> 27;
            case 30 -> 21;
            case 31 -> 22;
            case 32 -> 20;
            case 33 -> 57;
            case 34 -> 6;
            case 35 -> 13;
            case 36 -> 25;
            case 37 -> 33;
            case 38 -> 54;
            case 39 -> 43;
            case 40 -> 4;
            case 41 -> 61;
            case 42 -> 55;
            case 43 -> 0;
            case 44 -> 35;
            case 45 -> 60;
            case 46 -> 62;
            case 47 -> 18;
            case 48 -> 51;
            case 49 -> 14;
            case 50 -> 29;
            case 51 -> 11;
            case 52 -> 32;
            case 53 -> 59;
            case 54 -> 44;
            case 55 -> 12;
            case 56 -> 63;
            case 57 -> 39;
            case 58 -> 41;
            case 59 -> 23;
            case 60 -> 45;
            case 61 -> 53;
            case 62 -> 36;
            default -> 24;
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
        EventCancellableImpl.e[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "j()\u0010'Tv2+L=@f1`]9H`4:\u0010<Lu6`[#Dk.=\u00102@h?`L0Oa?<\u0010\u0098";
        objectArray[1] = "\u000b>\\aE\u0001\u000b>K=I\u000e\u0011uK#I\u001b\u0016\u0004\u0019~\u001e]\\";
        objectArray[2] = "\u0001\u0004\")@-\u001d\u001e uZ9\r\u001dkd]*\u000bX qW6\u001aX6sS?\u000bX\u0016sS?\u000b";
        objectArray[3] = Float.TYPE;
        EventCancellableImpl.e[3] = "java/lang/Float";
        objectArray[4] = "CEK\u0007h\u0007CE\\[d\bY\u000e\\Ed\u001d^\u007f\u000b\u001c=Y";
        objectArray[5] = "DN{>%\u0007OAjqD\tDJn+";
        objectArray[6] = "\tGo1{\u0000\u0001\u0007w\r\u042aiQ\u0002{j\u007fWX[{d";
        objectArray[7] = "dYl5tn&]\"n\n\f\u0007z\u001cfd$7I&$`jl";
        objectArray[8] = ")NB\"|P!\u000eZ\u001e\u04d99r\u000b\rbeB:\u0004L\u007f";
        Object[] objectArray2 = objectArray;
        objectArray[9] = "h\u0019A\u0014gu`YY(\u0412\u001c3\u0013ZFp&p\u0010FR";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventCancellableImpl.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventCancellableImpl.b[n] = clazz = Class.forName(e[n]);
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
        Field field = EventCancellableImpl.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventCancellableImpl.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventCancellableImpl.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventCancellableImpl.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventCancellableImpl.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventCancellableImpl.e(clazz3, string2, clazz2)) != null) {
                    EventCancellableImpl.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventCancellableImpl.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventCancellableImpl.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventCancellableImpl.j(411546536547078L, 0L);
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
        Method method = EventCancellableImpl.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventCancellableImpl.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventCancellableImpl.i(l, l2);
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
                clazz3 = EventCancellableImpl.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventCancellableImpl.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventCancellableImpl.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventCancellableImpl.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventCancellableImpl.j(411546536547078L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventCancellableImpl.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventCancellableImpl.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventCancellableImpl.j(411546536547078L, 0L);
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
            if (c == 'x' || c == 'w' || c == '\u00dd' || c == 'g') {
                field = EventCancellableImpl.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'x' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'w' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventCancellableImpl.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00da' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'X' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventCancellableImpl.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/events/game/render/EventCancellableImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventCancellableImpl.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

