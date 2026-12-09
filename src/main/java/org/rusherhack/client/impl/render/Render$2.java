/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import net.minecraft.class_11280;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Render$2
/* [decompilation] original superclass was java.lang.Record */ 
implements class_11280.class_11281 {
    private final float field607;
    private final float field37;
    private final float string109;
    private final float field419;
    private static final long a = RusherhackImpl47.a(-8216516691699824089L, -9147312001923766710L, MethodHandles.lookup().lookupClass()).a(126999471548185L);
    private static final Object[] b = new Object[11];
    private static final String[] c = new String[11];

    public float method28() {
        long l = a ^ 0x36904A76D373L;
        return this.field37;
    }

    public float string136() {
        long l = a ^ 0x6159954E00F3L;
        return this.field607;
    }

    public float field89() {
        long l = a ^ 0x23BF11FD6A6DL;
        return this.field419;
    }

    private Render$2(float f, float f2, float f3, float f4) {
        Render$2 c_01FDDB;
        float f5 = f4;
        Render$2 c_01FDDB2 = c_01FDDB = this;
        Render$2 c_01FDDB3 = c_01FDDB;
        c_01FDDB3.string109 = f;
        c_01FDDB3.field607 = f2;
        c_01FDDB2.field37 = f3;
        c_01FDDB2.field419 = f5;
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{Render$2.class, "\u0436;\u0546;\u00db;\u03f7", "\u0436", "\u0546", "\u00db", "\u03f7"}, this);
    }

    public float string109() {
        long l = a ^ 0x2A3507466E9EL;
        return this.string109;
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{Render$2.class, "\u0436;\u0546;\u00db;\u03f7", "\u0436", "\u0546", "\u00db", "\u03f7"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        Render$2 c_01FDDB = object2;
        Object object2 = object;
        object = c_01FDDB;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{Render$2.class, "\u0436;\u0546;\u00db;\u03f7", "\u0436", "\u0546", "\u00db", "\u03f7"}, object, object2);
    }

    @Override
    public void method_71104(ByteBuffer object) {
        long l = a ^ 0x5030BA18A991L;
        Render$2 c_01FDDB = object2;
        Object object2 = object;
        object = c_01FDDB;
        Object object3 = object;
        Object object4 = object;
        Std140Builder.intoBuffer((ByteBuffer)object2).putVec2(((Render$2)object3).string109, ((Render$2)object3).field607).putVec2(((Render$2)object4).field37, ((Render$2)object4).field419);
    }

    static {
        Render$2.a();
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
            case 0 -> 17;
            case 1 -> 1;
            case 2 -> 33;
            case 3 -> 62;
            case 4 -> 36;
            case 5 -> 12;
            case 6 -> 24;
            case 7 -> 57;
            case 8 -> 28;
            case 9 -> 58;
            case 10 -> 15;
            case 11 -> 46;
            case 12 -> 61;
            case 13 -> 38;
            case 14 -> 45;
            case 15 -> 7;
            case 16 -> 35;
            case 17 -> 30;
            case 18 -> 9;
            case 19 -> 63;
            case 20 -> 23;
            case 21 -> 41;
            case 22 -> 40;
            case 23 -> 11;
            case 24 -> 4;
            case 25 -> 18;
            case 26 -> 25;
            case 27 -> 20;
            case 28 -> 60;
            case 29 -> 53;
            case 30 -> 50;
            case 31 -> 55;
            case 32 -> 5;
            case 33 -> 59;
            case 34 -> 8;
            case 35 -> 3;
            case 36 -> 56;
            case 37 -> 6;
            case 38 -> 48;
            case 39 -> 44;
            case 40 -> 21;
            case 41 -> 32;
            case 42 -> 39;
            case 43 -> 34;
            case 44 -> 51;
            case 45 -> 27;
            case 46 -> 10;
            case 47 -> 43;
            case 48 -> 52;
            case 49 -> 26;
            case 50 -> 54;
            case 51 -> 31;
            case 52 -> 2;
            case 53 -> 49;
            case 54 -> 47;
            case 55 -> 37;
            case 56 -> 0;
            case 57 -> 29;
            case 58 -> 19;
            case 59 -> 14;
            case 60 -> 22;
            case 61 -> 42;
            case 62 -> 13;
            default -> 16;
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
        Render$2.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = " \u0010u\n\u0012'<\nwV\b3,\t<G\f;*\ff\n\t??\u000e<V\u0005<+\u0007`\n\u013f";
        objectArray[1] = Float.TYPE;
        Render$2.c[1] = "java/lang/Float";
        objectArray[2] = "\u0012\b!tU;\u001b\u0006\"=\u00166\u001d\u00066?\u000b0_\u00059<^1\u0003\u0014b\tL0@S|\u0018M=\u001d\u0003)(";
        objectArray[3] = "<9BHRc?7\u001ak\u0005y3\u001aAO\u001ah$";
        objectArray[4] = "ddR\u0002e>okCM\u00040d`G\u0017";
        objectArray[5] = "M`\u0013; 6[=[[\u03a2\u000e\u0010:\\c,cOd\u0003#";
        objectArray[6] = "5MS|.1aR\u0000:\\wqW0*75\f\u0012Sxd~aM\r'$\u000f5\u0016Q\u007f-bjH\u000e?\\6j\u0016U5bbuE\u0013G";
        objectArray[7] = "0)Np-$d6\u001d6_{o3\u0014\u0001\"tg\"\tKe's-\u0019z-pp!sr9'2=M&&ttO";
        objectArray[8] = "PajL\u001ekF<\",\u052dS\r;%\u0014\u0012>RezT";
        objectArray[9] = "z?hFmWlb &\u00c3o'e'\u001ea\u0002x;x^";
        Object[] objectArray2 = objectArray;
        objectArray[10] = ";\t\u0001\u0015\bj-TIu\u044bRfSNM\u0004?9\r\u0011\r";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Render$2.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Render$2.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Render$2.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Render$2.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Render$2.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Render$2.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Render$2.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Render$2.a(clazz3, string2, clazz2)) != null) {
                    Render$2.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Render$2.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Render$2.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Render$2.b(345088444349567L, 0L);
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
        Method method = Render$2.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Render$2.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Render$2.a(l, l2);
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
                clazz3 = Render$2.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Render$2.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Render$2.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Render$2.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Render$2.b(345088444349567L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Render$2.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Render$2.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Render$2.b(345088444349567L, 0L);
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
            if (c == '\u00e0' || c == '\u00f9' || c == '\u00c6' || c == 'f') {
                field = Render$2.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e0' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f9' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Render$2.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ec' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'I' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Render$2.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/Render$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Render$2.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

