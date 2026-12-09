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
import net.minecraft.class_1297;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventCancellableImpl18
extends EventCancellable {
    private final double invoke12;
    private final double string14;
    private final class_1297 string23;
    private static int[] field210;
    private static final long a;
    private static final Object[] b;
    private static final String[] e;

    public class_1297 string127() {
        long l = a ^ 0x7D276178D7D9L;
        return this.string23;
    }

    public double invoke47() {
        long l = a ^ 0x1CC28213A37EL;
        return this.string14;
    }

    public double string144() {
        long l = a ^ 0x25EB6F4341FDL;
        return this.invoke12;
    }

    public EventCancellableImpl18(class_1297 object, double d, double d2) {
        long l = a ^ 0x31DFBC4F5222L;
        EventCancellableImpl18 c_EA0288 = object2;
        Object object2 = object;
        object = c_EA0288;
        Object object3 = object;
        ((EventCancellableImpl18)object).string23 = object2;
        ((EventCancellableImpl18)object3).string14 = d;
        ((EventCancellableImpl18)object3).invoke12 = d2;
        int[] nArray = EventCancellableImpl18.invoke55();
        try {
            if (Setting.string140()) {
                EventCancellableImpl18.c("\u00d2", (Object)new int[3], (long)-1230795178881665903L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw EventCancellableImpl18.a(class_1512);
        }
    }

    public static void X(int[] nArray) {
        field210 = nArray;
    }

    public static int[] invoke55() {
        return field210;
    }

    static {
        a = RusherhackImpl47.a(5128945146311934277L, -5835990334377440578L, MethodHandles.lookup().lookupClass()).a(228487281442100L);
        long l = a ^ 0x118BCBC348ABL;
        b = new Object[17];
        e = new String[17];
        EventCancellableImpl18.c();
        if (EventCancellableImpl18.invoke55() != null) {
            EventCancellableImpl18.c("\u00d2", (Object)new int[4], (long)-836976725673726440L, (long)l);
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
            case 0 -> 12;
            case 1 -> 52;
            case 2 -> 23;
            case 3 -> 16;
            case 4 -> 8;
            case 5 -> 25;
            case 6 -> 29;
            case 7 -> 53;
            case 8 -> 43;
            case 9 -> 41;
            case 10 -> 22;
            case 11 -> 40;
            case 12 -> 35;
            case 13 -> 28;
            case 14 -> 46;
            case 15 -> 44;
            case 16 -> 61;
            case 17 -> 4;
            case 18 -> 20;
            case 19 -> 30;
            case 20 -> 2;
            case 21 -> 32;
            case 22 -> 42;
            case 23 -> 48;
            case 24 -> 3;
            case 25 -> 58;
            case 26 -> 7;
            case 27 -> 39;
            case 28 -> 27;
            case 29 -> 13;
            case 30 -> 59;
            case 31 -> 56;
            case 32 -> 1;
            case 33 -> 34;
            case 34 -> 50;
            case 35 -> 49;
            case 36 -> 26;
            case 37 -> 24;
            case 38 -> 47;
            case 39 -> 14;
            case 40 -> 31;
            case 41 -> 17;
            case 42 -> 60;
            case 43 -> 51;
            case 44 -> 11;
            case 45 -> 18;
            case 46 -> 62;
            case 47 -> 19;
            case 48 -> 5;
            case 49 -> 57;
            case 50 -> 37;
            case 51 -> 10;
            case 52 -> 36;
            case 53 -> 54;
            case 54 -> 21;
            case 55 -> 15;
            case 56 -> 33;
            case 57 -> 63;
            case 58 -> 45;
            case 59 -> 38;
            case 60 -> 9;
            case 61 -> 55;
            case 62 -> 0;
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
        EventCancellableImpl18.e[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "\u0015>?e\u000e\u000b\t$=9\u0014\u001f\u0019'v(\u0013\f\u001fb+.\b\n\u0013\"?e/\u001b\u000e81%\u001b";
        objectArray[1] = Boolean.TYPE;
        EventCancellableImpl18.e[1] = "java/lang/Boolean";
        objectArray[2] = "#K\u001eRh4?Q\u001c\u000er /RW\u001fv()W\rRs,<UW\u0019l$\"M\nR} !\\W\u03ab";
        objectArray[3] = "\u001a\u0010";
        objectArray[4] = "5_";
        objectArray[5] = Void.TYPE;
        EventCancellableImpl18.e[5] = "java/lang/Void";
        objectArray[6] = "\u0016}F\\l%\u0016}Q\u0000`*\f6Q\u001e`?\u000bG\u0003G0";
        objectArray[7] = Double.TYPE;
        EventCancellableImpl18.e[7] = "java/lang/Double";
        objectArray[8] = " s\u001f[X\u0016 s\b\u0007T\u0019:8\b\u0019T\f=IZG\fH";
        objectArray[9] = "\n@]r^(\u0001OL=?&\nDHg";
        objectArray[10] = "vsq\nAfw~)p\u052b\u00017)w\u0016\u0012g#3jp";
        objectArray[11] = "9j_[T!iuEE+\u012a\u00000]NSr`mC\u0011@";
        objectArray[12] = "{Q\u001027^+N\n,H\nB\n\u0002\u007f$\u001f=\fT?rc~]U/4\u001cx\u000b\u0015yH";
        objectArray[13] = "D;Q)z\u0007\u0014$K7\u0005\u0129}`X`<\u0000\u00007Cge";
        objectArray[14] = "e\u0014\n*Pv5\u000b\u00104/\u021e\\I\u0003)J2:H\u0017#TK";
        objectArray[15] = "5k?\u0015t6et%\u000b\u000b\u0105\f06\\21qg-[k";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "D\n\bZqe\u0014\u0015\u0012D\u000e\b}W\u0001Yk!\u001bV\u0015SuXF\rOV\u007f)\u0016P\u0000@\u000e";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventCancellableImpl18.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventCancellableImpl18.b[n] = clazz = Class.forName(e[n]);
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
        Field field = EventCancellableImpl18.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventCancellableImpl18.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventCancellableImpl18.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventCancellableImpl18.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventCancellableImpl18.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventCancellableImpl18.e(clazz3, string2, clazz2)) != null) {
                    EventCancellableImpl18.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventCancellableImpl18.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventCancellableImpl18.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventCancellableImpl18.j(660070885969262L, 0L);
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
        Method method = EventCancellableImpl18.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventCancellableImpl18.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventCancellableImpl18.i(l, l2);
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
                clazz3 = EventCancellableImpl18.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventCancellableImpl18.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventCancellableImpl18.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventCancellableImpl18.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventCancellableImpl18.j(660070885969262L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventCancellableImpl18.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventCancellableImpl18.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventCancellableImpl18.j(660070885969262L, 0L);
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
            if (c == '\u00d3' || c == '\u00c9' || c == 'p' || c == 'm') {
                field = EventCancellableImpl18.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c9' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'p' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventCancellableImpl18.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'W' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventCancellableImpl18.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/events/game/EventCancellableImpl18" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventCancellableImpl18.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
}

