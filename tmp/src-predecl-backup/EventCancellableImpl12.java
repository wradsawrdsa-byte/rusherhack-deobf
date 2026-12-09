/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix3x2fStack
 */
package org.rusherhack.client.impl.events.game.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import net.minecraft.class_332;
import net.minecraft.class_5684;
import net.minecraft.class_8000;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class EventCancellableImpl12
extends EventCancellable {
    private final int field192;
    private final class_8000 field172;
    private final int invoke135;
    private final class_332 field232;
    private final List<class_5684> field428;
    private static final long a = RusherhackImpl47.a(6331767877143531831L, 8031816076895869851L, MethodHandles.lookup().lookupClass()).a(33208666160110L);
    private static final Object[] b = new Object[15];
    private static final String[] e = new String[15];

    public int string132() {
        long l = a ^ 0x7902C6CBEE21L;
        return this.field192;
    }

    public EventCancellableImpl12(class_332 class_3322, List<class_5684> list, int n, int n2, class_8000 object) {
        EventCancellableImpl12 c_AFA953 = object2;
        Object object2 = object;
        Object object3 = object = c_AFA953;
        Object object4 = object;
        ((EventCancellableImpl12)object).field232 = class_3322;
        ((EventCancellableImpl12)object4).field428 = list;
        ((EventCancellableImpl12)object4).field192 = n;
        ((EventCancellableImpl12)object3).invoke135 = n2;
        ((EventCancellableImpl12)object3).field172 = object2;
    }

    public class_332 field179() {
        long l = a ^ 0x46162B96C653L;
        return this.field232;
    }

    public Matrix3x2fStack field376() {
        long l = a ^ 0x51D527AB5EDDL;
        return this.field232.method_51448();
    }

    public int field224() {
        long l = a ^ 0x13D7388F5F8CL;
        return this.invoke135;
    }

    @Override
    public Stage getPreferredStage() {
        long l = a ^ 0x34EDAA6505F0L;
        return Stage.POST;
    }

    public class_8000 field600() {
        long l = a ^ 0x7D5F435086C6L;
        return this.field172;
    }

    public List<class_5684> field593() {
        long l = a ^ 0x100DC2307037L;
        return this.field428;
    }

    static {
        EventCancellableImpl12.c();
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
            case 0 -> 31;
            case 1 -> 41;
            case 2 -> 53;
            case 3 -> 49;
            case 4 -> 60;
            case 5 -> 3;
            case 6 -> 10;
            case 7 -> 33;
            case 8 -> 8;
            case 9 -> 27;
            case 10 -> 6;
            case 11 -> 52;
            case 12 -> 30;
            case 13 -> 29;
            case 14 -> 9;
            case 15 -> 23;
            case 16 -> 25;
            case 17 -> 46;
            case 18 -> 5;
            case 19 -> 4;
            case 20 -> 7;
            case 21 -> 62;
            case 22 -> 35;
            case 23 -> 48;
            case 24 -> 28;
            case 25 -> 20;
            case 26 -> 57;
            case 27 -> 43;
            case 28 -> 32;
            case 29 -> 51;
            case 30 -> 11;
            case 31 -> 54;
            case 32 -> 15;
            case 33 -> 55;
            case 34 -> 63;
            case 35 -> 61;
            case 36 -> 22;
            case 37 -> 26;
            case 38 -> 56;
            case 39 -> 50;
            case 40 -> 24;
            case 41 -> 59;
            case 42 -> 34;
            case 43 -> 40;
            case 44 -> 39;
            case 45 -> 37;
            case 46 -> 12;
            case 47 -> 44;
            case 48 -> 2;
            case 49 -> 13;
            case 50 -> 42;
            case 51 -> 16;
            case 52 -> 36;
            case 53 -> 1;
            case 54 -> 0;
            case 55 -> 58;
            case 56 -> 17;
            case 57 -> 45;
            case 58 -> 38;
            case 59 -> 47;
            case 60 -> 21;
            case 61 -> 14;
            case 62 -> 18;
            default -> 19;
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
        EventCancellableImpl12.e[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "?h,qB\t#r.-X\u001d3qe<\\\u00155t?qY\u0011 ve:F\u0019>n8qW\u001d=\u007fe-U\u00124\u007f9q\u041a";
        objectArray[1] = Integer.TYPE;
        EventCancellableImpl12.e[1] = "java/lang/Integer";
        objectArray[2] = "J`I/8AJ`^s4NP+^m4[WZ\u00051e\u0018";
        objectArray[3] = "A;\u0012M^eA;\u0005\u0011Rj[p\u0005\u000fR\u007f\\\u0001UP\u0001";
        objectArray[4] = "[\u000e\u00058<\u0007Y\u0010L[7\u001cF\u0015\u001a%.ZR/\u0016w5\u0003";
        objectArray[5] = "o$RX0\u0000q,H\u0017R\u001cv1";
        objectArray[6] = ";f\u0013\u0004\u001c2'|\u0011X\u0006&7\u007fZI\u000151:\u0011\\\u000b) :\u0007^\u000f 1:'^\u000f 1";
        objectArray[7] = "c,;'M\u0012h#*h,\u001cc(.2";
        objectArray[8] = "\"AA \u0011Z{SQ?|Du_N)\u0010v%\u001a\u0012rL!\"QB)\u0010N#O\u0012r|";
        objectArray[9] = "\u000e7h/<N\u0013/rE\u0451/P9y#jR\u00041r.";
        objectArray[10] = "3VuXr\u0012.No2\u0201slKd\\r\b5YtC";
        objectArray[11] = "l?dN%Y/a?N\u0015m\u0017\u0003R4)R:\">Xj\fa\"";
        objectArray[12] = "tX\b3\u0014#i@\u0012Y\u01c3B(B\u0018$\u001c3i\u001c\u00198";
        objectArray[13] = "HO\u0002}:BUW\u0018\u0017\u0187#]\\\u0013z4\u001d@L\u0013";
        Object[] objectArray2 = objectArray;
        objectArray[14] = "\"Cr\u0017\u0018m?[h}\u052b\f7Pc\u0010\u00162*@c";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventCancellableImpl12.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventCancellableImpl12.b[n] = clazz = Class.forName(e[n]);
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
        Field field = EventCancellableImpl12.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventCancellableImpl12.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventCancellableImpl12.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventCancellableImpl12.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventCancellableImpl12.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventCancellableImpl12.e(clazz3, string2, clazz2)) != null) {
                    EventCancellableImpl12.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventCancellableImpl12.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventCancellableImpl12.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventCancellableImpl12.j(555107275389584L, 0L);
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
        Method method = EventCancellableImpl12.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventCancellableImpl12.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventCancellableImpl12.i(l, l2);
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
                clazz3 = EventCancellableImpl12.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventCancellableImpl12.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventCancellableImpl12.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventCancellableImpl12.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventCancellableImpl12.j(555107275389584L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventCancellableImpl12.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventCancellableImpl12.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventCancellableImpl12.j(555107275389584L, 0L);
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
            if (c == '\u00c1' || c == 'l' || c == '\u00f1' || c == '\u00a2') {
                field = EventCancellableImpl12.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c1' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'l' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventCancellableImpl12.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'f' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventCancellableImpl12.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/events/game/render/EventCancellableImpl12" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventCancellableImpl12.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

