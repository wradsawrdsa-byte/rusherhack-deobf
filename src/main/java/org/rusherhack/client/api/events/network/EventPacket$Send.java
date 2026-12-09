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
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventPacket$Send
extends EventPacket {
    private static Setting[] field210;
    private static final Object[] k;
    private static final String[] l;

    public EventPacket$Send(class_2596<?> object) {
        EventPacket$Send eventPacket$Send = object2;
        Object object2 = object;
        object = eventPacket$Send;
    }

    public static void invoke103(Setting[] settingArray) {
        field210 = settingArray;
    }

    public static Setting[] invoke124() {
        return field210;
    }

    static {
        long l = RusherhackImpl47.a(-3932994298493628587L, -191599038295116173L, MethodHandles.lookup().lookupClass()).a(28371428845655L) ^ 0x5102BDF0A49BL;
        k = new Object[7];
        EventPacket$Send.l = new String[7];
        EventPacket$Send.d();
        if (EventPacket$Send.d("\u00ec", (long)2018647847645275637L, (long)l) == null) {
            EventPacket$Send.d("\u00ec", (Object)new Setting[5], (long)2018583212291220399L, (long)l);
        }
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (EventPacket$Send.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 0;
            case 1 -> 53;
            case 2 -> 57;
            case 3 -> 15;
            case 4 -> 24;
            case 5 -> 28;
            case 6 -> 38;
            case 7 -> 47;
            case 8 -> 7;
            case 9 -> 16;
            case 10 -> 19;
            case 11 -> 37;
            case 12 -> 42;
            case 13 -> 5;
            case 14 -> 50;
            case 15 -> 29;
            case 16 -> 48;
            case 17 -> 55;
            case 18 -> 12;
            case 19 -> 13;
            case 20 -> 61;
            case 21 -> 32;
            case 22 -> 8;
            case 23 -> 11;
            case 24 -> 14;
            case 25 -> 58;
            case 26 -> 10;
            case 27 -> 39;
            case 28 -> 49;
            case 29 -> 1;
            case 30 -> 2;
            case 31 -> 31;
            case 32 -> 59;
            case 33 -> 25;
            case 34 -> 33;
            case 35 -> 56;
            case 36 -> 20;
            case 37 -> 44;
            case 38 -> 9;
            case 39 -> 46;
            case 40 -> 40;
            case 41 -> 27;
            case 42 -> 30;
            case 43 -> 21;
            case 44 -> 54;
            case 45 -> 35;
            case 46 -> 62;
            case 47 -> 36;
            case 48 -> 6;
            case 49 -> 43;
            case 50 -> 63;
            case 51 -> 18;
            case 52 -> 22;
            case 53 -> 4;
            case 54 -> 60;
            case 55 -> 52;
            case 56 -> 41;
            case 57 -> 45;
            case 58 -> 23;
            case 59 -> 26;
            case 60 -> 51;
            case 61 -> 17;
            case 62 -> 34;
            default -> 3;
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
        EventPacket$Send.l[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = k;
        k[0] = "?_\u0006@\u0010,#E\u0004\u001c\n83FO\r\u000e05C\u0015@\u0003)9\u0003\u0004\u0018\u00077$^O\u0000\u0007-'B\u0013\u0005L\u001c&H\u000f\u001a283F\u0004\u001aF\n5C\u0005";
        objectArray[1] = "\u001d^/)\u000ek4g33\f7.s#0G&)`%u\u001a 2f)5\u000ek\u0015w4/\u0000+!)";
        objectArray[2] = Void.TYPE;
        EventPacket$Send.l[2] = "java/lang/Void";
        objectArray[3] = "zcu@h(SZiZjtINyY!eN]\u007f\u001c|cU[s\\h(rJnFfhF\u0014";
        objectArray[4] = "F\n\u0015KCBM\u0005\u0004\u0004\"LF\u000e\u0000^";
        objectArray[5] = "@XNw#\u0012_\\P\u001e\u04d8~\u001dER}}\u0010H\u001d\u000f~@GHIQs/\u0007NGS\u001e";
        Object[] objectArray2 = objectArray;
        objectArray[6] = "\u00173S\u000b\u0001\n\b7Mb\u056cfJ.O\u0001_\b\u001fv\u0012\u0002b";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventPacket$Send.m(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                EventPacket$Send.k[n] = clazz = Class.forName(EventPacket$Send.l[n]);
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
        Field field = EventPacket$Send.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventPacket$Send.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = EventPacket$Send.m(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = EventPacket$Send.l[n];
            int n2 = string.indexOf(8);
            Class clazz = EventPacket$Send.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventPacket$Send.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventPacket$Send.g(clazz3, string2, clazz2)) != null) {
                    EventPacket$Send.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventPacket$Send.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventPacket$Send.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventPacket$Send.n(340363492194611L, 0L);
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
        Method method = EventPacket$Send.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventPacket$Send.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = EventPacket$Send.m(l, l2);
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
                String string2 = EventPacket$Send.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = EventPacket$Send.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventPacket$Send.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventPacket$Send.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventPacket$Send.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventPacket$Send.n(340363492194611L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventPacket$Send.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventPacket$Send.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventPacket$Send.n(340363492194611L, 0L);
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
            if (c == 'p' || c == '\u00c5' || c == 'I' || c == 'b') {
                field = EventPacket$Send.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'p' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c5' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'I' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventPacket$Send.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'T' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ec' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventPacket$Send.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/network/EventPacket$Send" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventPacket$Send.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T d(Object... args) {
        return null;
    }
}

