/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.network;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_2596;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class EventPacket
extends EventCancellable {
    private final class_2596<?> i;
    private static String field90;
    private static final long a;
    private static final Object[] b;
    private static final String[] e;

    @Override
    public Stage getPreferredStage() {
        long l = a ^ 0x6E0E698BAD03L;
        return Stage.PRE;
    }

    public class_2596<?> getPacket() {
        long l = a ^ 0x355EC3BA4370L;
        return this.i;
    }

    public EventPacket(class_2596<?> object) {
        long l = a ^ 0x397A2B005E81L;
        EventPacket eventPacket = object2;
        Object object2 = object;
        object = eventPacket;
        ((EventPacket)object).i = object2;
        String string = EventPacket.invoke9();
        try {
            if (!Setting.string87()) {
                EventPacket.string104("lKWkm");
            }
        }
        catch (class_151 class_1512) {
            throw EventPacket.a(class_1512);
        }
    }

    public static void string104(String string) {
        field90 = string;
    }

    public static String invoke9() {
        return field90;
    }

    static {
        a = RusherhackImpl47.a(-652329574166887960L, 8791849853814592285L, MethodHandles.lookup().lookupClass()).a(36441780514563L);
        long l = a ^ 0x2C2E6B6265E4L;
        b = new Object[15];
        e = new String[15];
        EventPacket.c();
        if (EventPacket.invoke9() == null) {
            EventPacket.string104("PS9cRb");
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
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
            case 0 -> 47;
            case 1 -> 63;
            case 2 -> 9;
            case 3 -> 50;
            case 4 -> 34;
            case 5 -> 52;
            case 6 -> 56;
            case 7 -> 30;
            case 8 -> 23;
            case 9 -> 5;
            case 10 -> 46;
            case 11 -> 27;
            case 12 -> 22;
            case 13 -> 37;
            case 14 -> 54;
            case 15 -> 0;
            case 16 -> 48;
            case 17 -> 39;
            case 18 -> 4;
            case 19 -> 58;
            case 20 -> 16;
            case 21 -> 42;
            case 22 -> 49;
            case 23 -> 55;
            case 24 -> 43;
            case 25 -> 31;
            case 26 -> 29;
            case 27 -> 11;
            case 28 -> 26;
            case 29 -> 53;
            case 30 -> 3;
            case 31 -> 59;
            case 32 -> 51;
            case 33 -> 13;
            case 34 -> 1;
            case 35 -> 15;
            case 36 -> 25;
            case 37 -> 12;
            case 38 -> 17;
            case 39 -> 45;
            case 40 -> 62;
            case 41 -> 61;
            case 42 -> 36;
            case 43 -> 33;
            case 44 -> 60;
            case 45 -> 6;
            case 46 -> 21;
            case 47 -> 20;
            case 48 -> 44;
            case 49 -> 41;
            case 50 -> 14;
            case 51 -> 24;
            case 52 -> 32;
            case 53 -> 8;
            case 54 -> 35;
            case 55 -> 19;
            case 56 -> 10;
            case 57 -> 18;
            case 58 -> 7;
            case 59 -> 28;
            case 60 -> 40;
            case 61 -> 38;
            case 62 -> 57;
            default -> 2;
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
        EventPacket.e[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "'\bS\u001bQ,;\u0012QGK8+\u0011\u001aVL+-TQCF7<TGAB>-TgAB>-";
        objectArray[1] = "v\u0019@d-\fj\u0003B87\u0018z\u0000\t)3\u0010|\u0005Sd>\tpEB<:\u0017m\u0018\t$:\rn\u0004U!q<o\u000eI>\u000f\u0018z\u0000B>";
        objectArray[2] = "v 2F?\u000e}/#\tB\u0016n(*@";
        objectArray[3] = Void.TYPE;
        EventPacket.e[3] = "java/lang/Void";
        objectArray[4] = "~Dw<y\u0012b^u`c\u0006r]>qd\u0015t\u0018cw\u007f\u0013xXw<X\u0002eBy|l";
        objectArray[5] = Boolean.TYPE;
        EventPacket.e[5] = "java/lang/Boolean";
        objectArray[6] = "ij@2\u001b5ijWn\u0017:s!Wp\u0017/tP\u0005)G";
        objectArray[7] = "7\u0000L)H\u000b7\u0000[uD\u0004-K[kD\u0011*:\n2\u001cT";
        objectArray[8] = ";\u0006o\u001e,?0\t~QM1;\u0002z\u000b";
        objectArray[9] = "B\u0013@.\u0017$\u0015\u0003\u0007jj\u00ae{@E:\u0005t\u0007\nD5\u0004H";
        objectArray[10] = "9$@q1\u0019n4\u00075L\u0014\u0000pL~|\u001cz/\u0018lp";
        objectArray[11] = "^\u0016S3AO\u0000M\u0019P!y-(UnA@XD\u000b5\u000b";
        objectArray[12] = "\u000eox\u0006\u0004jY\u007f?Byo7:&\u001aAf\u0007<.\u0005\t\u0006\u000be'@\u00196\rm8\by";
        objectArray[13] = ">\u0012\u0005@7+i\u0002B\u0004J\u0463\u0007A\u0000T%{{\u000b\u0001[$G=\u001cQ_-}c\u0003I\u0001J";
        Object[] objectArray2 = objectArray;
        objectArray[14] = "qBV+1\u0013r\fArQ\u03f4K\u000f\t)kK!H\u0001(j/";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventPacket.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventPacket.b[n] = clazz = Class.forName(e[n]);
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
        Field field = EventPacket.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventPacket.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventPacket.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventPacket.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventPacket.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventPacket.e(clazz3, string2, clazz2)) != null) {
                    EventPacket.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventPacket.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventPacket.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventPacket.j(562956010756226L, 0L);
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
        Method method = EventPacket.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventPacket.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventPacket.i(l, l2);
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
                clazz3 = EventPacket.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventPacket.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventPacket.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventPacket.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventPacket.j(562956010756226L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventPacket.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventPacket.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventPacket.j(562956010756226L, 0L);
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
            if (c == '\u00a3' || c == 'F' || c == '\u00c2' || c == 'v') {
                field = EventPacket.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a3' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'F' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventPacket.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'e' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventPacket.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/network/EventPacket" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventPacket.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

