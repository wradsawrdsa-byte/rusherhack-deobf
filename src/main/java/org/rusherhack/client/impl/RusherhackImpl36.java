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
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.impl.RusherhackImpl11;
import org.rusherhack.client.impl.ElementBaseImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public abstract class RusherhackImpl36
extends ElementBaseImpl {
    private static final long c = RusherhackImpl47.a(4175832638891994624L, 6449049647036302530L, MethodHandles.lookup().lookupClass()).a(179899648932113L);
    private static final Object[] e = new Object[12];
    private static final String[] f = new String[12];

    @Override
    public double getWidth() {
        long l = c ^ 0x5EB337DEFA64L;
        return this.getFontRenderer().getStringWidth(this.field282()) + 4.0;
    }

    @Override
    public void render(RenderContext object, double d, double d2) {
        long l = c ^ 0x609661D42788L;
        RusherhackImpl36 c_A218D7 = object2;
        Object object2 = object;
        object = c_A218D7;
        RusherhackImpl36.a("M", (Object)object, (long)-6246114586549738936L, (long)l).drawString(RusherhackImpl36.a("M", (Object)object, (long)-6245758237593338749L, (long)l), 2.0, 1.5, -1);
    }

    @Override
    public double getHeight() {
        long l = c ^ 0x40FD4B824F8EL;
        return this.getFontRenderer().getFontHeight() + 2.0;
    }

    public RusherhackImpl36(RusherhackImpl11 elementBase) {
        super((RusherhackImpl11)elementBase2);
        RusherhackImpl36 c_A218D7 = elementBase2;
        ElementBase elementBase2 = elementBase;
        elementBase = c_A218D7;
    }

    public abstract String field282();

    static {
        RusherhackImpl36.b();
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 19;
            case 1 -> 13;
            case 2 -> 49;
            case 3 -> 63;
            case 4 -> 23;
            case 5 -> 35;
            case 6 -> 56;
            case 7 -> 22;
            case 8 -> 51;
            case 9 -> 20;
            case 10 -> 52;
            case 11 -> 24;
            case 12 -> 17;
            case 13 -> 48;
            case 14 -> 25;
            case 15 -> 7;
            case 16 -> 30;
            case 17 -> 3;
            case 18 -> 28;
            case 19 -> 42;
            case 20 -> 31;
            case 21 -> 9;
            case 22 -> 15;
            case 23 -> 59;
            case 24 -> 45;
            case 25 -> 50;
            case 26 -> 2;
            case 27 -> 12;
            case 28 -> 34;
            case 29 -> 55;
            case 30 -> 44;
            case 31 -> 18;
            case 32 -> 60;
            case 33 -> 61;
            case 34 -> 46;
            case 35 -> 58;
            case 36 -> 37;
            case 37 -> 41;
            case 38 -> 40;
            case 39 -> 21;
            case 40 -> 54;
            case 41 -> 62;
            case 42 -> 32;
            case 43 -> 27;
            case 44 -> 10;
            case 45 -> 0;
            case 46 -> 57;
            case 47 -> 38;
            case 48 -> 47;
            case 49 -> 11;
            case 50 -> 1;
            case 51 -> 53;
            case 52 -> 33;
            case 53 -> 43;
            case 54 -> 29;
            case 55 -> 5;
            case 56 -> 16;
            case 57 -> 8;
            case 58 -> 26;
            case 59 -> 6;
            case 60 -> 36;
            case 61 -> 4;
            case 62 -> 14;
            default -> 39;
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
        RusherhackImpl36.f[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = e;
        e[0] = "r\nc\u0019/Jn\u0010aE5^~\u0013*T1Vx\u0016p\u00194Rm\u0014*\u00c4";
        objectArray[1] = "Q\u000e\u000e}D8M\u0014\f!^,]\u0017G0Z$[\u0012\u001d}W=WR\u001b6X)[\u000eG5Y#JR \u0015Y#J.\f=R(L\u0019\u001b";
        objectArray[2] = "\u001a>#\r\u0003H\u001112B~P\u00026;\u000b";
        objectArray[3] = Double.TYPE;
        RusherhackImpl36.f[3] = "java/lang/Double";
        objectArray[4] = "j\u000bIBQ?v\u0011K\u001eK+f\u0012\u0000\u000fO#`\u0017ZBJ'u\u0015\u0000\u0426";
        objectArray[5] = Integer.TYPE;
        RusherhackImpl36.f[5] = "java/lang/Integer";
        objectArray[6] = "?-B\u0007T+4\"SH5%?)W\u0012";
        objectArray[7] = "\u000b\u001e\u0016K-!C\u0005\u0019E\u0013\u02241[\u0017Wu1P\u001c\u0005R*H";
        objectArray[8] = "U8{f\nfQ\"n\n\u0019fF\u0015cl\nQW=hg\ff@[~`O6]`ei\t\u000b";
        objectArray[9] = "zWh~\u001e4a^.C\u0015uiB\n?\u0003nfRQz\u001acfD0=\bf9=k.@e`Q1x\u0016?\u0000\u0007<z\u0013ol]j,I\u000f;D:%@d\u007f[!!y5m\u0004;#\u0015o;RaC";
        objectArray[10] = "7\u00057\u0000;P,\fq=3\u00061!i[ + \u000ea] kw\u00027W<\u0007-Ta\r\\";
        Object[] objectArray2 = objectArray;
        objectArray[11] = "\u0019tnI\u0003m\u0002}(t\u000b;\u001fE+\u000e\u00050\fA6\u0018\u00186c'4\u0018\u0002/\u0002`&\u001d]VYsn\u001e\u0004:\u0003%8Dd";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl36.e(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl36.e[n] = clazz = Class.forName(f[n]);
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
        Field field = RusherhackImpl36.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl36.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = RusherhackImpl36.e(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl36.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl36.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl36.c(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl36.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl36.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl36.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl36.f(470242186857831L, 0L);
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
        Method method = RusherhackImpl36.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl36.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = RusherhackImpl36.e(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl36.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl36.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl36.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl36.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl36.f(470242186857831L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl36.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl36.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl36.f(470242186857831L, 0L);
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
            if (c == '\u00c7' || c == '\u00cc' || c == 't' || c == '\u00e4') {
                field = RusherhackImpl36.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c7' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cc' ? lookup.findSetter(clazz, string2, clazz2) : (c == 't' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl36.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'M' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Q' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl36.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl36" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl36.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

