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
import net.minecraft.class_2596;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class EventPacket$Receive
extends EventPacket {
    private static int[] field85;
    private static final Object[] k;
    private static final String[] l;

    public EventPacket$Receive(class_2596<?> object) {
        EventPacket$Receive eventPacket$Receive = object2;
        Object object2 = object;
        object = eventPacket$Receive;
    }

    public static void string132(int[] nArray) {
        field85 = nArray;
    }

    public static int[] invoke104() {
        return field85;
    }

    static {
        long l = RusherhackImpl47.a(9053373164436692980L, 6211482036846574942L, MethodHandles.lookup().lookupClass()).a(228595351315833L) ^ 0x6D9B466617FCL;
        k = new Object[7];
        EventPacket$Receive.l = new String[7];
        EventPacket$Receive.d();
        if (EventPacket$Receive.d("L", (long)6616076050607088477L, (long)l) != null) {
            EventPacket$Receive.d("L", (Object)new int[4], (long)6616347078326995246L, (long)l);
        }
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (EventPacket$Receive.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 27;
            case 1 -> 0;
            case 2 -> 14;
            case 3 -> 38;
            case 4 -> 4;
            case 5 -> 37;
            case 6 -> 23;
            case 7 -> 36;
            case 8 -> 57;
            case 9 -> 44;
            case 10 -> 2;
            case 11 -> 31;
            case 12 -> 5;
            case 13 -> 18;
            case 14 -> 42;
            case 15 -> 47;
            case 16 -> 52;
            case 17 -> 34;
            case 18 -> 54;
            case 19 -> 35;
            case 20 -> 55;
            case 21 -> 11;
            case 22 -> 9;
            case 23 -> 29;
            case 24 -> 50;
            case 25 -> 6;
            case 26 -> 39;
            case 27 -> 17;
            case 28 -> 58;
            case 29 -> 16;
            case 30 -> 56;
            case 31 -> 53;
            case 32 -> 61;
            case 33 -> 40;
            case 34 -> 19;
            case 35 -> 60;
            case 36 -> 21;
            case 37 -> 1;
            case 38 -> 43;
            case 39 -> 24;
            case 40 -> 62;
            case 41 -> 25;
            case 42 -> 48;
            case 43 -> 7;
            case 44 -> 15;
            case 45 -> 51;
            case 46 -> 22;
            case 47 -> 32;
            case 48 -> 59;
            case 49 -> 45;
            case 50 -> 12;
            case 51 -> 33;
            case 52 -> 10;
            case 53 -> 13;
            case 54 -> 30;
            case 55 -> 46;
            case 56 -> 28;
            case 57 -> 41;
            case 58 -> 3;
            case 59 -> 20;
            case 60 -> 26;
            case 61 -> 8;
            case 62 -> 49;
            default -> 63;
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
        EventPacket$Receive.l[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = k;
        k[0] = "\f\u0004&X\u001aM\u0010\u001e$\u0004\u0000Y\u0000\u001do\u0015\u0004Q\u0006\u00185X\tH\nX$\u0000\rV\u0017\u0005o\u0018\rL\u0014\u00193\u001dF}\u0015\u0013/\u00028Y\u0000\u001d$\u0002Lj\u0006\u0015$\u001f\u001e]";
        objectArray[1] = "\u0001\u000e";
        objectArray[2] = "j-";
        objectArray[3] = Void.TYPE;
        EventPacket$Receive.l[3] = "java/lang/Void";
        objectArray[4] = "9JAq}g2EP>\u001ci9NTd";
        objectArray[5] = "\u0007L\u001e\u001aV\u001e\fD]g\u04f5uT\f^W\rEVD\u0018\u001bi";
        Object[] objectArray2 = objectArray;
        objectArray[6] = "\u000bkK\u0017^!\u0000c\bj\u04a6JX+\u000bZ\u0005zZcM\u0016ap\u000fnJ\u0003Xp\u001b-Oj";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventPacket$Receive.m(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                EventPacket$Receive.k[n] = clazz = Class.forName(EventPacket$Receive.l[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field g(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field h(Class clazz, String string, Class clazz2) {
        Field field = EventPacket$Receive.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventPacket$Receive.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = EventPacket$Receive.m(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = EventPacket$Receive.l[n];
            int n2 = string.indexOf(8);
            Class clazz = EventPacket$Receive.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventPacket$Receive.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventPacket$Receive.g(clazz3, string2, clazz2)) != null) {
                    EventPacket$Receive.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventPacket$Receive.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventPacket$Receive.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventPacket$Receive.n(347538767987002L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method g(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method h(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = EventPacket$Receive.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventPacket$Receive.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = EventPacket$Receive.m(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = EventPacket$Receive.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = EventPacket$Receive.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventPacket$Receive.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventPacket$Receive.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventPacket$Receive.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventPacket$Receive.n(347538767987002L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventPacket$Receive.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventPacket$Receive.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventPacket$Receive.n(347538767987002L, 0L);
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

    private static MethodHandle d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ff' || c == '\u00e4' || c == 'A' || c == '\u00aa') {
                field = EventPacket$Receive.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ff' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e4' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'A' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventPacket$Receive.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'L' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventPacket$Receive.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/network/EventPacket$Receive" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventPacket$Receive.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T d(Object... args) {
        return null;
    }
}

