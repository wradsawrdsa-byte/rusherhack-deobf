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
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventKeyboard
extends EventCancellable {
    private final int string150;
    private final int field187;
    private final int field232;
    private final int field359;
    private static final long a = RusherhackImpl47.a(1144810354323568994L, -8996033272477773749L, MethodHandles.lookup().lookupClass()).a(173015902861384L);
    private static final Object[] b = new Object[17];
    private static final String[] e = new String[17];

    public int getKey() {
        long l = a ^ 0x6E9CDFDD2B0BL;
        return this.field359;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public int getAction() {
        long l = a ^ 0x74785CF00264L;
        return this.field187;
    }

    public EventKeyboard(int n, int n2, int n3, int n4) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0xEF1C80A4415L;
                    int n5 = n4;
                    EventKeyboard eventKeyboard = this;
                    int[] nArray = EventMouse.invoke78();
                    EventKeyboard eventKeyboard2 = eventKeyboard;
                    EventKeyboard eventKeyboard3 = eventKeyboard;
                    eventKeyboard3.field359 = n;
                    eventKeyboard3.field232 = n2;
                    eventKeyboard2.field187 = n3;
                    eventKeyboard2.string150 = n5;
                    int[] nArray2 = nArray;
                    try {
                        try {
                            if (nArray2 == null) break block4;
                            if (!Setting.string87()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw EventKeyboard.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw EventKeyboard.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    public int getScanCode() {
        long l = a ^ 0x7C739292524CL;
        return this.field232;
    }

    public int getModifiers() {
        long l = a ^ 0xF3D63640439L;
        return this.string150;
    }

    static {
        EventKeyboard.c();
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
            case 0 -> 56;
            case 1 -> 24;
            case 2 -> 22;
            case 3 -> 36;
            case 4 -> 31;
            case 5 -> 0;
            case 6 -> 55;
            case 7 -> 39;
            case 8 -> 49;
            case 9 -> 8;
            case 10 -> 51;
            case 11 -> 6;
            case 12 -> 7;
            case 13 -> 12;
            case 14 -> 61;
            case 15 -> 59;
            case 16 -> 11;
            case 17 -> 26;
            case 18 -> 25;
            case 19 -> 16;
            case 20 -> 32;
            case 21 -> 50;
            case 22 -> 30;
            case 23 -> 52;
            case 24 -> 53;
            case 25 -> 47;
            case 26 -> 14;
            case 27 -> 3;
            case 28 -> 43;
            case 29 -> 62;
            case 30 -> 58;
            case 31 -> 28;
            case 32 -> 13;
            case 33 -> 44;
            case 34 -> 33;
            case 35 -> 45;
            case 36 -> 4;
            case 37 -> 23;
            case 38 -> 35;
            case 39 -> 19;
            case 40 -> 9;
            case 41 -> 17;
            case 42 -> 63;
            case 43 -> 18;
            case 44 -> 38;
            case 45 -> 37;
            case 46 -> 54;
            case 47 -> 1;
            case 48 -> 15;
            case 49 -> 27;
            case 50 -> 57;
            case 51 -> 5;
            case 52 -> 41;
            case 53 -> 29;
            case 54 -> 42;
            case 55 -> 48;
            case 56 -> 21;
            case 57 -> 10;
            case 58 -> 40;
            case 59 -> 46;
            case 60 -> 34;
            case 61 -> 20;
            case 62 -> 2;
            default -> 60;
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
        EventKeyboard.e[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "RZsv@}N@q*Zi^C:;^aXF`vSxT\u0006q.WfI[:;^aXF`v[fM]`vw~XF`\u0013Wq_Gu*V";
        objectArray[1] = Integer.TYPE;
        EventKeyboard.e[1] = "java/lang/Integer";
        objectArray[2] = "4,95;|4,.i7s.g.w7f)\u0016|.g";
        objectArray[3] = "%WA(\t`9MCt\u0013t)N\be\u0014g/\u000bUc\u000fa#KA((p>QOh\u001c";
        objectArray[4] = Boolean.TYPE;
        EventKeyboard.e[4] = "java/lang/Boolean";
        objectArray[5] = Void.TYPE;
        EventKeyboard.e[5] = "java/lang/Void";
        objectArray[6] = "ix)W\u00151ub+\u000b\u000f%ea`\u001a\u000b-cd:W\u00064o$+\u000f\u0002*ry`\u001a\u000b-cd:W\u000e*v\u007f:W\"2cd:4\b1uo";
        objectArray[7] = ":q";
        objectArray[8] = "\u001e@e\u000e9\f\u0015OtAX\u0002\u001eDp\u001b";
        objectArray[9] = "w~B\u0007?Qj-Gji1,cF\u001byOt}D\u0014\u0000\bjw\\\u0013~PtuSj";
        objectArray[10] = "$|\u001d6w\u0001|x\u001fl\u0016\u01d9\u001ez\u0014:tC/!\u001dj+=\"y\u0007+wWn#\u00158\u0016";
        objectArray[11] = "li{*'\r4mypF\u03eaVor&$Og4{v{1";
        objectArray[12] = "0`K\u000b2m-3Nf\u03a6\rk=[\u001b3v3}\u001b]";
        objectArray[13] = "zi\u001bf@5g:\u001e\u000b\u0261U!4\u000bvA.ytK0";
        objectArray[14] = "pF\u001f%[tm\u0015\u001aH\u052e\u0014+\u001b\u000f5Zos[Os";
        objectArray[15] = "Hg\u007f|I\u000fU4z\u0011\u01afo\u0013:olH\u0014Kz/*";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "{#@nX\u0010:'\u0004/f\u03ecG C&[E9\"Fh\u000f/";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventKeyboard.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventKeyboard.b[n] = clazz = Class.forName(e[n]);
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
        Field field = EventKeyboard.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventKeyboard.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventKeyboard.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventKeyboard.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventKeyboard.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventKeyboard.e(clazz3, string2, clazz2)) != null) {
                    EventKeyboard.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventKeyboard.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventKeyboard.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventKeyboard.j(599427790677009L, 0L);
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
        Method method = EventKeyboard.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventKeyboard.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventKeyboard.i(l, l2);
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
                clazz3 = EventKeyboard.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventKeyboard.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventKeyboard.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventKeyboard.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventKeyboard.j(599427790677009L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventKeyboard.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventKeyboard.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventKeyboard.j(599427790677009L, 0L);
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
            if (c == '\u00fa' || c == '\u00c7' || c == '\u00f4' || c == '\u00f9') {
                field = EventKeyboard.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c7' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventKeyboard.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00da' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'm' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventKeyboard.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/client/input/EventKeyboard" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventKeyboard.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

