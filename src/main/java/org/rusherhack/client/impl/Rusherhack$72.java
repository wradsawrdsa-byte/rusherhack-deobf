/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.impl.PanelHandlerBaseImpl;
import org.rusherhack.client.impl.PanelBaseImpl;
import org.rusherhack.client.impl.Rusherhack$140;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$72
extends PanelBaseImpl {
    public final /* synthetic */ Rusherhack$140 field314;
    private static final long b = RusherhackImpl47.a(6156709820300157342L, 4131227819743632144L, MethodHandles.lookup().lookupClass()).a(50763876955804L);
    private static final Object[] m = new Object[13];
    private static final String[] u = new String[13];

    public Rusherhack$72(Rusherhack$140 c_CFB5BB, PanelHandlerBase panelHandlerBase, String object) {
        Rusherhack$72 c_6C92A5 = object2;
        Object object2 = object;
        object = c_6C92A5;
        ((Rusherhack$72)object).field314 = c_CFB5BB;
    }

    @Override
    public boolean isHovered(double d, double d2) {
        boolean bl;
        block11: {
            block10: {
                Rusherhack$72 c_6C92A5;
                int n;
                block9: {
                    long l = b ^ 0x1D378324A5FEL;
                    n = PanelHandlerBaseImpl.field203();
                    try {
                        try {
                            c_6C92A5 = this;
                            if (n == 0) break block9;
                            if (c_6C92A5.field314.invoke101.field330 != this) break block10;
                        }
                        catch (class_151 class_1512) {
                            throw Rusherhack$72.e(class_1512);
                        }
                        c_6C92A5 = this;
                    }
                    catch (class_151 class_1513) {
                        throw Rusherhack$72.e(class_1513);
                    }
                }
                try {
                    try {
                        bl = super.isHovered(d, d2);
                        if (n == 0) break block11;
                        if (bl) {
                        }
                        break block10;
                    }
                    catch (class_151 class_1514) {
                        throw Rusherhack$72.e(class_1514);
                    }
                    return (3 >> 1) != 0;
                }
                catch (class_151 class_1515) {
                    throw Rusherhack$72.e(class_1515);
                }
            }
            bl = false;
        }
        return bl;
    }

    static {
        Rusherhack$72.c();
    }

    private static class_151 e(class_151 class_1512) {
        return class_1512;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (u[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 17;
            case 1 -> 46;
            case 2 -> 0;
            case 3 -> 9;
            case 4 -> 5;
            case 5 -> 32;
            case 6 -> 24;
            case 7 -> 37;
            case 8 -> 31;
            case 9 -> 27;
            case 10 -> 39;
            case 11 -> 8;
            case 12 -> 11;
            case 13 -> 57;
            case 14 -> 6;
            case 15 -> 19;
            case 16 -> 23;
            case 17 -> 1;
            case 18 -> 4;
            case 19 -> 33;
            case 20 -> 50;
            case 21 -> 13;
            case 22 -> 61;
            case 23 -> 18;
            case 24 -> 36;
            case 25 -> 45;
            case 26 -> 40;
            case 27 -> 59;
            case 28 -> 16;
            case 29 -> 55;
            case 30 -> 25;
            case 31 -> 29;
            case 32 -> 35;
            case 33 -> 30;
            case 34 -> 49;
            case 35 -> 62;
            case 36 -> 14;
            case 37 -> 20;
            case 38 -> 38;
            case 39 -> 12;
            case 40 -> 48;
            case 41 -> 21;
            case 42 -> 43;
            case 43 -> 56;
            case 44 -> 53;
            case 45 -> 52;
            case 46 -> 26;
            case 47 -> 41;
            case 48 -> 47;
            case 49 -> 10;
            case 50 -> 15;
            case 51 -> 44;
            case 52 -> 58;
            case 53 -> 22;
            case 54 -> 34;
            case 55 -> 42;
            case 56 -> 28;
            case 57 -> 60;
            case 58 -> 7;
            case 59 -> 3;
            case 60 -> 51;
            case 61 -> 63;
            case 62 -> 54;
            default -> 2;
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
        Rusherhack$72.u[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = m;
        m[0] = "\f\u0005\"\u0000\rw\u0010\u001f \\\u0017c\u0000\u001ckM\u0013k\u0006\u00191\u0000\u0016o\u0013\u001bk\u0448";
        objectArray[1] = "`w\u0011\u001bJ\u000b|m\u0013GP\u001flnXVT\u0017jk\u0002\u001bQ\u0013\u007fiX\u0443";
        objectArray[2] = "\u00143yKN3\b){\u0017T'\u0018*0\u0006P/\u001e/jKU+\u000b-0\u04ef";
        objectArray[3] = Integer.TYPE;
        Rusherhack$72.u[3] = "java/lang/Integer";
        objectArray[4] = "hyAw\b\u0007hyV+\u0004\br2V5\u0004\u001duC\u0004lT";
        objectArray[5] = "[,ei%\tG6g5?\u001dW5,$;\u0015Q0vi>\u0011D2,\u0461";
        objectArray[6] = "}%=U98a??\t#,q<t\u0018'$w9.U*={y/\u0012e\b~27\u001e%9P6)\u001e";
        objectArray[7] = "||\u000f<\u001e^ws\u001es\u007fP|x\u001a)";
        objectArray[8] = "8\u000e{$y|*\t{V\u0295\u001ao\u001f99t <\u001fl2";
        objectArray[9] = "W+[!-'E,[S?A\u0002o[:59\u0005bC+Rz\u0005+J4*}\b3[S";
        objectArray[10] = "V`0qzrPeas\u0019\u02afm';ca(\u0014v7f&";
        objectArray[11] = "[\u0005;F1hXY4\u0011L\u01eabR6J7a\u0019\u0019:E(\u0004";
        Object[] objectArray2 = objectArray;
        objectArray[12] = "\u001f|W~L4L|\u0002u>\u0486&.\u0016qEm@(\u0013 G";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$72.m(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$72.m[n] = clazz = Class.forName(u[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field g(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field h(Class clazz, String string, Class clazz2) {
        Field field = Rusherhack$72.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$72.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = Rusherhack$72.m(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = u[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$72.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$72.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$72.g(clazz3, string2, clazz2)) != null) {
                    Rusherhack$72.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$72.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$72.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$72.n(525585690520924L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method g(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method h(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Rusherhack$72.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$72.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = Rusherhack$72.m(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = u[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$72.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$72.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$72.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$72.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$72.n(525585690520924L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$72.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$72.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$72.n(525585690520924L, 0L);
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

    private static MethodHandle d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c9' || c == '\u00de' || c == 'H' || c == '\u00f3') {
                field = Rusherhack$72.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c9' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00de' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$72.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'B' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Rusherhack$72.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite f(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$72" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$72.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T d(Object... args) { return null; }
    static <T> T f(Object... args) { return null; }
}

