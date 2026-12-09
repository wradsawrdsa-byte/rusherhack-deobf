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
import net.minecraft.class_1735;
import net.minecraft.class_332;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class EventCancellableImpl2
extends EventCancellable {
    private final class_332 field138;
    private final class_1735 string107;
    private static final long a = RusherhackImpl47.a(3328038561409317770L, 683560368239270337L, MethodHandles.lookup().lookupClass()).a(6811661796158L);
    private static final Object[] b = new Object[8];
    private static final String[] e = new String[8];

    public class_1735 field95() {
        long l = a ^ 0x1631E270E0D2L;
        return this.string107;
    }

    @Override
    public Stage getPreferredStage() {
        long l = a ^ 0x5A1CFD87A4B8L;
        return Stage.POST;
    }

    public class_332 field385() {
        long l = a ^ 0x4B2D673ED81AL;
        return this.field138;
    }

    public EventCancellableImpl2(class_332 class_3322, class_1735 object) {
        EventCancellableImpl2 c_3B33FE = object2;
        Object object2 = object;
        Object object3 = object = c_3B33FE;
        ((EventCancellableImpl2)object3).field138 = class_3322;
        ((EventCancellableImpl2)object3).string107 = object2;
    }

    static {
        EventCancellableImpl2.c();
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
            case 0 -> 42;
            case 1 -> 35;
            case 2 -> 23;
            case 3 -> 20;
            case 4 -> 2;
            case 5 -> 58;
            case 6 -> 22;
            case 7 -> 28;
            case 8 -> 24;
            case 9 -> 57;
            case 10 -> 29;
            case 11 -> 60;
            case 12 -> 31;
            case 13 -> 12;
            case 14 -> 52;
            case 15 -> 50;
            case 16 -> 4;
            case 17 -> 43;
            case 18 -> 41;
            case 19 -> 56;
            case 20 -> 5;
            case 21 -> 45;
            case 22 -> 62;
            case 23 -> 34;
            case 24 -> 53;
            case 25 -> 49;
            case 26 -> 15;
            case 27 -> 59;
            case 28 -> 46;
            case 29 -> 0;
            case 30 -> 8;
            case 31 -> 55;
            case 32 -> 3;
            case 33 -> 48;
            case 34 -> 19;
            case 35 -> 1;
            case 36 -> 30;
            case 37 -> 16;
            case 38 -> 61;
            case 39 -> 21;
            case 40 -> 54;
            case 41 -> 39;
            case 42 -> 14;
            case 43 -> 40;
            case 44 -> 7;
            case 45 -> 63;
            case 46 -> 6;
            case 47 -> 25;
            case 48 -> 47;
            case 49 -> 13;
            case 50 -> 27;
            case 51 -> 10;
            case 52 -> 33;
            case 53 -> 32;
            case 54 -> 9;
            case 55 -> 11;
            case 56 -> 44;
            case 57 -> 36;
            case 58 -> 26;
            case 59 -> 37;
            case 60 -> 17;
            case 61 -> 51;
            case 62 -> 18;
            default -> 38;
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
        EventCancellableImpl2.e[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "\u0002u= ub\u001eo?|ov\u000eltmk~\bi. nz\u001dktkqr\u0003s) `v\u0000bt|by\tb( \u0517";
        objectArray[1] = "\u001ew1!03\u001ew&}<<\u0004<&c<)\u0003Mv<o";
        objectArray[2] = "hf \bLKhf7T@Dr-7J@Qu\\e\u0011\u0012\u0017";
        objectArray[3] = "@H\u0018KZ\u0015\\R\u001a\u0017@\u0001LQQ\u0006G\u0012J\u0014\u001a\u0013M\u000e[\u0014\f\u0011I\u0007J\u0014,\u0011I\u0007J";
        objectArray[4] = "=\u001a\r\u0016;~6\u0015\u001cYZp=\u001e\u0018\u0003";
        objectArray[5] = "f\u000b&Jr<{T+z\u0428F?\u0016*\n|)8\u000f$\u001a";
        objectArray[6] = "@Q5\u000e\u007f!\u0005Oo[\u000e\u0013=pXe41K@u\u000fq/\u0011\u0015";
        Object[] objectArray2 = objectArray;
        objectArray[7] = "!ZWN\u001eo<\u0005Z~\u0100\u0015xWH@A)0NJC";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventCancellableImpl2.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventCancellableImpl2.b[n] = clazz = Class.forName(e[n]);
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
        Field field = EventCancellableImpl2.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventCancellableImpl2.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventCancellableImpl2.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventCancellableImpl2.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventCancellableImpl2.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventCancellableImpl2.e(clazz3, string2, clazz2)) != null) {
                    EventCancellableImpl2.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventCancellableImpl2.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventCancellableImpl2.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventCancellableImpl2.j(343438300734662L, 0L);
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
        Method method = EventCancellableImpl2.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventCancellableImpl2.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventCancellableImpl2.i(l, l2);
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
                clazz3 = EventCancellableImpl2.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventCancellableImpl2.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventCancellableImpl2.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventCancellableImpl2.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventCancellableImpl2.j(343438300734662L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventCancellableImpl2.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventCancellableImpl2.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventCancellableImpl2.j(343438300734662L, 0L);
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
            if (c == 'o' || c == '\u00d9' || c == 'J' || c == '\u00e1') {
                field = EventCancellableImpl2.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'o' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d9' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'J' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventCancellableImpl2.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventCancellableImpl2.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/events/game/render/EventCancellableImpl2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventCancellableImpl2.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

