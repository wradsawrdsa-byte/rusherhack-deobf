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
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.events.game.EventImpl10;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventImpl12
extends Event {
    private final class_1799 field443;
    private final class_1309 method14;
    private static final long a = RusherhackImpl47.a(-2934600799728585761L, -6824712017523250586L, MethodHandles.lookup().lookupClass()).a(277579549431896L);
    private static final Object[] b = new Object[18];
    private static final String[] d = new String[18];

    @Override
    public Stage getPreferredStage() {
        long l = a ^ 0x3A21359EBCD6L;
        return Stage.ON;
    }

    public class_1309 field409() {
        long l = a ^ 0x20F198D10DABL;
        return this.method14;
    }

    public class_1799 L() {
        long l = a ^ 0x2F9F56E648AL;
        return this.field443;
    }

    public EventImpl12(class_1309 class_13092, class_1799 object) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x3770C0453452L;
                    EventImpl12 c_F85F1A = object2;
                    Object object2 = object;
                    object = c_F85F1A;
                    Object object3 = object;
                    ((EventImpl12)object3).method14 = class_13092;
                    ((EventImpl12)object3).field443 = object2;
                    Setting[] settingArray = EventImpl10.field173();
                    try {
                        try {
                            if (settingArray != null) break block4;
                            if (!Setting.string87()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw EventImpl12.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw EventImpl12.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    static {
        EventImpl12.b();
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
            case 0 -> 35;
            case 1 -> 8;
            case 2 -> 41;
            case 3 -> 46;
            case 4 -> 19;
            case 5 -> 0;
            case 6 -> 28;
            case 7 -> 30;
            case 8 -> 14;
            case 9 -> 59;
            case 10 -> 24;
            case 11 -> 53;
            case 12 -> 38;
            case 13 -> 11;
            case 14 -> 5;
            case 15 -> 52;
            case 16 -> 36;
            case 17 -> 55;
            case 18 -> 1;
            case 19 -> 16;
            case 20 -> 26;
            case 21 -> 17;
            case 22 -> 63;
            case 23 -> 2;
            case 24 -> 62;
            case 25 -> 56;
            case 26 -> 33;
            case 27 -> 58;
            case 28 -> 37;
            case 29 -> 40;
            case 30 -> 22;
            case 31 -> 45;
            case 32 -> 23;
            case 33 -> 18;
            case 34 -> 13;
            case 35 -> 34;
            case 36 -> 20;
            case 37 -> 50;
            case 38 -> 15;
            case 39 -> 21;
            case 40 -> 12;
            case 41 -> 3;
            case 42 -> 43;
            case 43 -> 27;
            case 44 -> 9;
            case 45 -> 60;
            case 46 -> 6;
            case 47 -> 54;
            case 48 -> 32;
            case 49 -> 44;
            case 50 -> 51;
            case 51 -> 7;
            case 52 -> 47;
            case 53 -> 42;
            case 54 -> 39;
            case 55 -> 48;
            case 56 -> 49;
            case 57 -> 61;
            case 58 -> 10;
            case 59 -> 31;
            case 60 -> 4;
            case 61 -> 57;
            case 62 -> 29;
            default -> 25;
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
        EventImpl12.d[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = b;
        b[0] = "!33\u0011~[=)1MdO-*z\\`G+/ \u0011eC>-zZzK 5'\u0011kO#$z\u015c";
        objectArray[1] = "\u0000j\u0007\u0004\u0019\"\u0000j\u0010X\u0015-\u001a!\u0010F\u00158\u001dPB\u0019Dr";
        objectArray[2] = "xuR-]}doPqGitl\u001b`@zr)PuJfc)FwNor)fwNor";
        objectArray[3] = "U?\u0003,\\\tI%\u0001pF\u001dY&JaA\u000e_c\u0017gZ\bS#\u0003,}\u0019N9\rlI";
        objectArray[4] = Boolean.TYPE;
        EventImpl12.d[4] = "java/lang/Boolean";
        objectArray[5] = "\\\u001a\tf\\6@\u0000\u000b:F\"P\u0003@+B*V\u0006\u001afG.C\u0004@-X&]\u001c\u001dfI\"^\r@\u0176";
        objectArray[6] = ", 4p\u007f8\u0005\u0019(j}d\u001f\r8i6u\u0018\u001e>,ks\u0003\u00182l\u007f8$\t/vqx\u0010W";
        objectArray[7] = Void.TYPE;
        EventImpl12.d[7] = "java/lang/Void";
        objectArray[8] = "::,P=8::;\f17 q;\u00121\"'\u0000iKa";
        objectArray[9] = "obBA*XobU\u001d&Wu)U\u0003&BrX\u0007X~\b";
        objectArray[10] = "\u0006U!O\u00119\rZ0\u0000p7\u0006Q4Z";
        objectArray[11] = "I\n\f\u0004[P\u001fY\u00178\u044a:N\u001aBX\u000bGO\u0005M\u0001";
        objectArray[12] = "<8<\b L|j!\u0016\u0010\u0191\u0007f#Sj\u0013`:%R *";
        objectArray[13] = "NIu\u001aX\u0012\u000b\u0019v\u000b'\u019dt\u001e(\u0007V\u0015\u001b\u001e!\u0004ZyI\u001dd\u001dID\u000fNx\u001f'";
        objectArray[14] = "+\r\u007feg(n]|t\u0018\u0398\u0011Z\"xi/~Z+{eC";
        objectArray[15] = "\u0005gIP-`S4Rl\u0172\n\u00052\u0006T/7\u0001vS\b";
        objectArray[16] = "{\u0013*g,/,\t*3W\u0004\u0004puh1/9\u001c\"r1{";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "H\u001d9\u0010\u0003\u000b\u001eN\",SaL\u000b\u007fPQ\u001c\tH'G:\\\u000bH:GG\u0019H\u0010-,";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventImpl12.e(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventImpl12.b[n] = clazz = Class.forName(d[n]);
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
        Field field = EventImpl12.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventImpl12.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = EventImpl12.e(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = EventImpl12.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventImpl12.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventImpl12.c(clazz3, string2, clazz2)) != null) {
                    EventImpl12.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventImpl12.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventImpl12.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventImpl12.f(734527950482026L, 0L);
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
        Method method = EventImpl12.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventImpl12.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = EventImpl12.e(l, l2);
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
                clazz3 = EventImpl12.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventImpl12.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventImpl12.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventImpl12.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventImpl12.f(734527950482026L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventImpl12.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventImpl12.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventImpl12.f(734527950482026L, 0L);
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
            if (c == 'X' || c == '\u00db' || c == 'n' || c == '\u00d2') {
                field = EventImpl12.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'X' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00db' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'n' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventImpl12.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00de' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventImpl12.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/events/game/EventImpl12" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventImpl12.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}

