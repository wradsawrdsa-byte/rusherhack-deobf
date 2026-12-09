/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.processing;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.util.Map;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.CommandData;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.CommandData$MethodData;
import org.rusherhack.local.LocalAccess;

public final class CommandProcessingSink$ProcessedCommand
/* [decompilation] original superclass was java.lang.Record */ {
    private final CommandData$MethodData string149;
    private final Map<CommandData$ArgumentData, Object> n;
    private final CommandData field261;
    private static final long a = RusherhackImpl47.a(-8388566475716277652L, 1156349131223207426L, MethodHandles.lookup().lookupClass()).a(128190413048988L);
    private static final Object[] b = new Object[8];
    private static final String[] c = new String[8];

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{CommandProcessingSink$ProcessedCommand.class, "\u0249;\u0541;n", "\u0249", "\u0541", "n"}, this);
    }

    public Map<CommandData$ArgumentData, Object> parsedArguments() {
        long l = a ^ 0x634873190B08L;
        return this.n;
    }

    public CommandData commandData() {
        long l = a ^ 0x5AB4EABD0F15L;
        return this.field261;
    }

    @Override
    public final boolean equals(Object object) {
        CommandProcessingSink$ProcessedCommand commandProcessingSink$ProcessedCommand = object2;
        Object object2 = object;
        object = commandProcessingSink$ProcessedCommand;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{CommandProcessingSink$ProcessedCommand.class, "\u0249;\u0541;n", "\u0249", "\u0541", "n"}, object, object2);
    }

    public CommandProcessingSink$ProcessedCommand(CommandData commandData, CommandData$MethodData commandData$MethodData, Map<CommandData$ArgumentData, Object> object) {
        CommandProcessingSink$ProcessedCommand commandProcessingSink$ProcessedCommand = object2;
        Object object2 = object;
        Object object3 = object = commandProcessingSink$ProcessedCommand;
        ((CommandProcessingSink$ProcessedCommand)object).field261 = commandData;
        ((CommandProcessingSink$ProcessedCommand)object3).string149 = commandData$MethodData;
        ((CommandProcessingSink$ProcessedCommand)object3).n = object2;
    }

    public CommandData$MethodData methodData() {
        long l = a ^ 0x32BE9187ECE4L;
        return this.string149;
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{CommandProcessingSink$ProcessedCommand.class, "\u0249;\u0541;n", "\u0249", "\u0541", "n"}, this);
    }

    static {
        CommandProcessingSink$ProcessedCommand.a();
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
            case 0 -> 5;
            case 1 -> 33;
            case 2 -> 3;
            case 3 -> 58;
            case 4 -> 20;
            case 5 -> 31;
            case 6 -> 41;
            case 7 -> 52;
            case 8 -> 57;
            case 9 -> 34;
            case 10 -> 9;
            case 11 -> 54;
            case 12 -> 63;
            case 13 -> 21;
            case 14 -> 36;
            case 15 -> 48;
            case 16 -> 28;
            case 17 -> 10;
            case 18 -> 44;
            case 19 -> 46;
            case 20 -> 51;
            case 21 -> 7;
            case 22 -> 30;
            case 23 -> 0;
            case 24 -> 6;
            case 25 -> 35;
            case 26 -> 16;
            case 27 -> 49;
            case 28 -> 56;
            case 29 -> 42;
            case 30 -> 27;
            case 31 -> 45;
            case 32 -> 15;
            case 33 -> 17;
            case 34 -> 25;
            case 35 -> 55;
            case 36 -> 12;
            case 37 -> 1;
            case 38 -> 22;
            case 39 -> 4;
            case 40 -> 62;
            case 41 -> 18;
            case 42 -> 19;
            case 43 -> 32;
            case 44 -> 50;
            case 45 -> 11;
            case 46 -> 26;
            case 47 -> 59;
            case 48 -> 40;
            case 49 -> 14;
            case 50 -> 37;
            case 51 -> 53;
            case 52 -> 29;
            case 53 -> 23;
            case 54 -> 38;
            case 55 -> 47;
            case 56 -> 61;
            case 57 -> 8;
            case 58 -> 24;
            case 59 -> 60;
            case 60 -> 39;
            case 61 -> 13;
            case 62 -> 2;
            default -> 43;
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
        CommandProcessingSink$ProcessedCommand.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "O_\u0002*U.SE\u0000vO:CFKgH)E\u0003\u0006kJ6AC\u0001*W)ON\u0000wT2NJKGH6ML\u000b`w)ON\u0000wT2NJ6mI0\u0004}\u0017kD>S^\u0000`d4M@\u0004jC";
        objectArray[1] = "p/b\u0007\u00004l5`[\u001a |6+J\u001d3zsfF\u001f,~3a\u00071.r0dG\u0016\u0005~)d\r?$k5jM6 k<";
        objectArray[2] = "\u0014H4ZeU\bR6\u0006\u007fA\u0018Q}\u0017xR\u001e\u00140\u001bzM\u001aT7ZTO\u0016W2\u001asd\u001aN2";
        objectArray[3] = "'GTSs*9ON\u001c\u0010>=";
        objectArray[4] = "\u001c+<U\"N\u0017$-\u001aC@\u001c/)@";
        objectArray[5] = "\u0012jXc\u000f\u001b\u001a-V\f\u0272wFz\noN\u000fE~Vv";
        objectArray[6] = "=\u0001_CUh5FQ,\u000f\u0004j\u0019DM\u000fu!\u0012MM";
        Object[] objectArray2 = objectArray;
        objectArray[7] = "@*j%\u0001nHmdJ\u0574\u0002U01uTg@h9";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandProcessingSink$ProcessedCommand.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandProcessingSink$ProcessedCommand.b[n] = clazz = Class.forName(c[n]);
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
        Field field = CommandProcessingSink$ProcessedCommand.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandProcessingSink$ProcessedCommand.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = CommandProcessingSink$ProcessedCommand.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandProcessingSink$ProcessedCommand.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandProcessingSink$ProcessedCommand.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandProcessingSink$ProcessedCommand.a(clazz3, string2, clazz2)) != null) {
                    CommandProcessingSink$ProcessedCommand.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandProcessingSink$ProcessedCommand.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandProcessingSink$ProcessedCommand.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandProcessingSink$ProcessedCommand.b(304215171061185L, 0L);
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
        Method method = CommandProcessingSink$ProcessedCommand.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandProcessingSink$ProcessedCommand.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = CommandProcessingSink$ProcessedCommand.a(l, l2);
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
                clazz3 = CommandProcessingSink$ProcessedCommand.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandProcessingSink$ProcessedCommand.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandProcessingSink$ProcessedCommand.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandProcessingSink$ProcessedCommand.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandProcessingSink$ProcessedCommand.b(304215171061185L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandProcessingSink$ProcessedCommand.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandProcessingSink$ProcessedCommand.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandProcessingSink$ProcessedCommand.b(304215171061185L, 0L);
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
            if (c == '\u00ba' || c == 'p' || c == 'q' || c == '\u00ce') {
                field = CommandProcessingSink$ProcessedCommand.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ba' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'p' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'q' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandProcessingSink$ProcessedCommand.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '$' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CommandProcessingSink$ProcessedCommand.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/command/processing/CommandProcessingSink$ProcessedCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandProcessingSink$ProcessedCommand.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

