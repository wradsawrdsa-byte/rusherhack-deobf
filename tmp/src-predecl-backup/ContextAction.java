/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window.context;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ContextAction
/* [decompilation] original superclass was java.lang.Record */ {
    private final String string21;
    private final Runnable field555;
    private static String field179;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public String name() {
        long l = a ^ 0x48C711690F2FL;
        return this.string21;
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{ContextAction.class, "\u0137;\u04e0", "\u0137", "\u04e0"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{ContextAction.class, "\u0137;\u04e0", "\u0137", "\u04e0"}, this);
    }

    public ContextAction(String string, Runnable object) {
        long l = a ^ 0x45198DAEAB41L;
        String string2 = ContextAction.field509();
        ContextAction contextAction = object2;
        Object object2 = object;
        Object object3 = object = contextAction;
        ((ContextAction)object3).string21 = string;
        ((ContextAction)object3).field555 = object2;
        if (string2 == null) {
            boolean bl;
            try {
                bl = !Setting.string87();
            }
            catch (class_151 class_1512) {
                throw ContextAction.a(class_1512);
            }
            Setting.field206(bl);
        }
    }

    @Override
    public final boolean equals(Object object) {
        ContextAction contextAction = object2;
        Object object2 = object;
        object = contextAction;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{ContextAction.class, "\u0137;\u04e0", "\u0137", "\u04e0"}, object, object2);
    }

    public static String $(String string) {
        long l = a ^ 0x67C742A61355L;
        String string2 = string;
        int n = 3 & 5;
        int n2 = string2.length();
        int n3 = n2 - (4 ^ 5);
        char[] cArray = new char[n2];
        int n4 = 5 << 3 ^ 3 >> 1;
        int unused0 = 5 << 4 ^ n << n;
        int n5 = n3;
        int n6 = (2 ^ 5) << 4 ^ (4 ^ 5);
        try {
            while (true) {
                try {
                    if (n5 < 0) break;
                    int n7 = n3--;
                    cArray[n7] = (char)(string2.charAt(n7) ^ n6);
                    if (n3 < 0) break;
                }
                catch (class_151 class_1512) {
                    throw ContextAction.a(class_1512);
                }
                int n8 = n3--;
                cArray[n8] = (char)(string2.charAt(n8) ^ n4);
                n5 = n3;
            }
        }
        catch (class_151 class_1513) {
            throw ContextAction.a(class_1513);
        }
        return new String(cArray);
    }

    public Runnable action() {
        long l = a ^ 0xF9CF55412DEL;
        return this.field555;
    }

    public static void D(String string) {
        field179 = string;
    }

    public static String field509() {
        return field179;
    }

    static {
        a = RusherhackImpl47.a(5401854494340259177L, 1904932749173863042L, MethodHandles.lookup().lookupClass()).a(108198760723619L);
        long l = a ^ 0x1518B2F518C9L;
        b = new Object[19];
        c = new String[19];
        ContextAction.a();
        if (ContextAction.field509() == null) {
            ContextAction.D("Wjf0Gc");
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
            case 0 -> 3;
            case 1 -> 29;
            case 2 -> 56;
            case 3 -> 30;
            case 4 -> 13;
            case 5 -> 5;
            case 6 -> 43;
            case 7 -> 20;
            case 8 -> 1;
            case 9 -> 26;
            case 10 -> 59;
            case 11 -> 4;
            case 12 -> 48;
            case 13 -> 34;
            case 14 -> 39;
            case 15 -> 54;
            case 16 -> 17;
            case 17 -> 25;
            case 18 -> 18;
            case 19 -> 6;
            case 20 -> 49;
            case 21 -> 36;
            case 22 -> 33;
            case 23 -> 23;
            case 24 -> 12;
            case 25 -> 14;
            case 26 -> 61;
            case 27 -> 0;
            case 28 -> 7;
            case 29 -> 42;
            case 30 -> 21;
            case 31 -> 45;
            case 32 -> 50;
            case 33 -> 53;
            case 34 -> 55;
            case 35 -> 47;
            case 36 -> 35;
            case 37 -> 52;
            case 38 -> 8;
            case 39 -> 44;
            case 40 -> 19;
            case 41 -> 24;
            case 42 -> 31;
            case 43 -> 11;
            case 44 -> 41;
            case 45 -> 60;
            case 46 -> 16;
            case 47 -> 22;
            case 48 -> 40;
            case 49 -> 2;
            case 50 -> 57;
            case 51 -> 51;
            case 52 -> 38;
            case 53 -> 28;
            case 54 -> 32;
            case 55 -> 63;
            case 56 -> 15;
            case 57 -> 27;
            case 58 -> 10;
            case 59 -> 37;
            case 60 -> 62;
            case 61 -> 58;
            case 62 -> 46;
            default -> 9;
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
        ContextAction.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = ")fT\u0004v25|VXl&%\u007f\u001dIk5#:@Op3/zT\u0004W\"2`ZDc";
        objectArray[1] = Boolean.TYPE;
        ContextAction.c[1] = "java/lang/Boolean";
        objectArray[2] = "?4\u0014%d##.\u0016y~73-]hz?5(\u0007%w&9h\u0006b8!9(\u0017dax3)\u001d\u007fs.$h0dx\"5>\u0007Ju\"9)\u001d";
        objectArray[3] = "\u0014|\u0013\n2s\u0014|\u0004V>|\u000e7\u0004H>i\tFV\u0011n";
        objectArray[4] = "#2Q-{R(=@b\u0006J;:I+";
        objectArray[5] = Void.TYPE;
        ContextAction.c[5] = "java/lang/Void";
        objectArray[6] = "{*[\u0017\u000f\u0018p%JXs\u0001\u007f%L\u0014M\u0011";
        objectArray[7] = Integer.TYPE;
        ContextAction.c[7] = "java/lang/Integer";
        objectArray[8] = Character.TYPE;
        ContextAction.c[8] = "java/lang/Character";
        objectArray[9] = "\r\bxs`\u001d\u0006\u0007i<\u0001\u0013\r\fmf";
        objectArray[10] = "Q\u0013\u001de9l\u0003\u0017@;@\u016dhHIz/l\u0013\u000b\u001f>#";
        objectArray[11] = "\u001cUTx\n\bNQ\t&s\u049d%\u000e\u0000g\u001c\b^MV#\u00106";
        objectArray[12] = "%sI\u007fl\u0004f%\rsR\u0014~uKY.\u007f#&_/i\u001dx\"\r(RA$!\u0000*;F.mI\u0010";
        objectArray[13] = ":lLF'^y:\bJ\u0019Ale[Uy%<9Z\u0016\"Gg=\b\u0011\u0019";
        objectArray[14] = "uL~-~\u0006gM@\u01f0\u001eG6\u001e~i\u007f\u0010gI*\u0014%\u0005c\u0006+z~\u0001hL@";
        objectArray[15] = "Ju D\u001d:Xt\u001e\u03a6}{\t' \u0000\u001c,Xpt}";
        objectArray[16] = ".3mI\u0007\u001b|70\u0017~\u04cd\u0017o<\u0012\u0019Ik>7QE";
        objectArray[17] = "n~A? *<z\u001caYXW%\u0015 6*,fCd:\u0014le\u0013)2z7a\u0018cY";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "*9B6gLx=\u001fh\u001e\u001b\u0013c\u0019ms\u0015)(\u0015 br)9E<yHb5\b-\u001e";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ContextAction.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                ContextAction.b[n] = clazz = Class.forName(c[n]);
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
        Field field = ContextAction.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ContextAction.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ContextAction.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = ContextAction.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ContextAction.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ContextAction.a(clazz3, string2, clazz2)) != null) {
                    ContextAction.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ContextAction.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ContextAction.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ContextAction.b(672485901577597L, 0L);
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
        Method method = ContextAction.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ContextAction.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ContextAction.a(l, l2);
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
                clazz3 = ContextAction.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ContextAction.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ContextAction.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ContextAction.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ContextAction.b(672485901577597L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ContextAction.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ContextAction.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ContextAction.b(672485901577597L, 0L);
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
            if (c == '\u00e0' || c == '\u00c6' || c == 'l' || c == '\u00fd') {
                field = ContextAction.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e0' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c6' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'l' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ContextAction.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'n' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ContextAction.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/context/ContextAction" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ContextAction.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

