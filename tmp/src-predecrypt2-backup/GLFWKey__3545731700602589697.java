/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.bind.key;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_11908;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.local.LocalAccess;

public abstract class GLFWKey
implements IKey {
    private final int field304;
    private final int field628;
    private static String[] string33;
    private static final long a;
    private static final Object[] f;
    private static final String[] g;

    public int getScanCode() {
        long l = a ^ 0x344D2BC63E17L;
        return this.field304;
    }

    public GLFWKey(int n, int n2) {
        GLFWKey gLFWKey;
        int n3 = n2;
        GLFWKey gLFWKey2 = gLFWKey = this;
        gLFWKey2.field628 = n;
        gLFWKey2.field304 = n3;
    }

    public int getKeyCode() {
        long l = a ^ 0x6D3D979607BAL;
        return this.field628;
    }

    public GLFWKey(int n) {
        int n2 = n;
        GLFWKey gLFWKey = this;
        gLFWKey(-1, n2);
    }

    public class_11908 toKeyEvent() {
        long l = a ^ 0x421D4F608679L;
        GLFWKey gLFWKey = this;
        return new class_11908(gLFWKey.field628, gLFWKey.field304, -1);
    }

    public static void K(String[] stringArray) {
        string33 = stringArray;
    }

    public static String[] Z() {
        return string33;
    }

    static {
        a = RusherhackImpl47.a(-7942921932253628602L, 528080079084923311L, MethodHandles.lookup().lookupClass()).a(118491515830051L);
        long l = a ^ 0x2D899DFD6F15L;
        f = new Object[10];
        g = new String[10];
        GLFWKey.b();
        if (GLFWKey.Z() != null) {
            GLFWKey.b("L", (Object)new String[1], (long)25038343164836269L, (long)l);
        }
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 10;
            case 1 -> 60;
            case 2 -> 40;
            case 3 -> 25;
            case 4 -> 34;
            case 5 -> 19;
            case 6 -> 42;
            case 7 -> 4;
            case 8 -> 12;
            case 9 -> 23;
            case 10 -> 52;
            case 11 -> 44;
            case 12 -> 37;
            case 13 -> 49;
            case 14 -> 55;
            case 15 -> 21;
            case 16 -> 9;
            case 17 -> 20;
            case 18 -> 56;
            case 19 -> 57;
            case 20 -> 59;
            case 21 -> 18;
            case 22 -> 41;
            case 23 -> 54;
            case 24 -> 24;
            case 25 -> 31;
            case 26 -> 27;
            case 27 -> 7;
            case 28 -> 53;
            case 29 -> 2;
            case 30 -> 28;
            case 31 -> 38;
            case 32 -> 16;
            case 33 -> 48;
            case 34 -> 17;
            case 35 -> 22;
            case 36 -> 43;
            case 37 -> 47;
            case 38 -> 5;
            case 39 -> 50;
            case 40 -> 62;
            case 41 -> 6;
            case 42 -> 13;
            case 43 -> 30;
            case 44 -> 63;
            case 45 -> 0;
            case 46 -> 32;
            case 47 -> 14;
            case 48 -> 1;
            case 49 -> 8;
            case 50 -> 39;
            case 51 -> 45;
            case 52 -> 51;
            case 53 -> 15;
            case 54 -> 35;
            case 55 -> 33;
            case 56 -> 36;
            case 57 -> 46;
            case 58 -> 3;
            case 59 -> 26;
            case 60 -> 29;
            case 61 -> 11;
            case 62 -> 61;
            default -> 58;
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
        GLFWKey.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "C1x@(\u000e_+z\u001c2\u001aO(1\r6\u0012I-k@;\u000bEm}\u00074\u001f\u0002(z\u0017t<`\u0005H%?\u0002";
        objectArray[1] = Integer.TYPE;
        GLFWKey.g[1] = "java/lang/Integer";
        objectArray[2] = "\u001f@\u001a\u0010SFj`\u0011\u001fB\t\u0017x\u0002\u0018K@\u007f";
        objectArray[3] = Void.TYPE;
        GLFWKey.g[3] = "java/lang/Void";
        objectArray[4] = "5b\u0000FF\u000e@B\u000bIWA=Z\u0018N^\bU";
        objectArray[5] = "`\\<lD%kS-#%+`X)y";
        objectArray[6] = "\u0003dt?_\u0016\u000f<qQ-o_gl?S\u001f\u00015i4nU\u000f9\"h\u0005\u0017Y9oQ";
        objectArray[7] = "\u0006\u000f\u0001{:2\nW\u0004\u0015YKZ\f\u0019{6;\u0004^\u001cp\u000b";
        objectArray[8] = "gkUNP(k3P \u051aQ9lNK\f6o$VC";
        Object[] objectArray2 = objectArray;
        objectArray[9] = "Xl/z:=T4*\u0014\u028fD\u0006k4\u007ff#P#,w";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = GLFWKey.e(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                GLFWKey.f[n] = clazz = Class.forName(g[n]);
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
        Field field = GLFWKey.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = GLFWKey.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = GLFWKey.e(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = GLFWKey.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = GLFWKey.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = GLFWKey.c(clazz3, string2, clazz2)) != null) {
                    GLFWKey.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = GLFWKey.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        GLFWKey.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = GLFWKey.f(397119331107556L, 0L);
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
        Method method = GLFWKey.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = GLFWKey.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = GLFWKey.e(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = GLFWKey.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = GLFWKey.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = GLFWKey.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        GLFWKey.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = GLFWKey.f(397119331107556L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = GLFWKey.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        GLFWKey.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = GLFWKey.f(397119331107556L, 0L);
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
            if (c == 'Q' || c == '\u00c6' || c == '\u00e0' || c == '\u00c3') {
                field = GLFWKey.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Q' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c6' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = GLFWKey.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'M' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'L' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = GLFWKey.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/bind/key/GLFWKey" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(GLFWKey.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
}

