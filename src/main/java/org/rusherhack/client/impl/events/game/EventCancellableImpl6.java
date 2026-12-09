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
import net.minecraft.class_1011;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventCancellableImpl6
extends EventCancellable {
    private final class_1011 field29;
    private static Setting[] E;
    private static final long a;
    private static final Object[] b;
    private static final String[] e;

    public EventCancellableImpl6(class_1011 object) {
        long l = a ^ 0x745021D4D3EDL;
        EventCancellableImpl6 c_7701DF = object2;
        Object object2 = object;
        object = c_7701DF;
        ((EventCancellableImpl6)object).field29 = object2;
        Setting[] settingArray = EventCancellableImpl6.field31();
        try {
            if (!Setting.string87()) {
                EventCancellableImpl6.c("\u00c1", (Object)new Setting[2], (long)-344652177182139143L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw EventCancellableImpl6.a(class_1512);
        }
    }

    public class_1011 field483() {
        long l = a ^ 0x52F94CA24A60L;
        return this.field29;
    }

    public static void field154(Setting[] settingArray) {
        E = settingArray;
    }

    public static Setting[] field31() {
        return E;
    }

    static {
        a = RusherhackImpl47.a(-6279446675802614934L, -4469713802771632388L, MethodHandles.lookup().lookupClass()).a(190576106638506L);
        long l = a ^ 0x5E3E124BFD4EL;
        b = new Object[14];
        e = new String[14];
        EventCancellableImpl6.c();
        if (EventCancellableImpl6.field31() != null) {
            EventCancellableImpl6.c("\u00c1", (Object)new Setting[5], (long)-3056634879683759526L, (long)l);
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
            case 0 -> 18;
            case 1 -> 42;
            case 2 -> 35;
            case 3 -> 34;
            case 4 -> 7;
            case 5 -> 43;
            case 6 -> 61;
            case 7 -> 19;
            case 8 -> 23;
            case 9 -> 33;
            case 10 -> 8;
            case 11 -> 39;
            case 12 -> 26;
            case 13 -> 36;
            case 14 -> 11;
            case 15 -> 24;
            case 16 -> 46;
            case 17 -> 17;
            case 18 -> 52;
            case 19 -> 32;
            case 20 -> 2;
            case 21 -> 62;
            case 22 -> 38;
            case 23 -> 59;
            case 24 -> 1;
            case 25 -> 27;
            case 26 -> 55;
            case 27 -> 47;
            case 28 -> 49;
            case 29 -> 57;
            case 30 -> 22;
            case 31 -> 31;
            case 32 -> 3;
            case 33 -> 40;
            case 34 -> 58;
            case 35 -> 14;
            case 36 -> 5;
            case 37 -> 44;
            case 38 -> 51;
            case 39 -> 30;
            case 40 -> 63;
            case 41 -> 48;
            case 42 -> 6;
            case 43 -> 10;
            case 44 -> 60;
            case 45 -> 56;
            case 46 -> 9;
            case 47 -> 54;
            case 48 -> 28;
            case 49 -> 16;
            case 50 -> 41;
            case 51 -> 12;
            case 52 -> 37;
            case 53 -> 50;
            case 54 -> 29;
            case 55 -> 25;
            case 56 -> 45;
            case 57 -> 0;
            case 58 -> 53;
            case 59 -> 20;
            case 60 -> 15;
            case 61 -> 4;
            case 62 -> 13;
            default -> 21;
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
        EventCancellableImpl6.e[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "s\n4BGQo\u00106\u001e]E\u007f\u0013}\u000fYMy\u0016'B\\Il\u0014}\tCAr\f BREq\u001d}\u040d";
        objectArray[1] = "u,2%7bu,%y;mog%g;xh\u0016w;k:";
        objectArray[2] = "1?+ey`\u0018\u00067\u007f{<\u0002\u0012'|0-\u0005\u0001!9m+\u001e\u0007-yy`9\u00160cw \rH";
        objectArray[3] = ":\bRLwA\u00131NVu\u001d\t%^U>\f\u000e6X\u0010c\n\u00150TPwA2!IJy\u0001\u0006\u007f";
        objectArray[4] = Void.TYPE;
        EventCancellableImpl6.e[4] = "java/lang/Void";
        objectArray[5] = "\u007f.\\oJ[c4^3POs7\u0015\"W\\urH$LZy2\\okKd(R/_";
        objectArray[6] = Boolean.TYPE;
        EventCancellableImpl6.e[6] = "java/lang/Boolean";
        objectArray[7] = "h\u0014Q,c4h\u0014Fpo;r_Fno.u.\u00147?";
        objectArray[8] = "}e-\u0016KXvj<Y*V}a8\u0003";
        objectArray[9] = "X5_Q_IA>\u001d.\u00e6,\u0003d\u0002\u0013YLW \\O";
        objectArray[10] = "&LB+\r;?G\u0000T\u0018^y\u0019\u0011k\u0000d8G@9qc}LB%K\"#\u001d\u0010T";
        objectArray[11] = "DhC!?%]c\u0001^\u01c4@\u001ceE%)1\u0019:FaC{K>\u0012?:)@y\u0000^";
        objectArray[12] = "cCf1d\u001c6\\~:\u0001\u03f9X\u0004jix@aW>oz\"";
        Object[] objectArray2 = objectArray;
        objectArray[13] = "e9h\u0007w\u001a|2*x\u00cc\u007f=4n\u0003a\u000e8kmG\u000b";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventCancellableImpl6.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventCancellableImpl6.b[n] = clazz = Class.forName(e[n]);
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
        Field field = EventCancellableImpl6.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventCancellableImpl6.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventCancellableImpl6.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventCancellableImpl6.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventCancellableImpl6.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventCancellableImpl6.e(clazz3, string2, clazz2)) != null) {
                    EventCancellableImpl6.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventCancellableImpl6.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventCancellableImpl6.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventCancellableImpl6.j(604466709922645L, 0L);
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
        Method method = EventCancellableImpl6.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventCancellableImpl6.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventCancellableImpl6.i(l, l2);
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
                clazz3 = EventCancellableImpl6.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventCancellableImpl6.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventCancellableImpl6.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventCancellableImpl6.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventCancellableImpl6.j(604466709922645L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventCancellableImpl6.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventCancellableImpl6.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventCancellableImpl6.j(604466709922645L, 0L);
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
            if (c == 'p' || c == '\u00fa' || c == '\u00f1' || c == 'j') {
                field = EventCancellableImpl6.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'p' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fa' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventCancellableImpl6.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'W' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventCancellableImpl6.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/events/game/EventCancellableImpl6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventCancellableImpl6.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
}

