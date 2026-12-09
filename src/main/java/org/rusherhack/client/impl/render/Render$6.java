/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.awt.image.BufferedImage;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.FontRendererImpl;
import org.rusherhack.local.LocalAccess;

public final class Render$6
/* [decompilation] original superclass was java.lang.Record */ {
    private final double field215;
    private final double o;
    private final int field340;
    private final int string37;
    private final double field193;
    private final BufferedImage field297;
    private static final long a = RusherhackImpl47.a(4918535742018342952L, -6983381892955798817L, MethodHandles.lookup().lookupClass()).a(207215256557795L);
    private static final Object[] b = new Object[16];
    private static final String[] c = new String[16];

    private boolean string119() {
        int n;
        block16: {
            block15: {
                Render$6 c_258B41;
                String[] stringArray;
                block14: {
                    long l = a ^ 0x1FF76AF167D7L;
                    stringArray = FontRendererImpl.field485();
                    try {
                        try {
                            c_258B41 = this;
                            if (stringArray == null) break block14;
                            if (c_258B41.field297 == null) break block15;
                        }
                        catch (class_151 class_1512) {
                            throw Render$6.a(class_1512);
                        }
                        c_258B41 = this;
                    }
                    catch (class_151 class_1513) {
                        throw Render$6.a(class_1513);
                    }
                }
                try {
                    try {
                        try {
                            try {
                                n = c_258B41.field340;
                                if (stringArray == null) break block16;
                                if (n > 0) {
                                }
                                break block15;
                            }
                            catch (class_151 class_1514) {
                                throw Render$6.a(class_1514);
                            }
                            n = this.string37;
                            if (stringArray == null) break block16;
                        }
                        catch (class_151 class_1515) {
                            throw Render$6.a(class_1515);
                        }
                        if (n > 0) {
                        }
                        break block15;
                    }
                    catch (class_151 class_1516) {
                        throw Render$6.a(class_1516);
                    }
                    return (5 >> 2) != 0;
                }
                catch (class_151 class_1517) {
                    throw Render$6.a(class_1517);
                }
            }
            n = 0;
        }
        return n != 0;
    }

    public double field505() {
        long l = a ^ 0xCD15F10E970L;
        return this.field193;
    }

    public BufferedImage invoke124() {
        long l = a ^ 0x55A8462D65D0L;
        return this.field297;
    }

    public int field419() {
        long l = a ^ 0x22000F91149CL;
        return this.string37;
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{Render$6.class, "\u037a;\u01a7;o;\u01f7;\u01d9;\u027e", "\u037a", "\u01a7", "o", "\u01f7", "\u01d9", "\u027e"}, this);
    }

    public double field436() {
        long l = a ^ 0x350137117DF3L;
        return this.o;
    }

    public double C() {
        long l = a ^ 0x1504FDC45027L;
        return this.field215;
    }

    public int H() {
        long l = a ^ 0x2BC591441471L;
        return this.field340;
    }

    @Override
    public final boolean equals(Object object) {
        Render$6 c_258B41 = object2;
        Object object2 = object;
        object = c_258B41;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{Render$6.class, "\u037a;\u01a7;o;\u01f7;\u01d9;\u027e", "\u037a", "\u01a7", "o", "\u01f7", "\u01d9", "\u027e"}, object, object2);
    }

    private Render$6(int n, int n2, double d, double d2, double d3, BufferedImage object) {
        Render$6 c_258B41 = object2;
        Object object2 = object;
        Object object3 = object = c_258B41;
        Object object4 = object;
        Object object5 = object;
        ((Render$6)object5).field340 = n;
        ((Render$6)object5).string37 = n2;
        ((Render$6)object4).o = d;
        ((Render$6)object4).field215 = d2;
        ((Render$6)object3).field193 = d3;
        ((Render$6)object3).field297 = object2;
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{Render$6.class, "\u037a;\u01a7;o;\u01f7;\u01d9;\u027e", "\u037a", "\u01a7", "o", "\u01f7", "\u01d9", "\u027e"}, this);
    }

    static {
        Render$6.a();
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
            case 0 -> 35;
            case 1 -> 32;
            case 2 -> 3;
            case 3 -> 18;
            case 4 -> 15;
            case 5 -> 34;
            case 6 -> 9;
            case 7 -> 19;
            case 8 -> 24;
            case 9 -> 54;
            case 10 -> 43;
            case 11 -> 48;
            case 12 -> 17;
            case 13 -> 30;
            case 14 -> 45;
            case 15 -> 31;
            case 16 -> 46;
            case 17 -> 23;
            case 18 -> 5;
            case 19 -> 4;
            case 20 -> 60;
            case 21 -> 14;
            case 22 -> 61;
            case 23 -> 51;
            case 24 -> 10;
            case 25 -> 2;
            case 26 -> 44;
            case 27 -> 62;
            case 28 -> 7;
            case 29 -> 33;
            case 30 -> 6;
            case 31 -> 11;
            case 32 -> 29;
            case 33 -> 0;
            case 34 -> 52;
            case 35 -> 39;
            case 36 -> 37;
            case 37 -> 38;
            case 38 -> 20;
            case 39 -> 27;
            case 40 -> 16;
            case 41 -> 50;
            case 42 -> 12;
            case 43 -> 40;
            case 44 -> 1;
            case 45 -> 55;
            case 46 -> 49;
            case 47 -> 26;
            case 48 -> 58;
            case 49 -> 25;
            case 50 -> 47;
            case 51 -> 36;
            case 52 -> 41;
            case 53 -> 56;
            case 54 -> 53;
            case 55 -> 21;
            case 56 -> 42;
            case 57 -> 8;
            case 58 -> 28;
            case 59 -> 57;
            case 60 -> 22;
            case 61 -> 59;
            case 62 -> 13;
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
        Render$6.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = ">[{z\u0002V\"Ay&\u0018B2B27\u001cJ4Ghz\u0019N!E2&\u0015M5Lnz\u0462";
        objectArray[1] = Double.TYPE;
        Render$6.c[1] = "java/lang/Double";
        objectArray[2] = Integer.TYPE;
        Render$6.c[2] = "java/lang/Integer";
        objectArray[3] = "Pkn`C\u0015M~6h\u0000\u0015]o6C\u0018\u0012\\ojd\t=Wk\u007fd";
        objectArray[4] = "\u0000WN\u0003\\a\u0000WY_Pn\u001a\u001cYAP{\u001dm\u000b\u0018\u0000";
        objectArray[5] = "8Gr\u0019=g$]pE's4^;T#{2[a\u0019&\u007f'Y;E*|3Pg\u0019\u0255";
        objectArray[6] = "S!6\u000e3w&\u0001=\u0001\"8[\u0019.\u0006+q3";
        objectArray[7] = "\u001bKV%\u0013!\u0010DGjr/\u001bOC0";
        objectArray[8] = "d\n\u001f;RGr\u0016U^\u03428;\u001cA&JF9ZS ";
        objectArray[9] = "Q+xc\u000bPG72\u0006\u0000/\r53}\u001bS\u0006'&\u007fi\u0015E=2t\u0015\u001eW(0\u0006";
        objectArray[10] = ";[16dI0Fyk\\\u0446\u0000\u0004<?8\\bT$`d#";
        objectArray[11] = "\u0000\u0017,?!'\u0016\u000bfZ\u0192X\u0016\u001ec:=c\u001a\u0005$";
        objectArray[12] = "\u0006\u0002q\u001aoF\u0010\u001e;\u007f\u01f29\u0010\u000b>\u001fs\u0002\u001c\u0010y";
        objectArray[13] = "q@l%J>g\\&@\u0187A.V28R?,\u0010 >";
        objectArray[14] = "W\fYc\u0017JA\u0010\u0013\u0006\u00125A\u0005\u0016f\u000b\u000eM\u001eQ";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\u0011QK\u0006[=\u0007M\u0001c\u024fBMY\u0016\u0013\u00063H^\u0006\u001b";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Render$6.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Render$6.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Render$6.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Render$6.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Render$6.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Render$6.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Render$6.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Render$6.a(clazz3, string2, clazz2)) != null) {
                    Render$6.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Render$6.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Render$6.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Render$6.b(502500872222332L, 0L);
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
        Method method = Render$6.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Render$6.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Render$6.a(l, l2);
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
                clazz3 = Render$6.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Render$6.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Render$6.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Render$6.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Render$6.b(502500872222332L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Render$6.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Render$6.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Render$6.b(502500872222332L, 0L);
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
            if (c == '\u00d8' || c == 'n' || c == '\u00a2' || c == '\u00f4') {
                field = Render$6.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d8' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'n' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Render$6.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Render$6.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/Render$6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Render$6.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

