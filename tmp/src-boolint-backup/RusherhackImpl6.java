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
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.PanelItemBaseImpl;
import org.rusherhack.client.impl.ResizeableWindow$2;
import org.rusherhack.client.impl.RusherhackImpl41;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.local.LocalAccess;

/*
 * Signature claims super is org.rusherhack.client.impl.\u0501<org.rusherhack.core.setting.BooleanSetting>, not org.rusherhack.client.impl.RusherhackImpl41 - discarding signature.
 */
public final class RusherhackImpl6
extends RusherhackImpl41 {
    private static final long j = RusherhackImpl47.a(1733462361919140421L, 2570892909932255982L, MethodHandles.lookup().lookupClass()).a(23438547074688L);
    private static final Object[] l = new Object[19];
    private static final String[] m = new String[19];

    @Override
    public boolean field461() {
        long l = j ^ 0x2882011B9AEDL;
        return (Boolean)((BooleanSetting)this.field144).getValue();
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        int n2;
        block13: {
            RusherhackImpl6 c_23D10B;
            int n3;
            block14: {
                boolean bl;
                BooleanSetting booleanSetting;
                block15: {
                    block16: {
                        long l = j ^ 0x6FC3CFE3B779L;
                        boolean bl2 = ResizeableWindow$2.invoke86();
                        n3 = n;
                        c_23D10B = this;
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                n2 = c_23D10B.field339(d, d2);
                                                if (!bl2) break block13;
                                                if (n2 == 0) break block14;
                                            }
                                            catch (class_151 class_1512) {
                                                throw RusherhackImpl6.a(class_1512);
                                            }
                                            n2 = n3;
                                            if (!bl2) break block13;
                                        }
                                        catch (class_151 class_1513) {
                                            throw RusherhackImpl6.a(class_1513);
                                        }
                                        if (n2 == 0) {
                                        }
                                        break block14;
                                    }
                                    catch (class_151 class_1514) {
                                        throw RusherhackImpl6.a(class_1514);
                                    }
                                    booleanSetting = (BooleanSetting)c_23D10B.field144;
                                    bl = (Boolean)((BooleanSetting)c_23D10B.field144).getValue();
                                    if (!bl2) break block15;
                                }
                                catch (class_151 class_1515) {
                                    throw RusherhackImpl6.a(class_1515);
                                }
                                if (bl) break block16;
                            }
                            catch (class_151 class_1516) {
                                throw RusherhackImpl6.a(class_1516);
                            }
                            bl = (4 ^ 5) != 0;
                            break block15;
                        }
                        catch (class_151 class_1517) {
                            throw RusherhackImpl6.a(class_1517);
                        }
                    }
                    bl = false;
                }
                booleanSetting.setValue(bl);
                return (2 ^ 3) != 0;
            }
            n2 = super.mouseClicked(d, d2, n3) ? 1 : 0;
        }
        return n2 != 0;
    }

    public RusherhackImpl6(PanelBase<?> panelBase, PanelItemBaseImpl c_007646, BooleanSetting c_A80DA6) {
        RusherhackImpl6 c_23D10B = c_A80DA62;
        RusherhackImpl41<Object> c_A80DA62 = c_A80DA6;
        c_A80DA6 = c_23D10B;
        c_A80DA6(panelBase, c_007646, c_A80DA62);
    }

    static {
        RusherhackImpl6.j();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int G(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (m[n3] != null) {
            return n3;
        }
        Object object = RusherhackImpl6.l[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 52;
            case 1 -> 46;
            case 2 -> 36;
            case 3 -> 4;
            case 4 -> 11;
            case 5 -> 17;
            case 6 -> 45;
            case 7 -> 30;
            case 8 -> 39;
            case 9 -> 62;
            case 10 -> 10;
            case 11 -> 41;
            case 12 -> 40;
            case 13 -> 20;
            case 14 -> 44;
            case 15 -> 12;
            case 16 -> 9;
            case 17 -> 25;
            case 18 -> 21;
            case 19 -> 34;
            case 20 -> 50;
            case 21 -> 32;
            case 22 -> 60;
            case 23 -> 22;
            case 24 -> 16;
            case 25 -> 63;
            case 26 -> 28;
            case 27 -> 53;
            case 28 -> 51;
            case 29 -> 13;
            case 30 -> 61;
            case 31 -> 26;
            case 32 -> 48;
            case 33 -> 23;
            case 34 -> 19;
            case 35 -> 57;
            case 36 -> 8;
            case 37 -> 42;
            case 38 -> 15;
            case 39 -> 54;
            case 40 -> 3;
            case 41 -> 18;
            case 42 -> 59;
            case 43 -> 6;
            case 44 -> 56;
            case 45 -> 49;
            case 46 -> 29;
            case 47 -> 27;
            case 48 -> 31;
            case 49 -> 2;
            case 50 -> 38;
            case 51 -> 58;
            case 52 -> 33;
            case 53 -> 7;
            case 54 -> 24;
            case 55 -> 47;
            case 56 -> 55;
            case 57 -> 0;
            case 58 -> 1;
            case 59 -> 5;
            case 60 -> 43;
            case 61 -> 14;
            case 62 -> 37;
            default -> 35;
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
        RusherhackImpl6.m[n3] = new String(cArray);
        return n3;
    }

    private static void j() {
        Object[] objectArray = l;
        l[0] = "\u0001Nz\u0000-~\u001dTx\\7j\rW3M3b\u000bRi\u00006f\u001eP3\u020d";
        objectArray[1] = Boolean.TYPE;
        RusherhackImpl6.m[1] = "java/lang/Boolean";
        objectArray[2] = "\u00035o\u007f\u0005N\u001f/m#\u001fZ\u000f,&2\u001bR\t)|\u007f\u001eV\u001c+&\u0550";
        objectArray[3] = "X^G[.fDDE\u00074rTG\u000e\u00163aR\u0002S\u0010(g^BG[\u000fvCXI\u001b;";
        objectArray[4] = ",:Pw\fD'5A8mJ,>Eb";
        objectArray[5] = Void.TYPE;
        RusherhackImpl6.m[5] = "java/lang/Void";
        objectArray[6] = "<CL\u0007{~ YN[aj0Z\u0005Jeb6__\u0007`f#]\u0005\u0174";
        objectArray[7] = Double.TYPE;
        RusherhackImpl6.m[7] = "java/lang/Double";
        objectArray[8] = "]Pk|q\u0016V_z3\u001d\u0015X]x|1";
        objectArray[9] = "K*\"\u000e\u0010wW0 R\ncG3kC\u000ekA61\u000e\u000boT4k\u03a6";
        objectArray[10] = "b\u0002\u0000{5lb\u0002\u0017'9cxI\u001799v\u007f8E`i";
        objectArray[11] = "n@g\rH+/@mm\u0468\u0011hQbQ\u0004m*\u0000u\u001dt";
        objectArray[12] = "B\u001d:G\u0004C\u001fFrCn\u01b6{Cp]\u0010X\u0019C.@T";
        objectArray[13] = "\u0010\buh\r\u001cC_i6r\u000bIVod\u001b\u0007pXot\u001fa\u0017Xu5\u0002\u001dU\tbyr";
        objectArray[14] = "^T\"3W}^\n?w1d\t\u0013\u0002$Ub\tog!\fu\u0018\u001e-5_pdT$?\u0001z\u0006\u0006$!M\u001f";
        objectArray[15] = "qv9s//q($7I\"&1\u0019d-0&M|at'7<6u'\"K";
        objectArray[16] = "\u0011>\u0001U-LU#\\B\\\u030e-o\u0006C2JCoXI2q\u0010mBVg\u001f\u00103HV\\HD,\u0005H \n\u0015;I8";
        objectArray[17] = "u,Ik\u001c'&{U5c$\"qJg$4K,^t_*7n\u000fc\u0013Zu,Ik\u001c'&{U5c";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "ze\u0007E\u0016\u000f9o\u000eLt\u0000D!YZO\u001b+oF\u0014\bi{qD\u0013\u0006\u00065n\nTt";
    }

    private static Class H(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl6.G(l, l2);
            object = RusherhackImpl6.l[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl6.l[n] = clazz = Class.forName(m[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field q(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field r(Class clazz, String string, Class clazz2) {
        Field field = RusherhackImpl6.q(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl6.r(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field I(long l, long l2) {
        int n = RusherhackImpl6.G(l, l2);
        Object object = RusherhackImpl6.l[n];
        if (object instanceof String) {
            String string = m[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl6.H(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl6.H(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl6.q(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl6.l[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl6.r(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl6.l[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl6.H(341771876473660L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method q(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method r(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = RusherhackImpl6.q(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl6.r(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method J(long l, long l2) {
        int n = RusherhackImpl6.G(l, l2);
        Object object = RusherhackImpl6.l[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = m[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl6.H(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl6.H(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl6.q(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl6.l[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl6.H(341771876473660L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl6.r(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl6.l[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl6.H(341771876473660L, 0L);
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

    private static MethodHandle i(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'k' || c == 'B' || c == 'J' || c == '\u00c1') {
                field = RusherhackImpl6.I(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'k' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'B' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'J' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl6.J(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ca' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object i(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RusherhackImpl6.i(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl6.class, "i", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T i(Object... args) { return null; }
}

