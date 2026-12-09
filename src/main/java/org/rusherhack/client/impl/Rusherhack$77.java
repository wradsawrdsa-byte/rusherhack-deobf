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
import net.minecraft.class_1531;
import net.minecraft.class_1674;
import net.minecraft.class_1676;
import net.minecraft.class_1678;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Aura;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.NullSettingImpl;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$77
extends NullSettingImpl {
    public final /* synthetic */ Aura field356;
    private static final long a = RusherhackImpl47.a(-232147908511620081L, 1137369963575742851L, MethodHandles.lookup().lookupClass()).a(186606747050248L);
    private static final Object[] p = new Object[18];
    private static final String[] q = new String[18];

    @Override
    public boolean f(class_1297 object) {
        boolean bl;
        block27: {
            block28: {
                int[] nArray;
                block25: {
                    block26: {
                        long l = a ^ 0x3835F632878L;
                        nArray = AutoTotem.field156();
                        Rusherhack$77 c_72A448 = object2;
                        Object object2 = object;
                        object = c_72A448;
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                bl = ((class_1297)object2).method_5805();
                                                if (nArray != null) break block25;
                                                if (!bl) break block26;
                                            }
                                            catch (class_151 class_1512) {
                                                throw Rusherhack$77.a(class_1512);
                                            }
                                            bl = object2 instanceof class_1531;
                                            if (nArray != null) break block25;
                                        }
                                        catch (class_151 class_1513) {
                                            throw Rusherhack$77.a(class_1513);
                                        }
                                        if (bl) {
                                        }
                                        break block26;
                                    }
                                    catch (class_151 class_1514) {
                                        throw Rusherhack$77.a(class_1514);
                                    }
                                    bl = (Boolean)((Rusherhack$77)object).field356.field602.getValue();
                                    if (nArray != null) break block25;
                                }
                                catch (class_151 class_1515) {
                                    throw Rusherhack$77.a(class_1515);
                                }
                                if (bl) {
                                }
                                break block26;
                            }
                            catch (class_151 class_1516) {
                                throw Rusherhack$77.a(class_1516);
                            }
                            return (4 ^ 5) != 0;
                        }
                        catch (class_151 class_1517) {
                            throw Rusherhack$77.a(class_1517);
                        }
                    }
                    bl = object2 instanceof class_1676;
                }
                try {
                    if (nArray != null) break block27;
                    if (!bl) break block28;
                }
                catch (class_151 class_1518) {
                    throw Rusherhack$77.a(class_1518);
                }
                class_1676 class_16762 = (class_1676)object2;
                try {
                    try {
                        try {
                            try {
                                bl = class_16762 instanceof class_1678;
                                if (nArray != null) break block27;
                                if (bl) break block28;
                            }
                            catch (class_151 class_1519) {
                                throw Rusherhack$77.a(class_1519);
                            }
                            bl = class_16762 instanceof class_1674;
                            if (nArray != null) break block27;
                        }
                        catch (class_151 class_15110) {
                            throw Rusherhack$77.a(class_15110);
                        }
                        if (!bl) {
                        }
                        break block28;
                    }
                    catch (class_151 class_15111) {
                        throw Rusherhack$77.a(class_15111);
                    }
                    return (3 ^ 3) != 0;
                }
                catch (class_151 class_15112) {
                    throw Rusherhack$77.a(class_15112);
                }
            }
            bl = super.f((class_1297)object2);
        }
        return bl;
    }

    public Rusherhack$77(Aura globals) {
        Rusherhack$77 c_72A448 = jsonSerializable;
        JsonSerializable jsonSerializable = globals;
        globals = c_72A448;
        ((Rusherhack$77)globals).field356 = jsonSerializable;
    }

    static {
        Rusherhack$77.f();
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
            case 0 -> 57;
            case 1 -> 19;
            case 2 -> 53;
            case 3 -> 47;
            case 4 -> 48;
            case 5 -> 52;
            case 6 -> 17;
            case 7 -> 56;
            case 8 -> 18;
            case 9 -> 16;
            case 10 -> 20;
            case 11 -> 61;
            case 12 -> 13;
            case 13 -> 4;
            case 14 -> 41;
            case 15 -> 11;
            case 16 -> 30;
            case 17 -> 5;
            case 18 -> 60;
            case 19 -> 22;
            case 20 -> 3;
            case 21 -> 37;
            case 22 -> 9;
            case 23 -> 49;
            case 24 -> 35;
            case 25 -> 34;
            case 26 -> 63;
            case 27 -> 43;
            case 28 -> 55;
            case 29 -> 54;
            case 30 -> 8;
            case 31 -> 15;
            case 32 -> 2;
            case 33 -> 40;
            case 34 -> 7;
            case 35 -> 28;
            case 36 -> 58;
            case 37 -> 59;
            case 38 -> 51;
            case 39 -> 27;
            case 40 -> 36;
            case 41 -> 31;
            case 42 -> 38;
            case 43 -> 46;
            case 44 -> 33;
            case 45 -> 24;
            case 46 -> 0;
            case 47 -> 10;
            case 48 -> 14;
            case 49 -> 62;
            case 50 -> 42;
            case 51 -> 25;
            case 52 -> 39;
            case 53 -> 12;
            case 54 -> 50;
            case 55 -> 6;
            case 56 -> 26;
            case 57 -> 29;
            case 58 -> 1;
            case 59 -> 45;
            case 60 -> 44;
            case 61 -> 23;
            case 62 -> 21;
            default -> 32;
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
        Rusherhack$77.q[n3] = new String(cArray);
        return n3;
    }

    private static void f() {
        Object[] objectArray = p;
        p[0] = "M{2^\u007f Qa0\u0002e4Ab{\u0013b'G'&\u0015y!Kg2^^0V}<\u001ej";
        objectArray[1] = "M@{R\u001d6FOj\u001d|8MDnG";
        objectArray[2] = "\b8\u0016\u00124[\u0014\"\u0014N.O\u0004!__*G\u0002$\u0005\u0012/C\u0017&_\u011e";
        objectArray[3] = ":\u001fq_Hv:\u001ff\u0003Dy Tf\u001dDl'%4D\u0014";
        objectArray[4] = "s\u000bpfwbx\u0004a)\u001bav\u0006cf7";
        objectArray[5] = Boolean.TYPE;
        Rusherhack$77.q[5] = "java/lang/Boolean";
        objectArray[6] = "5O<yWc5O+%[l/\u0004+;[y(uye\u0003=";
        objectArray[7] = "+\u0019<&an7\u0003>z{z'\u0000uk\u007fr!\u0005/&zv4\u0007u\u01f8";
        objectArray[8] = "FQVD\u001e+ZKT\u0018\u0004?JH\u001f\t\u0003,L\rB\u000f\u0018*@MVD.1FOT\u000b\u0002\rLWE\u0003\u00029";
        objectArray[9] = "x\u0017j\u000fd\u0013d\rhS~\u0007t\u000e#Bz\u000fr\u000by\u000f\u007f\u000bg\t#\u018c";
        objectArray[10] = "q{";
        objectArray[11] = "\u0010(TsH\u001eAt\tnu\u0006LwQr\u001c\nuyQb\u0018l\u0010a\t&E\u0016Pu\u0005.u";
        objectArray[12] = "13\t \u0007-}mS%{9`+X=\u0017\u000b0g\u0000g{g|k\u0001j\u0001'hg\tZ";
        objectArray[13] = " agNk+`86\u001a\r\u0577\u001dl(\u000fqzp09\u0004n";
        objectArray[14] = "u\u0019\u0007Wt1!\u001d\u0005\r\r\u019bKL\u0012E3`*\n\bSm\u0001";
        objectArray[15] = "\u0013k#Fg\nA*>=e\u001eS\u000b.Yw\u001e/lwF{\u000e@e:Xrs";
        objectArray[16] = ")\u000b[U\f'/\u0013\b\u0010l5\u0010JS\u0011Qf}\u0015XW\u0017\\*@\u001eQV1uKX\u0017l";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "`\"Pd\f\u0015f:\u0003!l\u03fdYdXmT\b0$\u0001<\u0000";
    }

    private static Class v(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$77.u(l, l2);
            object = p[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$77.p[n] = clazz = Class.forName(q[n]);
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
        Field field = Rusherhack$77.k(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$77.l(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field w(long l, long l2) {
        int n = Rusherhack$77.u(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            String string = q[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$77.v(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$77.v(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$77.k(clazz3, string2, clazz2)) != null) {
                    Rusherhack$77.p[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$77.l(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$77.p[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$77.v(126398884394257L, 0L);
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
        Method method = Rusherhack$77.k(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$77.l(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method x(long l, long l2) {
        int n = Rusherhack$77.u(l, l2);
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
                clazz3 = Rusherhack$77.v(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$77.v(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$77.k(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$77.p[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$77.v(126398884394257L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$77.l(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$77.p[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$77.v(126398884394257L, 0L);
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
            if (c == '\u00fd' || c == '\u00d3' || c == 'y' || c == '\u00ce') {
                field = Rusherhack$77.w(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'y' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$77.x(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'b' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$77.f(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite g(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$77" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$77.class, "f", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T f(Object... args) { return null; }
    static <T> T g(Object... args) { return null; }
}

