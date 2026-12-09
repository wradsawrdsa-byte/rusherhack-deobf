/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.setting;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Setting$ValueHolder
/* [decompilation] original superclass was java.lang.Record */ {
    private final Setting<?> field499;
    private final Object field482;
    private static final long a = RusherhackImpl47.a(-666759309580425499L, -1923505300565255272L, MethodHandles.lookup().lookupClass()).a(259583736203165L);
    private static final Object[] b = new Object[5];
    private static final String[] c = new String[5];

    public Setting<?> setting() {
        long l = a ^ 0x75CC49F13869L;
        return this.field499;
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{Setting$ValueHolder.class, "\u048e;\u0463", "\u048e", "\u0463"}, this);
    }

    public Object value() {
        long l = a ^ 0x4BE208E12017L;
        return this.field482;
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{Setting$ValueHolder.class, "\u048e;\u0463", "\u048e", "\u0463"}, this);
    }

    public Setting$ValueHolder(Setting<?> setting, Object object) {
        Setting$ValueHolder setting$ValueHolder = object2;
        Object object2 = object;
        Object object3 = object = setting$ValueHolder;
        ((Setting$ValueHolder)object3).field499 = setting;
        ((Setting$ValueHolder)object3).field482 = object2;
    }

    @Override
    public final boolean equals(Object object) {
        Setting$ValueHolder setting$ValueHolder = object2;
        Object object2 = object;
        object = setting$ValueHolder;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{Setting$ValueHolder.class, "\u048e;\u0463", "\u048e", "\u0463"}, object, object2);
    }

    static {
        Setting$ValueHolder.a();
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
            case 0 -> 47;
            case 1 -> 2;
            case 2 -> 51;
            case 3 -> 8;
            case 4 -> 44;
            case 5 -> 26;
            case 6 -> 18;
            case 7 -> 38;
            case 8 -> 48;
            case 9 -> 59;
            case 10 -> 50;
            case 11 -> 43;
            case 12 -> 25;
            case 13 -> 14;
            case 14 -> 54;
            case 15 -> 62;
            case 16 -> 11;
            case 17 -> 12;
            case 18 -> 17;
            case 19 -> 5;
            case 20 -> 53;
            case 21 -> 23;
            case 22 -> 33;
            case 23 -> 58;
            case 24 -> 52;
            case 25 -> 57;
            case 26 -> 40;
            case 27 -> 60;
            case 28 -> 4;
            case 29 -> 16;
            case 30 -> 27;
            case 31 -> 6;
            case 32 -> 28;
            case 33 -> 63;
            case 34 -> 19;
            case 35 -> 29;
            case 36 -> 9;
            case 37 -> 13;
            case 38 -> 37;
            case 39 -> 20;
            case 40 -> 34;
            case 41 -> 15;
            case 42 -> 46;
            case 43 -> 21;
            case 44 -> 36;
            case 45 -> 22;
            case 46 -> 45;
            case 47 -> 35;
            case 48 -> 24;
            case 49 -> 61;
            case 50 -> 7;
            case 51 -> 56;
            case 52 -> 1;
            case 53 -> 42;
            case 54 -> 30;
            case 55 -> 0;
            case 56 -> 3;
            case 57 -> 32;
            case 58 -> 49;
            case 59 -> 41;
            case 60 -> 39;
            case 61 -> 55;
            case 62 -> 10;
            default -> 31;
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
        Setting$ValueHolder.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u0017dlRw\u001f\u000b~n\u000em\u000b\u001b}%\u001fj\u0018\u001d8x\u0019q\u001e\u0011xlRV\u000f\fbb\u0012bN.wg\t`\"\u0017zo\u0019w";
        objectArray[1] = "w>oon\u0001k$m3t\u0015{'&\"s\u0006}b{$h\u0000q\"ooO\u0011l8a/{";
        objectArray[2] = "*i\u001a.O}!f\u000ba.s*m\u000f;";
        objectArray[3] = "M [\u0003u5Oh\u001fi\u047c\\\u0013f\u001d\u000ff$\u0017sB\u0014";
        Object[] objectArray2 = objectArray;
        objectArray[4] = "vRm\u0014#\rt\u001a)~\u04c7d(Qz\u0017}\u000bvPuB";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Setting$ValueHolder.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Setting$ValueHolder.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Setting$ValueHolder.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Setting$ValueHolder.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Setting$ValueHolder.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Setting$ValueHolder.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Setting$ValueHolder.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Setting$ValueHolder.a(clazz3, string2, clazz2)) != null) {
                    Setting$ValueHolder.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Setting$ValueHolder.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Setting$ValueHolder.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Setting$ValueHolder.b(192044366117670L, 0L);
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
        Method method = Setting$ValueHolder.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Setting$ValueHolder.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Setting$ValueHolder.a(l, l2);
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
                clazz3 = Setting$ValueHolder.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Setting$ValueHolder.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Setting$ValueHolder.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Setting$ValueHolder.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Setting$ValueHolder.b(192044366117670L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Setting$ValueHolder.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Setting$ValueHolder.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Setting$ValueHolder.b(192044366117670L, 0L);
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
            if (c == '\u00c7' || c == 'M' || c == '\u00c8' || c == '\u00cb') {
                field = Setting$ValueHolder.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c7' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'M' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c8' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Setting$ValueHolder.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Y' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Setting$ValueHolder.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/setting/Setting$ValueHolder" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Setting$ValueHolder.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

