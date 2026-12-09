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
import net.minecraft.class_151;
import net.minecraft.class_639;
import net.minecraft.class_642;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventImpl7
extends Event {
    private final class_639 method13;
    private final class_642 field581;
    private static boolean field578;
    private static final long a;
    private static final Object[] b;
    private static final String[] d;

    public class_642 field265() {
        long l = a ^ 0x5E2ECA76D636L;
        return this.field581;
    }

    public EventImpl7(class_639 class_6392, class_642 object) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x14392A6E6AAFL;
                    EventImpl7 c_830321 = object2;
                    Object object2 = object;
                    object = c_830321;
                    Object object3 = object;
                    ((EventImpl7)object3).method13 = class_6392;
                    ((EventImpl7)object3).field581 = object2;
                    boolean bl2 = EventImpl7.field233();
                    try {
                        try {
                            if (bl2) break block4;
                            if (!Setting.string87()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw EventImpl7.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw EventImpl7.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    public class_639 field241() {
        long l = a ^ 0x1E51B884635FL;
        return this.method13;
    }

    public static void string50(boolean bl) {
        field578 = bl;
    }

    public static boolean field233() {
        return field578;
    }

    public static boolean field582() {
        boolean bl = EventImpl7.field233();
        try {
            if (!bl) {
                return true;
            }
        }
        catch (class_151 class_1512) {
            throw EventImpl7.a(class_1512);
        }
        return false;
    }

    static {
        a = RusherhackImpl47.a(5070865201523864786L, 234774408726905813L, MethodHandles.lookup().lookupClass()).a(83155234988451L);
        long l = a ^ 0x47B4BBE3A100L;
        b = new Object[16];
        d = new String[16];
        EventImpl7.b();
        if (EventImpl7.field582()) {
            EventImpl7.string50(true);
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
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
            case 0 -> 3;
            case 1 -> 4;
            case 2 -> 8;
            case 3 -> 9;
            case 4 -> 7;
            case 5 -> 51;
            case 6 -> 45;
            case 7 -> 46;
            case 8 -> 21;
            case 9 -> 14;
            case 10 -> 33;
            case 11 -> 20;
            case 12 -> 56;
            case 13 -> 36;
            case 14 -> 5;
            case 15 -> 19;
            case 16 -> 27;
            case 17 -> 11;
            case 18 -> 10;
            case 19 -> 6;
            case 20 -> 61;
            case 21 -> 60;
            case 22 -> 48;
            case 23 -> 29;
            case 24 -> 42;
            case 25 -> 28;
            case 26 -> 23;
            case 27 -> 39;
            case 28 -> 43;
            case 29 -> 24;
            case 30 -> 32;
            case 31 -> 62;
            case 32 -> 34;
            case 33 -> 0;
            case 34 -> 1;
            case 35 -> 30;
            case 36 -> 18;
            case 37 -> 26;
            case 38 -> 22;
            case 39 -> 37;
            case 40 -> 54;
            case 41 -> 52;
            case 42 -> 58;
            case 43 -> 47;
            case 44 -> 25;
            case 45 -> 2;
            case 46 -> 63;
            case 47 -> 40;
            case 48 -> 16;
            case 49 -> 49;
            case 50 -> 17;
            case 51 -> 12;
            case 52 -> 44;
            case 53 -> 59;
            case 54 -> 53;
            case 55 -> 41;
            case 56 -> 31;
            case 57 -> 35;
            case 58 -> 38;
            case 59 -> 50;
            case 60 -> 13;
            case 61 -> 55;
            case 62 -> 15;
            default -> 57;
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
        EventImpl7.d[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = b;
        b[0] = "X\u0012#\u0012q\u007fD\b!NkkT\u000bj_ocR\u000e0\u0012jgG\fjYuoY\u00147\u0012dkZ\u0005j\u03de";
        objectArray[1] = "\u0006Gnq%g\u0006Gy-)h\u001c\fy3)}\u001b},lq";
        objectArray[2] = "M4\u001fKUgQ.\u001d\u0017OsA-V\u0006H`Gh\u000b\u0000SfK(\u001fKtwV2\u0011\u000b@";
        objectArray[3] = Boolean.TYPE;
        EventImpl7.d[3] = "java/lang/Boolean";
        objectArray[4] = Void.TYPE;
        EventImpl7.d[4] = "java/lang/Void";
        objectArray[5] = "R~a>7^R~vb;QH5v|;DOD$%k";
        objectArray[6] = "!\u0001\u000e&\u001a\u007f!\u0001\u0019z\u0016p;J\u0019d\u0016e<;L<E";
        objectArray[7] = "\u0018\u007f1c0h\u0013p ,Qf\u0018{$v";
        objectArray[8] = "]\"\u0018K<\u000e\u001e|\u001d)\u01a9lZ#\u0019E:T\u0012q\u0013KXW^'\u001b\u0011h\u0002\u0004r\u0006)";
        objectArray[9] = "(fS\u0015uYc?S\u0002\u000e\u0182\u0011>V\u0017b\u0004)v\u0004\u001dlf*:R\u00156V\u007f`\u0007\b\u000e";
        objectArray[10] = "\fgU9rDG>U.\t\u03a05?P;e\u0019\rw\u00021k{";
        objectArray[11] = "\u0000\u001e$|yTC@!\u001e\u051a6\u0001\b/wxJP\n0y";
        objectArray[12] = "jdBm]U):G\u000f\u05217meCc[\u000f%7Im9";
        objectArray[13] = "GBrZE\u001c\u0004\u001cw8H~F\u00171WFG\u0018_3^!B@\u0015f_\u0018\u001c\b\u0017o8";
        objectArray[14] = "6\u0016\"m\u0015\u0015uH'\u000f\u0119wu\u001fan\u000f\t;\u0010+";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\b\u001bFX\u001fCKEC:\u026a!\u000f\u001aGV\u0019\u0019GHMX{";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventImpl7.e(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventImpl7.b[n] = clazz = Class.forName(d[n]);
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
        Field field = EventImpl7.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventImpl7.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = EventImpl7.e(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = EventImpl7.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventImpl7.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventImpl7.c(clazz3, string2, clazz2)) != null) {
                    EventImpl7.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventImpl7.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventImpl7.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventImpl7.f(554200480372371L, 0L);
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
        Method method = EventImpl7.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventImpl7.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = EventImpl7.e(l, l2);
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
                clazz3 = EventImpl7.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventImpl7.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventImpl7.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventImpl7.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventImpl7.f(554200480372371L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventImpl7.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventImpl7.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventImpl7.f(554200480372371L, 0L);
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
            if (c == '\u00f3' || c == 'f' || c == '\u00fc' || c == 'I') {
                field = EventImpl7.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f3' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'f' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventImpl7.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventImpl7.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/events/game/EventImpl7" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventImpl7.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}

