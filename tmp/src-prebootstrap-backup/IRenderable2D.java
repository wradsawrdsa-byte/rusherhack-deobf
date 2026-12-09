/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public interface IRenderable2D {
    public static final long d = RusherhackImpl47.a(-3276927191980628095L, 6378219752902307866L, MethodHandles.lookup().lookupClass()).a(142846210225724L);
    public static final Object[] A = new Object[13];
    public static final String[] C = new String[13];

    public void render(RenderContext var1, double var2, double var4);

    default public void render(RenderContext object) {
        long l = d ^ 0x50DEC040937FL;
        IRenderable2D iRenderable2D = object2;
        Object object2 = object;
        object = iRenderable2D;
        IRenderable2D.h("\u00ef", (Object)object, (Object)object2, (double)-1.0, (double)-1.0, (long)6912892203173269816L, (long)l);
    }

    default public IRenderer2D getRenderer() {
        long l = d ^ 0x6FA9C8557F1EL;
        return RusherHackAPI.getRenderer2D();
    }

    default public IFontRenderer getFontRenderer() {
        long l = d ^ 0x56616C536100L;
        return RusherHackAPI.fonts().getFontRenderer();
    }

    // [decompilation] static initialiser removed: illegal in interfaces

    private static int i(long l, long l2) {
        int n = 0;
        int n2 = 0;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (C[n3] != null) {
            return n3 = null;
        }
        Object object = A[n3];
        if (!(object instanceof String)) {
            return n3 = null;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 35;
            case 1 -> 9;
            case 2 -> 23;
            case 3 -> 57;
            case 4 -> 36;
            case 5 -> 28;
            case 6 -> 58;
            case 7 -> 56;
            case 8 -> 52;
            case 9 -> 32;
            case 10 -> 3;
            case 11 -> 48;
            case 12 -> 21;
            case 13 -> 61;
            case 14 -> 40;
            case 15 -> 50;
            case 16 -> 0;
            case 17 -> 43;
            case 18 -> 19;
            case 19 -> 37;
            case 20 -> 31;
            case 21 -> 45;
            case 22 -> 63;
            case 23 -> 55;
            case 24 -> 44;
            case 25 -> 30;
            case 26 -> 33;
            case 27 -> 26;
            case 28 -> 62;
            case 29 -> 11;
            case 30 -> 41;
            case 31 -> 53;
            case 32 -> 27;
            case 33 -> 15;
            case 34 -> 60;
            case 35 -> 6;
            case 36 -> 13;
            case 37 -> 7;
            case 38 -> 20;
            case 39 -> 18;
            case 40 -> 38;
            case 41 -> 49;
            case 42 -> 2;
            case 43 -> 16;
            case 44 -> 29;
            case 45 -> 59;
            case 46 -> 46;
            case 47 -> 54;
            case 48 -> 17;
            case 49 -> 8;
            case 50 -> 39;
            case 51 -> 24;
            case 52 -> 51;
            case 53 -> 34;
            case 54 -> 1;
            case 55 -> 25;
            case 56 -> 5;
            case 57 -> 47;
            case 58 -> 14;
            case 59 -> 10;
            case 60 -> 4;
            case 61 -> 12;
            case 62 -> 42;
            default -> 22;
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
        IRenderable2D.C[n3] = new String(cArray);
        return n3 = null;
    }

    private static void d() {
        Object[] objectArray = A;
        A[0] = "\u0007\b*C3\u001c\u001b\u0012(\u001f)\b\u000b\u0011c\u000e-\u0000\r\u00149C \u0019\u0001T>\u00142\u001d\r\u0017c+.\u0007\u001c\t";
        objectArray[1] = "&iM ^t:sO|D`*p\u0004m@h,u^ Mq 5XkBe,i\u0004hCo=5cHCo=IO`Hd;~X";
        objectArray[2] = "\nJk\nJc\u0016PiVPw\u0006S\"GT\u007f\u0000Vx\nYf\f\u0016^QK~\u0000JDE[}$hE";
        objectArray[3] = ".c\u0006\u0003cb2y\u0004_yv\"zON}~$\u007f\u0015\u0003pg(?\u0013H\u007fs$cOdCr/u\u0004_tesU";
        objectArray[4] = "[u\u0015\u0001n9Go\u0017]t-Wl\\Lp%Qi\u0006\u0001}<])\u0000Jr(Qu\\fN)Zc\u0017]}.Xb@k";
        objectArray[5] = "q/ 0f\rm5\"l|\u0019}6i}x\u0011{330u\bws5{z\u001c{/iLq\u0016z85]{\u0016j8?j";
        objectArray[6] = Double.TYPE;
        IRenderable2D.C[6] = "java/lang/Double";
        objectArray[7] = Void.TYPE;
        IRenderable2D.C[7] = "java/lang/Void";
        objectArray[8] = "7+%,\r\u0004<$4cl\n7/09";
        objectArray[9] = "`m\r\u001a6x9fPx)(&S\r\u001e:\u001f7{\u0006\u0015<( \u001dSB;$`z\r\u0004 5Z";
        objectArray[10] = "N\u0006\u0019T\u0010lL\u000b\u0017\n-3\u001a\u0015=\u0007K0\u001a\u0013\n\u0010\u0017\u0010wS\u000e\nLd\u0005\u0013\u001e\tT\\";
        objectArray[11] = "Vn=\u0001h1\bl+\u000f\u00075\u00006-\u001d}OV+&J<+\ta;\u0012\u0007s]1x\u001e?4\u0002>$p;\u007f\fi/H| \u00035AM=+\\5*\u00176&\u001fP";
        Object[] objectArray2 = objectArray;
        objectArray[12] = "I\u007f\u001f5\u001e\u000eKr\u0011k#P\u0017v\u001dp#\u0004\u0000w\u0003{\u001e]\u000b*a";
    }

    private static Class j(long l, long l2) {
        Object object = null;
        Class<?> clazz = null;
        block2: {
            clazz = null;
            int n = IRenderable2D.i(l, l2);
            object = A[n];
            try {
                if (!(object instanceof String)) break block2;
                IRenderable2D.A[n] = clazz = Class.forName(C[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz = null;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field = null;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = IRenderable2D.e(clazz, string, clazz2);
        if (field != null) {
            return field = null;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = IRenderable2D.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field = null;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = IRenderable2D.i(l, l2);
        Object object = A[n];
        if (object instanceof String) {
            String string = C[n];
            int n2 = string.indexOf(8);
            Class clazz = IRenderable2D.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IRenderable2D.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field = null;
                if ((field = IRenderable2D.e(clazz3, string2, clazz2)) != null) {
                    IRenderable2D.A[n] = field;
                    return field = null;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IRenderable2D.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IRenderable2D.A[n] = field;
                        return field = null;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IRenderable2D.j(590129607601826L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = IRenderable2D.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method = null;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = IRenderable2D.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method = null;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = IRenderable2D.i(l, l2);
        Object object = A[n];
        if (object instanceof String) {
            Class<?>[] classArray = null;
            Class clazz = null;
            Class clazz2 = null;
            Class[] classArray2 = null;
            int n2 = 0;
            String string = null;
            Class clazz3 = null;
            block10: {
                String string2 = C[n];
                int n3 = string2.indexOf(8);
                clazz3 = IRenderable2D.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IRenderable2D.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IRenderable2D.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        IRenderable2D.A[n] = classArray;
                        return classArray = null;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IRenderable2D.j(590129607601826L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IRenderable2D.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IRenderable2D.A[n] = method;
                        return method = null;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IRenderable2D.j(590129607601826L, 0L);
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
            if (c == '\u00db' || c == '\u00d3' || c == 'M' || c == 'U') {
                field = IRenderable2D.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00db' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'M' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = IRenderable2D.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ef' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 's' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = IRenderable2D.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite h(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/render/IRenderable2D" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite = null;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(IRenderable2D.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

