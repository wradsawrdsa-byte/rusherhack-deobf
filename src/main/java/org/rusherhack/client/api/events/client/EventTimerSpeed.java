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
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventTimerSpeed
extends Event {
    private boolean field475;
    private float decrypt;
    private static final long a = RusherhackImpl47.a(-717344554837248633L, -2560377390708934645L, MethodHandles.lookup().lookupClass()).a(202206318540549L);
    private static final Object[] b = new Object[15];
    private static final String[] d = new String[15];

    public float getSpeed() {
        long l = a ^ 0x5904CC859893L;
        return this.decrypt;
    }

    public boolean shouldOverrideTimer() {
        long l = a ^ 0x15F50721F011L;
        return this.field475;
    }

    public void setOverrideTimer(boolean bl) {
        long l = a ^ 0x273D6D3E8329L;
        boolean bl2 = bl;
        EventTimerSpeed eventTimerSpeed = this;
        eventTimerSpeed.field475 = bl2;
    }

    public void setSpeed(float f) {
        long l = a ^ 0x56292D9B6443L;
        float f2 = f;
        EventTimerSpeed eventTimerSpeed = this;
        eventTimerSpeed.decrypt = f2;
    }

    public EventTimerSpeed(float f) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x5D5FC86EFAFCL;
                    float f2 = f;
                    EventTimerSpeed eventTimerSpeed = this;
                    int[] nArray = EventUpdate.invoke55();
                    EventTimerSpeed eventTimerSpeed2 = eventTimerSpeed;
                    eventTimerSpeed2.field475 = (3 ^ 3) != 0;
                    eventTimerSpeed2.decrypt = f2;
                    int[] nArray2 = nArray;
                    try {
                        try {
                            if (nArray2 == null) break block4;
                            if (!Setting.string87()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw EventTimerSpeed.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw EventTimerSpeed.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    static {
        EventTimerSpeed.b();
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
            case 0 -> 41;
            case 1 -> 0;
            case 2 -> 58;
            case 3 -> 45;
            case 4 -> 59;
            case 5 -> 33;
            case 6 -> 20;
            case 7 -> 2;
            case 8 -> 51;
            case 9 -> 12;
            case 10 -> 6;
            case 11 -> 44;
            case 12 -> 27;
            case 13 -> 36;
            case 14 -> 40;
            case 15 -> 42;
            case 16 -> 1;
            case 17 -> 48;
            case 18 -> 26;
            case 19 -> 38;
            case 20 -> 47;
            case 21 -> 32;
            case 22 -> 57;
            case 23 -> 35;
            case 24 -> 15;
            case 25 -> 54;
            case 26 -> 17;
            case 27 -> 25;
            case 28 -> 63;
            case 29 -> 53;
            case 30 -> 16;
            case 31 -> 39;
            case 32 -> 29;
            case 33 -> 50;
            case 34 -> 7;
            case 35 -> 21;
            case 36 -> 28;
            case 37 -> 11;
            case 38 -> 24;
            case 39 -> 55;
            case 40 -> 5;
            case 41 -> 19;
            case 42 -> 34;
            case 43 -> 10;
            case 44 -> 3;
            case 45 -> 62;
            case 46 -> 43;
            case 47 -> 13;
            case 48 -> 52;
            case 49 -> 9;
            case 50 -> 46;
            case 51 -> 49;
            case 52 -> 37;
            case 53 -> 22;
            case 54 -> 23;
            case 55 -> 30;
            case 56 -> 56;
            case 57 -> 61;
            case 58 -> 31;
            case 59 -> 14;
            case 60 -> 18;
            case 61 -> 60;
            case 62 -> 4;
            default -> 8;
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
        EventTimerSpeed.d[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = b;
        b[0] = "\b0f]\u001c/\u0014*d\u0001\u0006;\u0004)/\u0010\u00023\u0002,u]\u000f*\u000eld\u0005\u000b4\u00131/\u0010\u00023\u0002,u]+,\u0002,u'\u00077\u00020R\u0003\u000b?\u0003";
        objectArray[1] = Float.TYPE;
        EventTimerSpeed.d[1] = "java/lang/Float";
        objectArray[2] = Boolean.TYPE;
        EventTimerSpeed.d[2] = "java/lang/Boolean";
        objectArray[3] = "\u0019\u00109[ 1\u0019\u0010.\u0007,>\u0003[.\u0019,+\u0004*|@|";
        objectArray[4] = "+j\u007f?\rW7p}c\u0017C's6r\u0010P!6kt\u000bV-v\u007f?,G0lq\u007f\u0018";
        objectArray[5] = "VX}\u0012c\u0001JB\u007fNy\u0015ZA4_}\u001d\\Dn\u0012p\u0004P\u0004\u007fJt\u001aMY4_}\u001d\\Dn\u0012T\u0002\\Dnia\u0010X^\u007f";
        objectArray[6] = "\"8";
        objectArray[7] = Void.TYPE;
        EventTimerSpeed.d[7] = "java/lang/Void";
        objectArray[8] = "{\u0010\u0012y~3p\u001f\u00036\u001f={\u0014\u0007l";
        objectArray[9] = "P])\u001c?i^A~u\u0419\t\tLj\u001a>6YSwM";
        objectArray[10] = "/X|\u0001Ni~\u001fv^2\u0257\u0014\u0019{\u0015S{tX8\u0005L\u0002";
        objectArray[11] = "I_UpvKGC\u0002\u0019f+\u0013T\u0016 k\u0013I\r\fz\u000f\u0011OKV}7K\u0016Q\f\u0019";
        objectArray[12] = " 1uVq{pm%\u0003\u0000\u01a7\u001b26Do;$b)Y8C&1uBp8 6%G\u0000";
        objectArray[13] = "C5\u0004PT*\u0013iT\u0005%\u03c9x6GBJjGfX_\u001d\u0012";
        Object[] objectArray2 = objectArray;
        objectArray[14] = "^\fVo\u0010(P\u0010\u0001\u0006\u009eH\u0007ZRc\u0014sQ\u0010\u0016i";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventTimerSpeed.e(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventTimerSpeed.b[n] = clazz = Class.forName(d[n]);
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
        Field field = EventTimerSpeed.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventTimerSpeed.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = EventTimerSpeed.e(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = EventTimerSpeed.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventTimerSpeed.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventTimerSpeed.c(clazz3, string2, clazz2)) != null) {
                    EventTimerSpeed.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventTimerSpeed.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventTimerSpeed.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventTimerSpeed.f(594420198451553L, 0L);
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
        Method method = EventTimerSpeed.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventTimerSpeed.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = EventTimerSpeed.e(l, l2);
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
                clazz3 = EventTimerSpeed.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventTimerSpeed.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventTimerSpeed.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventTimerSpeed.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventTimerSpeed.f(594420198451553L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventTimerSpeed.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventTimerSpeed.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventTimerSpeed.f(594420198451553L, 0L);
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
            if (c == 'W' || c == 'p' || c == '\u00f1' || c == '\u00cc') {
                field = EventTimerSpeed.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'W' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'p' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventTimerSpeed.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'R' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'E' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventTimerSpeed.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/client/EventTimerSpeed" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventTimerSpeed.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}

