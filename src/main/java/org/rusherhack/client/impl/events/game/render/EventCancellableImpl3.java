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
import net.minecraft.class_332;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class EventCancellableImpl3
extends EventCancellable {
    private final class_332 string129;
    private final int method43;
    private final int field249;
    private final int field436;
    private static final long a = RusherhackImpl47.a(5032350914699392819L, 3898415047833672261L, MethodHandles.lookup().lookupClass()).a(277227831878503L);
    private static final Object[] b = new Object[10];
    private static final String[] e = new String[10];

    public class_332 invoke48() {
        long l = a ^ 0x9B7F94A9366L;
        return this.string129;
    }

    public int field122() {
        long l = a ^ 0x30051CA2ADAEL;
        return this.method43;
    }

    public EventCancellableImpl3(class_332 class_3322, int n, int n2, int n3) {
        EventCancellableImpl3 c_482E1A;
        int n4 = n3;
        EventCancellableImpl3 c_482E1A2 = c_482E1A = this;
        EventCancellableImpl3 c_482E1A3 = c_482E1A;
        c_482E1A3.string129 = class_3322;
        c_482E1A3.method43 = n;
        c_482E1A2.field249 = n2;
        c_482E1A2.field436 = n4;
    }

    @Override
    public Stage getPreferredStage() {
        long l = a ^ 0x2237FFF622F9L;
        return Stage.PRE;
    }

    public int field522() {
        long l = a ^ 0x5BE78A0C2FCEL;
        return this.field436;
    }

    public int field373() {
        long l = a ^ 0x25E3EA9A092CL;
        return this.field249;
    }

    static {
        EventCancellableImpl3.c();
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
            case 0 -> 45;
            case 1 -> 29;
            case 2 -> 2;
            case 3 -> 32;
            case 4 -> 40;
            case 5 -> 19;
            case 6 -> 58;
            case 7 -> 27;
            case 8 -> 21;
            case 9 -> 3;
            case 10 -> 25;
            case 11 -> 16;
            case 12 -> 10;
            case 13 -> 1;
            case 14 -> 56;
            case 15 -> 61;
            case 16 -> 26;
            case 17 -> 17;
            case 18 -> 7;
            case 19 -> 59;
            case 20 -> 18;
            case 21 -> 36;
            case 22 -> 62;
            case 23 -> 28;
            case 24 -> 20;
            case 25 -> 57;
            case 26 -> 38;
            case 27 -> 41;
            case 28 -> 22;
            case 29 -> 51;
            case 30 -> 48;
            case 31 -> 37;
            case 32 -> 13;
            case 33 -> 11;
            case 34 -> 0;
            case 35 -> 24;
            case 36 -> 5;
            case 37 -> 9;
            case 38 -> 15;
            case 39 -> 63;
            case 40 -> 39;
            case 41 -> 30;
            case 42 -> 4;
            case 43 -> 23;
            case 44 -> 33;
            case 45 -> 8;
            case 46 -> 35;
            case 47 -> 50;
            case 48 -> 49;
            case 49 -> 55;
            case 50 -> 42;
            case 51 -> 34;
            case 52 -> 53;
            case 53 -> 54;
            case 54 -> 43;
            case 55 -> 52;
            case 56 -> 44;
            case 57 -> 47;
            case 58 -> 60;
            case 59 -> 12;
            case 60 -> 14;
            case 61 -> 31;
            case 62 -> 46;
            default -> 6;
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
        EventCancellableImpl3.e[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "}-[\u0003%~a7Y_?jq4\u0012N;bw1H\u0003>fb3\u0012H!n|+O\u00030j\u007f:\u0012_2ev:N\u0003\u02e4";
        objectArray[1] = Integer.TYPE;
        EventCancellableImpl3.e[1] = "java/lang/Integer";
        objectArray[2] = "1K\u0017 \u0017\u0004-Q\u0015|\r\u0010=R^m\n\u0003;\u0017\u0015x\u0000\u001f*\u0017\u0003z\u0004\u0016;\u0017#z\u0004\u0016;";
        objectArray[3] = "\u0013d\u007fB\u0011*\u0013dh\u001e\u001d%\t/h\u0000\u001d0\u000e^8_N";
        objectArray[4] = "\\\"~ qOW-oo\u0010A\\&k5";
        objectArray[5] = "g\u000e#@Q\u0013k\u0010){\u0405({\u0010{\u0007_B3L{";
        objectArray[6] = "V_zkG*\u0013Fwm:\u00035n\u0014*F5\u0017^eo_8\u0011";
        objectArray[7] = "6\u001c`\u0018K8:\u0002j#\u0498\u0003i\b:MX2m\u00000M";
        objectArray[8] = "\u0014\u0004h9Nw\u0018\u001ab\u0002\u0431L\b\u001a0~@&@F0";
        Object[] objectArray2 = objectArray;
        objectArray[9] = "M\u000bg\r\u0003VA\u0015m6\u025fmQ\u0015?J\r\u0007\u0019I?";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventCancellableImpl3.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventCancellableImpl3.b[n] = clazz = Class.forName(e[n]);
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
        Field field = EventCancellableImpl3.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventCancellableImpl3.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventCancellableImpl3.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventCancellableImpl3.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventCancellableImpl3.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventCancellableImpl3.e(clazz3, string2, clazz2)) != null) {
                    EventCancellableImpl3.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventCancellableImpl3.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventCancellableImpl3.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventCancellableImpl3.j(292213759209637L, 0L);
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
        Method method = EventCancellableImpl3.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventCancellableImpl3.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventCancellableImpl3.i(l, l2);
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
                clazz3 = EventCancellableImpl3.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventCancellableImpl3.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventCancellableImpl3.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventCancellableImpl3.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventCancellableImpl3.j(292213759209637L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventCancellableImpl3.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventCancellableImpl3.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventCancellableImpl3.j(292213759209637L, 0L);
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
            if (c == '\u00c8' || c == 'c' || c == '\u00e2' || c == '\u00cf') {
                field = EventCancellableImpl3.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c8' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'c' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventCancellableImpl3.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'J' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00eb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventCancellableImpl3.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/events/game/render/EventCancellableImpl3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventCancellableImpl3.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

