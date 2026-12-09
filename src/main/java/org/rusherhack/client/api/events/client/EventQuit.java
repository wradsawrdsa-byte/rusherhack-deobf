/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.client.EventQuit$Reason;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventQuit
extends EventCancellable {
    private final EventQuit$Reason field305;
    private static final long a = RusherhackImpl47.a(1704320774242497343L, 5975095799087954342L, MethodHandles.lookup().lookupClass()).a(106210501380530L);
    private static final Object[] b = new Object[17];
    private static final String[] e = new String[17];

    @Override
    public Stage getPreferredStage() {
        long l = a ^ 0x5E47D14DD8A6L;
        return Stage.POST;
    }

    public EventQuit(EventQuit$Reason object) {
        long l = a ^ 0x7BD0D5476847L;
        EventQuit eventQuit = object2;
        Object object2 = object;
        object = eventQuit;
        int[] nArray = EventUpdate.invoke55();
        ((EventQuit)object).field305 = object2;
        int[] nArray2 = nArray;
        try {
            if (!Setting.string87()) {
                EventQuit.c("\u00e3", (Object)new int[3], (long)-1573922823984991022L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw EventQuit.a(class_1512);
        }
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public EventQuit$Reason getReason() {
        long l = a ^ 0x49AEB1086E6AL;
        return this.field305;
    }

    static {
        EventQuit.c();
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
            case 0 -> 39;
            case 1 -> 32;
            case 2 -> 31;
            case 3 -> 33;
            case 4 -> 56;
            case 5 -> 5;
            case 6 -> 11;
            case 7 -> 15;
            case 8 -> 14;
            case 9 -> 58;
            case 10 -> 10;
            case 11 -> 24;
            case 12 -> 2;
            case 13 -> 1;
            case 14 -> 19;
            case 15 -> 20;
            case 16 -> 61;
            case 17 -> 26;
            case 18 -> 9;
            case 19 -> 54;
            case 20 -> 6;
            case 21 -> 46;
            case 22 -> 12;
            case 23 -> 48;
            case 24 -> 25;
            case 25 -> 51;
            case 26 -> 42;
            case 27 -> 7;
            case 28 -> 22;
            case 29 -> 55;
            case 30 -> 13;
            case 31 -> 17;
            case 32 -> 53;
            case 33 -> 28;
            case 34 -> 44;
            case 35 -> 3;
            case 36 -> 60;
            case 37 -> 50;
            case 38 -> 49;
            case 39 -> 59;
            case 40 -> 38;
            case 41 -> 4;
            case 42 -> 27;
            case 43 -> 63;
            case 44 -> 34;
            case 45 -> 21;
            case 46 -> 52;
            case 47 -> 29;
            case 48 -> 57;
            case 49 -> 40;
            case 50 -> 62;
            case 51 -> 23;
            case 52 -> 30;
            case 53 -> 16;
            case 54 -> 0;
            case 55 -> 47;
            case 56 -> 45;
            case 57 -> 36;
            case 58 -> 8;
            case 59 -> 18;
            case 60 -> 35;
            case 61 -> 43;
            case 62 -> 41;
            default -> 37;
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
        EventQuit.e[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "\"i.9\u0010S>s,e\nG.pgt\u000eO(u=9\u0003V$5,a\u0007H9hgt\u000eO(u=9'P(u=F\u0017O9";
        objectArray[1] = "Q$q`,<M>s<6(]=8-2 [8b`?9Wxs8;'J%8-2 [8b`\u001b?[8b\u001f+ JrD+?:Q8";
        objectArray[2] = "\u001cK\t\u0019Bv\u0000Q\u000bEXb\u0010R@T_q\u0016\u0017\u000bAUm\u0007\u0017\u001dCQd\u0016\u0017=CQd\u0016";
        objectArray[3] = "\u000f{\u0011Xe\u0019\u0013a\u0013\u0004\u007f\r\u0003bX\u0015x\u001e\u0005'\u0005\u0013c\u0018\tg\u0011XD\t\u0014}\u001f\u0018p";
        objectArray[4] = Boolean.TYPE;
        EventQuit.e[4] = "java/lang/Boolean";
        objectArray[5] = "H_A\u0001}WH_V]qXR\u0014VCqMUe\u0004\u001a!";
        objectArray[6] = "9&4DK7%<6\u0018Q#5?}\tU+3:'DX2?z6\u001c\\,\"'}\tU+3:'D|43:'?I&7 6";
        objectArray[7] = "r[";
        objectArray[8] = "\u0018_";
        objectArray[9] = Void.TYPE;
        EventQuit.e[9] = "java/lang/Void";
        objectArray[10] = "=\u001aiNF\u00066\u0015x\u0001'\b=\u001e|[";
        objectArray[11] = "<xGswUbwW\f\u029a*;/FspEajMs";
        objectArray[12] = "\u0002\\A\u0015=\u0010Q^L\u000fQ\u023a>\u001b\r\u0010-\rD\u001b\u0003\n!o";
        objectArray[13] = "\u000bRP\u0010+JIT\u000b\u0017O\u03a01\u000e\u001f\u0016%\u0006I\u000f\u0006Nv{";
        objectArray[14] = "\u000eg\u001aoQ~U`\u001e\":OpY{R\u0003r\n?L;Xu\u000er";
        objectArray[15] = "+2jL6cu=z34\u001c.*u\u000e-g/5}K]'d5&C&&{=c3";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "\u001evGt\\\u000eMtJn0\u0508\"1\u000bqL\u0013X1\u0005k@q\u001cg\u0006g[OS3\u001c10";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventQuit.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventQuit.b[n] = clazz = Class.forName(e[n]);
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
        Field field = EventQuit.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventQuit.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventQuit.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventQuit.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventQuit.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventQuit.e(clazz3, string2, clazz2)) != null) {
                    EventQuit.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventQuit.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventQuit.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventQuit.j(704112821341855L, 0L);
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
        Method method = EventQuit.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventQuit.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventQuit.i(l, l2);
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
                clazz3 = EventQuit.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventQuit.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventQuit.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventQuit.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventQuit.j(704112821341855L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventQuit.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventQuit.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventQuit.j(704112821341855L, 0L);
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
            if (c == '\u00fa' || c == 'Z' || c == 'U' || c == 'O') {
                field = EventQuit.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'Z' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'U' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventQuit.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventQuit.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/client/EventQuit" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventQuit.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
}

