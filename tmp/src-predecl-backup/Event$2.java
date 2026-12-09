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
import net.minecraft.class_1799;
import net.minecraft.class_332;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.local.LocalAccess;

public final class Event$2
extends Event {
    private final int field109;
    private final int invoke104;
    private final class_332 field262;
    private final class_1799 invoke95;
    private final float field163;
    private static final long a = RusherhackImpl47.a(-2310885517676097680L, 1149080156013407678L, MethodHandles.lookup().lookupClass()).a(41344974389108L);
    private static final Object[] b = new Object[11];
    private static final String[] d = new String[11];

    public int field104() {
        long l = a ^ 0x553202D912F6L;
        return this.field109;
    }

    public class_332 field149() {
        long l = a ^ 0x7C8025F45824L;
        return this.field262;
    }

    public float field64() {
        long l = a ^ 0x495AE507D010L;
        return this.field163;
    }

    public int field472() {
        long l = a ^ 0x98A20C5F6BFL;
        return this.invoke104;
    }

    public Event$2(class_332 class_3322, int n, int n2, float f, class_1799 object) {
        Event$2 c_6180E0 = object2;
        Object object2 = object;
        Object object3 = object = c_6180E0;
        Object object4 = object;
        ((Event$2)object).field262 = class_3322;
        ((Event$2)object4).field109 = n;
        ((Event$2)object4).invoke104 = n2;
        ((Event$2)object3).field163 = f;
        ((Event$2)object3).invoke95 = object2;
    }

    public class_1799 invoke67() {
        long l = a ^ 0x4A5B5364B03AL;
        return this.invoke95;
    }

    static {
        Event$2.b();
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (d[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 16;
            case 1 -> 15;
            case 2 -> 56;
            case 3 -> 50;
            case 4 -> 28;
            case 5 -> 58;
            case 6 -> 3;
            case 7 -> 46;
            case 8 -> 59;
            case 9 -> 37;
            case 10 -> 14;
            case 11 -> 0;
            case 12 -> 26;
            case 13 -> 63;
            case 14 -> 8;
            case 15 -> 57;
            case 16 -> 36;
            case 17 -> 51;
            case 18 -> 62;
            case 19 -> 22;
            case 20 -> 19;
            case 21 -> 21;
            case 22 -> 34;
            case 23 -> 54;
            case 24 -> 13;
            case 25 -> 52;
            case 26 -> 40;
            case 27 -> 18;
            case 28 -> 23;
            case 29 -> 32;
            case 30 -> 43;
            case 31 -> 39;
            case 32 -> 29;
            case 33 -> 47;
            case 34 -> 11;
            case 35 -> 10;
            case 36 -> 31;
            case 37 -> 30;
            case 38 -> 38;
            case 39 -> 20;
            case 40 -> 24;
            case 41 -> 44;
            case 42 -> 5;
            case 43 -> 4;
            case 44 -> 6;
            case 45 -> 33;
            case 46 -> 35;
            case 47 -> 42;
            case 48 -> 55;
            case 49 -> 45;
            case 50 -> 2;
            case 51 -> 1;
            case 52 -> 12;
            case 53 -> 49;
            case 54 -> 41;
            case 55 -> 9;
            case 56 -> 61;
            case 57 -> 60;
            case 58 -> 48;
            case 59 -> 7;
            case 60 -> 53;
            case 61 -> 27;
            case 62 -> 17;
            default -> 25;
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
        Event$2.d[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = b;
        b[0] = "jJs\u001db\u0013vPqAx\u0007fS:P|\u000f`V`\u001dy\u000buT:Vf\u0003kLg\u001dw\u0007h]:Au\ba]f\u001d\u02a0";
        objectArray[1] = Integer.TYPE;
        Event$2.d[1] = "java/lang/Integer";
        objectArray[2] = "'bYd;d'bN87k=)N&7~:X\u001eyd";
        objectArray[3] = "6\u0003O2\u0003=6\u0003Xn\u000f2,HXp\u000f'+9\n+Wm";
        objectArray[4] = Float.TYPE;
        Event$2.d[4] = "java/lang/Float";
        objectArray[5] = "r[9\u000f~ByT(@\u001fLr_,\u001a";
        objectArray[6] = "\u001ctZ\u001dj!\u000fs^e\u0110MGs\u000f\u001cnw\u0019>VT";
        objectArray[7] = "]r\u0016\tl`Nu\u0012q\u04cb\f\u0006uC\bh6X8\u001a@";
        objectArray[8] = "@\nfyroS\rb\u0001\u020b\u0003\u001bVi`yyBAao";
        objectArray[9] = "M+-8>\u001c^,)@\u046ap\u0015+~$o\u0012Ht#2";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "=d\u00105cU.c\u0014M\u01cd9da\u001278Ic3\u00022";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Event$2.e(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Event$2.b[n] = clazz = Class.forName(d[n]);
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
        Field field = Event$2.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Event$2.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Event$2.e(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = Event$2.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Event$2.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Event$2.c(clazz3, string2, clazz2)) != null) {
                    Event$2.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Event$2.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Event$2.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Event$2.f(375401557848771L, 0L);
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
        Method method = Event$2.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Event$2.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Event$2.e(l, l2);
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
                String string2 = d[n];
                int n3 = string2.indexOf(8);
                clazz3 = Event$2.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Event$2.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Event$2.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Event$2.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Event$2.f(375401557848771L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Event$2.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Event$2.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Event$2.f(375401557848771L, 0L);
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
            if (c == 'e' || c == '\u00d2' || c == 'l' || c == '\u00e5') {
                field = Event$2.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'e' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d2' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'l' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Event$2.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'b' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Event$2.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/events/game/render/Event$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Event$2.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}

