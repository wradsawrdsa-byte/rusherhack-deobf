/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.argument.parser.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class StringCapturerArg
implements IArg<StringCapture> {
    private static int field620;
    private static final long a;
    private static final Object[] c;
    private static final String[] d;

    @Override
    public StringCapture parse(CommandProcessingSink commandProcessingSink, String object) {
        long l = a ^ 0x3263D0E8A913L;
        StringCapturerArg stringCapturerArg = object2;
        Object object2 = object;
        object = stringCapturerArg;
        return new StringCapture(((String)object2).trim());
    }

    @Override
    public boolean captureRemaining() {
        return (3 & 5) != 0;
    }

    public static void string153(int n) {
        field620 = n;
    }

    public static int field611() {
        return field620;
    }

    public static int string59() {
        int n = StringCapturerArg.field611();
        try {
            if (n == 0) {
                return 18;
            }
        }
        catch (class_151 class_1512) {
            throw StringCapturerArg.a(class_1512);
        }
        return 0;
    }

    static {
        a = RusherhackImpl47.a(-984395041347440943L, 3447893780057050457L, MethodHandles.lookup().lookupClass()).a(172284542095138L);
        long l = a ^ 0x27810E6C2284L;
        c = new Object[11];
        d = new String[11];
        StringCapturerArg.b();
        if (StringCapturerArg.field611() == 0) {
            StringCapturerArg.string153(120);
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (d[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 18;
            case 1 -> 42;
            case 2 -> 25;
            case 3 -> 52;
            case 4 -> 16;
            case 5 -> 34;
            case 6 -> 41;
            case 7 -> 44;
            case 8 -> 23;
            case 9 -> 31;
            case 10 -> 47;
            case 11 -> 8;
            case 12 -> 21;
            case 13 -> 11;
            case 14 -> 51;
            case 15 -> 32;
            case 16 -> 3;
            case 17 -> 63;
            case 18 -> 55;
            case 19 -> 9;
            case 20 -> 39;
            case 21 -> 27;
            case 22 -> 26;
            case 23 -> 62;
            case 24 -> 10;
            case 25 -> 2;
            case 26 -> 49;
            case 27 -> 53;
            case 28 -> 40;
            case 29 -> 61;
            case 30 -> 58;
            case 31 -> 35;
            case 32 -> 54;
            case 33 -> 60;
            case 34 -> 12;
            case 35 -> 17;
            case 36 -> 13;
            case 37 -> 59;
            case 38 -> 24;
            case 39 -> 7;
            case 40 -> 6;
            case 41 -> 28;
            case 42 -> 14;
            case 43 -> 0;
            case 44 -> 22;
            case 45 -> 46;
            case 46 -> 43;
            case 47 -> 15;
            case 48 -> 37;
            case 49 -> 5;
            case 50 -> 29;
            case 51 -> 20;
            case 52 -> 30;
            case 53 -> 33;
            case 54 -> 50;
            case 55 -> 36;
            case 56 -> 4;
            case 57 -> 57;
            case 58 -> 38;
            case 59 -> 19;
            case 60 -> 1;
            case 61 -> 56;
            case 62 -> 45;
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
        StringCapturerArg.d[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = c;
        c[0] = "\u001d6k\u0005+\u0002\u00169zJV\u001a\u0005>s\u0003";
        objectArray[1] = "ET%;}}YN'ggiIMlv`zO\b!zbeKH&;nzMS/pa|\u0004V#g|mX\b+x\u007fd\u0004u6gffMe#e{}XC0T}o";
        objectArray[2] = "\\-\u000bS%r@7\t\u000f?fP4B\u001e8uVq\u000f\u0012:jR1\bS'u\\<\t\u000e$n]8B>8j^>\u0002\u0019\u0007u\\<\t\u000e$n]8?\u00149l";
        objectArray[3] = "W<Ej!FK&G6;R[%\f'<A]`A+>^Y Fj2A_;O!=G\u0016\u001dV6:]_\rC4'FJ+";
        objectArray[4] = Integer.TYPE;
        StringCapturerArg.d[4] = "java/lang/Integer";
        objectArray[5] = Void.TYPE;
        StringCapturerArg.d[5] = "java/lang/Void";
        objectArray[6] = "^Gf\n%EUHwEDK^Cs\u001f";
        objectArray[7] = "\bp,(8m\u001bi#D?u\nk<D~l\u0010l,~v$\u000e)Q.,#\u0001)6txap*=${eMl*'#\u001c";
        objectArray[8] = "7\nZ^j\u000f$\u0013U2\u0551~t\u0000\u0018\u000fgF\"\u0007FU\u0015";
        objectArray[9] = "\u0013>V2\u0001W\u0000'Y^\u053e&P4\u0014c\f\u001e\u00063J9~\u001d\noQ#\u0000Z\u0005c\u001b^";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "vm\t\"\n\u0001,9KSO\u001c}c69XYm?Qc\f\u001b\u001c";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = StringCapturerArg.e(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                StringCapturerArg.c[n] = clazz = Class.forName(d[n]);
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
        Field field = StringCapturerArg.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = StringCapturerArg.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = StringCapturerArg.e(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = StringCapturerArg.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringCapturerArg.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringCapturerArg.c(clazz3, string2, clazz2)) != null) {
                    StringCapturerArg.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringCapturerArg.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringCapturerArg.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringCapturerArg.f(477547829678271L, 0L);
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
        Method method = StringCapturerArg.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = StringCapturerArg.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = StringCapturerArg.e(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = d[n];
                int n3 = string2.indexOf(8);
                clazz3 = StringCapturerArg.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringCapturerArg.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringCapturerArg.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringCapturerArg.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringCapturerArg.f(477547829678271L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringCapturerArg.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringCapturerArg.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringCapturerArg.f(477547829678271L, 0L);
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
            if (c == '\u00cc' || c == 'f' || c == 'G' || c == '\u00d0') {
                field = StringCapturerArg.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cc' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'f' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'G' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = StringCapturerArg.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ca' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'E' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = StringCapturerArg.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/command/argument/parser/impl/StringCapturerArg" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(StringCapturerArg.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

