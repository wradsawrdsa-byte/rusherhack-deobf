/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.command.arg;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_151;
import net.minecraft.class_2248;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class BlockReference
/* [decompilation] original superclass was java.lang.Record */ {
    private final class_2248[] string64;
    private final String field567;
    private static int field22;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{BlockReference.class, "\u027a;\u04f7", "\u027a", "\u04f7"}, this);
    }

    public String description() {
        long l = a ^ 0x5A31DD1209CAL;
        return this.field567;
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{BlockReference.class, "\u027a;\u04f7", "\u027a", "\u04f7"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        BlockReference blockReference = object2;
        Object object2 = object;
        object = blockReference;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{BlockReference.class, "\u027a;\u04f7", "\u027a", "\u04f7"}, object, object2);
    }

    public static String $(String string) {
        long l = a ^ 0x15E6E1AE6B3EL;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (3 & 5);
        char[] cArray = new char[n];
        int n3 = 5 << 4 ^ (2 ^ 5);
        int unused0 = (2 ^ 5) << 4 ^ (2 ^ 5);
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ (2 ^ 5) << (3 >> 1);
        try {
            while (true) {
                try {
                    if (n4 < 0) break;
                    int n6 = n2--;
                    cArray[n6] = (char)(string2.charAt(n6) ^ n5);
                    if (n2 < 0) break;
                }
                catch (class_151 class_1512) {
                    throw BlockReference.a(class_1512);
                }
                int n7 = n2--;
                cArray[n7] = (char)(string2.charAt(n7) ^ n3);
                n4 = n2;
            }
        }
        catch (class_151 class_1513) {
            throw BlockReference.a(class_1513);
        }
        return new String(cArray);
    }

    public BlockReference(class_2248 object) {
        long l = a ^ 0x3ADE73B7322EL;
        BlockReference blockReference = object2;
        Object object2 = object;
        object = blockReference;
        class_2248[] class_2248Array = new class_2248[4 ^ 5];
        class_2248Array[2 & 5] = object2;
        int n = BlockReference.field78();
        try {
            if (!Setting.string87()) {
                BlockReference.string31(++n);
            }
        }
        catch (class_151 class_1512) {
            throw BlockReference.a(class_1512);
        }
    }

    public class_2248[] blocks() {
        long l = a ^ 0x2011EB549B58L;
        return this.string64;
    }

    public BlockReference(class_2248[] class_2248Array, String object) {
        BlockReference blockReference = object2;
        Object object2 = object;
        Object object3 = object = blockReference;
        ((BlockReference)object3).string64 = class_2248Array;
        ((BlockReference)object3).field567 = object2;
    }

    public static void string31(int n) {
        field22 = n;
    }

    public static int invoke59() {
        return field22;
    }

    public static int field78() {
        int n = BlockReference.invoke59();
        try {
            if (n == 0) {
                return 78;
            }
        }
        catch (class_151 class_1512) {
            throw BlockReference.a(class_1512);
        }
        return 0;
    }

    static {
        a = RusherhackImpl47.a(-2044298713706738523L, 3258979653770864054L, MethodHandles.lookup().lookupClass()).a(210204078747336L);
        long l = a ^ 0xE0B16C270CAL;
        b = new Object[18];
        c = new String[18];
        BlockReference.a();
        if (BlockReference.field78() == 0) {
            BlockReference.string31(101);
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
            case 0 -> 53;
            case 1 -> 25;
            case 2 -> 50;
            case 3 -> 10;
            case 4 -> 15;
            case 5 -> 9;
            case 6 -> 37;
            case 7 -> 13;
            case 8 -> 60;
            case 9 -> 42;
            case 10 -> 8;
            case 11 -> 30;
            case 12 -> 24;
            case 13 -> 35;
            case 14 -> 4;
            case 15 -> 26;
            case 16 -> 56;
            case 17 -> 1;
            case 18 -> 54;
            case 19 -> 57;
            case 20 -> 18;
            case 21 -> 58;
            case 22 -> 40;
            case 23 -> 29;
            case 24 -> 11;
            case 25 -> 2;
            case 26 -> 33;
            case 27 -> 63;
            case 28 -> 12;
            case 29 -> 34;
            case 30 -> 7;
            case 31 -> 5;
            case 32 -> 17;
            case 33 -> 20;
            case 34 -> 52;
            case 35 -> 0;
            case 36 -> 19;
            case 37 -> 61;
            case 38 -> 48;
            case 39 -> 36;
            case 40 -> 49;
            case 41 -> 21;
            case 42 -> 59;
            case 43 -> 28;
            case 44 -> 14;
            case 45 -> 27;
            case 46 -> 62;
            case 47 -> 16;
            case 48 -> 51;
            case 49 -> 38;
            case 50 -> 43;
            case 51 -> 3;
            case 52 -> 23;
            case 53 -> 31;
            case 54 -> 41;
            case 55 -> 6;
            case 56 -> 39;
            case 57 -> 45;
            case 58 -> 44;
            case 59 -> 32;
            case 60 -> 22;
            case 61 -> 46;
            case 62 -> 55;
            default -> 47;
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
        BlockReference.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "w\nx\u0006Cfk\u0010zZYr{\u00131K]z}\u0016k\u0006PcqVyMPgm\nz\u0006R|u\u0015~FU=y\nx\u0006s\u007fw\u001btzTu}\nzFRv";
        objectArray[1] = Integer.TYPE;
        BlockReference.c[1] = "java/lang/Integer";
        objectArray[2] = Void.TYPE;
        BlockReference.c[2] = "java/lang/Void";
        objectArray[3] = "2`(\u0011cV\u0004E(\u0011t\n\bJ2Zt\u0014\b_5+%J]\u0014}";
        objectArray[4] = "\u0003X(3C8\bW9|> \u001bP05";
        objectArray[5] = Character.TYPE;
        BlockReference.c[5] = "java/lang/Character";
        objectArray[6] = "25+O#T25<\u0013/[(~<\r/N/\u000fnT\u007f";
        objectArray[7] = "'htS-\u0010;rv\u000f7\u0004+q=\u001e0\u0017-4`\u0018+\u0011!ttS\f\u0000<nz\u00138";
        objectArray[8] = Boolean.TYPE;
        BlockReference.c[8] = "java/lang/Boolean";
        objectArray[9] = "8K\u0010'\u007f03D\u0001h\u001e>8O\u00052";
        objectArray[10] = " `6l\f)!#']\u0178[ga';Z<y#2]";
        objectArray[11] = "\u0012\u0015HISqD\u0013\u001aKh#H\u0002\u0002k\u0014HRQ\u0000DX/L\u0013\u0015\"TpY\u0017BO\u00023UPx";
        objectArray[12] = "2\u0011Wo}93RF^rK3WR5k2>P\u0004:\u001bwrFU.bzu\u0010Z^";
        objectArray[13] = "?\u0003M~)Ui\u0005\u001f|\u0012\bh\u001b\u0012irl\u007fG\u0005s\"\u000ba\u0005\u0010\u0015";
        objectArray[14] = "g\u0003\u0017!37f@\u0006\u0010\u01d6E \u0002\u0006ve\">@\u0013\u0010l(e\\\u0010z>+cE~";
        objectArray[15] = "F 1pD!Gc A\u0250SA}c(S3\u0007'#<";
        objectArray[16] = "8g\u000f}\u0001\u0012ne\u0011km\u03aa\u0004)Qt\u000b\u0000b'\u0016h\rq";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "\t\b14N\\\bK \u0005\u04d7.\u000eMhn\u0013\u0017XK:l";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = BlockReference.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                BlockReference.b[n] = clazz = Class.forName(c[n]);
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
        Field field = BlockReference.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = BlockReference.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = BlockReference.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockReference.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockReference.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockReference.a(clazz3, string2, clazz2)) != null) {
                    BlockReference.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockReference.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockReference.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockReference.b(697962748669027L, 0L);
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
        Method method = BlockReference.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = BlockReference.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = BlockReference.a(l, l2);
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
                clazz3 = BlockReference.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockReference.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockReference.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockReference.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockReference.b(697962748669027L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockReference.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockReference.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockReference.b(697962748669027L, 0L);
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
            if (c == '\u00a4' || c == 'p' || c == '\u00ce' || c == '\u00a2') {
                field = BlockReference.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a4' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'p' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ce' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = BlockReference.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'C' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ba' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = BlockReference.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/command/arg/BlockReference" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(BlockReference.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

