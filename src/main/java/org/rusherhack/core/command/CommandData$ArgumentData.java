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
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class CommandData$ArgumentData
/* [decompilation] original superclass was java.lang.Record */ {
    private final Class<?> field602;
    private final String field406;
    private final int field207;
    private final boolean field347;
    private static final long a = RusherhackImpl47.a(3691206762305897706L, 5618284541416750260L, MethodHandles.lookup().lookupClass()).a(136369604126680L);
    private static final Object[] b = new Object[10];
    private static final String[] c = new String[10];

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{CommandData$ArgumentData.class, "\u01ee;\u03e6;\u053d;\u0391", "\u01ee", "\u03e6", "\u053d", "\u0391"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        CommandData$ArgumentData commandData$ArgumentData = object2;
        Object object2 = object;
        object = commandData$ArgumentData;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{CommandData$ArgumentData.class, "\u01ee;\u03e6;\u053d;\u0391", "\u01ee", "\u03e6", "\u053d", "\u0391"}, object, object2);
    }

    public Class<?> type() {
        long l = a ^ 0x6064BF153542L;
        return this.field602;
    }

    public int index() {
        long l = a ^ 0x774CD32CD67BL;
        return this.field207;
    }

    public CommandData$ArgumentData(int n, String string, Class<?> clazz, boolean bl) {
        CommandData$ArgumentData commandData$ArgumentData;
        boolean bl2 = bl;
        CommandData$ArgumentData commandData$ArgumentData2 = commandData$ArgumentData = this;
        CommandData$ArgumentData commandData$ArgumentData3 = commandData$ArgumentData;
        commandData$ArgumentData3.field207 = n;
        commandData$ArgumentData3.field406 = string;
        commandData$ArgumentData2.field602 = clazz;
        commandData$ArgumentData2.field347 = bl2;
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{CommandData$ArgumentData.class, "\u01ee;\u03e6;\u053d;\u0391", "\u01ee", "\u03e6", "\u053d", "\u0391"}, this);
    }

    public boolean optional() {
        long l = a ^ 0x2BD8EE97667EL;
        return this.field347;
    }

    public String name() {
        long l = a ^ 0x56F9576F929DL;
        return this.field406;
    }

    static {
        CommandData$ArgumentData.a();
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
            case 0 -> 35;
            case 1 -> 45;
            case 2 -> 7;
            case 3 -> 17;
            case 4 -> 8;
            case 5 -> 58;
            case 6 -> 43;
            case 7 -> 3;
            case 8 -> 4;
            case 9 -> 20;
            case 10 -> 12;
            case 11 -> 62;
            case 12 -> 54;
            case 13 -> 25;
            case 14 -> 38;
            case 15 -> 6;
            case 16 -> 56;
            case 17 -> 28;
            case 18 -> 37;
            case 19 -> 42;
            case 20 -> 52;
            case 21 -> 41;
            case 22 -> 33;
            case 23 -> 15;
            case 24 -> 22;
            case 25 -> 16;
            case 26 -> 50;
            case 27 -> 27;
            case 28 -> 21;
            case 29 -> 30;
            case 30 -> 48;
            case 31 -> 57;
            case 32 -> 18;
            case 33 -> 1;
            case 34 -> 49;
            case 35 -> 51;
            case 36 -> 5;
            case 37 -> 19;
            case 38 -> 10;
            case 39 -> 60;
            case 40 -> 31;
            case 41 -> 24;
            case 42 -> 23;
            case 43 -> 11;
            case 44 -> 59;
            case 45 -> 53;
            case 46 -> 61;
            case 47 -> 2;
            case 48 -> 34;
            case 49 -> 26;
            case 50 -> 29;
            case 51 -> 14;
            case 52 -> 39;
            case 53 -> 0;
            case 54 -> 9;
            case 55 -> 36;
            case 56 -> 63;
            case 57 -> 40;
            case 58 -> 32;
            case 59 -> 47;
            case 60 -> 13;
            case 61 -> 55;
            case 62 -> 46;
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
        CommandData$ArgumentData.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "m\u0011GGXfq\u000bE\u001bBra\b\u000e\nEagMC\u0006G~c\rDGi|o\u000eA\u0007NWc\u0017AMkae\u0016M\fDgF\u0002T\b";
        objectArray[1] = "E0\u00010i?N?\u0010\u007f\u0014']8\u00196";
        objectArray[2] = Integer.TYPE;
        CommandData$ArgumentData.c[2] = "java/lang/Integer";
        objectArray[3] = "\u0013\u000f9+\u001b(\u0018\u0000(dv(\u0018\u001d<";
        objectArray[4] = Boolean.TYPE;
        CommandData$ArgumentData.c[4] = "java/lang/Boolean";
        objectArray[5] = "\u00015DBvG\n:U\r\u0017I\u00011QW";
        objectArray[6] = "7!_\u007f\u0004#4+\"\u01a5=s&~C.\u00062`/^";
        objectArray[7] = "@\u0005&7GqC\u000f[\u053e~\"\u0013P6b\u0018sNW:";
        objectArray[8] = "EK6hP\rFAK\u03cdi_\u0012\u0002(?\u0013TO\u001d&";
        Object[] objectArray2 = objectArray;
        objectArray[9] = "d\u0007\u0013NT8g\rn\u039cmh;W\u000bN];uG\r";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandData$ArgumentData.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandData$ArgumentData.b[n] = clazz = Class.forName(c[n]);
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
        Field field = CommandData$ArgumentData.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandData$ArgumentData.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = CommandData$ArgumentData.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandData$ArgumentData.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandData$ArgumentData.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandData$ArgumentData.a(clazz3, string2, clazz2)) != null) {
                    CommandData$ArgumentData.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandData$ArgumentData.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandData$ArgumentData.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandData$ArgumentData.b(414345365603419L, 0L);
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
        Method method = CommandData$ArgumentData.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandData$ArgumentData.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = CommandData$ArgumentData.a(l, l2);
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
                clazz3 = CommandData$ArgumentData.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandData$ArgumentData.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandData$ArgumentData.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandData$ArgumentData.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandData$ArgumentData.b(414345365603419L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandData$ArgumentData.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandData$ArgumentData.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandData$ArgumentData.b(414345365603419L, 0L);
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
            if (c == '\u00f5' || c == 'L' || c == 'q' || c == '\u00fa') {
                field = CommandData$ArgumentData.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f5' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'L' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'q' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandData$ArgumentData.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CommandData$ArgumentData.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/command/CommandData$ArgumentData" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandData$ArgumentData.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

