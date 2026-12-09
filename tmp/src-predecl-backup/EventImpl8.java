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
import net.minecraft.class_304;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class EventImpl8
extends Event {
    private final class_304 field635;
    private static boolean decode2;
    private static final long a;
    private static final Object[] d;
    private static final String[] e;

    public class_304 field138() {
        long l = a ^ 0x4BBDA4A18346L;
        return this.field635;
    }

    public EventImpl8(class_304 object) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x26CD479167D4L;
                    EventImpl8 c_B136F3 = object2;
                    Object object2 = object;
                    object = c_B136F3;
                    ((EventImpl8)object).field635 = object2;
                    boolean bl2 = EventImpl8.field321();
                    try {
                        try {
                            if (Setting.string87()) break block4;
                            if (!bl2) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw EventImpl8.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw EventImpl8.a(class_1513);
                    }
                }
                bl = true;
            }
            EventImpl8.string23(bl);
        }
    }

    public static void string23(boolean bl) {
        decode2 = bl;
    }

    public static boolean invoke90() {
        return decode2;
    }

    public static boolean field321() {
        boolean bl = EventImpl8.invoke90();
        try {
            if (!bl) {
                return true;
            }
        }
        catch (class_151 class_1512) {
            throw EventImpl8.a(class_1512);
        }
        return false;
    }

    static {
        a = RusherhackImpl47.a(-7268824428510182887L, 6588487125378396579L, MethodHandles.lookup().lookupClass()).a(25210043405842L);
        long l = a ^ 0x15424CE96EDEL;
        d = new Object[12];
        e = new String[12];
        EventImpl8.b();
        if (!EventImpl8.field321()) {
            EventImpl8.string23(true);
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (e[n3] != null) {
            return n3;
        }
        Object object = d[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 50;
            case 1 -> 53;
            case 2 -> 5;
            case 3 -> 48;
            case 4 -> 32;
            case 5 -> 23;
            case 6 -> 62;
            case 7 -> 27;
            case 8 -> 35;
            case 9 -> 39;
            case 10 -> 52;
            case 11 -> 13;
            case 12 -> 25;
            case 13 -> 3;
            case 14 -> 26;
            case 15 -> 63;
            case 16 -> 16;
            case 17 -> 43;
            case 18 -> 38;
            case 19 -> 20;
            case 20 -> 60;
            case 21 -> 37;
            case 22 -> 46;
            case 23 -> 1;
            case 24 -> 10;
            case 25 -> 19;
            case 26 -> 58;
            case 27 -> 12;
            case 28 -> 55;
            case 29 -> 15;
            case 30 -> 9;
            case 31 -> 17;
            case 32 -> 24;
            case 33 -> 56;
            case 34 -> 59;
            case 35 -> 34;
            case 36 -> 4;
            case 37 -> 6;
            case 38 -> 28;
            case 39 -> 33;
            case 40 -> 57;
            case 41 -> 18;
            case 42 -> 41;
            case 43 -> 7;
            case 44 -> 47;
            case 45 -> 51;
            case 46 -> 45;
            case 47 -> 2;
            case 48 -> 61;
            case 49 -> 44;
            case 50 -> 8;
            case 51 -> 54;
            case 52 -> 29;
            case 53 -> 22;
            case 54 -> 42;
            case 55 -> 0;
            case 56 -> 49;
            case 57 -> 31;
            case 58 -> 21;
            case 59 -> 36;
            case 60 -> 11;
            case 61 -> 30;
            case 62 -> 14;
            default -> 40;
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
        EventImpl8.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] = "^fy$~>B|{xd*R\u007f0i`\"Tzj$e&Ax0oz._`m$k*\\q0\u058c";
        objectArray[1] = Boolean.TYPE;
        EventImpl8.e[1] = "java/lang/Boolean";
        objectArray[2] = Void.TYPE;
        EventImpl8.e[2] = "java/lang/Void";
        objectArray[3] = "\u001aKG|&R\u001aKP *]\u0000\u0000P>*H\u0007q\u0000b\u007f";
        objectArray[4] = "3\\\u0012}>!3\\\u0005!2.)\u0017\u0005?2;.fWfb";
        objectArray[5] = "YO\u0019iB%EU\u001b5X1UVP$_\"S\u0013\r\"D$_S\u0019ic5BI\u0017)W";
        objectArray[6] = "$j3:\u0001F/e\"u`H$n&/";
        objectArray[7] = "\u0000Hu#.g\u0000\u0015pY\"\u001c\u0004\u0011t(*xD\u0007$=K'VG:8/g@\u0017/Y";
        objectArray[8] = "\t/\u0018\u0006c&\tr\u001d|\u02aa]\u000f'EFkfR FA\u0006";
        objectArray[9] = "|\u001c$ 2\\|\u0004seK\u03e0G^vzqV|\u0003qyv;";
        objectArray[10] = ";c\u0007$A\u007f;>\u0002^\u0112\u0004=kZdI?`lYc$={!Hf[?g2\u0007^";
        Object[] objectArray2 = objectArray;
        objectArray[11] = ".U%%}\u001f.\b _\u0590d+Y`3|\u0007(T#9";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventImpl8.e(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                EventImpl8.d[n] = clazz = Class.forName(e[n]);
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
        Field field = EventImpl8.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventImpl8.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = EventImpl8.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventImpl8.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventImpl8.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventImpl8.c(clazz3, string2, clazz2)) != null) {
                    EventImpl8.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventImpl8.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventImpl8.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventImpl8.f(479438324347229L, 0L);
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
        Method method = EventImpl8.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventImpl8.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = EventImpl8.e(l, l2);
        Object object = d[n];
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
                clazz3 = EventImpl8.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventImpl8.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventImpl8.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventImpl8.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventImpl8.f(479438324347229L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventImpl8.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventImpl8.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventImpl8.f(479438324347229L, 0L);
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
            if (c == '\u00ee' || c == 't' || c == '\u00c7' || c == '\u00e2') {
                field = EventImpl8.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ee' ? lookup.findGetter(clazz, string2, clazz2) : (c == 't' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c7' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventImpl8.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ef' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'x' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventImpl8.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/events/game/EventImpl8" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventImpl8.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}

