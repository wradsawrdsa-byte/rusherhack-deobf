/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.events.game;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1657;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventImpl10
extends Event {
    private final class_1657 field555;
    private static Setting[] field420;
    private static final long a;
    private static final Object[] b;
    private static final String[] d;

    public class_1657 field23() {
        long l = a ^ 0x589DD6BFE18DL;
        return this.field555;
    }

    public EventImpl10(class_1657 object) {
        EventImpl10 c_C02A9B = object2;
        Object object2 = object;
        object = c_C02A9B;
        ((EventImpl10)object).field555 = object2;
    }

    public int field263() {
        long l = a ^ 0x78EE55D4C720L;
        return this.field555.method_5628();
    }

    public static void field407(Setting[] settingArray) {
        field420 = settingArray;
    }

    public static Setting[] field173() {
        return field420;
    }

    static {
        a = RusherhackImpl47.a(974916827812540480L, -2778470279239551051L, MethodHandles.lookup().lookupClass()).a(19870010877969L);
        long l = a ^ 0x1E859D74AA45L;
        b = new Object[11];
        d = new String[11];
        EventImpl10.b();
        if (EventImpl10.field173() == null) {
            EventImpl10.b("\u00c3", (Object)new Setting[5], (long)-5637442951127747725L, (long)l);
        }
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
            case 0 -> 18;
            case 1 -> 9;
            case 2 -> 38;
            case 3 -> 15;
            case 4 -> 60;
            case 5 -> 6;
            case 6 -> 11;
            case 7 -> 26;
            case 8 -> 7;
            case 9 -> 58;
            case 10 -> 43;
            case 11 -> 50;
            case 12 -> 63;
            case 13 -> 22;
            case 14 -> 12;
            case 15 -> 25;
            case 16 -> 44;
            case 17 -> 33;
            case 18 -> 35;
            case 19 -> 30;
            case 20 -> 37;
            case 21 -> 62;
            case 22 -> 16;
            case 23 -> 1;
            case 24 -> 17;
            case 25 -> 48;
            case 26 -> 42;
            case 27 -> 51;
            case 28 -> 27;
            case 29 -> 29;
            case 30 -> 61;
            case 31 -> 14;
            case 32 -> 49;
            case 33 -> 47;
            case 34 -> 23;
            case 35 -> 53;
            case 36 -> 34;
            case 37 -> 39;
            case 38 -> 52;
            case 39 -> 40;
            case 40 -> 21;
            case 41 -> 4;
            case 42 -> 24;
            case 43 -> 5;
            case 44 -> 28;
            case 45 -> 46;
            case 46 -> 20;
            case 47 -> 19;
            case 48 -> 3;
            case 49 -> 8;
            case 50 -> 10;
            case 51 -> 56;
            case 52 -> 2;
            case 53 -> 54;
            case 54 -> 32;
            case 55 -> 0;
            case 56 -> 31;
            case 57 -> 59;
            case 58 -> 36;
            case 59 -> 57;
            case 60 -> 45;
            case 61 -> 41;
            case 62 -> 55;
            default -> 13;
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
        EventImpl10.d[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = b;
        b[0] = "K\u007f\u0005v\"yWe\u0007*8mGfL;<eAc\u0016v9aTaL=&iJy\u0011v7mIhL\u0166";
        objectArray[1] = "\u00147)\u0000n*\u00147>\\b%\u000e|>Bb0\t\rl\u00186t";
        objectArray[2] = Integer.TYPE;
        EventImpl10.d[2] = "java/lang/Integer";
        objectArray[3] = "0\u00111MR\f\u0019(-WPP\u0003<=T\u001bA\u0004/;\u0011FG\u001f)7QR\f88*K\\L\ff";
        objectArray[4] = Void.TYPE;
        EventImpl10.d[4] = "java/lang/Void";
        objectArray[5] = "~B\u0017x\u001c&W{\u000bb\u001ezMo\u001baUkJ|\u001d$\bmQz\u0011d\u001c&vk\f~\u0012fB5";
        objectArray[6] = "\u0000GRndt\u000bHC!\u0005z\u0000CG{";
        objectArray[7] = "*\u001cp6f\b#\u000b4R\u03e29r\u001f<jkE/\t?<\r\u0002pT?+fWp\u00020R";
        objectArray[8] = "\u007f*+R@\u0000v=o6\u01901')g\u000eMMz?dX+";
        objectArray[9] = "\u000f{\u007f^%\u0017\u0006l;:\u04a6&U62\u0003qH]y0K";
        Object[] objectArray2 = objectArray;
        objectArray[10] = ":C\u0014Y3'2\f\u0016\u0011\f,n\u0000\u0004\u0007`\u001e>B^P\fp\u007f\u0007\u0014\u001di$q\u0017\u0004`";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventImpl10.e(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventImpl10.b[n] = clazz = Class.forName(d[n]);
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
        Field field = EventImpl10.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventImpl10.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = EventImpl10.e(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = EventImpl10.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventImpl10.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventImpl10.c(clazz3, string2, clazz2)) != null) {
                    EventImpl10.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventImpl10.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventImpl10.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventImpl10.f(466278419132720L, 0L);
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
        Method method = EventImpl10.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventImpl10.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = EventImpl10.e(l, l2);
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
                clazz3 = EventImpl10.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventImpl10.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventImpl10.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventImpl10.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventImpl10.f(466278419132720L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventImpl10.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventImpl10.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventImpl10.f(466278419132720L, 0L);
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
            if (c == '\u00e9' || c == '\u00e5' || c == 'T' || c == '\u00e8') {
                field = EventImpl10.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e9' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e5' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventImpl10.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventImpl10.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/events/game/EventImpl10" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventImpl10.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
}

