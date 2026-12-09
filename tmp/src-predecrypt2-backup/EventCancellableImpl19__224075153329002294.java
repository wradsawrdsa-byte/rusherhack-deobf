/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.impl.events.game;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class EventCancellableImpl19
extends EventCancellable {
    @Nullable
    private final class_2350 string45;
    private final class_2338 field160;
    private static Setting[] string49;
    private static final long a;
    private static final Object[] i;
    private static final String[] k;

    public class_2350 invoke42() {
        long l = a ^ 0x212894AB4F74L;
        return this.string45;
    }

    public class_2338 invoke71() {
        long l = a ^ 0x1EB6C9800D2DL;
        return this.field160;
    }

    public EventCancellableImpl19(class_2338 class_23382, class_2350 object) {
        EventCancellableImpl19 c_ED5F54 = object2;
        Object object2 = object;
        Object object3 = object = c_ED5F54;
        ((EventCancellableImpl19)object3).field160 = class_23382;
        ((EventCancellableImpl19)object3).string45 = object2;
    }

    public static void field280(Setting[] settingArray) {
        string49 = settingArray;
    }

    public static Setting[] j() {
        return string49;
    }

    static {
        a = RusherhackImpl47.a(3383259442277315048L, 2279121144146672401L, MethodHandles.lookup().lookupClass()).a(100973913964165L);
        long l = a ^ 0xE6B1233DA45L;
        i = new Object[11];
        k = new String[11];
        EventCancellableImpl19.c();
        if (EventCancellableImpl19.j() != null) {
            EventCancellableImpl19.c("\u00e2", (Object)new Setting[1], (long)1491074490455864437L, (long)l);
        }
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (k[n3] != null) {
            return n3;
        }
        Object object = i[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 12;
            case 1 -> 1;
            case 2 -> 40;
            case 3 -> 22;
            case 4 -> 8;
            case 5 -> 44;
            case 6 -> 49;
            case 7 -> 18;
            case 8 -> 48;
            case 9 -> 3;
            case 10 -> 27;
            case 11 -> 46;
            case 12 -> 33;
            case 13 -> 57;
            case 14 -> 29;
            case 15 -> 15;
            case 16 -> 19;
            case 17 -> 6;
            case 18 -> 37;
            case 19 -> 5;
            case 20 -> 31;
            case 21 -> 38;
            case 22 -> 10;
            case 23 -> 13;
            case 24 -> 30;
            case 25 -> 63;
            case 26 -> 53;
            case 27 -> 56;
            case 28 -> 28;
            case 29 -> 0;
            case 30 -> 59;
            case 31 -> 7;
            case 32 -> 42;
            case 33 -> 52;
            case 34 -> 39;
            case 35 -> 58;
            case 36 -> 43;
            case 37 -> 55;
            case 38 -> 51;
            case 39 -> 23;
            case 40 -> 2;
            case 41 -> 9;
            case 42 -> 61;
            case 43 -> 36;
            case 44 -> 45;
            case 45 -> 16;
            case 46 -> 20;
            case 47 -> 34;
            case 48 -> 32;
            case 49 -> 25;
            case 50 -> 60;
            case 51 -> 62;
            case 52 -> 14;
            case 53 -> 21;
            case 54 -> 35;
            case 55 -> 24;
            case 56 -> 17;
            case 57 -> 11;
            case 58 -> 47;
            case 59 -> 26;
            case 60 -> 41;
            case 61 -> 54;
            case 62 -> 4;
            default -> 50;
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
        EventCancellableImpl19.k[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = i;
        i[0] = "~@\u0007@\u0017NbZ\u0005\u001c\rZrYN\r\tRt\\\u0014@\fVa^N\u000b\u0013^\u007fF\u0013@\u0002Z|WN\u0082";
        objectArray[1] = "V+?A6\u0016V+(\u001d:\u0019L`(\u0003:\fK\u0011y\\hG";
        objectArray[2] = "0qduh\u007f0qs)dp*:s7de-K\"h0&";
        objectArray[3] = "\u0015!H6<\u0005<\u0018T,>Y&\fD/uH!\u001fBj(N:\u0019N*<\u0005\u001d\bS02E)V";
        objectArray[4] = Void.TYPE;
        EventCancellableImpl19.k[4] = "java/lang/Void";
        objectArray[5] = "$\u001d9Fqv\r$%\\s*\u001705_8;\u0010#3\u001ae=\u000b%?Zqv,4\"@\u007f6\u0018j";
        objectArray[6] = "`/!\u0010\b\u0002k 0_i\f`+4\u0005";
        objectArray[7] = "\"H\r+]-u^l\u0185/qq@\u0001z\u0016-3\u0006P";
        objectArray[8] = "-\u001d\u0015Sl)z\u000bt\u000f\u001ew9\u001d\u000b\n/t{\u000bMm";
        objectArray[9] = "9\u0011\u0016axjn\u0007w\u0235\n4-\u0011\b8;7o\u0007N_17<\f\r/hm1Zw";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "\u0012Z*u\u0016\u0000ELK\u018dd\\\u001fE',\bX\bP7";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventCancellableImpl19.i(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                EventCancellableImpl19.i[n] = clazz = Class.forName(k[n]);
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
        Field field = EventCancellableImpl19.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventCancellableImpl19.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventCancellableImpl19.i(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = EventCancellableImpl19.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventCancellableImpl19.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventCancellableImpl19.e(clazz3, string2, clazz2)) != null) {
                    EventCancellableImpl19.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventCancellableImpl19.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventCancellableImpl19.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventCancellableImpl19.j(441658202597529L, 0L);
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
        Method method = EventCancellableImpl19.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventCancellableImpl19.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventCancellableImpl19.i(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = k[n];
                int n3 = string2.indexOf(8);
                clazz3 = EventCancellableImpl19.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventCancellableImpl19.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventCancellableImpl19.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventCancellableImpl19.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventCancellableImpl19.j(441658202597529L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventCancellableImpl19.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventCancellableImpl19.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventCancellableImpl19.j(441658202597529L, 0L);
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
            if (c == '\u00c3' || c == '\u00f1' || c == '\u00db' || c == '\u00f8') {
                field = EventCancellableImpl19.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f1' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00db' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventCancellableImpl19.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'S' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventCancellableImpl19.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/events/game/EventCancellableImpl19" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventCancellableImpl19.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
}

