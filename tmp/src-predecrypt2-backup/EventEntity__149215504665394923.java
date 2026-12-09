/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1297;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public abstract class EventEntity
extends EventCancellable {
    private final class_1297 field20;
    private static int[] field187;
    private static final long a;
    private static final Object[] e;
    private static final String[] i;

    public EventEntity(class_1297 object) {
        EventEntity eventEntity = object2;
        Object object2 = object;
        object = eventEntity;
        ((EventEntity)object).field20 = object2;
    }

    public class_1297 getEntity() {
        long l = a ^ 0x329B054B516BL;
        return this.field20;
    }

    public static void field148(int[] nArray) {
        field187 = nArray;
    }

    public static int[] invoke87() {
        return field187;
    }

    static {
        a = RusherhackImpl47.a(3877129121821232501L, -2835536383412206536L, MethodHandles.lookup().lookupClass()).a(58509414751247L);
        long l = a ^ 0x684ADBA9A893L;
        e = new Object[9];
        i = new String[9];
        EventEntity.c();
        if (EventEntity.invoke87() == null) {
            EventEntity.c("e", (Object)new int[4], (long)-4307981198704006858L, (long)l);
        }
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 55;
            case 1 -> 0;
            case 2 -> 23;
            case 3 -> 38;
            case 4 -> 58;
            case 5 -> 3;
            case 6 -> 63;
            case 7 -> 19;
            case 8 -> 21;
            case 9 -> 8;
            case 10 -> 9;
            case 11 -> 15;
            case 12 -> 13;
            case 13 -> 12;
            case 14 -> 14;
            case 15 -> 50;
            case 16 -> 40;
            case 17 -> 61;
            case 18 -> 36;
            case 19 -> 6;
            case 20 -> 4;
            case 21 -> 49;
            case 22 -> 41;
            case 23 -> 60;
            case 24 -> 2;
            case 25 -> 62;
            case 26 -> 44;
            case 27 -> 30;
            case 28 -> 48;
            case 29 -> 1;
            case 30 -> 22;
            case 31 -> 57;
            case 32 -> 33;
            case 33 -> 53;
            case 34 -> 39;
            case 35 -> 35;
            case 36 -> 26;
            case 37 -> 17;
            case 38 -> 47;
            case 39 -> 56;
            case 40 -> 45;
            case 41 -> 59;
            case 42 -> 32;
            case 43 -> 18;
            case 44 -> 7;
            case 45 -> 43;
            case 46 -> 31;
            case 47 -> 20;
            case 48 -> 34;
            case 49 -> 24;
            case 50 -> 54;
            case 51 -> 27;
            case 52 -> 52;
            case 53 -> 37;
            case 54 -> 11;
            case 55 -> 16;
            case 56 -> 28;
            case 57 -> 46;
            case 58 -> 42;
            case 59 -> 29;
            case 60 -> 25;
            case 61 -> 51;
            case 62 -> 10;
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
        EventEntity.i[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = e;
        e[0] = "3fhi@'/|j5Z3?\u007f!$^;9z{iS\"5:j1W<(g!0] 0p!\u0002D72`J)F;(m";
        objectArray[1] = "=s";
        objectArray[2] = Void.TYPE;
        EventEntity.i[2] = "java/lang/Void";
        objectArray[3] = "^+";
        objectArray[4] = "9pa\u001b[c9pvGWl#;vYWy$J$\u0007\u000f=";
        objectArray[5] = "\u001f|j\u0002F\u000f\u0014s{M'\u0001\u001fx\u007f\u0017";
        objectArray[6] = "d\u0000T\u0016@\u0017#Q\u0019x\u01bfhb\u0007SE\r\u0001aZQA1Q5_Z\u0004\u0001\u0018c\f\u0013x";
        objectArray[7] = "\u0015C\u0003)_<R\u0012NG\u0430C\u0013D\u0004z\u0012*\u0010\u0019\u0006~.";
        Object[] objectArray2 = objectArray;
        objectArray[8] = "K\u001b=\u0018ec\fJpv\u00a6\u001cLG\"\u001a%v\u001eC%\f";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventEntity.i(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                EventEntity.e[n] = clazz = Class.forName(i[n]);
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
        Field field = EventEntity.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventEntity.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventEntity.i(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = EventEntity.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventEntity.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventEntity.e(clazz3, string2, clazz2)) != null) {
                    EventEntity.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventEntity.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventEntity.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventEntity.j(357984100684448L, 0L);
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
        Method method = EventEntity.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventEntity.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventEntity.i(l, l2);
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
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = EventEntity.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventEntity.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventEntity.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventEntity.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventEntity.j(357984100684448L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventEntity.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventEntity.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventEntity.j(357984100684448L, 0L);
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
            if (c == '\u00fc' || c == '\u00f5' || c == '\u00f3' || c == 'N') {
                field = EventEntity.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fc' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f5' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventEntity.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'e' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventEntity.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/world/EventEntity" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventEntity.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
}

