/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.client.input;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public abstract class EventMouse
extends EventCancellable {
    private final double field453;
    private final double field303;
    private static int[] string75;
    private static final long a;
    private static final Object[] e;
    private static final String[] i;

    public double getMouseY() {
        long l = a ^ 0x32FF5DF6A063L;
        return this.field303;
    }

    public double getMouseX() {
        long l = a ^ 0x74FA0E578074L;
        return this.field453;
    }

    public EventMouse(double d, double d2) {
        EventMouse eventMouse = this;
        eventMouse.field453 = d;
        eventMouse.field303 = d2;
    }

    public static void string26(int[] nArray) {
        string75 = nArray;
    }

    public static int[] invoke78() {
        return string75;
    }

    static {
        a = RusherhackImpl47.a(-4598556246374874308L, 1457542054187328227L, MethodHandles.lookup().lookupClass()).a(243566223379473L);
        long l = a ^ 0x7B0AD16C7C3BL;
        e = new Object[10];
        i = new String[10];
        EventMouse.c();
        if (EventMouse.invoke78() != null) {
            EventMouse.c("\u00e5", (Object)new int[4], (long)-6955563742836300014L, (long)l);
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
            case 0 -> 33;
            case 1 -> 13;
            case 2 -> 44;
            case 3 -> 60;
            case 4 -> 24;
            case 5 -> 3;
            case 6 -> 18;
            case 7 -> 32;
            case 8 -> 42;
            case 9 -> 63;
            case 10 -> 58;
            case 11 -> 38;
            case 12 -> 61;
            case 13 -> 54;
            case 14 -> 15;
            case 15 -> 9;
            case 16 -> 47;
            case 17 -> 4;
            case 18 -> 36;
            case 19 -> 1;
            case 20 -> 19;
            case 21 -> 2;
            case 22 -> 35;
            case 23 -> 25;
            case 24 -> 6;
            case 25 -> 11;
            case 26 -> 31;
            case 27 -> 59;
            case 28 -> 22;
            case 29 -> 56;
            case 30 -> 8;
            case 31 -> 55;
            case 32 -> 62;
            case 33 -> 0;
            case 34 -> 41;
            case 35 -> 53;
            case 36 -> 16;
            case 37 -> 50;
            case 38 -> 20;
            case 39 -> 29;
            case 40 -> 40;
            case 41 -> 49;
            case 42 -> 5;
            case 43 -> 14;
            case 44 -> 17;
            case 45 -> 51;
            case 46 -> 34;
            case 47 -> 39;
            case 48 -> 37;
            case 49 -> 30;
            case 50 -> 27;
            case 51 -> 21;
            case 52 -> 12;
            case 53 -> 23;
            case 54 -> 46;
            case 55 -> 7;
            case 56 -> 43;
            case 57 -> 45;
            case 58 -> 26;
            case 59 -> 28;
            case 60 -> 48;
            case 61 -> 52;
            case 62 -> 10;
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
        EventMouse.i[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = e;
        e[0] = "q3Bre9m)@.\u007f-}*\u000b?{%{/Qrv<wo@*r\"j2\u000b?{%{/Qr~\"n4QrR:{/Q\u0011x9m$";
        objectArray[1] = Double.TYPE;
        EventMouse.i[1] = "java/lang/Double";
        objectArray[2] = ".'";
        objectArray[3] = Void.TYPE;
        EventMouse.i[3] = "java/lang/Void";
        objectArray[4] = "\u0017c";
        objectArray[5] = "\u0010Ta.P&\u001b[pa1(\u0010Pt;";
        objectArray[6] = "x#\\q0pp?[\t\u0139K(8\u000by%*b9\u000fm@q-\u007fL6x1l=O\t";
        objectArray[7] = "Q\u0013\u001f@\u007fPY\u000f\u00188\u0436k\u0002I\u000e\u0006\u007f\u001b\u0005L\u001f^";
        objectArray[8] = "R/H;\u0002\u0011Z3OC\u02f3*\u0001uY}\u0002Z\u0006pH%";
        Object[] objectArray2 = objectArray;
        objectArray[9] = "*QDUeX\"MC-\u03d6czJ\u0013]p\u00020K\u0017I\u0015";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventMouse.i(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                EventMouse.e[n] = clazz = Class.forName(i[n]);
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
        Field field = EventMouse.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventMouse.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventMouse.i(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = EventMouse.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventMouse.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventMouse.e(clazz3, string2, clazz2)) != null) {
                    EventMouse.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventMouse.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventMouse.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventMouse.j(369278655414219L, 0L);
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
        Method method = EventMouse.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventMouse.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventMouse.i(l, l2);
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
                clazz3 = EventMouse.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventMouse.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventMouse.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventMouse.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventMouse.j(369278655414219L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventMouse.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventMouse.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventMouse.j(369278655414219L, 0L);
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
            if (c == '\u00ca' || c == 'C' || c == 'k' || c == 'p') {
                field = EventMouse.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ca' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'C' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'k' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventMouse.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00db' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventMouse.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/client/input/EventMouse" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventMouse.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
}

