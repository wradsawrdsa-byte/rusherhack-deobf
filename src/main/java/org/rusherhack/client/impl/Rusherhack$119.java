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
import java.util.List;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2480;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$147;
import org.rusherhack.client.impl.ExtraTooltips;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$119
extends Rusherhack$147 {
    public final /* synthetic */ ExtraTooltips field387;
    private static final long a = RusherhackImpl47.a(-6946620595830694328L, 3413385386574609452L, MethodHandles.lookup().lookupClass()).a(29336518138304L);
    private static final Object[] g = new Object[45];
    private static final String[] h = new String[45];

    private static /* synthetic */ boolean lambda$new$0(ExtraTooltips object, class_1799 object2) {
        int n;
        block15: {
            block16: {
                long l = a ^ 0x52BF5E6296D6L;
                int n2 = RusherhackImpl33.field535();
                ExtraTooltips module_1A2A56 = object;
                object = object2;
                object2 = module_1A2A56;
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        n = ((Boolean)((ExtraTooltips)object2).field51.getValue()).booleanValue();
                                        if (n2 == 0) break block15;
                                        if (n != 0) {
                                        }
                                        break block16;
                                    }
                                    catch (class_151 class_1512) {
                                        throw Rusherhack$119.a(class_1512);
                                    }
                                    float f = ((Float)((ExtraTooltips)object2).field54.getValue()).floatValue() - 0.0f;
                                    n = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
                                    if (n2 == 0) break block15;
                                }
                                catch (class_151 class_1513) {
                                    throw Rusherhack$119.a(class_1513);
                                }
                                if (n > 0) {
                                }
                                break block16;
                            }
                            catch (class_151 class_1514) {
                                throw Rusherhack$119.a(class_1514);
                            }
                            n = class_2248.method_9503(((class_1799)object).method_7909()) instanceof class_2480;
                            if (n2 == 0) break block15;
                        }
                        catch (class_151 class_1515) {
                            throw Rusherhack$119.a(class_1515);
                        }
                        if (n != 0) {
                        }
                        break block16;
                    }
                    catch (class_151 class_1516) {
                        throw Rusherhack$119.a(class_1516);
                    }
                    return (3 >> 1) != 0;
                }
                catch (class_151 class_1517) {
                    throw Rusherhack$119.a(class_1517);
                }
            }
            n = 0;
        }
        return n != 0;
    }

    public Rusherhack$119(ExtraTooltips object) {
        Rusherhack$119 c_A9F65C = object2;
        Object object2 = object;
        object = c_A9F65C;
        Object object3 = ((Rusherhack$119)object).field387 = object2;
    }

    @Override
    public int string2() {
        int n;
        block15: {
            Rusherhack$119 c_A9F65C;
            block16: {
                int n2;
                block21: {
                    int n3;
                    block20: {
                        int n4;
                        block19: {
                            int n5;
                            block17: {
                                class_2248 class_22482;
                                block18: {
                                    long l = a ^ 0x9D426EACD06L;
                                    n5 = RusherhackImpl33.field535();
                                    Rusherhack$119 c_A9F65C2 = c_A9F65C = class_22482;
                                    class_22482 = class_2248.method_9503(c_A9F65C2.field361().method_7909());
                                    try {
                                        try {
                                            try {
                                                n = ((Boolean)c_A9F65C2.field387.field118.getValue()).booleanValue();
                                                if (n5 == 0) break block15;
                                                if (n == 0) break block16;
                                            }
                                            catch (class_151 class_1512) {
                                                throw Rusherhack$119.a(class_1512);
                                            }
                                            n = class_22482 instanceof class_2480;
                                            if (n5 == 0) break block15;
                                        }
                                        catch (class_151 class_1513) {
                                            throw Rusherhack$119.a(class_1513);
                                        }
                                        if (n != 0) {
                                        }
                                        break block16;
                                    }
                                    catch (class_151 class_1514) {
                                        throw Rusherhack$119.a(class_1514);
                                    }
                                    n3 = ((class_2480)class_22482).method_26403().field_16011;
                                    try {
                                        n4 = class_22482.equals(class_2246.field_10603);
                                        if (n5 == 0) break block17;
                                        if (n4 != 0) {
                                        }
                                        break block18;
                                    }
                                    catch (class_151 class_1515) {
                                        throw Rusherhack$119.a(class_1515);
                                    }
                                    n2 = n3 = class_2246.field_10268.method_26403().field_16011;
                                    break block21;
                                }
                                n4 = class_22482.equals(class_2246.field_10268);
                            }
                            try {
                                try {
                                    if (n5 == 0) break block19;
                                    if (n4 != 0) {
                                    }
                                    break block20;
                                }
                                catch (class_151 class_1516) {
                                    throw Rusherhack$119.a(class_1516);
                                }
                                n4 = class_2246.field_10603.method_26403().field_16011;
                            }
                            catch (class_151 class_1517) {
                                throw Rusherhack$119.a(class_1517);
                            }
                        }
                        n3 = n4;
                    }
                    n2 = n3;
                }
                return ColorUtils.transparency(n2, c_A9F65C.field387.invoke131.getAlpha());
            }
            n = c_A9F65C.field387.invoke131.getValueRGB();
        }
        return n;
    }

    @Override
    public List<class_1799> method57() {
        long l = a ^ 0x682969BBA09BL;
        return ItemUtils.getContainerItemsFromStack(this.field361());
    }

    @Override
    public float field487() {
        long l = a ^ 0x6BE44F668F3DL;
        return ((Float)this.field387.field54.getValue()).floatValue();
    }

    static {
        Rusherhack$119.c();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (h[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 54;
            case 1 -> 58;
            case 2 -> 47;
            case 3 -> 43;
            case 4 -> 48;
            case 5 -> 55;
            case 6 -> 42;
            case 7 -> 0;
            case 8 -> 12;
            case 9 -> 61;
            case 10 -> 51;
            case 11 -> 33;
            case 12 -> 29;
            case 13 -> 41;
            case 14 -> 22;
            case 15 -> 35;
            case 16 -> 14;
            case 17 -> 6;
            case 18 -> 37;
            case 19 -> 62;
            case 20 -> 5;
            case 21 -> 59;
            case 22 -> 16;
            case 23 -> 2;
            case 24 -> 27;
            case 25 -> 57;
            case 26 -> 15;
            case 27 -> 8;
            case 28 -> 28;
            case 29 -> 3;
            case 30 -> 32;
            case 31 -> 44;
            case 32 -> 23;
            case 33 -> 50;
            case 34 -> 1;
            case 35 -> 7;
            case 36 -> 46;
            case 37 -> 21;
            case 38 -> 25;
            case 39 -> 13;
            case 40 -> 40;
            case 41 -> 52;
            case 42 -> 19;
            case 43 -> 38;
            case 44 -> 63;
            case 45 -> 11;
            case 46 -> 9;
            case 47 -> 31;
            case 48 -> 39;
            case 49 -> 56;
            case 50 -> 49;
            case 51 -> 26;
            case 52 -> 34;
            case 53 -> 24;
            case 54 -> 53;
            case 55 -> 17;
            case 56 -> 45;
            case 57 -> 20;
            case 58 -> 18;
            case 59 -> 10;
            case 60 -> 4;
            case 61 -> 36;
            case 62 -> 60;
            default -> 30;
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
        Rusherhack$119.h[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = g;
        g[0] = "8fI2-R$|Kn7F4\u007f\u0000\u007f3N2zZ26J'x\u0000\u0360";
        objectArray[1] = "U\u0013@\u007f]\u000bU\u0013W#Q\u0004OXW=Q\u0011H)\u0005f\t[";
        objectArray[2] = "HR{\u001bp&THyGj2DK2Vn:BNh\u001bc#N\u000eiAk?T\u000eUAg>rTuYq";
        objectArray[3] = "q\u001a[@\u001d*o\u0012A\u000f\u007f6h\u000f";
        objectArray[4] = "\u00158\u0001op\u0005\t\"\u00033j\u0011\u0019!H\"n\u0019\u001f$\u0012ok\u001d\n&H\u04ac";
        objectArray[5] = "J\u001fPoe\u0018V\u0005R3\u007f\fF\u0006\u0019\"x\u001f@CD$c\u0019L\u0003PoY\u0018H\u000fR3D\bQ\u0019^/p";
        objectArray[6] = "^L\u0001kJBBV\u00037PVRUH&WET\u0010\u0015 LCXP\u0001kkREJ\u000f+_";
        objectArray[7] = "Gy'$'vLv6kFxG}21";
        objectArray[8] = "\u0016\\ArEw\nFC._c\u001aE\b?[k\u001c@Rr^o\tB\b\u0547";
        objectArray[9] = "\fzo\u000eZF\u0007u~A2F\tzm";
        objectArray[10] = Float.TYPE;
        Rusherhack$119.h[10] = "java/lang/Float";
        objectArray[11] = "\u0012G]\u000bD]\u0012GJWHR\b\fJIHG\u000f}\u001b\u0017\u001d\u0002";
        objectArray[12] = "Dlo\f2:DlxP>5^'xN> YV)\u0010kk";
        objectArray[13] = "\u0001\u0012\u001d-fK\u0001\u0012\nqjD\u001bY\nojQ\u001c(Z59\u0012";
        objectArray[14] = Integer.TYPE;
        Rusherhack$119.h[14] = "java/lang/Integer";
        objectArray[15] = "\u0016\u001aBS\u0010\u007f\u0016\u001aU\u000f\u001cp\fQU\u0011\u001ce\u000b \u0007HL";
        objectArray[16] = "BvTn#,^lV298No\u001d#=0HjGn0)D*@%%-DjTn\u00126AkA\u00134-Ym]'";
        objectArray[17] = "\u0014+~v\u007fX\u0014+i*sW\u000e`i4sB\t\u0011;o+\u0003";
        objectArray[18] = "94!2gE2;0}\u000bF<922'";
        objectArray[19] = Boolean.TYPE;
        Rusherhack$119.h[19] = "java/lang/Boolean";
        objectArray[20] = "?\u0013fT@\r#\td\bZ\u00193\n/\u0019]\n5Or\u001fF\f9\u000ffTp\u0017?\rd\u001b\\+5\u0015u\u0013\\\u001f";
        objectArray[21] = "z\\b7@rz\\ukL}`\u0017uuLhgf$-\u0015+";
        objectArray[22] = "_ddC\u0018{C~f\u001f\u0002oS}-\u000e\u0005|U8v\u0019\u0003bC8@\u0002\u0006aBCw\u0004\u0006}";
        objectArray[23] = "l%shP2lj|7\"\u00aeWy{=S$g+ 6E";
        objectArray[24] = "\u0016o\u001a\u001a1\u0011\u0010sA\u0013\tBH{G\u0007^\u0015\u0011(\u001bP\t\u001cD-^\u00138@Ng\u001e";
        objectArray[25] = "C8PF\u0010U\u001f2\u001a\u0006h\u0001\u001e)\u000b\\\u00043IkW\u0003SdB?U\u0001\u000e\t\r.\u0017Fh";
        objectArray[26] = ";\u0011iD=k;\u0006-8\u049e\u0015`\u0011cC#uj\u0004hTS";
        objectArray[27] = "\\\u0002/wo8Y]{r\n+bRm6z)\u001aWw~5B\u000bA-|a:\u000e[e3\n";
        objectArray[28] = "7Af@9q7R*\u0004P}0V\u0013\u001b(r4*k\r`i-Ja\u0018k~]";
        objectArray[29] = "J\f\u0002\u0006a}L\u0010Y\u000fY.\u0014\u0018_\u001b\u000eyMO\u0005GYp\u0018NF\u000fh,\u0012\u0004\u0006";
        objectArray[30] = "9nc3q\t9!ll\u0003\u0096\u0002ck=o\nl2; d";
        objectArray[31] = "v4F@y\u0007,<ZW\u001a\t'1~[~\u001b'M\u001d\f+\u0014+2QY`\u0018J";
        objectArray[32] = "+#S:u&.|\u0007?\u0010\u039e\u0015!Zp~.q!\u0015\u007f!";
        objectArray[33] = "/LLr5E/_\u00006\\I([.$8[(}?\u0007\\\u00177\u0017\u000b=<\u001d\"\u001c\u001cM";
        objectArray[34] = "Bkyu:G\rz;2\\D\u0012l##\u000b\u0013M9~v\\\u001b\u00011<?<\u0011\u0014:+";
        objectArray[35] = "\u0010bH*7\fLh\u0002jOXMs\u00130#j\u00112KlOW^m\n1/@I2IW\u007fP\u001br\u000bf#ZQ2s";
        objectArray[36] = ":|)7}n:3&h\u000f\u0548\u0001'se0cb'`)t";
        objectArray[37] = "Z\u0017\u0006d^)T\u001c\u0007/c{V\tX3\nwo\u0007X#\u000e\u0011]\u0000@?_~^\u000e\u0006%c";
        objectArray[38] = "u\u0017]\u0019\u0006du\u0000\u0019e\u03c5\u001a&X\t\u0002Qb!\u000e[\u0015h";
        objectArray[39] = "E-(<)\u0007\u0018(a9R\u001a\u0011/\u001124\t\u00152<8(4\u0000>?.\u001c\u000f\u001b6\u0001);\u001e\u001fSch<\u0012E+d>n\u0005|i5k6\b\u0000)k%5u";
        objectArray[40] = "\u001b\u0002R\b\u000ez\u001bM]W|\u014c ^Z]\rl\u0010\f\u0001V\u001b";
        objectArray[41] = "\u0000t1m\fT_''(}K\u0003685\u0011yTtdjF._ fh\u001bC\u00101$/}";
        objectArray[42] = "\"\u0015J,r\u0005%\u0012\u0015dC\u001a6\u0016M/;\u000f6\u0012M?2f}\r\u001b/3\u0006w\u0018\u00108CW>OP$#]+DGTr\u0014|\u0004[4x\u0001w\u0013+";
        objectArray[43] = "`D%5\u000bE0\u001dx`vA:@+ (F:Z/\\I\u0011/\u001b89\u0017H!\u001aB";
        Object[] objectArray2 = objectArray;
        objectArray[44] = "9uBZ?[>#\u0010M\u0006Fm4LZjt?y\u0014\f\u0006I~*U[f^iu\u0016=";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$119.i(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$119.g[n] = clazz = Class.forName(h[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = Rusherhack$119.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$119.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = Rusherhack$119.i(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = h[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$119.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$119.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$119.e(clazz3, string2, clazz2)) != null) {
                    Rusherhack$119.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$119.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$119.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$119.j(525509051387179L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Rusherhack$119.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$119.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = Rusherhack$119.i(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = h[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$119.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$119.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$119.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$119.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$119.j(525509051387179L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$119.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$119.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$119.j(525509051387179L, 0L);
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

    private static MethodHandle c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'g' || c == '\u00aa' || c == '\u00dd' || c == 'W') {
                field = Rusherhack$119.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'g' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00aa' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$119.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'M' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'P' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Rusherhack$119.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$119" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$119.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
}

