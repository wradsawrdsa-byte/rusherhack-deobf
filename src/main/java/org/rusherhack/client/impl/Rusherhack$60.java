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
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.Nametags;
import org.rusherhack.client.impl.NullSettingImpl;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$60
extends NullSettingImpl {
    public final /* synthetic */ Nametags field156;
    private static final long a = RusherhackImpl47.a(-2348951366638335171L, 4370344978775289443L, MethodHandles.lookup().lookupClass()).a(184647517963044L);
    private static final Object[] p = new Object[27];
    private static final String[] q = new String[27];

    public Rusherhack$60(Nametags globals) {
        Rusherhack$60 c_5A0180 = jsonSerializable;
        JsonSerializable jsonSerializable = globals;
        globals = c_5A0180;
        ((Rusherhack$60)globals).field156 = jsonSerializable;
    }

    @Override
    public boolean f(class_1297 object) {
        boolean bl;
        block17: {
            block18: {
                String string;
                block15: {
                    block16: {
                        long l = a ^ 0x3DF05250A157L;
                        string = Search.field608();
                        Rusherhack$60 c_5A0180 = object2;
                        Object object2 = object;
                        object = c_5A0180;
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
                                        throw Rusherhack$60.a(class_1512);
                                    }
                                    bl = Globals.mc.field_1690.method_31044().method_31034();
                                    if (string == null) break block15;
                                }
                                catch (class_151 class_1513) {
                                    throw Rusherhack$60.a(class_1513);
                                }
                                if (bl) {
                                }
                                break block16;
                            }
                            catch (class_151 class_1514) {
                                throw Rusherhack$60.a(class_1514);
                            }
                            return (3 & 4) != 0;
                        }
                        catch (class_151 class_1515) {
                            throw Rusherhack$60.a(class_1515);
                        }
                    }
                    bl = object2 instanceof class_1531;
                }
                try {
                    try {
                        if (string == null) break block17;
                        if (bl) {
                        }
                        break block18;
                    }
                    catch (class_151 class_1516) {
                        throw Rusherhack$60.a(class_1516);
                    }
                    return (Boolean)((Rusherhack$60)object).field156.invoke33.getValue();
                }
                catch (class_151 class_1517) {
                    throw Rusherhack$60.a(class_1517);
                }
            }
            bl = super.f((class_1297)object2);
        }
        return bl;
    }

    static {
        Rusherhack$60.f();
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
            case 0 -> 53;
            case 1 -> 36;
            case 2 -> 31;
            case 3 -> 32;
            case 4 -> 63;
            case 5 -> 13;
            case 6 -> 12;
            case 7 -> 6;
            case 8 -> 0;
            case 9 -> 28;
            case 10 -> 60;
            case 11 -> 24;
            case 12 -> 56;
            case 13 -> 38;
            case 14 -> 11;
            case 15 -> 7;
            case 16 -> 19;
            case 17 -> 52;
            case 18 -> 51;
            case 19 -> 46;
            case 20 -> 45;
            case 21 -> 8;
            case 22 -> 20;
            case 23 -> 22;
            case 24 -> 16;
            case 25 -> 3;
            case 26 -> 10;
            case 27 -> 55;
            case 28 -> 43;
            case 29 -> 29;
            case 30 -> 34;
            case 31 -> 14;
            case 32 -> 27;
            case 33 -> 5;
            case 34 -> 58;
            case 35 -> 35;
            case 36 -> 44;
            case 37 -> 41;
            case 38 -> 21;
            case 39 -> 9;
            case 40 -> 30;
            case 41 -> 42;
            case 42 -> 4;
            case 43 -> 23;
            case 44 -> 62;
            case 45 -> 18;
            case 46 -> 25;
            case 47 -> 1;
            case 48 -> 39;
            case 49 -> 49;
            case 50 -> 57;
            case 51 -> 33;
            case 52 -> 47;
            case 53 -> 54;
            case 54 -> 40;
            case 55 -> 61;
            case 56 -> 15;
            case 57 -> 2;
            case 58 -> 50;
            case 59 -> 26;
            case 60 -> 17;
            case 61 -> 59;
            case 62 -> 37;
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
        Rusherhack$60.q[n3] = new String(cArray);
        return n3;
    }

    private static void f() {
        Object[] objectArray = p;
        p[0] = "*h\u001f}i\u00166r\u001d!s\u0002&qV0w\n t\f}r\u000e5vV\u016a";
        objectArray[1] = ";%V\u0004x\u0012;%AXt\u001d!nAFt\b&\u001f\u0013\u001f$";
        objectArray[2] = "%]'yk\"9G%%q6)Dn4u>/A4yp::Cn\u054d";
        objectArray[3] = "\u0003\tnW\u0011d\u001f\u0013l\u000b\u000bp\u000f\u0010'\u001a\fc\tUz\u001c\u0017e\u0005\u0015nW0t\u0018\u000f`\u0017\u0004";
        objectArray[4] = "A$\u0000sT<J+\u0011<52A \u0015f";
        objectArray[5] = "}\u0010\u0016@b\u0018}\u0010\u0001\u001cn\u0017g[\u0001\u0002n\u0002`*S\\6F";
        objectArray[6] = Boolean.TYPE;
        Rusherhack$60.q[6] = "java/lang/Boolean";
        objectArray[7] = "{N=4WOgT?hM[wWtyISqR.4LWdPt\u036a";
        objectArray[8] = "dPwLL\u0007o_f\u00031\u001f|XoJ";
        objectArray[9] = "\u0002\u001bC\u0011y\u0011\u0002\u001bTMu\u001e\u0018PTSu\u000b\u001f!\u0004\u000e$";
        objectArray[10] = "0f34/Y0f$h#V*-$v#C-\\t+w";
        objectArray[11] = "6`\\I\u007f6=oM\u0006\u001353mOI?";
        objectArray[12] = "`:i\u001d\u007f\u0002| kAe\u0016l# Pb\u0005jf}Vy\u0003f&i\u001dO\u0018`$kRc$j<zZc\u0010";
        objectArray[13] = "\u001b\u001d^\b=L\u001b\u001dIT1C\u0001VIJ1V\u0006'\u001f\u0012i\u001d";
        objectArray[14] = "Lx(\u001d~OPb*Ad[@aaP`SFd;\u001dmJJ$\b_cXBf<";
        objectArray[15] = "@!Vde\u007f\u0000+\u000f|\u0006j\u001f4SqQ=@h\u000f\u001d94@(Yfz`\u0002)";
        objectArray[16] = "K\u0001[Wi\u0019\n\u000fFH\u0011H\u001cXOYxD%VOI|\"GEI^rP\u001eFML\u0011";
        objectArray[17] = "uR^7\u000bh!\u0002NG\u001f\u0015k\\\r+Ne|[JG\u0004q T\f7\u0013vg8";
        objectArray[18] = "RP&\\K\u0007\u0006\u00006,\u01acz\u0007G\"NJ\u0010\u0005QvN";
        objectArray[19] = "W%\u0017-=\b\b8W}V\u001a\u000082+2\b\u0000DW.o\u0019]5]~:\u0004m";
        objectArray[20] = "\u0012\u000e:\bC,\u0010\u0018n\b?\u01ed+C)\u0015\u000e)\u001a\u0013:\rA";
        objectArray[21] = "H\u001b=)\u0002>H\u0005\")z5\u0014\u00070,\u0016\u0007BBhpFPE\u00012!\u0019\"\u001c\u000263z";
        objectArray[22] = "_}(nsv\u001fwqv\u0010h\fy)p|ZX8w/\u00106\u0002b9vk0\u001f;2\u0017";
        objectArray[23] = "%TT\u0000#k*_\u0010\u001aG5'eQ\u0005&)/\u001e\u0011\u000f\u007f1";
        objectArray[24] = "IWlko_OJ5`\u000eI\u000bIb\u007fu$IX2w>UC\bgj\u000e\u0018\bVax|A\u000bRs\u001b";
        objectArray[25] = "\u000f^Q\u0012Ai^BM_/\u051f3\u0012UAO-\u0002HZN\u0017P";
        Object[] objectArray2 = objectArray;
        objectArray[26] = "A3C\u000f\bb\u0002g\u0001\u000ef|\u0013\u007f\u001d\u0019\nNE:EBZ\u0019Oc\u0010\u001c\u001ewO}\u000f\u001cf";
    }

    private static Class v(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$60.u(l, l2);
            object = p[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$60.p[n] = clazz = Class.forName(q[n]);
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
        Field field = Rusherhack$60.k(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$60.l(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field w(long l, long l2) {
        int n = Rusherhack$60.u(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            String string = q[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$60.v(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$60.v(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$60.k(clazz3, string2, clazz2)) != null) {
                    Rusherhack$60.p[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$60.l(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$60.p[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$60.v(341461502398582L, 0L);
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
        Method method = Rusherhack$60.k(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$60.l(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method x(long l, long l2) {
        int n = Rusherhack$60.u(l, l2);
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
                clazz3 = Rusherhack$60.v(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$60.v(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$60.k(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$60.p[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$60.v(341461502398582L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$60.l(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$60.p[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$60.v(341461502398582L, 0L);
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
            if (c == 'v' || c == '\u00ee' || c == '\u00df' || c == '\u00e5') {
                field = Rusherhack$60.w(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'v' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ee' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00df' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$60.x(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'L' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ba' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$60.f(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite g(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$60" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$60.class, "f", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T f(Object... args) { return null; }
    static <T> T g(Object... args) { return null; }
}

