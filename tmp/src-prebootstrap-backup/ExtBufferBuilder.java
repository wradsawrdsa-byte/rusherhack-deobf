/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.duck;

import com.mojang.blaze3d.vertex.VertexFormatElement;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_4588;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public interface ExtBufferBuilder
extends class_4588 {
    public static final VertexFormatElement OUTLINE_COLOR_VERTEX_ATTRIBUTE_ELEMENT = null;
    public static final VertexFormatElement RADIUS_VERTEX_ATTRIBUTE_ELEMENT = null;
    public static final VertexFormatElement DIMENSIONS_VERTEX_ATTRIBUTE_ELEMENT = null;
    public static final VertexFormatElement LOCAL_COORD_VERTEX_ATTRIBUTE_ELEMENT = null;
    public static final Object[] a = null;
    public static final String[] b = null;

    public class_4588 rusherhack$setLocalCoord(float var1, float var2);

    // [decompilation] static initialiser removed: illegal in interfaces

    public class_4588 rusherhack$setRadius(float var1);

    public class_4588 rusherhack$setDimensions(float var1, float var2);

    public class_4588 rusherhack$setOutlineColor(int var1);

    private static int a(long l, long l2) {
        int n = 0;
        int n2 = 0;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (b[n3] != null) {
            return n3 = null;
        }
        Object object = a[n3];
        if (!(object instanceof String)) {
            return n3 = null;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 48;
            case 1 -> 54;
            case 2 -> 41;
            case 3 -> 24;
            case 4 -> 21;
            case 5 -> 62;
            case 6 -> 13;
            case 7 -> 5;
            case 8 -> 40;
            case 9 -> 58;
            case 10 -> 22;
            case 11 -> 6;
            case 12 -> 50;
            case 13 -> 31;
            case 14 -> 10;
            case 15 -> 11;
            case 16 -> 3;
            case 17 -> 49;
            case 18 -> 14;
            case 19 -> 39;
            case 20 -> 17;
            case 21 -> 26;
            case 22 -> 7;
            case 23 -> 60;
            case 24 -> 29;
            case 25 -> 30;
            case 26 -> 1;
            case 27 -> 4;
            case 28 -> 33;
            case 29 -> 46;
            case 30 -> 35;
            case 31 -> 42;
            case 32 -> 16;
            case 33 -> 56;
            case 34 -> 8;
            case 35 -> 32;
            case 36 -> 61;
            case 37 -> 0;
            case 38 -> 43;
            case 39 -> 2;
            case 40 -> 47;
            case 41 -> 44;
            case 42 -> 59;
            case 43 -> 9;
            case 44 -> 53;
            case 45 -> 51;
            case 46 -> 55;
            case 47 -> 18;
            case 48 -> 23;
            case 49 -> 19;
            case 50 -> 28;
            case 51 -> 27;
            case 52 -> 37;
            case 53 -> 25;
            case 54 -> 20;
            case 55 -> 52;
            case 56 -> 63;
            case 57 -> 57;
            case 58 -> 12;
            case 59 -> 45;
            case 60 -> 15;
            case 61 -> 38;
            case 62 -> 34;
            default -> 36;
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
        ExtBufferBuilder.b[n3] = new String(cArray);
        return n3 = null;
    }

    private static void a() {
        Object[] objectArray = a;
        a[0] = ")T#\np$ Z C3)&Z4A./dM+Vi.2\u0015\u0018Ao?/C\bKo&+O\u000bHx&/U:\u0000H8+\\+";
        objectArray[1] = "\u001aN\u000e0}\u0013\u0013@\ry>\u001e\u0015@\u0019{#\u0018WW\u0006ld\u0019\u0001\u000f5{b\b\u001cY%qb\u0011\u0018U&ru\u0011\u001cO\u0017:D\u0005\tD";
        objectArray[2] = "\u001a-\u0017bs\u0015\u0013#\u0014+0\u0018\u0015#\u0000)-\u001eW4\u001f>j\u001f\u0001l,)l\u000e\u001c:<#l\u0017\u00186? {\u0017\u001c,\u000e";
        objectArray[3] = Integer.TYPE;
        ExtBufferBuilder.b[3] = "java/lang/Integer";
        objectArray[4] = "\\hFY\\+WgW\u0016=%\\lSL";
        objectArray[5] = "!JH\u001cmV3\u001c\u0007mIj\u00047-,M'!JH\u001cmV3\u001c\u0007";
        objectArray[6] = "\u0014LXxqc\u0015\u001cK\u001c^W\"ly\u001caz\u0018ADl`*\u000b";
        objectArray[7] = "\u0003\u00026w1Z\u0002R%\u0013\r`#7\u0006\u0013!C\u000f\u000f*c \u0013\u001c";
        objectArray[8] = "g\bD#DPu^\u000bRdf@\u007f!RL\u0011;I\u0010#^Gt";
        Object[] objectArray2 = objectArray;
        objectArray[9] = "\u001c\u0004=-H\u0005\u001aH/}+EH\u001a$fWR_u\u007fpHSX\u000b.~\u0016P%O(~GB[\u001e& D?T\u001c8yJOUL+\u001dH\u000f\u001a\u0004.lZYUu\u007fpHSX\u000b.~\u0016P%L4e\u001b\\\u001fJxwK?";
    }

    private static Class b(long l, long l2) {
        Object object = null;
        Class<?> clazz = null;
        block2: {
            clazz = null;
            int n = ExtBufferBuilder.a(l, l2);
            object = a[n];
            try {
                if (!(object instanceof String)) break block2;
                ExtBufferBuilder.a[n] = clazz = Class.forName(b[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz = null;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field = null;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = ExtBufferBuilder.a(clazz, string, clazz2);
        if (field != null) {
            return field = null;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ExtBufferBuilder.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field = null;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ExtBufferBuilder.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            String string = b[n];
            int n2 = string.indexOf(8);
            Class clazz = ExtBufferBuilder.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ExtBufferBuilder.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field = null;
                if ((field = ExtBufferBuilder.a(clazz3, string2, clazz2)) != null) {
                    ExtBufferBuilder.a[n] = field;
                    return field = null;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ExtBufferBuilder.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ExtBufferBuilder.a[n] = field;
                        return field = null;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ExtBufferBuilder.b(297358186513759L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ExtBufferBuilder.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method = null;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ExtBufferBuilder.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method = null;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ExtBufferBuilder.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            Class<?>[] classArray = null;
            Class clazz = null;
            Class clazz2 = null;
            Class[] classArray2 = null;
            int n2 = 0;
            String string = null;
            Class clazz3 = null;
            block10: {
                String string2 = b[n];
                int n3 = string2.indexOf(8);
                clazz3 = ExtBufferBuilder.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ExtBufferBuilder.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ExtBufferBuilder.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ExtBufferBuilder.a[n] = classArray;
                        return classArray = null;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ExtBufferBuilder.b(297358186513759L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ExtBufferBuilder.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ExtBufferBuilder.a[n] = method;
                        return method = null;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ExtBufferBuilder.b(297358186513759L, 0L);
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

    private static MethodHandle a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'y' || c == '\u00e0' || c == 'f' || c == '\u00cd') {
                field = ExtBufferBuilder.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'y' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e0' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'f' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ExtBufferBuilder.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ef' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ExtBufferBuilder.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/mixin/duck/ExtBufferBuilder" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite = null;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ExtBufferBuilder.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

