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
import net.minecraft.class_640;
import net.minecraft.class_742;
import net.minecraft.class_8685;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.events.game.EventCancellableImpl18;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventImpl4
extends Event {
    private final class_640 field304;
    private class_8685 field524;
    private final class_742 string15;
    private boolean field600;
    private static final long a = RusherhackImpl47.a(3622290807819986106L, -4563712099642988072L, MethodHandles.lookup().lookupClass()).a(216450835021222L);
    private static final Object[] b = new Object[19];
    private static final String[] d = new String[19];

    public EventImpl4(class_8685 class_86852, class_742 class_7423, class_640 object) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x28FC28B60C12L;
                    EventImpl4 c_517463 = object2;
                    Object object2 = object;
                    object = c_517463;
                    Object object3 = object;
                    Object object4 = object;
                    ((EventImpl4)object4).field600 = (3 & 4) != 0;
                    ((EventImpl4)object4).field524 = class_86852;
                    ((EventImpl4)object3).string15 = class_7423;
                    ((EventImpl4)object3).field304 = object2;
                    int[] nArray = EventCancellableImpl18.invoke55();
                    try {
                        try {
                            if (nArray == null) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw EventImpl4.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw EventImpl4.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    public void field183(class_8685 object) {
        long l = a ^ 0x753311F69086L;
        EventImpl4 c_517463 = object2;
        Object object2 = object;
        Object object3 = object = c_517463;
        ((EventImpl4)object3).field524 = object2;
        ((EventImpl4)object3).field600 = (3 & 5) != 0;
    }

    public boolean field624() {
        long l = a ^ 0x7EC3AAFA5E81L;
        return this.field600;
    }

    public class_640 invoke69() {
        long l = a ^ 0x14C97DA054F4L;
        return this.field304;
    }

    public class_8685 invoke99() {
        long l = a ^ 0x7C94FAA1EDEDL;
        return this.field524;
    }

    public class_742 string155() {
        long l = a ^ 0x1D7C15B86F7AL;
        return this.string15;
    }

    static {
        EventImpl4.b();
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
            case 0 -> 49;
            case 1 -> 21;
            case 2 -> 47;
            case 3 -> 62;
            case 4 -> 3;
            case 5 -> 55;
            case 6 -> 26;
            case 7 -> 59;
            case 8 -> 1;
            case 9 -> 4;
            case 10 -> 11;
            case 11 -> 9;
            case 12 -> 58;
            case 13 -> 63;
            case 14 -> 33;
            case 15 -> 43;
            case 16 -> 28;
            case 17 -> 10;
            case 18 -> 37;
            case 19 -> 16;
            case 20 -> 54;
            case 21 -> 23;
            case 22 -> 34;
            case 23 -> 56;
            case 24 -> 32;
            case 25 -> 46;
            case 26 -> 6;
            case 27 -> 40;
            case 28 -> 30;
            case 29 -> 45;
            case 30 -> 39;
            case 31 -> 41;
            case 32 -> 17;
            case 33 -> 31;
            case 34 -> 42;
            case 35 -> 14;
            case 36 -> 48;
            case 37 -> 61;
            case 38 -> 5;
            case 39 -> 7;
            case 40 -> 60;
            case 41 -> 22;
            case 42 -> 57;
            case 43 -> 35;
            case 44 -> 0;
            case 45 -> 29;
            case 46 -> 38;
            case 47 -> 50;
            case 48 -> 20;
            case 49 -> 25;
            case 50 -> 18;
            case 51 -> 44;
            case 52 -> 15;
            case 53 -> 53;
            case 54 -> 52;
            case 55 -> 19;
            case 56 -> 51;
            case 57 -> 24;
            case 58 -> 27;
            case 59 -> 13;
            case 60 -> 2;
            case 61 -> 36;
            case 62 -> 12;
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
        EventImpl4.d[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = b;
        b[0] = "Rot\u001e^GNuvBDS^v=S@[Xsg\u001eE_Mq=UZWSi`\u001eKSPx=\u02ba";
        objectArray[1] = ",,C{~r,,T'r}6gT9rh1\u0016\u0001a#";
        objectArray[2] = "}\u00013HsJ}\u0001$\u0014\u007fEgJ$\n\u007fP`;pR,";
        objectArray[3] = "\u0019:Ok\u0016y\u0005 M7\fm\u0015#\u0006&\u000b~\u0013f[ \u0010x\u001f&Ok7i\u0002<A+\u0003";
        objectArray[4] = Boolean.TYPE;
        EventImpl4.d[4] = "java/lang/Boolean";
        objectArray[5] = "7N?\u0010\tn+T=L\u0013z;Wv]\u0017r=R,\u0010\u0012v(Pv[\r~6H+\u0010\u001cz5Yv\u03e9";
        objectArray[6] = "9/";
        objectArray[7] = Void.TYPE;
        EventImpl4.d[7] = "java/lang/Void";
        objectArray[8] = "?;\u001e\u0010b&?;\tLn)%p\tRn<\"\u0001[\u000b>";
        objectArray[9] = "8T\u00143e'8T\u0003oi(\"\u001f\u0003qi=%nX+0{";
        objectArray[10] = ".yJG)O%v[\bHA.}_R";
        objectArray[11] = "\u0012Lu`\u0013*GI8z/\u0517(M?`FgQ\ncaR\u0016";
        objectArray[12] = "WOy\b>\u0007\u0016\u000fg\u0014@\u0223l\u0003b\u0014-\u0010\u0007A:\u0000qv";
        objectArray[13] = "\u0003\u000b\n\u0000D\u000f\u0015XWx\u02fdb\u0013^RH\u0006\u0007\r\u0015R";
        objectArray[14] = "&\fJ\u00187\u0000s\t\u0007\u0002\u000b\u01d8\u001c\r\u0000\u0018bMeJ\\\u0019v<!TW@3\u0002y\u0006[\r\u000b";
        objectArray[15] = "w\u0014Z:_aaG\u0007B\u000b\f#\u0007\u00040]wr\u0007\u001a?b1c\u001e\u0012}\u0019`c\u0000\u001dB";
        objectArray[16] = "[u/N<\fM&r6\u0533a\t p_p\u0018N|qK";
        objectArray[17] = "N%\u0004\u0017\u0019\u0015XvYo\u0499x\u00190[\u0004C\u0007U{\u0007_";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "w5s69{af.N\u012f\u0016'4sv=s%7p#";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventImpl4.e(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventImpl4.b[n] = clazz = Class.forName(d[n]);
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
        Field field = EventImpl4.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventImpl4.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = EventImpl4.e(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = EventImpl4.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventImpl4.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventImpl4.c(clazz3, string2, clazz2)) != null) {
                    EventImpl4.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventImpl4.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventImpl4.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventImpl4.f(716281037985997L, 0L);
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
        Method method = EventImpl4.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventImpl4.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = EventImpl4.e(l, l2);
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
                clazz3 = EventImpl4.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventImpl4.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventImpl4.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventImpl4.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventImpl4.f(716281037985997L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventImpl4.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventImpl4.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventImpl4.f(716281037985997L, 0L);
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
            if (c == 'y' || c == '\u00ef' || c == '\u00e2' || c == '\u00c9') {
                field = EventImpl4.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'y' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ef' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventImpl4.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventImpl4.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/events/game/EventImpl4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventImpl4.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}

