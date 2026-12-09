/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.local.LocalAccess;

public final class CommandData$MethodData
/* [decompilation] original superclass was java.lang.Record */ {
    private final List<CommandData$ArgumentData> invoke83;
    private final Method string6;
    private static final long a = RusherhackImpl47.a(-7827983762222292484L, 4852068071659128221L, MethodHandles.lookup().lookupClass()).a(206449534876857L);
    private static final Object[] b = new Object[6];
    private static final String[] c = new String[6];

    @Override
    public final boolean equals(Object object) {
        CommandData$MethodData commandData$MethodData = object2;
        Object object2 = object;
        object = commandData$MethodData;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{CommandData$MethodData.class, "\u00d0;\u03ff", "\u00d0", "\u03ff"}, object, object2);
    }

    public CommandData$MethodData(Method method, List<CommandData$ArgumentData> object) {
        CommandData$MethodData commandData$MethodData = object2;
        Object object2 = object;
        Object object3 = object = commandData$MethodData;
        ((CommandData$MethodData)object3).string6 = method;
        ((CommandData$MethodData)object3).invoke83 = object2;
    }

    public Method method() {
        long l = a ^ 0x19798FCBA70DL;
        return this.string6;
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{CommandData$MethodData.class, "\u00d0;\u03ff", "\u00d0", "\u03ff"}, this);
    }

    public List<CommandData$ArgumentData> arguments() {
        long l = a ^ 0x2F8E67848C66L;
        return this.invoke83;
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{CommandData$MethodData.class, "\u00d0;\u03ff", "\u00d0", "\u03ff"}, this);
    }

    static {
        CommandData$MethodData.a();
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
            case 0 -> 14;
            case 1 -> 17;
            case 2 -> 6;
            case 3 -> 47;
            case 4 -> 7;
            case 5 -> 51;
            case 6 -> 12;
            case 7 -> 58;
            case 8 -> 39;
            case 9 -> 31;
            case 10 -> 62;
            case 11 -> 0;
            case 12 -> 42;
            case 13 -> 43;
            case 14 -> 63;
            case 15 -> 26;
            case 16 -> 30;
            case 17 -> 33;
            case 18 -> 61;
            case 19 -> 57;
            case 20 -> 18;
            case 21 -> 44;
            case 22 -> 21;
            case 23 -> 16;
            case 24 -> 46;
            case 25 -> 5;
            case 26 -> 60;
            case 27 -> 36;
            case 28 -> 40;
            case 29 -> 10;
            case 30 -> 45;
            case 31 -> 24;
            case 32 -> 27;
            case 33 -> 32;
            case 34 -> 15;
            case 35 -> 23;
            case 36 -> 22;
            case 37 -> 2;
            case 38 -> 48;
            case 39 -> 4;
            case 40 -> 37;
            case 41 -> 8;
            case 42 -> 53;
            case 43 -> 41;
            case 44 -> 3;
            case 45 -> 56;
            case 46 -> 13;
            case 47 -> 34;
            case 48 -> 20;
            case 49 -> 49;
            case 50 -> 55;
            case 51 -> 54;
            case 52 -> 9;
            case 53 -> 28;
            case 54 -> 38;
            case 55 -> 52;
            case 56 -> 11;
            case 57 -> 19;
            case 58 -> 59;
            case 59 -> 25;
            case 60 -> 29;
            case 61 -> 35;
            case 62 -> 1;
            default -> 50;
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
        CommandData$MethodData.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "(\u0012\u0003\u001e\u001d\n4\b\u0001B\u0007\u001e$\u000bJS\u0000\r\"N\u0007_\u0002\u0012&\u000e\u0000\u001e,\u0010*\r\u0005^\u000b;&\u0014\u0005\u0014\"\u001a3\b\u000bT+\u001e3\u0001";
        objectArray[1] = "-@\u0019\u00112{3H\u0003^Pg4U";
        objectArray[2] = "2\u000e\"-c19\u00013b?8>\u00031/9s\u0015\n $\"9";
        objectArray[3] = "IMw\f\u001cnBBfC}`IIb\u0019";
        objectArray[4] = "'lX((/-r\u001aS\u03a7N;3J71rq6E";
        Object[] objectArray2 = objectArray;
        objectArray[5] = "K,ugK^A27\u001c\u00eb?\u0015*uqK@@-nv";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandData$MethodData.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandData$MethodData.b[n] = clazz = Class.forName(c[n]);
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
        Field field = CommandData$MethodData.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandData$MethodData.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = CommandData$MethodData.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandData$MethodData.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandData$MethodData.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandData$MethodData.a(clazz3, string2, clazz2)) != null) {
                    CommandData$MethodData.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandData$MethodData.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandData$MethodData.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandData$MethodData.b(244907736855350L, 0L);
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
        Method method = CommandData$MethodData.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandData$MethodData.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = CommandData$MethodData.a(l, l2);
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
                clazz3 = CommandData$MethodData.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandData$MethodData.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandData$MethodData.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandData$MethodData.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandData$MethodData.b(244907736855350L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandData$MethodData.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandData$MethodData.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandData$MethodData.b(244907736855350L, 0L);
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
            if (c == '\u00eb' || c == 'C' || c == '\u00a3' || c == '\u00a4') {
                field = CommandData$MethodData.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00eb' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'C' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandData$MethodData.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fe' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'x' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CommandData$MethodData.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/command/CommandData$MethodData" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandData$MethodData.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

