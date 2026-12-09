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
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.Chams;
import org.rusherhack.client.impl.NullSettingImpl;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$89
extends NullSettingImpl {
    private static final long a = RusherhackImpl47.a(7460067561265253766L, 3337069013739279898L, MethodHandles.lookup().lookupClass()).a(215056493034251L);
    private static final Object[] p = new Object[19];
    private static final String[] q = new String[19];

    @Override
    public boolean f(class_1297 object) {
        boolean bl;
        block10: {
            block11: {
                long l = a ^ 0xFC541923A3AL;
                String string = Search.field608();
                Rusherhack$89 c_8023C9 = object2;
                Object object2 = object;
                object = c_8023C9;
                try {
                    try {
                        try {
                            try {
                                bl = ((class_1297)object2).equals(Globals.mc.method_1560());
                                if (string == null) break block10;
                                if (bl) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw Rusherhack$89.a(class_1512);
                            }
                            bl = Globals.mc.field_1690.method_31044().method_31034();
                            if (string == null) break block10;
                        }
                        catch (class_151 class_1513) {
                            throw Rusherhack$89.a(class_1513);
                        }
                        if (bl) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw Rusherhack$89.a(class_1514);
                    }
                    return (3 >> 2) != 0;
                }
                catch (class_151 class_1515) {
                    throw Rusherhack$89.a(class_1515);
                }
            }
            bl = super.f((class_1297)object2);
        }
        return bl;
    }

    public Rusherhack$89(Chams module_45F40C, String string, String object) {
        Rusherhack$89 c_8023C9 = object2;
        Object object2 = object;
        object = c_8023C9;
    }

    static {
        Rusherhack$89.f();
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
            case 0 -> 6;
            case 1 -> 17;
            case 2 -> 31;
            case 3 -> 20;
            case 4 -> 42;
            case 5 -> 36;
            case 6 -> 32;
            case 7 -> 55;
            case 8 -> 26;
            case 9 -> 54;
            case 10 -> 56;
            case 11 -> 5;
            case 12 -> 28;
            case 13 -> 50;
            case 14 -> 52;
            case 15 -> 11;
            case 16 -> 14;
            case 17 -> 43;
            case 18 -> 25;
            case 19 -> 22;
            case 20 -> 35;
            case 21 -> 49;
            case 22 -> 3;
            case 23 -> 4;
            case 24 -> 38;
            case 25 -> 0;
            case 26 -> 23;
            case 27 -> 48;
            case 28 -> 45;
            case 29 -> 8;
            case 30 -> 29;
            case 31 -> 33;
            case 32 -> 7;
            case 33 -> 37;
            case 34 -> 40;
            case 35 -> 30;
            case 36 -> 1;
            case 37 -> 57;
            case 38 -> 47;
            case 39 -> 63;
            case 40 -> 19;
            case 41 -> 60;
            case 42 -> 16;
            case 43 -> 39;
            case 44 -> 21;
            case 45 -> 34;
            case 46 -> 44;
            case 47 -> 2;
            case 48 -> 24;
            case 49 -> 62;
            case 50 -> 61;
            case 51 -> 9;
            case 52 -> 18;
            case 53 -> 59;
            case 54 -> 12;
            case 55 -> 51;
            case 56 -> 27;
            case 57 -> 46;
            case 58 -> 41;
            case 59 -> 53;
            case 60 -> 15;
            case 61 -> 10;
            case 62 -> 58;
            default -> 13;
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
        Rusherhack$89.q[n3] = new String(cArray);
        return n3;
    }

    private static void f() {
        Object[] objectArray = p;
        p[0] = "ak`\nH\bakwVD\u0007{ wHD\u0012|Q%\u0016\u001cV";
        objectArray[1] = "JyQG[SAv@\b:]J}DR";
        objectArray[2] = Boolean.TYPE;
        Rusherhack$89.q[2] = "java/lang/Boolean";
        objectArray[3] = "\u0004f6\f\u001a\u0006\u0018|4P\u0000\u0012\b\u007f\u007fA\u0004\u001a\u000ez%\f\u0001\u001e\u001bx\u007f\u0352";
        objectArray[4] = "\u0016wz\u0002b\u0001\u001dxkM\u001f\u0019\u000e\u007fb\u0004";
        objectArray[5] = "\u0019}\fs\u001e\r\u0019}\u001b/\u0012\u0002\u00036\u001b1\u0012\u0017\u0004GKlC";
        objectArray[6] = "/cIv\n\"/c^*\u0006-5(^4\u000682Y\u000eiR";
        objectArray[7] = "Pi'q\u007f\u0018Ls%-e\f\\pn<a\u0004Zu4qd\u0000Own\u02d0";
        objectArray[8] = "\u001fWu=-H\u001fWba!G\u0005\u001cb\u007f!R\u0002m0&q";
        objectArray[9] = "@<=?4\u0001@<*c8\u000eZw*}8\u001b]\u0006|%`P";
        objectArray[10] = "\u0007:y\u0001F5\u001b {]\\!\u000b#0LX)\r&j\u0001U0\u0001fYC[\"\t$m";
        objectArray[11] = "$xs*6\u001b#%jmG\u000f~qt|\u0010X!-(\u0010{\u0003\"e!b-\u0019{e";
        objectArray[12] = "hE\u001e\u0017I\n5G\u001c\u0013;\u001aU@GR\u0007\u0003d\u0013S[Ysh\u0019\u001bVKB;\r\u0012\b;";
        objectArray[13] = "F,0*d}\u00135? \u0016w\u00157 )zECrxu*\u0012A4?6phA{$0\u0016";
        objectArray[14] = "(wg\\\u0013p/*~\u001bbo~od\u0001\u000e]*.:^be|w~\t\u0003x-s\u0004";
        objectArray[15] = ";\u000b=1\u000f;9\u0004%b11ok{oRnu\u0011|2K)";
        objectArray[16] = "Zf}\u0006*\u0010G7y|(\bH`}\u0007EH\u0004q&\u000e(A\u000bws||\u000eJq\u007f\u0006|AQw\u0019";
        objectArray[17] = "|y\u0000Z\u0017\u0001!,\u001aPn\u0533Fy\u0004M\u0013\u000163ER\u0000|";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "8\u0010\u001dZ\f7n\nDZ= i\u000e@DQ\u0012?K\u0018\u001f\u0001E:\u0015PGO*o\f_M=";
    }

    private static Class v(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$89.u(l, l2);
            object = p[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$89.p[n] = clazz = Class.forName(q[n]);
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
        Field field = Rusherhack$89.k(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$89.l(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field w(long l, long l2) {
        int n = Rusherhack$89.u(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            String string = q[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$89.v(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$89.v(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$89.k(clazz3, string2, clazz2)) != null) {
                    Rusherhack$89.p[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$89.l(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$89.p[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$89.v(128926427627207L, 0L);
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
        Method method = Rusherhack$89.k(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$89.l(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method x(long l, long l2) {
        int n = Rusherhack$89.u(l, l2);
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
                clazz3 = Rusherhack$89.v(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$89.v(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$89.k(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$89.p[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$89.v(128926427627207L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$89.l(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$89.p[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$89.v(128926427627207L, 0L);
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
            if (c == 'A' || c == 'H' || c == '\u00c0' || c == 'O') {
                field = Rusherhack$89.w(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'A' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$89.x(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ee' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$89.f(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite g(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$89" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$89.class, "f", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T f(Object... args) { return null; }
    static <T> T g(Object... args) { return null; }
}

