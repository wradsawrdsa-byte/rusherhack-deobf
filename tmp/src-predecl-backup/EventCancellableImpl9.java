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
import net.minecraft.class_2338;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.events.game.EventCancellableImpl19;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventCancellableImpl9
extends EventCancellable {
    private final class_2338 method35;
    private final class_2680 field319;
    private class_265 field105;
    private final class_3726 field394;
    private static final long a = RusherhackImpl47.a(-4979883641970671265L, 8946490288940758005L, MethodHandles.lookup().lookupClass()).a(140055191718085L);
    private static final Object[] b = new Object[20];
    private static final String[] e = new String[20];

    public class_2338 field443() {
        long l = a ^ 0x1C6D0ECFD281L;
        return this.method35;
    }

    public class_3726 field97() {
        long l = a ^ 0x1AF99410E5AEL;
        return this.field394;
    }

    public EventCancellableImpl9(class_2338 class_23382, class_2680 class_26802, class_3726 class_37262, class_265 object) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x3CC3C83CB292L;
                    EventCancellableImpl9 c_8ADD44 = object2;
                    Object object2 = object;
                    object = c_8ADD44;
                    Object object3 = object;
                    Object object4 = object;
                    ((EventCancellableImpl9)object4).method35 = class_23382;
                    ((EventCancellableImpl9)object4).field319 = class_26802;
                    ((EventCancellableImpl9)object3).field394 = class_37262;
                    ((EventCancellableImpl9)object3).field105 = object2;
                    Setting[] settingArray = EventCancellableImpl19.j();
                    try {
                        try {
                            if (settingArray == null) break block4;
                            if (!Setting.string87()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw EventCancellableImpl9.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw EventCancellableImpl9.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    public class_2680 field395() {
        long l = a ^ 0x529FEA5B96FBL;
        return this.field319;
    }

    public void invoke7(class_265 object) {
        long l = a ^ 0x6013D8BDAC12L;
        EventCancellableImpl9 c_8ADD44 = object2;
        Object object2 = object;
        object = c_8ADD44;
        ((EventCancellableImpl9)object).field105 = object2;
    }

    public class_265 string111() {
        long l = a ^ 0x5775E029F85L;
        return this.field105;
    }

    static {
        EventCancellableImpl9.c();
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
            case 0 -> 47;
            case 1 -> 62;
            case 2 -> 29;
            case 3 -> 12;
            case 4 -> 9;
            case 5 -> 15;
            case 6 -> 1;
            case 7 -> 3;
            case 8 -> 36;
            case 9 -> 57;
            case 10 -> 58;
            case 11 -> 45;
            case 12 -> 14;
            case 13 -> 4;
            case 14 -> 22;
            case 15 -> 8;
            case 16 -> 43;
            case 17 -> 50;
            case 18 -> 48;
            case 19 -> 35;
            case 20 -> 61;
            case 21 -> 28;
            case 22 -> 20;
            case 23 -> 2;
            case 24 -> 63;
            case 25 -> 56;
            case 26 -> 24;
            case 27 -> 49;
            case 28 -> 37;
            case 29 -> 6;
            case 30 -> 46;
            case 31 -> 18;
            case 32 -> 11;
            case 33 -> 39;
            case 34 -> 33;
            case 35 -> 13;
            case 36 -> 42;
            case 37 -> 59;
            case 38 -> 41;
            case 39 -> 44;
            case 40 -> 51;
            case 41 -> 25;
            case 42 -> 52;
            case 43 -> 30;
            case 44 -> 17;
            case 45 -> 23;
            case 46 -> 31;
            case 47 -> 10;
            case 48 -> 21;
            case 49 -> 0;
            case 50 -> 16;
            case 51 -> 7;
            case 52 -> 60;
            case 53 -> 55;
            case 54 -> 19;
            case 55 -> 32;
            case 56 -> 27;
            case 57 -> 26;
            case 58 -> 54;
            case 59 -> 40;
            case 60 -> 38;
            case 61 -> 5;
            case 62 -> 34;
            default -> 53;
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
        EventCancellableImpl9.e[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "?j=\u0000DU#p?\\^A3stMZI5v.\u0000_M ttK@E>l)\u0000QA=}t\u0392";
        objectArray[1] = "BcvV0IBca\n<FX(a\u0014<S_Y0Ne\u0010";
        objectArray[2] = ">Kc\u0005\u0014I>KtY\u0018F$\u0000tG\u0018S#q%\u0018J\u0018";
        objectArray[3] = "?\\0g\u00050?\\';\t?%\u0017'%\t*\"fw~Zo";
        objectArray[4] = "\u007f\u0018\u0013Ln\u0018\u007f\u0018\u0004\u0010b\u0017eS\u0004\u000eb\u0002b\"UT6";
        objectArray[5] = "\fnb\u00168C\fnuJ4L\u0016%uT4Y\u0011T'\rd";
        objectArray[6] = "\u0014YJC5\u0013\bCH\u001f/\u0007\u0018@\u0003\u000e(\u0014\u001e\u0005^\b3\u0012\u0012EJC\u0014\u0003\u000f_D\u0003 ";
        objectArray[7] = Boolean.TYPE;
        EventCancellableImpl9.e[7] = "java/lang/Boolean";
        objectArray[8] = "<\u0010\u0000?v8 \n\u0002cl,0\tIrh$6\f\u0013?m #\u000eItr(=\u0016\u0014?c,>\u0007I\u00fd";
        objectArray[9] = "t}\t\u0012j+]D\u0015\bhwGP\u0005\u000b#f@C\u0003N~`[E\u000f\u000ej+|T\u0012\u0014dkH\n";
        objectArray[10] = Void.TYPE;
        EventCancellableImpl9.e[10] = "java/lang/Void";
        objectArray[11] = "7\u0007O!+y<\b^nJw7\u0003Z4";
        objectArray[12] = "X\u0017l\u000eG\u0011X\tc\u0011-\neKtFF\u0003_\u000fk\n\u0013h";
        objectArray[13] = "\n@\n\u0013SW\u001dFPl\u0173*V\u0001\rW^DUD\u0007\u000b";
        objectArray[14] = "\u000b,9dC\u0018\u001c*c\u001bGeVgfb^\u0007\u0017j`}.^\u001c-$kL\u001f\u0011+;\u001b";
        objectArray[15] = "@_\u007f^'\u0018WY%!\u0394e\u001c\u0004zE+\tFTuS";
        objectArray[16] = "#Sa4~#tSer\u0004\u01a9\u001f\u0012fa9r%Q;r;M!^'18wq\u0016a4\u0004";
        objectArray[17] = "aP3\u007f*}6P79P\u03c8]\u00114*m,gRi9o\u0013";
        objectArray[18] = "\u000b#\bL\u0006&\u001c%R3\u02c2[\u0011'\u0015K\u0014a\r \u0017";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "HL\u000eVC\u001b_JT)\u0280f\u0017\t\u0006R@\fS\u0015\u0011D";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventCancellableImpl9.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventCancellableImpl9.b[n] = clazz = Class.forName(e[n]);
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
        Field field = EventCancellableImpl9.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventCancellableImpl9.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventCancellableImpl9.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventCancellableImpl9.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventCancellableImpl9.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventCancellableImpl9.e(clazz3, string2, clazz2)) != null) {
                    EventCancellableImpl9.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventCancellableImpl9.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventCancellableImpl9.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventCancellableImpl9.j(786629320247973L, 0L);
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
        Method method = EventCancellableImpl9.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventCancellableImpl9.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventCancellableImpl9.i(l, l2);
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
                clazz3 = EventCancellableImpl9.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventCancellableImpl9.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventCancellableImpl9.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventCancellableImpl9.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventCancellableImpl9.j(786629320247973L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventCancellableImpl9.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventCancellableImpl9.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventCancellableImpl9.j(786629320247973L, 0L);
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
            if (c == '\u00e4' || c == '\u00cf' || c == '\u00ee' || c == '\u00d6') {
                field = EventCancellableImpl9.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cf' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ee' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventCancellableImpl9.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'K' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventCancellableImpl9.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/events/game/EventCancellableImpl9" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventCancellableImpl9.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

