/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix3x2fStack
 */
package org.rusherhack.client.api.events.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.events.render.EventRender;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.local.LocalAccess;

public final class EventRender2D
extends EventRender {
    private final RenderContext field367;
    private final class_332 field597;
    private static final long b = RusherhackImpl47.a(5442379611468459776L, 8845746779418788117L, MethodHandles.lookup().lookupClass()).a(217743459044061L);
    private static final Object[] g = new Object[9];
    private static final String[] i = new String[9];

    public RenderContext getRenderContext() {
        long l = b ^ 0x162969729EF0L;
        return this.field367;
    }

    public EventRender2D(class_332 class_3322, float f) {
        super(f);
        float f2 = f;
        EventRender2D eventRender2D = this;
        eventRender2D.field597 = class_3322;
        EventRender2D eventRender2D2 = eventRender2D;
        eventRender2D.field367 = new RenderContext(class_3322, f2);
    }

    public class_332 getGraphics() {
        long l = b ^ 0x7EA966E555B7L;
        return this.field367.graphics();
    }

    public Matrix3x2fStack getMatrixStack() {
        long l = b ^ 0x7C1723A13281L;
        return this.field597.method_51448();
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    static {
        EventRender2D.c();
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
            case 0 -> 51;
            case 1 -> 26;
            case 2 -> 44;
            case 3 -> 27;
            case 4 -> 57;
            case 5 -> 42;
            case 6 -> 18;
            case 7 -> 2;
            case 8 -> 33;
            case 9 -> 9;
            case 10 -> 17;
            case 11 -> 19;
            case 12 -> 6;
            case 13 -> 48;
            case 14 -> 40;
            case 15 -> 15;
            case 16 -> 34;
            case 17 -> 13;
            case 18 -> 25;
            case 19 -> 32;
            case 20 -> 30;
            case 21 -> 21;
            case 22 -> 47;
            case 23 -> 59;
            case 24 -> 63;
            case 25 -> 29;
            case 26 -> 37;
            case 27 -> 62;
            case 28 -> 41;
            case 29 -> 55;
            case 30 -> 35;
            case 31 -> 16;
            case 32 -> 53;
            case 33 -> 46;
            case 34 -> 8;
            case 35 -> 24;
            case 36 -> 4;
            case 37 -> 10;
            case 38 -> 22;
            case 39 -> 60;
            case 40 -> 5;
            case 41 -> 45;
            case 42 -> 38;
            case 43 -> 43;
            case 44 -> 11;
            case 45 -> 14;
            case 46 -> 39;
            case 47 -> 23;
            case 48 -> 36;
            case 49 -> 28;
            case 50 -> 50;
            case 51 -> 1;
            case 52 -> 52;
            case 53 -> 54;
            case 54 -> 20;
            case 55 -> 31;
            case 56 -> 61;
            case 57 -> 0;
            case 58 -> 12;
            case 59 -> 58;
            case 60 -> 3;
            case 61 -> 49;
            case 62 -> 56;
            default -> 7;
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
        EventRender2D.i[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = g;
        g[0] = "j$7\tJ\u0003v>5UP\u0017f=~DT\u001f`8$\tY\u0006lx5Q]\u0018q%~U]\u0018a3\"\t}\u0000`8$u]\u0018a3\"\u0015|";
        objectArray[1] = "\u0001_A\tO-\u001dECUU9\rF\bDQ1\u000bCR\t\\(\u0007\u0003TBS<\u000b_\buX6\nHTdR6\u001aH^S";
        objectArray[2] = "\u001e\u0003\t/\u0019?\u001e\u0003\u001es\u00150\u0004H\u001em\u0015%\u00039N2F";
        objectArray[3] = "5s>Zo97mw9d\"(h!G}d<R-\u0015f=";
        objectArray[4] = "\nM\u0011\u001f9]\u0001B\u0000PXS\nI\u0004\n";
        objectArray[5] = "jv\u00044\"\n,+Wl[\n>n\u0006578n+ZnkoiqVb>\u00142o\u00035[";
        objectArray[6] = "\u0003Us\u0018\u0007:PV~`\u039e\u0006W\u0006nQEv\u001c\u000e.X";
        objectArray[7] = "?uz\u001a\u001ait}:\u0013ev|p|K\u0004r}\u0019=O\u0007\u007f\u007f|{\u0012T'\u0006";
        Object[] objectArray2 = objectArray;
        objectArray[8] = "\u0003w9ge\u0003Pt4\u001f\u0566?W,8y!Z\u0011qk!";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventRender2D.i(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                EventRender2D.g[n] = clazz = Class.forName(i[n]);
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
        Field field = EventRender2D.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventRender2D.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventRender2D.i(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = EventRender2D.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventRender2D.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventRender2D.e(clazz3, string2, clazz2)) != null) {
                    EventRender2D.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventRender2D.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventRender2D.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventRender2D.j(329354718729282L, 0L);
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
        Method method = EventRender2D.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventRender2D.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventRender2D.i(l, l2);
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
                clazz3 = EventRender2D.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventRender2D.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventRender2D.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventRender2D.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventRender2D.j(329354718729282L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventRender2D.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventRender2D.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventRender2D.j(329354718729282L, 0L);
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
            if (c == '\u00cb' || c == '\u00c9' || c == '\u00d3' || c == '\u00e7') {
                field = EventRender2D.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cb' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c9' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventRender2D.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventRender2D.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/render/EventRender2D" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventRender2D.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

