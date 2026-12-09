/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.ClickableImpl;
import org.rusherhack.client.impl.RusherhackImpl18;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$156
extends ClickableImpl {
    private boolean field175;
    private float string18;
    private static final long a = RusherhackImpl47.a(-4174540340310129925L, -4956049148625626324L, MethodHandles.lookup().lookupClass()).a(115656021848215L);
    private static final Object[] c = new Object[36];
    private static final String[] e = new String[36];

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void render(RenderContext object, double d, double d2) {
        float f;
        block17: {
            int n;
            int n2;
            boolean bl;
            block15: {
                block16: {
                    ColorSetting colorSetting;
                    block13: {
                        block14: {
                            long l = a ^ 0x18AA9088A81CL;
                            bl = ClickableImpl.invoke88();
                            Rusherhack$156 c_E960F5 = object2;
                            Object object2 = object;
                            Object object3 = object = c_E960F5;
                            object2 = ((ClickableImpl)object3).getRenderer();
                            colorSetting = ((ClickableImpl)object3).invoke32.field228;
                            try {
                                try {
                                    try {
                                        try {
                                            n2 = ((Rusherhack$156)object3).field175;
                                            if (!bl) break block13;
                                            if (n2 == 0) break block14;
                                        }
                                        catch (class_151 class_1512) {
                                            throw Rusherhack$156.a(class_1512);
                                        }
                                        n2 = colorSetting.isRainbow();
                                        if (!bl) break block13;
                                    }
                                    catch (class_151 class_1513) {
                                        throw Rusherhack$156.a(class_1513);
                                    }
                                    if (n2 == 0) break block14;
                                }
                                catch (class_151 class_1514) {
                                    throw Rusherhack$156.a(class_1514);
                                }
                                ((Rusherhack$156)object).field175 = 3 & 4;
                            }
                            catch (class_151 class_1515) {
                                throw Rusherhack$156.a(class_1515);
                            }
                        }
                        n2 = ((Rusherhack$156)object).field175;
                    }
                    try {
                        if (!bl) break block15;
                        if (n2 == 0) break block16;
                    }
                    catch (class_151 class_1516) {
                        throw Rusherhack$156.a(class_1516);
                    }
                    double d3 = ((ClickableImpl)object).invoke32.method16();
                    double d4 = MathUtils.clamp(d - d3, 0.0, ((ClickableImpl)object).invoke116() - 1.0);
                    float f2 = (float)(d4 / ((ClickableImpl)object).invoke116());
                    ((Rusherhack$156)object).string18 = f2;
                    colorSetting.setHue(((Rusherhack$156)object).string18);
                }
                n2 = Color.getHSBColor(0.0f, 1.0f, 1.0f).getRGB();
            }
            int n3 = n2;
            int n4 = n = 3 ^ 3;
            while (true) {
                try {
                    if (!((double)n4 < ((ClickableImpl)object).invoke116())) break;
                    f = (float)((double)(n + (5 >> 2)) / ((ClickableImpl)object).invoke116());
                    if (!bl) break block17;
                }
                catch (class_151 class_1517) {
                    throw Rusherhack$156.a(class_1517);
                }
                int n5 = Color.getHSBColor(f, 1.0f, 1.0f).getRGB();
                double d6 = n;
                d6 = (float)n + 1.0f;
                int n6 = n3;
                n3 = n5;
                object2.drawGradientRectangle(d5, ((ClickableImpl)object).invoke29, d6, 0.0, 1.1f, ((Rusherhack$156)object).invoke33(), n6, n3);
                n4 = ++n;
            }
            f = ((Rusherhack$156)object).field357();
        }
        double d7 = (double)f * ((ClickableImpl)object).invoke116();
        object2.drawRectangle(d7 - 0.75, ((ClickableImpl)object).invoke29, 1.0, 6.0, -1);
    }

    public float field357() {
        Rusherhack$156 c_E960F5;
        block5: {
            block6: {
                long l = a ^ 0x61EA65D3B1BFL;
                boolean bl = ClickableImpl.invoke88();
                try {
                    try {
                        c_E960F5 = this;
                        if (!bl) break block5;
                        if (c_E960F5.invoke32.field228.isRainbow()) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$156.a(class_1512);
                    }
                    return this.invoke32.field228.getHue();
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$156.a(class_1513);
                }
            }
            c_E960F5 = this;
        }
        return c_E960F5.string18;
    }

    public Rusherhack$156(RusherhackImpl18 c_5A063F, double d, RusherhackImpl18 iClickable) {
        super(c_5A063F, d, (RusherhackImpl18)iClickable);
        long l = a ^ 0x14ED31991C6DL;
        Rusherhack$156 c_E960F5 = iClickable2;
        IClickable iClickable2 = iClickable;
        IClickable iClickable3 = iClickable = c_E960F5;
        IClickable iClickable4 = iClickable;
        ((Rusherhack$156)iClickable3).field175 = (3 ^ 3) != 0;
        ((Rusherhack$156)iClickable3).string18 = ((ClickableImpl)iClickable4).invoke32.field228.getHue();
    }

    @Override
    public double invoke33() {
        return 6.0;
    }

    public int method51(double d, double d2) {
        double d3;
        block20: {
            block21: {
                double d4;
                block18: {
                    long l = a ^ 0x44E1A6CF1A79L;
                    boolean bl = ClickableImpl.invoke88();
                    try {
                        block19: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        double d5 = d - 0.0;
                                                        d4 = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
                                                        if (!bl) break block18;
                                                        if (d4 >= 0) {
                                                        }
                                                        break block19;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw Rusherhack$156.a(class_1512);
                                                    }
                                                    double d6 = d - this.invoke116();
                                                    d4 = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                                                    if (!bl) break block18;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw Rusherhack$156.a(class_1513);
                                                }
                                                if (d4 > 0) break block19;
                                            }
                                            catch (class_151 class_1514) {
                                                throw Rusherhack$156.a(class_1514);
                                            }
                                            double d7 = d2 - 0.0;
                                            d4 = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                                            if (!bl) break block18;
                                        }
                                        catch (class_151 class_1515) {
                                            throw Rusherhack$156.a(class_1515);
                                        }
                                        if (d4 >= 0) {
                                        }
                                        break block19;
                                    }
                                    catch (class_151 class_1516) {
                                        throw Rusherhack$156.a(class_1516);
                                    }
                                    double d8 = d2 - this.invoke116();
                                    d3 = d8 == 0.0 ? 0 : (d8 > 0.0 ? 1 : -1);
                                    if (!bl) break block20;
                                }
                                catch (class_151 class_1517) {
                                    throw Rusherhack$156.a(class_1517);
                                }
                                if (d3 <= 0) break block21;
                            }
                            catch (class_151 class_1518) {
                                throw Rusherhack$156.a(class_1518);
                            }
                        }
                        d4 = 0.0;
                    }
                    catch (class_151 class_1519) {
                        throw Rusherhack$156.a(class_1519);
                    }
                }
                return (int)d4;
            }
            d /= this.invoke116();
            d2 = 1.0 - d2 / this.invoke116();
            d3 = Color.HSBtoRGB(this.string18, (float)d, (float)d2);
        }
        return (int)d3;
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        long l = a ^ 0x21CE261AD82EL;
        int n2 = n;
        Rusherhack$156 c_E960F5 = this;
        c_E960F5.field175 = (3 & 5) != 0;
        super.mouseClicked(d, d2, n2);
        return (2 ^ 3) != 0;
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        long l = a ^ 0x29B39C9C305AL;
        int n2 = n;
        Rusherhack$156 c_E960F5 = this;
        c_E960F5.field175 = (3 ^ 3) != 0;
    }

    static {
        Rusherhack$156.b();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (e[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 42;
            case 1 -> 29;
            case 2 -> 43;
            case 3 -> 0;
            case 4 -> 20;
            case 5 -> 50;
            case 6 -> 48;
            case 7 -> 4;
            case 8 -> 59;
            case 9 -> 36;
            case 10 -> 8;
            case 11 -> 51;
            case 12 -> 54;
            case 13 -> 46;
            case 14 -> 52;
            case 15 -> 30;
            case 16 -> 38;
            case 17 -> 57;
            case 18 -> 31;
            case 19 -> 26;
            case 20 -> 3;
            case 21 -> 25;
            case 22 -> 18;
            case 23 -> 63;
            case 24 -> 44;
            case 25 -> 5;
            case 26 -> 1;
            case 27 -> 62;
            case 28 -> 6;
            case 29 -> 60;
            case 30 -> 37;
            case 31 -> 19;
            case 32 -> 14;
            case 33 -> 27;
            case 34 -> 34;
            case 35 -> 7;
            case 36 -> 40;
            case 37 -> 61;
            case 38 -> 32;
            case 39 -> 24;
            case 40 -> 13;
            case 41 -> 35;
            case 42 -> 22;
            case 43 -> 15;
            case 44 -> 11;
            case 45 -> 49;
            case 46 -> 9;
            case 47 -> 21;
            case 48 -> 10;
            case 49 -> 58;
            case 50 -> 12;
            case 51 -> 45;
            case 52 -> 17;
            case 53 -> 16;
            case 54 -> 47;
            case 55 -> 39;
            case 56 -> 55;
            case 57 -> 53;
            case 58 -> 33;
            case 59 -> 56;
            case 60 -> 28;
            case 61 -> 23;
            case 62 -> 41;
            default -> 2;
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
        Rusherhack$156.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = c;
        c[0] = ";p\u0011~=='j\u0013\"')7iX3#!1l\u0002~&%$nX\u0119";
        objectArray[1] = Boolean.TYPE;
        Rusherhack$156.e[1] = "java/lang/Boolean";
        objectArray[2] = "N\rv e,R\u0017t|\u007f8B\u0014?m{0D\u0011e ~4Q\u0013?\u0547";
        objectArray[3] = "-\u007f8PM21e:\fW&!fq\u001dS.'c+P^7+#,\u001bK3+c8P|(.b--Z36d1\u0019";
        objectArray[4] = "(\fF5Ox4\u0016DiUl$\u0015\u000fxQd\"\u0010U5\\}.PS~Si\"\f\u000fRoh)\u001aDiX\u007fu:";
        objectArray[5] = Double.TYPE;
        Rusherhack$156.e[5] = "java/lang/Double";
        objectArray[6] = Integer.TYPE;
        Rusherhack$156.e[6] = "java/lang/Integer";
        objectArray[7] = Void.TYPE;
        Rusherhack$156.e[7] = "java/lang/Void";
        objectArray[8] = "gNDr\u0005:z[\u001cPD7b]";
        objectArray[9] = Float.TYPE;
        Rusherhack$156.e[9] = "java/lang/Float";
        objectArray[10] = "\u000e;\"7\u007f,\u0012! ke8\u0002\"kza0\u0004'17d4\u0011%k\u0131";
        objectArray[11] = "(\u001eq\u000bzi4\u0004sW`}$\u00078Fgn\"BcQap4B[D|t\u0012\u0018\u007fI{";
        objectArray[12] = ":K(F\u0007\u0000:K?\u001a\u000b\u000f \u0000?\u0004\u000b\u001a'qm][";
        objectArray[13] = "36*&v%/,(zl1?/ckh99*9&m=,(c\u0155";
        objectArray[14] = "y\fI6[^r\u0003Xy:Py\b\\#";
        objectArray[15] = "L@Y7zn\u0011\t\u001e7\u0010C*{\u001b6JL;1Y!-~\u000e@\u000elhdq\u000f\u0017lm|\u0000XZ)w\u0003OAZ,or\u0018\f\u001f6\u0010?\bJ\u0004:v\u007fHZ\u001aQ";
        objectArray[16] = "6\u001fZ\u000f\u00136}\u0016\u0000\u001e\u007f\u0209\u000fG\t\u0014\u001b5?\u0017\u0011\u001d\u001d";
        objectArray[17] = "*\u0012m}F\u0001kE1!4\u0014k@vWN\u0011}Hd~H\"|BuqR\u0017uD\t#R\u0000jMn{\u000b@u)2~L\u0003uNj'\f\u001c\u0011\u0012o`O\u001cvJ6 Px*OqcP\u001fr\u00161|4CwQr|S\u001b.\u0011m\u0018\u000f\u001eiRm\u007fWG)M\t$M\u0003rBod\r\u0013l)5aO\u001bzOu!_\u0005\u0011\u00146!H\u0006uJl\u007f\tx";
        objectArray[18] = "!<9[ `t&-'\u01f2\u0001;=.C604?,";
        objectArray[19] = "\u0013m?Ci0Fw+?\u01afQCm=D`6\u001b4}[\u0004";
        objectArray[20] = "\\Xrx;~\u0001\u00115xQ|\fU\fE\u001bX\u0006M+dQ-\u0011\u00141a z\\Q+\u001eoc\\T3o8.\u0019NL !.\u001cV=wlk\u0006)qoou\u000bD,&(ua";
        objectArray[21] = "B\u001bl|?v\u001eI0qGs\u0010_Ws!p\u0010Y`dG'FGhl>f\u0011\u001b4\u001e";
        objectArray[22] = "oK/lcO \u000b62\tB;\u001d1u\t\u00129\f/inJ`L0\r2O'\u000f0jj\u0016g\u0010T6oQ$\u00103n6\u0011;tokqR;\u0013721M_";
        objectArray[23] = "qm9\u0013\u0011%,$~\u0013{'!`]:1Hpe|\u0016\u0010.0%l\b{";
        objectArray[24] = "d\u001duF0>%J)\u001aB+%Ony/,#OwL&*_\u001dw[9#8E.\u001b&Gd@iX& <\u0019)GB|9^jG%$`\u001eu#y!']uD!xgB\u0011\u001f;<<Mw_{,\"&,\u001c{;!BrF%z_";
        objectArray[25] = "*\u001dN)\u0003\u0000z\u0005G/9Qk-B,_Zw\b+<^]t\f\u001a3\\_\u0010";
        objectArray[26] = "tSf[Y\n!Ir']k/U%\u001fZ\u000evWlC4[\u007f\f$IQ\u0002}Ex'";
        objectArray[27] = "W_Za2\u001b\u000b\r\u0006lJ\u01dbh^Y:4\u001dQ\u0015P`%";
        objectArray[28] = "'_(Z?r\u007f\t5\u0005\u0004\u01a8\u0016X1\u001f\u007fjq\u0000h_`\u000e";
        objectArray[29] = "$^\u0011A\u0002KqD\u0005=\u03fa*qHV@\u0010[&\u0005\u0013Zo";
        objectArray[30] = "mI(~Ri1\u001bts*\u041cR\u0000.qNxc\u000f,s*";
        objectArray[31] = ":\u000f\\zg.o\u0015H\u0006\u012eOo\u0019\u001b{u>8T^a";
        objectArray[32] = "HG\u001erRS\u0014\u0015B\u007f*\u04d9wD\u0019hQ]\u0010\u001c@(N9";
        objectArray[33] = "{\u0019/fl\r+\u0001&`VR,\u000f\n\u007f;=\u007f\u0003w\u007f)L(N2eV";
        objectArray[34] = "B\u007fR\u0011V\u0004\u001e-\u000e\u001c.\u01f2}|U\u000bU\n\u001a$\fKJ";
        Object[] objectArray2 = objectArray;
        objectArray[35] = "o4\u001cEN:?,\u0015Ctq8\"9\\\u0019\nk.D\\\u000b{<c\u0001Ft7jg\u0005_\u0010i09D!";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$156.e(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$156.c[n] = clazz = Class.forName(e[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = Rusherhack$156.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$156.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Rusherhack$156.e(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$156.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$156.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$156.c(clazz3, string2, clazz2)) != null) {
                    Rusherhack$156.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$156.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$156.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$156.f(1021479212351807L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Rusherhack$156.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$156.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Rusherhack$156.e(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = e[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$156.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$156.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$156.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$156.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$156.f(1021479212351807L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$156.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$156.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$156.f(1021479212351807L, 0L);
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

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00dd' || c == 'V' || c == '\u00cf' || c == 'u') {
                field = Rusherhack$156.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dd' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'V' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cf' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$156.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'L' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Rusherhack$156.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$156" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$156.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

