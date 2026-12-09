/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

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
import org.rusherhack.client.impl.render.FontRendererImpl;
import org.rusherhack.local.LocalAccess;

public final class Render$29
/* [decompilation] original superclass was java.lang.Record */ {
    private final int field497;
    private final int field285;
    private final double field69;
    private final int decrypt4;
    private final double invoke46;
    private final int field562;
    private final double field443;
    private final double field258;
    private static final Render$29 string135;
    private final double field394;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private boolean method38() {
        int n;
        block10: {
            block11: {
                long l = a ^ 0x1878A9B7449DL;
                String[] stringArray = FontRendererImpl.field485();
                try {
                    try {
                        try {
                            try {
                                n = this.field497;
                                if (stringArray == null) break block10;
                                if (n > 0) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw Render$29.a(class_1512);
                            }
                            n = this.decrypt4;
                            if (stringArray == null) break block10;
                        }
                        catch (class_151 class_1513) {
                            throw Render$29.a(class_1513);
                        }
                        if (n > 0) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw Render$29.a(class_1514);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_1515) {
                    throw Render$29.a(class_1515);
                }
            }
            n = 0;
        }
        return n != 0;
    }

    public int field59() {
        long l = a ^ 0x7C7DE1DA7B3FL;
        return this.decrypt4;
    }

    public double field398() {
        long l = a ^ 0x61178916400CL;
        return this.invoke46;
    }

    public double field24() {
        long l = a ^ 0x40974DC909CBL;
        return this.field258;
    }

    private Render$29(int n, int n2, int n3, int n4, double d, double d2, double d3, double d4, double d5) {
        Render$29 c_FA591D;
        int n5 = n4;
        Render$29 c_FA591D2 = c_FA591D = this;
        Render$29 c_FA591D3 = c_FA591D;
        Render$29 c_FA591D4 = c_FA591D;
        Render$29 c_FA591D5 = c_FA591D;
        c_FA591D.field562 = n;
        c_FA591D5.field285 = n2;
        c_FA591D5.field497 = n3;
        c_FA591D4.decrypt4 = n5;
        c_FA591D4.field69 = d;
        c_FA591D3.invoke46 = d2;
        c_FA591D3.field394 = d3;
        c_FA591D2.field258 = d4;
        c_FA591D2.field443 = d5;
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{Render$29.class, "\u04ee;\u0269;\u048c;\u01fd;\u010c;\u022a;\u03d6;\u0246;\u0420", "\u04ee", "\u0269", "\u048c", "\u01fd", "\u010c", "\u022a", "\u03d6", "\u0246", "\u0420"}, this);
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{Render$29.class, "\u04ee;\u0269;\u048c;\u01fd;\u010c;\u022a;\u03d6;\u0246;\u0420", "\u04ee", "\u0269", "\u048c", "\u01fd", "\u010c", "\u022a", "\u03d6", "\u0246", "\u0420"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        Render$29 c_FA591D = object2;
        Object object2 = object;
        object = c_FA591D;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{Render$29.class, "\u04ee;\u0269;\u048c;\u01fd;\u010c;\u022a;\u03d6;\u0246;\u0420", "\u04ee", "\u0269", "\u048c", "\u01fd", "\u010c", "\u022a", "\u03d6", "\u0246", "\u0420"}, object, object2);
    }

    static {
        a = RusherhackImpl47.a(-3054515608066610899L, -8185344744819723859L, MethodHandles.lookup().lookupClass()).a(60403702391272L);
        b = new Object[18];
        c = new String[18];
        Render$29.a();
        int n = 3 >> 2;
        string135 = new Render$29(n, n, 3 ^ 3, n, 0.0, 0.0, 0.0, 0.0, 0.0);
    }

    public double method9() {
        long l = a ^ 0x22D1BBC30CAFL;
        return this.field69;
    }

    public int field592() {
        long l = a ^ 0x58B6721EAAE3L;
        return this.field562;
    }

    public int field565() {
        long l = a ^ 0x4F5678DC2A08L;
        return this.field285;
    }

    public double invoke90() {
        long l = a ^ 0x13D277C2B0B2L;
        return this.field443;
    }

    public double field193() {
        long l = a ^ 0x3A16E0CE1035L;
        return this.field394;
    }

    public int decrypt9() {
        long l = a ^ 0x636E2686BBAEL;
        return this.field497;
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
            case 0 -> 62;
            case 1 -> 15;
            case 2 -> 38;
            case 3 -> 0;
            case 4 -> 56;
            case 5 -> 24;
            case 6 -> 25;
            case 7 -> 54;
            case 8 -> 28;
            case 9 -> 49;
            case 10 -> 21;
            case 11 -> 37;
            case 12 -> 48;
            case 13 -> 53;
            case 14 -> 5;
            case 15 -> 19;
            case 16 -> 27;
            case 17 -> 14;
            case 18 -> 40;
            case 19 -> 31;
            case 20 -> 3;
            case 21 -> 63;
            case 22 -> 51;
            case 23 -> 50;
            case 24 -> 55;
            case 25 -> 36;
            case 26 -> 58;
            case 27 -> 34;
            case 28 -> 39;
            case 29 -> 32;
            case 30 -> 59;
            case 31 -> 45;
            case 32 -> 4;
            case 33 -> 29;
            case 34 -> 12;
            case 35 -> 57;
            case 36 -> 60;
            case 37 -> 46;
            case 38 -> 9;
            case 39 -> 61;
            case 40 -> 22;
            case 41 -> 18;
            case 42 -> 8;
            case 43 -> 43;
            case 44 -> 20;
            case 45 -> 47;
            case 46 -> 33;
            case 47 -> 35;
            case 48 -> 13;
            case 49 -> 30;
            case 50 -> 17;
            case 51 -> 52;
            case 52 -> 2;
            case 53 -> 44;
            case 54 -> 10;
            case 55 -> 7;
            case 56 -> 11;
            case 57 -> 26;
            case 58 -> 1;
            case 59 -> 6;
            case 60 -> 42;
            case 61 -> 16;
            case 62 -> 41;
            default -> 23;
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
        Render$29.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "?7=_LB#-?\u0003VV3.t\u0012R^5+._WZ )t\u0003[Y4 (_\u0201";
        objectArray[1] = Double.TYPE;
        Render$29.c[1] = "java/lang/Double";
        objectArray[2] = "=G2@h7!]0\u001cr#1^{\rv+7[!@s/\"Y{\u001c\u007f,6P'@\u0200";
        objectArray[3] = "x\u0005Q\u0019^\u0010\r%Z\u0016O_p=I\u0011F\u0016\u0018";
        objectArray[4] = Integer.TYPE;
        Render$29.c[4] = "java/lang/Integer";
        objectArray[5] = "\u0007\u000e*qsX\u0007\u000e=-\u007fW\u001dE=3\u007fB\u001a4oj/";
        objectArray[6] = "K\u0000/sb\u001f@\u000f><\u0003\u0011K\u0004:f";
        objectArray[7] = "{i4\u0016BSh~;s\u0411!!31\u0013\u0000G(\u007fp\u001f";
        objectArray[8] = "\u0016\r]\u00164Q\u0005\u001aRs\u04cb#N]\r\u0014rS\n\u0006\f\u0018";
        objectArray[9] = "\\\u000b\u000b4{^O\u001c\u0004Q\u03de,\u0006Q\u000e19J\u000f\u001dO=";
        objectArray[10] = "z2d0;'\u007fsx2_\u0430Cw9:n-,,w`&U";
        objectArray[11] = "K\u0016\u000exX{X\u0001\u0001\u001d\u01d6\t\u0013F^z\u001eyW\u001d_v";
        objectArray[12] = "\\_\u0002;NWOH\r^\u04d3%\u0004\u000fR9\bU@TS5";
        objectArray[13] = "\rr^@v\u0001\u001eeQ%\u026csU\"\u000eB0\u0003\u0011y\u000fN";
        objectArray[14] = "O\fF\u001d\u001c\u000b\\\u001bIx\u0163y\u0015VC\u0018^\u001f\u001c\u001a\u0002\u0014";
        objectArray[15] = "4K\u001a\u0000Ep'\\\u0015e\u0270\u0002n\u0011\u001f\u0005\u0007dg]^\t";
        objectArray[16] = "\u0003v;^\u001bu\u0010a4;\u0242\u0007Y,>[YaP`\u007fW";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "\u0019\u001b\f\u007f2\u0011\n\f\u0003\u001a cA\u000fJywX\u0018\u0014\txIX\u0005\tP$r\u0001\u001eJQ\u001a";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Render$29.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Render$29.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Render$29.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Render$29.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Render$29.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Render$29.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Render$29.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Render$29.a(clazz3, string2, clazz2)) != null) {
                    Render$29.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Render$29.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Render$29.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Render$29.b(490520959612822L, 0L);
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
        Method method = Render$29.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Render$29.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Render$29.a(l, l2);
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
                clazz3 = Render$29.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Render$29.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Render$29.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Render$29.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Render$29.b(490520959612822L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Render$29.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Render$29.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Render$29.b(490520959612822L, 0L);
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
            if (c == '\u00fe' || c == '\u00e1' || c == 'r' || c == '\u00c1') {
                field = Render$29.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fe' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e1' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'r' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Render$29.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'v' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'P' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Render$29.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/Render$29" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Render$29.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

