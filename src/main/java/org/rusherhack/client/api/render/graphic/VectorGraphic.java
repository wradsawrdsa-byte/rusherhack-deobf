/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.render.graphic;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.api.render.graphic.AbstractGraphic;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

@Deprecated
public final class VectorGraphic
extends AbstractGraphic {
    private int field224;
    private int field155;
    private static final long c = RusherhackImpl47.a(-7872709610634409362L, -5307563319422882350L, MethodHandles.lookup().lookupClass()).a(37727738786431L);
    private static final Object[] i = new Object[7];
    private static final String[] j = new String[7];

    public VectorGraphic(String string, int n, int n2) {
        long l = c ^ 0x58D7718D4BC8L;
        int n3 = n2;
        VectorGraphic vectorGraphic = this;
        vectorGraphic(StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE).getCallerClass().getClassLoader().getResourceAsStream(string), n, n3);
    }

    public VectorGraphic(InputStream inputStream, int n, int n2) {
        super(inputStream, n, n2, 2 & 5, 3 & 4);
        int n3 = n2;
        VectorGraphic vectorGraphic = this;
    }

    public void setSvgHeight(int n) {
        long l = c ^ 0x4AEF7EF5ACDFL;
        int n2 = n;
        VectorGraphic vectorGraphic = this;
        vectorGraphic.field155 = n2;
    }

    public void setSvgWidth(int n) {
        long l = c ^ 0x78E20C1176BCL;
        int n2 = n;
        VectorGraphic vectorGraphic = this;
        vectorGraphic.field224 = n2;
    }

    static {
        VectorGraphic.c();
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (j[n3] != null) {
            return n3;
        }
        Object object = i[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 12;
            case 1 -> 6;
            case 2 -> 31;
            case 3 -> 5;
            case 4 -> 52;
            case 5 -> 60;
            case 6 -> 17;
            case 7 -> 26;
            case 8 -> 62;
            case 9 -> 23;
            case 10 -> 4;
            case 11 -> 42;
            case 12 -> 14;
            case 13 -> 20;
            case 14 -> 30;
            case 15 -> 40;
            case 16 -> 61;
            case 17 -> 11;
            case 18 -> 41;
            case 19 -> 7;
            case 20 -> 22;
            case 21 -> 13;
            case 22 -> 34;
            case 23 -> 37;
            case 24 -> 21;
            case 25 -> 53;
            case 26 -> 54;
            case 27 -> 57;
            case 28 -> 51;
            case 29 -> 24;
            case 30 -> 15;
            case 31 -> 29;
            case 32 -> 27;
            case 33 -> 3;
            case 34 -> 33;
            case 35 -> 16;
            case 36 -> 10;
            case 37 -> 56;
            case 38 -> 39;
            case 39 -> 50;
            case 40 -> 18;
            case 41 -> 35;
            case 42 -> 46;
            case 43 -> 58;
            case 44 -> 28;
            case 45 -> 47;
            case 46 -> 43;
            case 47 -> 59;
            case 48 -> 44;
            case 49 -> 45;
            case 50 -> 32;
            case 51 -> 1;
            case 52 -> 8;
            case 53 -> 2;
            case 54 -> 36;
            case 55 -> 55;
            case 56 -> 0;
            case 57 -> 63;
            case 58 -> 25;
            case 59 -> 19;
            case 60 -> 9;
            case 61 -> 49;
            case 62 -> 38;
            default -> 48;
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
        VectorGraphic.j[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = i;
        i[0] = "*}\rlS\u00006g\u000f0I\u0014&dD!M\u001c a\u001el@\u0005,!\u0018'O\u0011 }D%S\u00145g\u0003!\u000f# l\u001e-S27n\u001a*H\u0016";
        objectArray[1] = Integer.TYPE;
        VectorGraphic.j[1] = "java/lang/Integer";
        objectArray[2] = "\u0000\u00168GEY\u000b\u0019)\b8A\u000b\u0014%q\nY\u0001\u0012<\u0002$E\u001e\u001e!H";
        objectArray[3] = "z_\b$\b!qP\u0019ki/z[\u001d1";
        objectArray[4] = "\u0002507f\u001cS!.\n\u019e!\u0013?6avC\u001bbb";
        objectArray[5] = "\u001e_~&])[Jhv`\u0011joFX&\u001clwFB;\u001c}~AT:\u0006axB\u0019Y'V\f2{\u001c2@\\";
        Object[] objectArray2 = objectArray;
        objectArray[6] = "h:4O\u0001?9.*r\u026e\u0002y02\u0019\u0011`qmf";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = VectorGraphic.i(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                VectorGraphic.i[n] = clazz = Class.forName(j[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = VectorGraphic.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = VectorGraphic.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = VectorGraphic.i(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = VectorGraphic.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = VectorGraphic.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = VectorGraphic.e(clazz3, string2, clazz2)) != null) {
                    VectorGraphic.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = VectorGraphic.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        VectorGraphic.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = VectorGraphic.j(279305579752317L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = VectorGraphic.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = VectorGraphic.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = VectorGraphic.i(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = j[n];
                int n3 = string2.indexOf(8);
                clazz3 = VectorGraphic.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = VectorGraphic.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = VectorGraphic.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        VectorGraphic.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = VectorGraphic.j(279305579752317L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = VectorGraphic.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        VectorGraphic.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = VectorGraphic.j(279305579752317L, 0L);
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
            if (c == '\u00fd' || c == '\u00f0' || c == 'e' || c == '\u00ec') {
                field = VectorGraphic.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f0' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'e' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = VectorGraphic.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fe' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'M' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = VectorGraphic.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/render/graphic/VectorGraphic" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(VectorGraphic.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

