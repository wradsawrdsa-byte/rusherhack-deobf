/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.awt.Font;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Path;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.local.LocalAccess;

public final class NamedImpl
/* [decompilation] original superclass was java.lang.Record */ 
implements INamed {
    private final Font field239;
    private final Path field111;
    private static final long a = RusherhackImpl47.a(5103081861001244715L, 4375474072402908650L, MethodHandles.lookup().lookupClass()).a(129164218326848L);
    private static final Object[] b = new Object[8];
    private static final String[] c = new String[8];

    public NamedImpl(Font font, Path object) {
        NamedImpl c_89BE2A = object2;
        Object object2 = object;
        Object object3 = object = c_89BE2A;
        ((NamedImpl)object3).field239 = font;
        ((NamedImpl)object3).field111 = object2;
    }

    @Override
    public String getName() {
        long l = a ^ 0x1B69888A687FL;
        return this.field239.getFontName();
    }

    public Path invoke17() {
        long l = a ^ 0x239B3027D02L;
        return this.field111;
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{NamedImpl.class, "\u0222;\u014f", "\u0222", "\u014f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{NamedImpl.class, "\u0222;\u014f", "\u0222", "\u014f"}, this);
    }

    public Font field95() {
        long l = a ^ 0x60075BC85A4EL;
        return this.field239;
    }

    @Override
    public final boolean equals(Object object) {
        NamedImpl c_89BE2A = object2;
        Object object2 = object;
        object = c_89BE2A;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{NamedImpl.class, "\u0222;\u014f", "\u0222", "\u014f"}, object, object2);
    }

    static {
        NamedImpl.a();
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
            case 0 -> 50;
            case 1 -> 1;
            case 2 -> 33;
            case 3 -> 29;
            case 4 -> 0;
            case 5 -> 37;
            case 6 -> 3;
            case 7 -> 12;
            case 8 -> 15;
            case 9 -> 9;
            case 10 -> 38;
            case 11 -> 26;
            case 12 -> 55;
            case 13 -> 41;
            case 14 -> 35;
            case 15 -> 8;
            case 16 -> 5;
            case 17 -> 11;
            case 18 -> 28;
            case 19 -> 25;
            case 20 -> 21;
            case 21 -> 60;
            case 22 -> 23;
            case 23 -> 43;
            case 24 -> 30;
            case 25 -> 27;
            case 26 -> 47;
            case 27 -> 40;
            case 28 -> 19;
            case 29 -> 4;
            case 30 -> 31;
            case 31 -> 56;
            case 32 -> 7;
            case 33 -> 46;
            case 34 -> 42;
            case 35 -> 36;
            case 36 -> 16;
            case 37 -> 14;
            case 38 -> 52;
            case 39 -> 6;
            case 40 -> 13;
            case 41 -> 44;
            case 42 -> 57;
            case 43 -> 48;
            case 44 -> 22;
            case 45 -> 20;
            case 46 -> 18;
            case 47 -> 2;
            case 48 -> 45;
            case 49 -> 39;
            case 50 -> 59;
            case 51 -> 24;
            case 52 -> 32;
            case 53 -> 53;
            case 54 -> 63;
            case 55 -> 34;
            case 56 -> 54;
            case 57 -> 17;
            case 58 -> 51;
            case 59 -> 49;
            case 60 -> 62;
            case 61 -> 10;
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
        NamedImpl.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "+j\n/\u000eX7p\bs\u0014L'sCb\u0010D!v\u0019/\u0015@4tCs\u0019C }\u001f/\u016f";
        objectArray[1] = "^crhSwCv*O\u0012x@";
        objectArray[2] = "~9L=dTu6]r\u0019Lf1T;";
        objectArray[3] = "\\r9xE\n_|a\u007f\u0002\bS=\u001fx\u001f\f";
        objectArray[4] = "@rS~nDK}B1\u000fJ@vFk";
        objectArray[5] = "\"\bh\fQY(\u0011|nCJ&#}\bPa3\bwn\u0015Y$P&\u0010R\u001d;U\u001a";
        objectArray[6] = "p9|\u000eP\n2>i3\u0203g7fcQT\u0019=\u007fw";
        Object[] objectArray2 = objectArray;
        objectArray[7] = "\u001eVu\u000b!,\\Q`6\u011fA\u001b\u0003}Wc(\u001dR}G";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = NamedImpl.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                NamedImpl.b[n] = clazz = Class.forName(c[n]);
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
        Field field = NamedImpl.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = NamedImpl.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = NamedImpl.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = NamedImpl.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NamedImpl.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NamedImpl.a(clazz3, string2, clazz2)) != null) {
                    NamedImpl.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NamedImpl.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NamedImpl.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NamedImpl.b(318627090507703L, 0L);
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
        Method method = NamedImpl.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = NamedImpl.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = NamedImpl.a(l, l2);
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
                clazz3 = NamedImpl.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NamedImpl.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NamedImpl.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        NamedImpl.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NamedImpl.b(318627090507703L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NamedImpl.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NamedImpl.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NamedImpl.b(318627090507703L, 0L);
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
            if (c == '\u00cd' || c == 'c' || c == '\u00f4' || c == 'o') {
                field = NamedImpl.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cd' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'c' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = NamedImpl.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = NamedImpl.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/NamedImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(NamedImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

