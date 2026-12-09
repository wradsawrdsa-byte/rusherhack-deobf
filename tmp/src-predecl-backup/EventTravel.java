/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.player;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_241;
import org.rusherhack.client.api.events.player.EventTravel$Action;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.local.LocalAccess;

public final class EventTravel
extends Event {
    private float field300;
    private float field137;
    private final EventTravel$Action g;
    private static final long a = RusherhackImpl47.a(-4532782292805059820L, 2694132622665406758L, MethodHandles.lookup().lookupClass()).a(55201836476367L);
    private static final Object[] b = new Object[12];
    private static final String[] d = new String[12];

    public class_241 getRotationVector() {
        long l = a ^ 0x1233CD3366A7L;
        EventTravel eventTravel = this;
        return new class_241(eventTravel.field300, eventTravel.field137);
    }

    public float getYaw() {
        long l = a ^ 0x74CB4801A499L;
        return this.field137;
    }

    public EventTravel(class_241 class_2412, EventTravel$Action object) {
        long l = a ^ 0x2EBBF9C5FA55L;
        EventTravel eventTravel = object2;
        Object object2 = object;
        Object object3 = object = eventTravel;
        class_241 class_2413 = class_2412;
        ((EventTravel)object).field137 = class_2413.field_1342;
        ((EventTravel)object3).field300 = class_2413.field_1343;
        ((EventTravel)object3).g = object2;
    }

    public EventTravel$Action getAction() {
        long l = a ^ 0x709BC97FE920L;
        return this.g;
    }

    public void setYaw(float f) {
        long l = a ^ 0x6D274DB67680L;
        float f2 = f;
        EventTravel eventTravel = this;
        eventTravel.field137 = f2;
    }

    @Override
    public Stage getPreferredStage() {
        long l = a ^ 0x57D888BB2F0L;
        return Stage.PRE;
    }

    public void setPitch(float f) {
        long l = a ^ 0x23EF4CD985EEL;
        float f2 = f;
        EventTravel eventTravel = this;
        eventTravel.field300 = f2;
    }

    public float getPitch() {
        long l = a ^ 0xFFA90320F98L;
        return this.field300;
    }

    static {
        EventTravel.b();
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
            case 0 -> 2;
            case 1 -> 33;
            case 2 -> 6;
            case 3 -> 4;
            case 4 -> 13;
            case 5 -> 29;
            case 6 -> 48;
            case 7 -> 61;
            case 8 -> 39;
            case 9 -> 44;
            case 10 -> 63;
            case 11 -> 7;
            case 12 -> 27;
            case 13 -> 62;
            case 14 -> 40;
            case 15 -> 51;
            case 16 -> 15;
            case 17 -> 3;
            case 18 -> 0;
            case 19 -> 12;
            case 20 -> 43;
            case 21 -> 25;
            case 22 -> 52;
            case 23 -> 50;
            case 24 -> 32;
            case 25 -> 10;
            case 26 -> 11;
            case 27 -> 47;
            case 28 -> 21;
            case 29 -> 19;
            case 30 -> 20;
            case 31 -> 5;
            case 32 -> 1;
            case 33 -> 57;
            case 34 -> 16;
            case 35 -> 46;
            case 36 -> 37;
            case 37 -> 56;
            case 38 -> 35;
            case 39 -> 30;
            case 40 -> 28;
            case 41 -> 24;
            case 42 -> 60;
            case 43 -> 8;
            case 44 -> 36;
            case 45 -> 9;
            case 46 -> 49;
            case 47 -> 58;
            case 48 -> 34;
            case 49 -> 14;
            case 50 -> 55;
            case 51 -> 17;
            case 52 -> 22;
            case 53 -> 59;
            case 54 -> 18;
            case 55 -> 38;
            case 56 -> 26;
            case 57 -> 42;
            case 58 -> 53;
            case 59 -> 31;
            case 60 -> 23;
            case 61 -> 45;
            case 62 -> 41;
            default -> 54;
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
        EventTravel.d[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = b;
        b[0] = "UL\u0002#\u001cwIV\u0000\u007f\u0006cYUKn\u0002k_P\u0011#\u000frS\u0010\u0000{\u000blNMK}\u0002cC[\u0017#+t_P\u0011Y\u001ccL[\t";
        objectArray[1] = Float.TYPE;
        EventTravel.d[1] = "java/lang/Float";
        objectArray[2] = "HILo7\nTSN3-\u001eDP\u0005\"*\rB\u0015N7 \u0011S\u0015X5$\u0018B\u0015x5$\u0018B";
        objectArray[3] = "\u000br\u0004\u001f\u0002\"\u000br\u0013C\u000e-\u00119\u0013]\u000e8\u0016HB\u0005^";
        objectArray[4] = "A\u0010K\u0010\u0002`]\nIL\u0018tM\t\u0002]\u001c|K\fX\u0010\u0011eGLIH\u0015{Z\u0011\u0002N\u001ctW\u0007^\u00105cK\fXj\u0002tX\u0007@\u001a1vZ\u000bCP";
        objectArray[5] = "*]Ruo\u001a!RC:\u000e\u0014*YG`";
        objectArray[6] = "S3#iibY'q\n\u029f\u001c\u001a6*;+|\u0011=1";
        objectArray[7] = "j|81z\u001f!l4<J!\tQ_k*\u001e0,9 :\u0012=";
        objectArray[8] = "\u001a \u0013\u0004TvB#U\u001blaA,\u000e\u0014;6\u001b}Qx\u001euKpP\u0018\u0015~P";
        objectArray[9] = "\u000f\u0007|&s+\u0005\u0013.EdU\u000fCl?r.\t\u0004#(";
        objectArray[10] = "\fO\u001d\u0016bo\u0006[Ou\u0166\u0011EJ\u0014D qNA\u000f";
        Object[] objectArray2 = objectArray;
        objectArray[11] = "\u001c(nN\u0016\u0006D+(Q.\u0011G$s^yF\u001du-2\\\u0005Mx-RW\u000eV";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventTravel.e(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventTravel.b[n] = clazz = Class.forName(d[n]);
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
        Field field = EventTravel.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventTravel.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = EventTravel.e(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = EventTravel.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventTravel.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventTravel.c(clazz3, string2, clazz2)) != null) {
                    EventTravel.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventTravel.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventTravel.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventTravel.f(376914915847439L, 0L);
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
        Method method = EventTravel.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventTravel.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = EventTravel.e(l, l2);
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
                clazz3 = EventTravel.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventTravel.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventTravel.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventTravel.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventTravel.f(376914915847439L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventTravel.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventTravel.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventTravel.f(376914915847439L, 0L);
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
            if (c == '\u00cc' || c == 'x' || c == 'T' || c == '\u00f8') {
                field = EventTravel.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cc' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'x' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventTravel.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'F' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventTravel.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/player/EventTravel" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventTravel.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}

