/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.hud;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class ShortListHudElement$TextAxis
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ ShortListHudElement$TextAxis X;
    public static final /* enum */ ShortListHudElement$TextAxis Y;
    private static final /* synthetic */ ShortListHudElement$TextAxis[] field84;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    static {
        a = RusherhackImpl47.a(2446943715377152652L, 5633048423837023479L, MethodHandles.lookup().lookupClass()).a(219773638980231L);
        long l = a ^ 0x39FF67F94902L;
        b = new Object[16];
        c = new String[16];
        ShortListHudElement$TextAxis.a();
        X = new ShortListHudElement$TextAxis();
        Y = new ShortListHudElement$TextAxis();
        field84 = ShortListHudElement$TextAxis.method30();
    }

    public static ShortListHudElement$TextAxis valueOf(String string) {
        long l = a ^ 0x1853CF83DBEEL;
        return (ShortListHudElement$TextAxis)((Object)ShortListHudElement$TextAxis.a("w", ShortListHudElement$TextAxis.class, (Object)string, (long)-8112477157553363975L, (long)l));
    }

    private ShortListHudElement$TextAxis() {
        int n2 = n;
        ShortListHudElement$TextAxis shortListHudElement$TextAxis = this;
    }

    public static ShortListHudElement$TextAxis[] values() {
        long l = a ^ 0x7F2118CFD489L;
        return (ShortListHudElement$TextAxis[])field84.clone();
    }

    private static /* synthetic */ ShortListHudElement$TextAxis[] method30() {
        long l = a ^ 0x7E3E770C4024L;
        ShortListHudElement$TextAxis[] shortListHudElement$TextAxisArray = new ShortListHudElement$TextAxis[2];
        shortListHudElement$TextAxisArray[3 ^ 3] = X;
        shortListHudElement$TextAxisArray[3 >> 1] = Y;
        return shortListHudElement$TextAxisArray;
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
            case 0 -> 30;
            case 1 -> 20;
            case 2 -> 7;
            case 3 -> 22;
            case 4 -> 9;
            case 5 -> 41;
            case 6 -> 28;
            case 7 -> 36;
            case 8 -> 3;
            case 9 -> 57;
            case 10 -> 17;
            case 11 -> 31;
            case 12 -> 59;
            case 13 -> 44;
            case 14 -> 60;
            case 15 -> 33;
            case 16 -> 62;
            case 17 -> 42;
            case 18 -> 16;
            case 19 -> 49;
            case 20 -> 1;
            case 21 -> 50;
            case 22 -> 47;
            case 23 -> 6;
            case 24 -> 26;
            case 25 -> 24;
            case 26 -> 5;
            case 27 -> 55;
            case 28 -> 2;
            case 29 -> 18;
            case 30 -> 29;
            case 31 -> 54;
            case 32 -> 21;
            case 33 -> 10;
            case 34 -> 37;
            case 35 -> 12;
            case 36 -> 43;
            case 37 -> 51;
            case 38 -> 34;
            case 39 -> 63;
            case 40 -> 4;
            case 41 -> 15;
            case 42 -> 8;
            case 43 -> 46;
            case 44 -> 35;
            case 45 -> 48;
            case 46 -> 27;
            case 47 -> 25;
            case 48 -> 56;
            case 49 -> 45;
            case 50 -> 32;
            case 51 -> 40;
            case 52 -> 38;
            case 53 -> 39;
            case 54 -> 11;
            case 55 -> 0;
            case 56 -> 13;
            case 57 -> 19;
            case 58 -> 58;
            case 59 -> 23;
            case 60 -> 61;
            case 61 -> 53;
            case 62 -> 14;
            default -> 52;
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
        ShortListHudElement$TextAxis.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "9jJP\u0015\t%pH\f\u000f\u001d5s\u0003\u001d\u000b\u00153vYP\u0006\f?6K\u001b\u0006\b#jHP\u000f\t26~\u0016\b\u000e\"TD\r\u00134#|h\u0012\u0002\u00113vYZ3\u0019.ll\u0006\u000e\u000f";
        objectArray[1] = "~z>0\u0016[WC\"*\u0014\u0007MW2)_\u0016I_4,\u0005[DF8l\u0017\u0010DB$0\u0014[MC5l\"\u001dJD%\u000e\u0018\u0006Q~$&4\u0019@[4,\u0005QqS)60\rLEj";
        objectArray[2] = "\u001ea@vu\u0016\u0002{B*o\u0002\u0012x\t;k\n\u0014}Svf\u0013\u0018=U=i\u0007\u0014a\t\nb\r\u0015vU\u001bh\r\u0005v_,";
        objectArray[3] = ".29,nN%=(c\u0013V6:!*";
        objectArray[4] = "Xz@mb;D`B1x/Tc\t |'RfSmq>^&R7y\"D&n-`;CJR*|*Rz";
        objectArray[5] = "y\u001c\u0003\u001f9uP%\u001f\u0005;)J1\u000f\u0006p8N9\t\u0003*uC \u0005C8>C$\u0019\u001f;uJ%\bC\r3M\"\u0018!7(V\u0018\u0019\t\u001b7G=\t\u0003*\u007fv5\u0014\u0019\u001f#K#W";
        objectArray[6] = "&'\u0016]wi-(\u0007\u0012\u001ck9+";
        objectArray[7] = "\u001fi\u001d0Jr\u0014f\f\u007f'r\u0014{\u0018";
        objectArray[8] = "Q;\u0014&\u0001PZ4\u0005i`^Q?\u00013";
        objectArray[9] = "aOdN]ue\u001e04\u0205\rd\u00188P\u000bhh\u0019#Te";
        objectArray[10] = "<\u0012OV\u001d{a^H\bf,\u0005YN\u0017\bg~^\u0014\b^\u0000?\u0001]\b\u0001{8[B^f";
        objectArray[11] = ".F~\u0011A\u0006`\u0003vK9\u001f{YyE~\u000f\u0012\u0000:XK\u0004x[zHPa(_uF^\u001a/\u0005j\u00109]iG=P^\u0013,Og(";
        objectArray[12] = "K\u0015:NZ\u0001\u0018\u0002;T*\u0017q^#_D\\\nYy@\u0012;K\u00060@M@L\\/\u0016*";
        objectArray[13] = "Y\u0000>.\u00160]QjT~HY\u0000>.\u00160]Qj";
        objectArray[14] = "(\u001b\t__`,J]%\u014d\u0018-LUA\t}!MNE";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "Z\u0014<\u000ehf^Eht\u0001\u001eZ\u0014<\u000ehf^Eh";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ShortListHudElement$TextAxis.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                ShortListHudElement$TextAxis.b[n] = clazz = Class.forName(c[n]);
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
        Field field = ShortListHudElement$TextAxis.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ShortListHudElement$TextAxis.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ShortListHudElement$TextAxis.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = ShortListHudElement$TextAxis.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ShortListHudElement$TextAxis.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ShortListHudElement$TextAxis.a(clazz3, string2, clazz2)) != null) {
                    ShortListHudElement$TextAxis.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ShortListHudElement$TextAxis.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ShortListHudElement$TextAxis.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ShortListHudElement$TextAxis.b(600289806817599L, 0L);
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
        Method method = ShortListHudElement$TextAxis.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ShortListHudElement$TextAxis.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ShortListHudElement$TextAxis.a(l, l2);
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
                clazz3 = ShortListHudElement$TextAxis.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ShortListHudElement$TextAxis.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ShortListHudElement$TextAxis.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ShortListHudElement$TextAxis.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ShortListHudElement$TextAxis.b(600289806817599L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ShortListHudElement$TextAxis.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ShortListHudElement$TextAxis.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ShortListHudElement$TextAxis.b(600289806817599L, 0L);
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
            if (c == '\u00d0' || c == '\u00ba' || c == 'V' || c == '\u00aa') {
                field = ShortListHudElement$TextAxis.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d0' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ba' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'V' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ShortListHudElement$TextAxis.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'M' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'w' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ShortListHudElement$TextAxis.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/ShortListHudElement$TextAxis" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ShortListHudElement$TextAxis.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

