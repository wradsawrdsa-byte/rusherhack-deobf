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
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1533;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.ESP;
import org.rusherhack.client.impl.NullSettingImpl;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$69
extends NullSettingImpl {
    public final /* synthetic */ ESP string54;
    private static final long a = RusherhackImpl47.a(7108665567516981768L, 2234767137297381853L, MethodHandles.lookup().lookupClass()).a(193198965875733L);
    private static final Object[] p = new Object[27];
    private static final String[] q = new String[27];

    public Rusherhack$69(ESP globals) {
        Rusherhack$69 c_61525E = jsonSerializable;
        JsonSerializable jsonSerializable = globals;
        globals = c_61525E;
        ((Rusherhack$69)globals).string54 = jsonSerializable;
    }

    @Override
    public boolean f(class_1297 object) {
        boolean bl;
        block17: {
            block18: {
                String string;
                block15: {
                    block16: {
                        long l = a ^ 0x3423D9A3841CL;
                        string = Search.field608();
                        Rusherhack$69 c_61525E = object2;
                        Object object2 = object;
                        object = c_61525E;
                        try {
                            try {
                                try {
                                    try {
                                        bl = ((class_1297)object2).equals(Globals.mc.method_1560());
                                        if (string == null) break block15;
                                        if (bl) {
                                        }
                                        break block16;
                                    }
                                    catch (class_151 class_1512) {
                                        throw Rusherhack$69.a(class_1512);
                                    }
                                    bl = Globals.mc.field_1690.method_31044().method_31034();
                                    if (string == null) break block15;
                                }
                                catch (class_151 class_1513) {
                                    throw Rusherhack$69.a(class_1513);
                                }
                                if (bl) {
                                }
                                break block16;
                            }
                            catch (class_151 class_1514) {
                                throw Rusherhack$69.a(class_1514);
                            }
                            return (3 ^ 3) != 0;
                        }
                        catch (class_151 class_1515) {
                            throw Rusherhack$69.a(class_1515);
                        }
                    }
                    bl = object2 instanceof class_1533;
                }
                try {
                    try {
                        if (string == null) break block17;
                        if (bl) {
                        }
                        break block18;
                    }
                    catch (class_151 class_1516) {
                        throw Rusherhack$69.a(class_1516);
                    }
                    return (Boolean)((Rusherhack$69)object).string54.field283.getValue();
                }
                catch (class_151 class_1517) {
                    throw Rusherhack$69.a(class_1517);
                }
            }
            bl = super.f((class_1297)object2);
        }
        return bl;
    }

    static {
        Rusherhack$69.f();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int u(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (q[n3] != null) {
            return n3;
        }
        Object object = p[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 24;
            case 1 -> 14;
            case 2 -> 57;
            case 3 -> 12;
            case 4 -> 38;
            case 5 -> 61;
            case 6 -> 37;
            case 7 -> 2;
            case 8 -> 35;
            case 9 -> 19;
            case 10 -> 32;
            case 11 -> 42;
            case 12 -> 22;
            case 13 -> 13;
            case 14 -> 33;
            case 15 -> 7;
            case 16 -> 39;
            case 17 -> 49;
            case 18 -> 43;
            case 19 -> 62;
            case 20 -> 25;
            case 21 -> 45;
            case 22 -> 8;
            case 23 -> 11;
            case 24 -> 52;
            case 25 -> 34;
            case 26 -> 26;
            case 27 -> 59;
            case 28 -> 28;
            case 29 -> 15;
            case 30 -> 46;
            case 31 -> 40;
            case 32 -> 17;
            case 33 -> 44;
            case 34 -> 36;
            case 35 -> 16;
            case 36 -> 20;
            case 37 -> 51;
            case 38 -> 56;
            case 39 -> 50;
            case 40 -> 10;
            case 41 -> 60;
            case 42 -> 5;
            case 43 -> 30;
            case 44 -> 47;
            case 45 -> 18;
            case 46 -> 23;
            case 47 -> 3;
            case 48 -> 4;
            case 49 -> 0;
            case 50 -> 6;
            case 51 -> 58;
            case 52 -> 1;
            case 53 -> 31;
            case 54 -> 63;
            case 55 -> 41;
            case 56 -> 53;
            case 57 -> 54;
            case 58 -> 9;
            case 59 -> 55;
            case 60 -> 48;
            case 61 -> 29;
            case 62 -> 21;
            default -> 27;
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
        Rusherhack$69.q[n3] = new String(cArray);
        return n3;
    }

    private static void f() {
        Object[] objectArray = p;
        p[0] = "7w'\u0015<s+m%I&g;nnX!t=+3^:r1k'\u0015\u001dc,q)U)";
        objectArray[1] = "XUqYe\u001bSZ`\u0016\u0004\u0015XQdL";
        objectArray[2] = "^\u001e\u0000(6JB\u0004\u0002t,^R\u0007Ie(VT\u0002\u0013(-RA\u0000I\u01d7";
        objectArray[3] = "iF4GUMu\\6\u001bOYe_}\nHJc\u001a \fSLoZ4GeWiX6\bIkc@'\u0000I_";
        objectArray[4] = "\u001eO\u001e+\u0001T\u001eO\tw\r[\u0004\u0004\ti\rN\u0003u[7U\n";
        objectArray[5] = Boolean.TYPE;
        Rusherhack$69.q[5] = "java/lang/Boolean";
        objectArray[6] = "\u0001\u001f,\u0018\u0010\u0013\u001d\u0005.D\n\u0007\r\u0006eU\u000e\u000f\u000b\u0003?\u0018\u000b\u000b\u001e\u0001e\u0346";
        objectArray[7] = "Az\u001c\u0000zyJu\rO\u0007aYr\u0004\u0006";
        objectArray[8] = "#0oG.\u0010?*m\u001b4\u0004/)&\n0\f),|G5\b<.&\u057d";
        objectArray[9] = "\u000e'W\u001b\\)\u000e'@GP&\u0014l@YP3\u0013\u001d\u0010\u0004\u0001";
        objectArray[10] = "Bu\u0012W\u007fmBu\u0005\u000bsbX>\u0005\u0015sw_OUH'";
        objectArray[11] = "\u000f?4o\u0017\u000b\u00040% {\b\n2'oW";
        objectArray[12] = "\u0014[7\u0006<r\u0014[ Z0}\u000e\u0010 D0h\tar\u001d`";
        objectArray[13] = "I{F\f\u0000|I{QP\fsS0QN\ffTA\u0007\u0016T-";
        objectArray[14] = "a\u0015`;5&}\u000fbg/2m\f)v+:k\ts;&#gI@y(1o\u000bt";
        objectArray[15] = "s}O#\u001bk2\"X7}\u0208N!Y%\r~*eG?\u000f";
        objectArray[16] = "\u000eH*z\tp^C\u007f(xlQGr|/;\u000e\u001b.\u0010GiIMynF`Q\u001a";
        objectArray[17] = "umI\u0013es84B\u000b[z\"2T\u00062v\u001b<T\u00166\u0010~0\u000b\u00158i''^\u0011[";
        objectArray[18] = "Hq~!~-\t.i5\u00188u$h~g6K+}8jQE{=;\u007foJn{6\u0018";
        objectArray[19] = "\u000e\u0018|z\u0004pVM)J\u0019p\u0012xx.\u000bpn_( Oo\r\u0019{;v";
        objectArray[20] = "\u000e$po\u0004NJ:jmm\u02447q-$\bFE+\u007ffS";
        objectArray[21] = "\u00109Q/\u00110M(\f&/iL$TyC[\u001aa\f%\u0013\f\u001a=\u000f`LuC*Zd/";
        objectArray[22] = "2\n!67Nb\u0001tdFYa\u0014};*k5U#dF\u0007`\u0014w=zUh\u0005x\\";
        objectArray[23] = "mK\u001c]\u001d\u0006x\u0007\u0000C'\u0007oz\\Y\u001b\bu\b\fRNZ";
        objectArray[24] = "Ac|e4\u0002\u0013kmjUS\u0003rik.>\u00036j6']Eeq\u000fn[Aqcv7L\u0014u\u0000";
        objectArray[25] = "W\u00067U\u000b\u0017\u0010\u001e&\u0015f\u0536kQxW\u001e\u0000W\u001c$W\u0000y";
        Object[] objectArray2 = objectArray;
        objectArray[26] = "ZYc2ym[P{e\u0016v\bNz2zD^\u000b\"i*\u0013TS\u007fd(/\tB\"m\u0016";
    }

    private static Class v(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$69.u(l, l2);
            object = p[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$69.p[n] = clazz = Class.forName(q[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field k(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field l(Class clazz, String string, Class clazz2) {
        Field field = Rusherhack$69.k(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$69.l(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field w(long l, long l2) {
        int n = Rusherhack$69.u(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            String string = q[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$69.v(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$69.v(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$69.k(clazz3, string2, clazz2)) != null) {
                    Rusherhack$69.p[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$69.l(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$69.p[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$69.v(73451286559006L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method k(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method l(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Rusherhack$69.k(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$69.l(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method x(long l, long l2) {
        int n = Rusherhack$69.u(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = q[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$69.v(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$69.v(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$69.k(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$69.p[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$69.v(73451286559006L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$69.l(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$69.p[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$69.v(73451286559006L, 0L);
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

    private static MethodHandle f(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cf' || c == '\u00e3' || c == 'S' || c == 'y') {
                field = Rusherhack$69.w(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cf' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'S' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$69.x(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'l' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object f(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Rusherhack$69.f(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite g(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$69" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$69.class, "f", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T f(Object... args) { return null; }
    static <T> T g(Object... args) { return null; }
}

