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
import net.minecraft.class_437;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class EventRenderScreen
extends EventCancellable {
    private final class_437 field396;
    private int field393;
    private final class_332 field409;
    private int field236;
    private final float field290;
    private static final long a = RusherhackImpl47.a(-1000017465437905997L, 1479918333338155654L, MethodHandles.lookup().lookupClass()).a(35960203558163L);
    private static final Object[] b = new Object[15];
    private static final String[] e = new String[15];

    public int getMouseX() {
        long l = a ^ 0x3E1B7491B7F6L;
        return this.field393;
    }

    public class_437 getScreen() {
        long l = a ^ 0x3222B66556D3L;
        return this.field396;
    }

    public int getMouseY() {
        long l = a ^ 0x4568890792C6L;
        return this.field236;
    }

    @Override
    public Stage getPreferredStage() {
        long l = a ^ 0x378EFA907C95L;
        return Stage.POST;
    }

    public void setMouseX(int n) {
        long l = a ^ 0x203FAF50F517L;
        int n2 = n;
        EventRenderScreen eventRenderScreen = this;
        eventRenderScreen.field393 = n2;
    }

    public class_332 getGraphics() {
        long l = a ^ 0x7191056E56E8L;
        return this.field409;
    }

    public Matrix3x2fStack getMatrixStack() {
        long l = a ^ 0x78210F2E1652L;
        return this.field409.method_51448();
    }

    public void setMouseY(int n) {
        long l = a ^ 0x1AA406022049L;
        int n2 = n;
        EventRenderScreen eventRenderScreen = this;
        eventRenderScreen.field236 = n2;
    }

    public EventRenderScreen(class_437 class_4372, class_332 class_3322, int n, int n2, float f) {
        EventRenderScreen eventRenderScreen;
        long l = a ^ 0x43F1BD8180A3L;
        float f2 = f;
        EventRenderScreen eventRenderScreen2 = eventRenderScreen = this;
        EventRenderScreen eventRenderScreen3 = eventRenderScreen;
        eventRenderScreen.field396 = class_4372;
        eventRenderScreen3.field409 = class_3322;
        eventRenderScreen3.field393 = n;
        eventRenderScreen2.field236 = n2;
        eventRenderScreen2.field290 = f2;
    }

    public float getPartialTick() {
        long l = a ^ 0x379CB12220D1L;
        return this.field290;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    static {
        EventRenderScreen.c();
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
            case 0 -> 51;
            case 1 -> 52;
            case 2 -> 62;
            case 3 -> 36;
            case 4 -> 53;
            case 5 -> 50;
            case 6 -> 17;
            case 7 -> 55;
            case 8 -> 54;
            case 9 -> 61;
            case 10 -> 32;
            case 11 -> 10;
            case 12 -> 56;
            case 13 -> 49;
            case 14 -> 34;
            case 15 -> 13;
            case 16 -> 16;
            case 17 -> 20;
            case 18 -> 33;
            case 19 -> 35;
            case 20 -> 59;
            case 21 -> 27;
            case 22 -> 24;
            case 23 -> 25;
            case 24 -> 26;
            case 25 -> 4;
            case 26 -> 28;
            case 27 -> 1;
            case 28 -> 45;
            case 29 -> 2;
            case 30 -> 15;
            case 31 -> 21;
            case 32 -> 11;
            case 33 -> 7;
            case 34 -> 31;
            case 35 -> 58;
            case 36 -> 40;
            case 37 -> 37;
            case 38 -> 60;
            case 39 -> 42;
            case 40 -> 6;
            case 41 -> 47;
            case 42 -> 23;
            case 43 -> 29;
            case 44 -> 48;
            case 45 -> 46;
            case 46 -> 0;
            case 47 -> 14;
            case 48 -> 3;
            case 49 -> 44;
            case 50 -> 19;
            case 51 -> 8;
            case 52 -> 41;
            case 53 -> 38;
            case 54 -> 5;
            case 55 -> 18;
            case 56 -> 12;
            case 57 -> 43;
            case 58 -> 57;
            case 59 -> 22;
            case 60 -> 9;
            case 61 -> 30;
            case 62 -> 39;
            default -> 63;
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
        EventRenderScreen.e[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "G=O\u0005Pg['MYJsK$\u0006HN{M!\\\u0005CbAaM]G|\\<\u0006YG|L*Z\u0005gdM!\\yG|L*ZxA`M*F";
        objectArray[1] = Integer.TYPE;
        EventRenderScreen.e[1] = "java/lang/Integer";
        objectArray[2] = "V\u0007Q(<aV\u0007Ft0nLLFj0{K=\u00165c";
        objectArray[3] = "O[P\u0000^AME\u0019cUZR@O\u001dL\u001cFzCOWE";
        objectArray[4] = Float.TYPE;
        EventRenderScreen.e[4] = "java/lang/Float";
        objectArray[5] = ":Wo3CS:WxoO\\ \u001cxqOI'm/.\u0019";
        objectArray[6] = "\u0018J\"p\u001dU\u0004P ,\u0007A\u0014Sk=\u0000R\u0012\u0016 (\nN\u0003\u00166*\u000eG\u0012\u0016\u0016*\u000eG\u0012";
        objectArray[7] = "V\rT*~\u0010]\u0002Ee\u001f\u001eV\tA?";
        objectArray[8] = "+N=\u0010\u000b\u000bqMzt\u020an,I}\u0017O\u0007wN|\u0016";
        objectArray[9] = "-\u0018SB\u0005#rLD\u001et8y\tKB\u0018\n)L\u0017\u0019D].\u0018@Z\u0014=o\u000bDJt";
        objectArray[10] = "\u0016Qy\b2\u000fLR>l\u0399j\u0011E?\u0001-[T]yQ";
        objectArray[11] = "D\u000bQ\u0015?\u001e\u001e\b\u0016q\u0252{A\f\u0003A;A@\u001f\u0007K";
        objectArray[12] = "\\~iEbi\u0006}.!\u03c4\fYy;\u0011f6Xj?\u001b";
        objectArray[13] = "V(>by\u000f\u0015.55\u001f,-\u001a\u0013X#\u001d\u001b{)#`\u001b\u0010,";
        Object[] objectArray2 = objectArray;
        objectArray[14] = "u[\u0018j~\u001c/X_\u000e\u03e4ypZXit\u0007/\u000eO5";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventRenderScreen.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventRenderScreen.b[n] = clazz = Class.forName(e[n]);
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
        Field field = EventRenderScreen.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventRenderScreen.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventRenderScreen.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventRenderScreen.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventRenderScreen.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventRenderScreen.e(clazz3, string2, clazz2)) != null) {
                    EventRenderScreen.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventRenderScreen.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventRenderScreen.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventRenderScreen.j(547760087837829L, 0L);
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
        Method method = EventRenderScreen.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventRenderScreen.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventRenderScreen.i(l, l2);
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
                clazz3 = EventRenderScreen.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventRenderScreen.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventRenderScreen.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventRenderScreen.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventRenderScreen.j(547760087837829L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventRenderScreen.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventRenderScreen.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventRenderScreen.j(547760087837829L, 0L);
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
            if (c == 'C' || c == '\u00a4' || c == 'r' || c == '\u00e7') {
                field = EventRenderScreen.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'C' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a4' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'r' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventRenderScreen.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'N' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'B' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventRenderScreen.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/render/EventRenderScreen" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventRenderScreen.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

