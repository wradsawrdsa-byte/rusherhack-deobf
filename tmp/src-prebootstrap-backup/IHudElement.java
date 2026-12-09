/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.hud;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.IDraggable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.IToggleable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public interface IHudElement
extends IFeatureConfigurable,
IRenderable2D,
IToggleable,
ITickable,
IDraggable,
JsonSerializable {
    public static final long b = RusherhackImpl47.a(3847237042151190292L, -994267350626863931L, MethodHandles.lookup().lookupClass()).a(248840038792271L);
    public static final Object[] x = new Object[8];
    public static final String[] y = new String[8];

    default public boolean shouldDrawBackground() {
        return (3 & 5) != 0;
    }

    @Deprecated(forRemoval=true)
    default public void renderContent(RenderContext renderContext, int n, int n2) {
        long l = b ^ 0x53694FB82B06L;
        int n3 = n2;
        IHudElement iHudElement = this;
        IHudElement.g("q", (Object)iHudElement, (Object)renderContext, (double)n, (double)n3, (long)-26018982286532637L, (long)l);
    }

    default public void renderContent(RenderContext object, double d, double d2) {
        long l = b ^ 0x464F78E17334L;
        IHudElement iHudElement = object2;
        Object object2 = object;
        object = iHudElement;
        IHudElement.g("q", (Object)object, (Object)object2, (int)((int)d), (int)((int)d2), (long)-6372064956315516743L, (long)l);
    }

    // [decompilation] static initialiser removed: illegal in interfaces

    private static int e(long l, long l2) {
        int n = 0;
        int n2 = 0;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (y[n3] != null) {
            return n3 = null;
        }
        Object object = x[n3];
        if (!(object instanceof String)) {
            return n3 = null;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 56;
            case 1 -> 16;
            case 2 -> 41;
            case 3 -> 39;
            case 4 -> 26;
            case 5 -> 32;
            case 6 -> 51;
            case 7 -> 2;
            case 8 -> 34;
            case 9 -> 52;
            case 10 -> 59;
            case 11 -> 9;
            case 12 -> 21;
            case 13 -> 57;
            case 14 -> 7;
            case 15 -> 4;
            case 16 -> 17;
            case 17 -> 49;
            case 18 -> 12;
            case 19 -> 19;
            case 20 -> 33;
            case 21 -> 62;
            case 22 -> 27;
            case 23 -> 20;
            case 24 -> 42;
            case 25 -> 61;
            case 26 -> 24;
            case 27 -> 45;
            case 28 -> 53;
            case 29 -> 29;
            case 30 -> 40;
            case 31 -> 63;
            case 32 -> 0;
            case 33 -> 58;
            case 34 -> 54;
            case 35 -> 30;
            case 36 -> 46;
            case 37 -> 1;
            case 38 -> 48;
            case 39 -> 15;
            case 40 -> 35;
            case 41 -> 14;
            case 42 -> 50;
            case 43 -> 38;
            case 44 -> 10;
            case 45 -> 25;
            case 46 -> 18;
            case 47 -> 28;
            case 48 -> 22;
            case 49 -> 13;
            case 50 -> 44;
            case 51 -> 3;
            case 52 -> 36;
            case 53 -> 11;
            case 54 -> 6;
            case 55 -> 37;
            case 56 -> 55;
            case 57 -> 43;
            case 58 -> 23;
            case 59 -> 5;
            case 60 -> 60;
            case 61 -> 8;
            case 62 -> 47;
            default -> 31;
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
        IHudElement.y[n3] = new String(cArray);
        return n3 = null;
    }

    private static void b() {
        Object[] objectArray = x;
        x[0] = "s4\\?1\to.^c+\u001d\u007f-\u0015r/\u0015y(O?\"\fuh]t\"\bi4^?+\txhrY6\u0018Y*^|&\u0012h";
        objectArray[1] = "\u0001,^\u0012=_\u001d6\\N'K\r5\u0017_#C\u000b0M\u0012.Z\u0007pKY!N\u000b,\u0017n*D\n;K\u007f D\u001a;AH";
        objectArray[2] = Double.TYPE;
        IHudElement.y[2] = "java/lang/Double";
        objectArray[3] = Void.TYPE;
        IHudElement.y[3] = "java/lang/Void";
        objectArray[4] = Integer.TYPE;
        IHudElement.y[4] = "java/lang/Integer";
        objectArray[5] = "\u0011\u0000<f1\u001f\u001a\u000f-)P\u0011\u0011\u0004)s";
        objectArray[6] = "IM+/nv\bV(Bh~\u0012@z8Yt\u0012Pz$n\u0013M\u001c-<)+M\u001dv}\u0012*\u0015@h>ol\u001aQwB+r\u0018Sk?m}\tL\u0017xkx\fL(\"(rE,";
        Object[] objectArray2 = objectArray;
        objectArray[7] = "h[\u0015=7s)@\u0016P1{3VD*\u0000q3FD67\u0016l\n\u0013.p.l\u000bHoK,*\nMk,h;SSPqie^\u001275x<@)j2}-Z\u00160qwd:";
    }

    private static Class f(long l, long l2) {
        Object object = null;
        Class<?> clazz = null;
        block2: {
            clazz = null;
            int n = IHudElement.e(l, l2);
            object = x[n];
            try {
                if (!(object instanceof String)) break block2;
                IHudElement.x[n] = clazz = Class.forName(y[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz = null;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field = null;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = IHudElement.c(clazz, string, clazz2);
        if (field != null) {
            return field = null;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = IHudElement.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field = null;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = IHudElement.e(l, l2);
        Object object = x[n];
        if (object instanceof String) {
            String string = y[n];
            int n2 = string.indexOf(8);
            Class clazz = IHudElement.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IHudElement.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field = null;
                if ((field = IHudElement.c(clazz3, string2, clazz2)) != null) {
                    IHudElement.x[n] = field;
                    return field = null;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IHudElement.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IHudElement.x[n] = field;
                        return field = null;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IHudElement.f(409876998725136L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        block0: for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray2 = null;
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || (classArray2 = method.getParameterTypes()).length != n) continue;
            for (int i = 0; i < n; ++i) {
                if (classArray2[i] != classArray[i]) continue block0;
            }
            return method = null;
        }
        return null;
    }

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = IHudElement.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method = null;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = IHudElement.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method = null;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = IHudElement.e(l, l2);
        Object object = x[n];
        if (object instanceof String) {
            Class<?>[] classArray = null;
            Class clazz = null;
            Class clazz2 = null;
            Class[] classArray2 = null;
            int n2 = 0;
            String string = null;
            Class clazz3 = null;
            block10: {
                String string2 = y[n];
                int n3 = string2.indexOf(8);
                clazz3 = IHudElement.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IHudElement.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IHudElement.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        IHudElement.x[n] = classArray;
                        return classArray = null;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IHudElement.f(409876998725136L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IHudElement.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IHudElement.x[n] = method;
                        return method = null;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IHudElement.f(409876998725136L, 0L);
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
            if (c == 'Z' || c == 'W' || c == '\u00f3' || c == '\u00e4') {
                field = IHudElement.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Z' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'W' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = IHudElement.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'q' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = IHudElement.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite g(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/IHudElement" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite = null;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(IHudElement.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T g(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}

