/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix3x2fStack
 */
package org.rusherhack.client.api.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_151;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class RenderContext
/* [decompilation] original superclass was java.lang.Record */ {
    private final class_332 field483;
    private final float N;
    private static String field589;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public RenderContext(class_332 class_3322, float f) {
        RenderContext renderContext;
        float f2 = f;
        RenderContext renderContext2 = renderContext = this;
        renderContext2.field483 = class_3322;
        renderContext2.N = f2;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{RenderContext.class, "\u0468;N", "\u0468", "N"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        RenderContext renderContext = object2;
        Object object2 = object;
        object = renderContext;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{RenderContext.class, "\u0468;N", "\u0468", "N"}, object, object2);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{RenderContext.class, "\u0468;N", "\u0468", "N"}, this);
    }

    public static String $(String string) {
        long l = a ^ 0x2792A832A165L;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (3 & 5);
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ 5;
        int unused0 = (2 ^ 5) << 3 ^ (3 ^ 5);
        int n4 = n2;
        int n5 = (4 ^ 5) << 3 ^ 2;
        try {
            while (true) {
                try {
                    if (n4 < 0) break;
                    int n6 = n2--;
                    cArray[n6] = (char)(string2.charAt(n6) ^ n5);
                    if (n2 < 0) break;
                }
                catch (class_151 class_1512) {
                    throw RenderContext.a(class_1512);
                }
                int n7 = n2--;
                cArray[n7] = (char)(string2.charAt(n7) ^ n3);
                n4 = n2;
            }
        }
        catch (class_151 class_1513) {
            throw RenderContext.a(class_1513);
        }
        return new String(cArray);
    }

    public class_332 graphics() {
        long l = a ^ 0x707F4A8658EL;
        return this.field483;
    }

    public Matrix3x2fStack pose() {
        long l = a ^ 0x7D4DBFC8D259L;
        return this.field483.method_51448();
    }

    public float partialTicks() {
        long l = a ^ 0x7743775C9AE3L;
        return this.N;
    }

    public static void string11(String string) {
        field589 = string;
    }

    public static String invoke86() {
        return field589;
    }

    static {
        a = RusherhackImpl47.a(-7299019986370094473L, 9070113216471296195L, MethodHandles.lookup().lookupClass()).a(16071964239092L);
        long l = a ^ 0x5F17000D24E4L;
        b = new Object[18];
        c = new String[18];
        RenderContext.a();
        if (RenderContext.invoke86() == null) {
            RenderContext.string11("INkfib");
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 7;
            case 1 -> 29;
            case 2 -> 8;
            case 3 -> 25;
            case 4 -> 35;
            case 5 -> 41;
            case 6 -> 48;
            case 7 -> 23;
            case 8 -> 21;
            case 9 -> 11;
            case 10 -> 37;
            case 11 -> 36;
            case 12 -> 55;
            case 13 -> 18;
            case 14 -> 33;
            case 15 -> 3;
            case 16 -> 22;
            case 17 -> 13;
            case 18 -> 10;
            case 19 -> 20;
            case 20 -> 6;
            case 21 -> 5;
            case 22 -> 30;
            case 23 -> 42;
            case 24 -> 45;
            case 25 -> 58;
            case 26 -> 50;
            case 27 -> 63;
            case 28 -> 2;
            case 29 -> 31;
            case 30 -> 27;
            case 31 -> 47;
            case 32 -> 54;
            case 33 -> 39;
            case 34 -> 59;
            case 35 -> 28;
            case 36 -> 46;
            case 37 -> 4;
            case 38 -> 24;
            case 39 -> 52;
            case 40 -> 16;
            case 41 -> 43;
            case 42 -> 51;
            case 43 -> 57;
            case 44 -> 34;
            case 45 -> 60;
            case 46 -> 0;
            case 47 -> 26;
            case 48 -> 1;
            case 49 -> 17;
            case 50 -> 53;
            case 51 -> 49;
            case 52 -> 62;
            case 53 -> 15;
            case 54 -> 19;
            case 55 -> 14;
            case 56 -> 61;
            case 57 -> 44;
            case 58 -> 40;
            case 59 -> 38;
            case 60 -> 9;
            case 61 -> 32;
            case 62 -> 56;
            default -> 12;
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
        RenderContext.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "{\u0013++:-g\t)w 9w\nbf$1q\u000f8+)(}O>`&<q\u0013bW-6p\u0004>F'6`\u00044q";
        objectArray[1] = "NhHmZ\u0001Nh_1V\u000eT#_/V\u001bSR\u000fp\u0005";
        objectArray[2] = "W\u001ar`'\u0017U\u0004;\u0003,\fJ\u0001m}5J^;a/.\u0013";
        objectArray[3] = Float.TYPE;
        RenderContext.c[3] = "java/lang/Float";
        objectArray[4] = "\u0010{MhL5\u001bt\\'1-\bsUn";
        objectArray[5] = Void.TYPE;
        RenderContext.c[5] = "java/lang/Void";
        objectArray[6] = Integer.TYPE;
        RenderContext.c[6] = "java/lang/Integer";
        objectArray[7] = Character.TYPE;
        RenderContext.c[7] = "java/lang/Character";
        objectArray[8] = "*[Q\u0007'\u0001*[F[+\u000e0\u0010FE+\u001b7a\u0014\u001c{";
        objectArray[9] = "Z\u0001:wt\bQ\u000e+8\u0015\u0006Z\u0005/b";
        objectArray[10] = "DPLQ\u0010\u0006E[G(\u0174f\u001c\u0018CL\u000b\u0002NEDHu]YMTS\u001c\u0005AWA(";
        objectArray[11] = "n\u0016'\r.\u0004o\u001d,t\rd7P0\u0006*\u001b}\u0003p\u0005";
        objectArray[12] = "\u001d&\"\u000bN:O{%\u000f05F~1&L^\u001au\"\u0001M#\u0018g!\u001f0bYl\"\u0002OnEm-o";
        objectArray[13] = "\u0015\"`\u001e>\u000fG\u007fg\u001a@\u000fCuf\u0006 k\u0012q`\u0014=\u0016\u0010cc\n@";
        objectArray[14] = "}\u0003wCUN$C2W/A)O-ICsy\nq\u0012\u001f$}\\)TT@xI*@/";
        objectArray[15] = ".]\u001e%b\u0016/V\u0015\\\u041bvv\u0015\u00118y\u0012$H\u0016<\u0007";
        objectArray[16] = "5z\t[\u000544q\u0002\"\u0400To3UO\u001a>6s\u0010[";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "\u0016:^\u0001+,\u00171Ux'LH3\u0004B~+\u001c)S\u0004Nq\u0005\u007f\u0002H)%\u001f(Dx";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RenderContext.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                RenderContext.b[n] = clazz = Class.forName(c[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = RenderContext.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RenderContext.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RenderContext.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = RenderContext.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RenderContext.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RenderContext.a(clazz3, string2, clazz2)) != null) {
                    RenderContext.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RenderContext.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RenderContext.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RenderContext.b(680671514330646L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = RenderContext.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RenderContext.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RenderContext.a(l, l2);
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
                String string2 = c[n];
                int n3 = string2.indexOf(8);
                clazz3 = RenderContext.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RenderContext.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RenderContext.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RenderContext.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RenderContext.b(680671514330646L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RenderContext.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RenderContext.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RenderContext.b(680671514330646L, 0L);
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
            if (c == 'g' || c == '\u00cb' || c == '\u00fc' || c == 'i') {
                field = RenderContext.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'g' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cb' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RenderContext.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00db' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ee' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RenderContext.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/render/RenderContext" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RenderContext.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

