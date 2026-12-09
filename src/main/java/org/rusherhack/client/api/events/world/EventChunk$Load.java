/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_1923;
import net.minecraft.class_2818;
import org.rusherhack.client.api.events.world.EventChunk;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventChunk$Load
extends EventChunk {
    private final class_2818 r;
    private static final long b = RusherhackImpl47.a(-6317032259793142258L, 6612517313157612988L, MethodHandles.lookup().lookupClass()).a(254664578513172L);
    private static final Object[] g = new Object[16];
    private static final String[] i = new String[16];

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public class_2818 getChunk() {
        long l = b ^ 0xF6A63A44C45L;
        return this.r;
    }

    public EventChunk$Load(class_1923 class_19232, class_2818 object) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = b ^ 0x4802EFF59DF4L;
                    EventChunk$Load eventChunk$Load = object2;
                    Object object2 = object;
                    object = eventChunk$Load;
                    ((EventChunk$Load)object).r = object2;
                    int[] nArray = EventEntity.invoke87();
                    try {
                        try {
                            if (nArray != null) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw EventChunk$Load.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw EventChunk$Load.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    @Override
    public Stage getPreferredStage() {
        long l = b ^ 0x320329EC6B33L;
        return Stage.POST;
    }

    static {
        EventChunk$Load.c();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 32;
            case 1 -> 39;
            case 2 -> 46;
            case 3 -> 60;
            case 4 -> 21;
            case 5 -> 22;
            case 6 -> 40;
            case 7 -> 14;
            case 8 -> 31;
            case 9 -> 29;
            case 10 -> 1;
            case 11 -> 3;
            case 12 -> 26;
            case 13 -> 8;
            case 14 -> 52;
            case 15 -> 38;
            case 16 -> 51;
            case 17 -> 45;
            case 18 -> 59;
            case 19 -> 53;
            case 20 -> 58;
            case 21 -> 18;
            case 22 -> 19;
            case 23 -> 63;
            case 24 -> 50;
            case 25 -> 9;
            case 26 -> 62;
            case 27 -> 23;
            case 28 -> 41;
            case 29 -> 34;
            case 30 -> 20;
            case 31 -> 7;
            case 32 -> 36;
            case 33 -> 5;
            case 34 -> 16;
            case 35 -> 6;
            case 36 -> 30;
            case 37 -> 15;
            case 38 -> 13;
            case 39 -> 12;
            case 40 -> 28;
            case 41 -> 17;
            case 42 -> 61;
            case 43 -> 42;
            case 44 -> 54;
            case 45 -> 56;
            case 46 -> 24;
            case 47 -> 0;
            case 48 -> 2;
            case 49 -> 11;
            case 50 -> 10;
            case 51 -> 44;
            case 52 -> 27;
            case 53 -> 57;
            case 54 -> 37;
            case 55 -> 4;
            case 56 -> 25;
            case 57 -> 33;
            case 58 -> 55;
            case 59 -> 49;
            case 60 -> 47;
            case 61 -> 48;
            case 62 -> 35;
            default -> 43;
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
        EventChunk$Load.i[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = g;
        g[0] = "M\u0002}\b\u001dnQ\u0018\u007fT\u0007zA\u001b4E\u0000iG^\u007fP\nuV^iR\u000e|G^IR\u000e|G";
        objectArray[1] = "\\\u0013\u0002Dl\t@\t\u0000\u0018v\u001dP\nK\tq\u000eVO\u0016\u000fj\bZ\u000f\u0002DM\u0019G\u0015\f\u0004y";
        objectArray[2] = Boolean.TYPE;
        EventChunk$Load.i[2] = "java/lang/Boolean";
        objectArray[3] = "r\u0013qwW|n\ts+Mh~\n8:I`x\u000fbwDytOs/@gi\u00128.J{q\u00058\u001cSls\u0015U1PgvEZ6Dm";
        objectArray[4] = "\"\rr@%0\"\re\u001c)?8Fe\u0002)*?77[y";
        objectArray[5] = "N@,93xRZ.e)lBYet-dD\\?9 }H\u001c.a$cUAe`.\u007fMVeR7hOF\u000ey5dUK";
        objectArray[6] = "G<";
        objectArray[7] = Void.TYPE;
        EventChunk$Load.i[7] = "java/lang/Void";
        objectArray[8] = "|\u0011Pitn|\u0011G5xafZG+xta+\u0016\u007f(?";
        objectArray[9] = "v\u0002\u0012A}\u0004}\r\u0003\u000e\u001c\nv\u0006\u0007T";
        objectArray[10] = "_BB1+\u0010\u0016Q\u0014nT\u056ef\u0017\u001405P\u001b@\u0012,4o";
        objectArray[11] = "b\u007f\u001c\u0007:\b2f\u000f\u001cB\tX9M\u001as\u001f;aK\u001c.";
        objectArray[12] = ",jz\u0006n$~ey\u0011\u0007\u0403\u00175hJ`ei5;F|\u001d";
        objectArray[13] = "\u0017\nb\u0002/;^\u00194]P\u01a0._4\u00031{S\b2\u001f0D\u0013_`\u001c).QZ`\u001fP";
        objectArray[14] = "}qK\u001aekh\u007fOaSIA\u001c+\u0006:na.N\u00134j";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "Q/~Nf'\u00016mU\u001e5klzO%7\u000b=}Gt\\P=i\ru<\u0001:a\\\u001e";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventChunk$Load.i(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                EventChunk$Load.g[n] = clazz = Class.forName(i[n]);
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
        Field field = EventChunk$Load.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventChunk$Load.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventChunk$Load.i(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = EventChunk$Load.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventChunk$Load.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventChunk$Load.e(clazz3, string2, clazz2)) != null) {
                    EventChunk$Load.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventChunk$Load.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventChunk$Load.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventChunk$Load.j(674201646820977L, 0L);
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
        Method method = EventChunk$Load.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventChunk$Load.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventChunk$Load.i(l, l2);
        Object object = g[n];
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
                clazz3 = EventChunk$Load.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventChunk$Load.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventChunk$Load.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventChunk$Load.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventChunk$Load.j(674201646820977L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventChunk$Load.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventChunk$Load.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventChunk$Load.j(674201646820977L, 0L);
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
            if (c == '\u00a4' || c == '\u00c4' || c == '\u00f1' || c == '\u00e1') {
                field = EventChunk$Load.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c4' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventChunk$Load.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00eb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventChunk$Load.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/world/EventChunk$Load" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventChunk$Load.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

