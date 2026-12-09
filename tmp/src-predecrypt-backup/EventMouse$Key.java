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
import net.minecraft.class_151;
import org.rusherhack.client.api.events.client.input.EventMouse;
import org.rusherhack.client.api.utils.InputUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventMouse$Key
extends EventMouse {
    private final int decrypt7;
    private final int field368;
    private final int field204;
    private static final long b = RusherhackImpl47.a(156167788285740186L, -8539845245192454284L, MethodHandles.lookup().lookupClass()).a(66273985793670L);
    private static final Object[] k = new Object[17];
    private static final String[] l = new String[17];

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public int getAction() {
        long l = b ^ 0x2EBC8D444B17L;
        return this.decrypt7;
    }

    public int getButton() {
        long l = b ^ 0x165929B22C27L;
        return this.field204;
    }

    public EventMouse$Key(int n, int n2, int n3) {
        super(InputUtils.getMouseX(), InputUtils.getMouseY());
        long l = b ^ 0x3A4F6CC4B582L;
        int n4 = n3;
        EventMouse$Key eventMouse$Key = this;
        int[] nArray = EventMouse.invoke78();
        EventMouse$Key eventMouse$Key2 = eventMouse$Key;
        eventMouse$Key.field204 = n;
        eventMouse$Key2.decrypt7 = n2;
        eventMouse$Key2.field368 = n4;
        int[] nArray2 = nArray;
        try {
            if (!Setting.string87()) {
                EventMouse$Key.d("\u00f0", (Object)new int[2], (long)-439215402981323356L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw EventMouse$Key.a(class_1512);
        }
    }

    public int getModifiers() {
        long l = b ^ 0x6CC8EA717E19L;
        return this.field368;
    }

    static {
        EventMouse$Key.d();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (EventMouse$Key.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 44;
            case 1 -> 20;
            case 2 -> 28;
            case 3 -> 16;
            case 4 -> 14;
            case 5 -> 40;
            case 6 -> 0;
            case 7 -> 22;
            case 8 -> 38;
            case 9 -> 13;
            case 10 -> 19;
            case 11 -> 32;
            case 12 -> 59;
            case 13 -> 37;
            case 14 -> 25;
            case 15 -> 34;
            case 16 -> 31;
            case 17 -> 15;
            case 18 -> 17;
            case 19 -> 30;
            case 20 -> 5;
            case 21 -> 43;
            case 22 -> 4;
            case 23 -> 8;
            case 24 -> 21;
            case 25 -> 57;
            case 26 -> 3;
            case 27 -> 6;
            case 28 -> 10;
            case 29 -> 58;
            case 30 -> 48;
            case 31 -> 35;
            case 32 -> 51;
            case 33 -> 62;
            case 34 -> 2;
            case 35 -> 41;
            case 36 -> 54;
            case 37 -> 60;
            case 38 -> 42;
            case 39 -> 1;
            case 40 -> 55;
            case 41 -> 61;
            case 42 -> 24;
            case 43 -> 50;
            case 44 -> 39;
            case 45 -> 33;
            case 46 -> 7;
            case 47 -> 18;
            case 48 -> 52;
            case 49 -> 11;
            case 50 -> 26;
            case 51 -> 47;
            case 52 -> 36;
            case 53 -> 46;
            case 54 -> 9;
            case 55 -> 49;
            case 56 -> 56;
            case 57 -> 23;
            case 58 -> 27;
            case 59 -> 63;
            case 60 -> 29;
            case 61 -> 53;
            case 62 -> 45;
            default -> 12;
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
        EventMouse$Key.l[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = k;
        k[0] = "C\"+uI\u001d_8))S\tO;b8W\u0001I>8uZ\u0018E~)-^\u0006X#b8W\u0001I>8uR\u0006\\%8u~\u001eI>8\u0016T\u001d_5h\u0010^\u0011";
        objectArray[1] = Integer.TYPE;
        EventMouse$Key.l[1] = "java/lang/Integer";
        objectArray[2] = "p\rNp<]l\u0017L,&I|\u0014\u0007=!ZzQZ;:\\v\u0011Np\u001dMk\u000b@0)";
        objectArray[3] = Boolean.TYPE;
        EventMouse$Key.l[3] = "java/lang/Boolean";
        objectArray[4] = "3#^\u0015\bo/9\\I\u0012{?:\u0017X\u0016s9?M\u0015\u001bj5\u007f\\M\u001ft(\"\u0017X\u0016s9?M\u0015\u0013t,$M\u0015?l9?Mv\u0015o/4";
        objectArray[5] = "}\b";
        objectArray[6] = Void.TYPE;
        EventMouse$Key.l[6] = "java/lang/Void";
        objectArray[7] = ";yzR\u0014`;ym\u000e\u0018o!2m\u0010\u0018z&C?IH";
        objectArray[8] = "#p";
        objectArray[9] = "_>gp\u0000zT1v?at_:re";
        objectArray[10] = "Ib\r\u000e\b!\u001b3\u0018\no\u0131r6\b\u0003_$\f;\u0010\u0004\nHNoN\u0013\u00169\u00104\u0019So";
        objectArray[11] = "\u000eM.c\u0017\u001aX\u0013q\t\u038c}\n\u001edvJ\u001eZLi`";
        objectArray[12] = "\u001eQ\u0007\u0011.\u0017H\u000fX{\u01f1p\u001a\u0002M\u0004s\u0013JP@\u0012";
        objectArray[13] = "\u001cd3fWmJ:l\f\u0000\n\u001c0e~\u00045H5ivi7\u001bdyaVc\u001ehq\f";
        objectArray[14] = "R]U8\u0007]\u0000XI\"b\u03b7k\u001dQ}\u0006\u0007\u0015MJx\u000fl";
        objectArray[15] = "\u0006KQ+Y@T\u001aD/>\u03ea=\u001fT&\u000eEC\u0012L![)";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "mv9m\r);(f\u0007\u028aNi%sxP-9w~n";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventMouse$Key.m(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                EventMouse$Key.k[n] = clazz = Class.forName(EventMouse$Key.l[n]);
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
        Field field = EventMouse$Key.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventMouse$Key.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = EventMouse$Key.m(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = EventMouse$Key.l[n];
            int n2 = string.indexOf(8);
            Class clazz = EventMouse$Key.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventMouse$Key.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventMouse$Key.g(clazz3, string2, clazz2)) != null) {
                    EventMouse$Key.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventMouse$Key.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventMouse$Key.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventMouse$Key.n(698365846253382L, 0L);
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
        Method method = EventMouse$Key.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventMouse$Key.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = EventMouse$Key.m(l, l2);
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
                String string2 = EventMouse$Key.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = EventMouse$Key.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventMouse$Key.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventMouse$Key.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventMouse$Key.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventMouse$Key.n(698365846253382L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventMouse$Key.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventMouse$Key.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventMouse$Key.n(698365846253382L, 0L);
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
            if (c == 'O' || c == '\u00ca' || c == 'X' || c == 'I') {
                field = EventMouse$Key.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'O' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ca' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'X' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventMouse$Key.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventMouse$Key.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/client/input/EventMouse$Key" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventMouse$Key.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T d(Object... args) {
        return null;
    }
}

