/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_151;
import net.minecraft.class_4588;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Render$21
/* [decompilation] original superclass was java.lang.Record */ 
implements class_4588 {
    private final int field60;
    private final class_4588 field72;
    private static String field574;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    @Override
    public class_4588 method_22914(float f, float f2, float f3) {
        float f4 = f3;
        Render$21 c_A57604 = this;
        return c_A57604;
    }

    @Override
    public class_4588 method_22912(float f, float f2, float f3) {
        Render$21 c_A57604;
        block5: {
            Render$21 c_A576042;
            block6: {
                long l = a ^ 0x2FF6A09C2800L;
                String string = Render$21.field582();
                float f4 = f3;
                c_A576042 = this;
                try {
                    try {
                        c_A57604 = c_A576042;
                        if (string == null) break block5;
                        if (c_A57604.field72 != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Render$21.a(class_1512);
                    }
                    c_A576042.field72.method_22912(f, f2, f4).method_39415(c_A576042.field60);
                }
                catch (class_151 class_1513) {
                    throw Render$21.a(class_1513);
                }
            }
            c_A57604 = c_A576042;
        }
        return c_A57604;
    }

    @Override
    public class_4588 method_60796(int n, int n2) {
        int n3 = n2;
        Render$21 c_A57604 = this;
        return c_A57604;
    }

    @Override
    public final boolean equals(Object object) {
        Render$21 c_A57604 = object2;
        Object object2 = object;
        object = c_A57604;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{Render$21.class, "\u0112;\u00fd", "\u0112", "\u00fd"}, object, object2);
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{Render$21.class, "\u0112;\u00fd", "\u0112", "\u00fd"}, this);
    }

    public int field110() {
        long l = a ^ 0x1090A95706DBL;
        return this.field60;
    }

    @Override
    public class_4588 method_22921(int n, int n2) {
        int n3 = n2;
        Render$21 c_A57604 = this;
        return c_A57604;
    }

    @Override
    public class_4588 method_75298(float f) {
        float f2 = f;
        Render$21 c_A57604 = this;
        return c_A57604;
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{Render$21.class, "\u0112;\u00fd", "\u0112", "\u00fd"}, this);
    }

    @Override
    public class_4588 method_1336(int n, int n2, int n3, int n4) {
        int n5 = n4;
        Render$21 c_A57604 = this;
        return c_A57604;
    }

    @Override
    public class_4588 method_22913(float f, float f2) {
        Render$21 c_A57604;
        block5: {
            Render$21 c_A576042;
            block6: {
                long l = a ^ 0x7BE11A93EBACL;
                String string = Render$21.field582();
                float f3 = f2;
                c_A576042 = this;
                try {
                    try {
                        c_A57604 = c_A576042;
                        if (string == null) break block5;
                        if (c_A57604.field72 != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Render$21.a(class_1512);
                    }
                    c_A576042.field72.method_22913(f, f3);
                }
                catch (class_151 class_1513) {
                    throw Render$21.a(class_1513);
                }
            }
            c_A57604 = c_A576042;
        }
        return c_A57604;
    }

    @Override
    public class_4588 method_39415(int n) {
        int n2 = n;
        Render$21 c_A57604 = this;
        return c_A57604;
    }

    public Render$21(class_4588 class_45882, int n) {
        Render$21 c_A57604;
        int n2 = n;
        Render$21 c_A576042 = c_A57604 = this;
        c_A576042.field72 = class_45882;
        c_A576042.field60 = n2;
    }

    public class_4588 method33() {
        long l = a ^ 0x121E664AC3D3L;
        return this.field72;
    }

    public static void field210(String string) {
        field574 = string;
    }

    public static String field582() {
        return field574;
    }

    static {
        a = RusherhackImpl47.a(8232554223427348932L, 2529543050788820468L, MethodHandles.lookup().lookupClass()).a(239407660831351L);
        long l = a ^ 0x424AC29AF6A7L;
        b = new Object[16];
        c = new String[16];
        Render$21.a();
        if (Render$21.field582() == null) {
            Render$21.field210("wio8l");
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
            case 0 -> 39;
            case 1 -> 40;
            case 2 -> 46;
            case 3 -> 12;
            case 4 -> 37;
            case 5 -> 28;
            case 6 -> 53;
            case 7 -> 55;
            case 8 -> 7;
            case 9 -> 25;
            case 10 -> 27;
            case 11 -> 51;
            case 12 -> 17;
            case 13 -> 14;
            case 14 -> 61;
            case 15 -> 13;
            case 16 -> 22;
            case 17 -> 23;
            case 18 -> 19;
            case 19 -> 58;
            case 20 -> 43;
            case 21 -> 52;
            case 22 -> 35;
            case 23 -> 33;
            case 24 -> 31;
            case 25 -> 63;
            case 26 -> 45;
            case 27 -> 59;
            case 28 -> 49;
            case 29 -> 10;
            case 30 -> 5;
            case 31 -> 21;
            case 32 -> 60;
            case 33 -> 1;
            case 34 -> 4;
            case 35 -> 47;
            case 36 -> 8;
            case 37 -> 0;
            case 38 -> 20;
            case 39 -> 30;
            case 40 -> 54;
            case 41 -> 48;
            case 42 -> 57;
            case 43 -> 36;
            case 44 -> 32;
            case 45 -> 6;
            case 46 -> 42;
            case 47 -> 50;
            case 48 -> 62;
            case 49 -> 18;
            case 50 -> 38;
            case 51 -> 56;
            case 52 -> 2;
            case 53 -> 41;
            case 54 -> 24;
            case 55 -> 16;
            case 56 -> 29;
            case 57 -> 11;
            case 58 -> 9;
            case 59 -> 3;
            case 60 -> 34;
            case 61 -> 15;
            case 62 -> 26;
            default -> 44;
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
        Render$21.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "1'\u001fS\u001dQ-=\u001d\u000f\u0007E=>V\u001e\u0003M;;\fS\u0006I.9V\u000f\nJ:0\nS\u0146";
        objectArray[1] = "h\u00175Z\u00039h\u0017\"\u0006\u000f6r\\\"\u0018\u000f#u-uAVh";
        objectArray[2] = "\u007f\u007fLgZ_tp]('GgwTa";
        objectArray[3] = Void.TYPE;
        Render$21.c[3] = "java/lang/Void";
        objectArray[4] = Integer.TYPE;
        Render$21.c[4] = "java/lang/Integer";
        objectArray[5] = "\n[7;+\u0001\n[ g'\u000e\u0010\u0010 y'\u001b\u0017ar w";
        objectArray[6] = Float.TYPE;
        Render$21.c[6] = "java/lang/Float";
        objectArray[7] = "\b+7(9*\u0003$&gX$\b/\"=";
        objectArray[8] = "M\u001ay~M EC/G\u00deJ\u001c\u00198;T)\\^<9";
        objectArray[9] = "\u0015\u001b!_5R\u001dBwf:8DC \u000f8\u0004\rOsYS\u0003\u0019\u0018t\roJ\u0015K\"f";
        objectArray[10] = "\u0004c\u001bw\u0001\b\f:MN\u019ebW?J#Z\u0010\u0013<Z'gX\u0014$[5\t\u0001\fm\u0017N";
        objectArray[11] = "iF\f6s}j\u0010\\jJr=\u0002\u0007i&@jDV7q\u0017l\u0013^r*u-\u0015\u001elJ+=G\u001bn(j;\u0007\u0005\u000es/;F^dpyk\u001ag";
        objectArray[12] = "\u0003\u0017sQ!\u0016\u000bN%h\u015d|P\u0011$P~\u0016SGt\f";
        objectArray[13] = "\u0005\u001aW.\u0007\u001d\rC\u0001\u0017\u0579wVF\u0006z\\\u0005\u0012E\u0016~a";
        objectArray[14] = "2\u0005xtbU1S(([ZfAs+7h1\u0007\"ua?7P*0;]vVj.[\u0003f\u0004o,9B`DqLgR2As.&Tr_\u0013ucT3\u0004yv5\u0004o=";
        Object[] objectArray2 = objectArray;
        objectArray[15] = ")!\"d?\u0000*wr8\u0006\u000f}e);j=+(ue;j+$4 y\tkc0\"\u0006S(rqelP~\"-\\";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Render$21.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Render$21.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Render$21.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Render$21.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Render$21.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Render$21.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Render$21.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Render$21.a(clazz3, string2, clazz2)) != null) {
                    Render$21.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Render$21.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Render$21.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Render$21.b(540260603039823L, 0L);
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
        Method method = Render$21.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Render$21.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Render$21.a(l, l2);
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
                clazz3 = Render$21.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Render$21.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Render$21.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Render$21.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Render$21.b(540260603039823L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Render$21.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Render$21.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Render$21.b(540260603039823L, 0L);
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
            if (c == '\u00fb' || c == 'J' || c == '$' || c == '\u00c7') {
                field = Render$21.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fb' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'J' ? lookup.findSetter(clazz, string2, clazz2) : (c == '$' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Render$21.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cf' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Render$21.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/Render$21" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Render$21.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

