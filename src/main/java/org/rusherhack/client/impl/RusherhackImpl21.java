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
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.panel.IPanelItem;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.PanelItemBaseImpl;
import org.rusherhack.client.impl.ResizeableWindow$2;
import org.rusherhack.client.impl.RusherhackImpl18;
import org.rusherhack.client.impl.RusherhackImpl34;
import org.rusherhack.client.impl.RusherhackImpl41;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.RusherhackImpl51;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

/*
 * Signature claims super is org.rusherhack.client.impl.\u0501<org.rusherhack.client.api.setting.ColorSetting>, not org.rusherhack.client.impl.RusherhackImpl41 - discarding signature.
 */
public final class RusherhackImpl21
extends RusherhackImpl41 {
    private static final long j = RusherhackImpl47.a(-4002694053001622372L, 5599988027921501939L, MethodHandles.lookup().lookupClass()).a(90951762885517L);
    private static final Object[] l = new Object[43];
    private static final String[] m = new String[43];

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        int n2;
        block13: {
            RusherhackImpl21 c_64E3A0;
            int n3;
            block14: {
                long l = j ^ 0x1B91F854D909L;
                boolean bl = ResizeableWindow$2.invoke86();
                n3 = n;
                c_64E3A0 = this;
                try {
                    try {
                        try {
                            try {
                                try {
                                    n2 = n3;
                                    if (!bl) break block13;
                                    if (n2 == 0) {
                                    }
                                    break block14;
                                }
                                catch (class_151 class_1512) {
                                    throw RusherhackImpl21.a(class_1512);
                                }
                                n2 = c_64E3A0.c().isEmpty() ? 1 : 0;
                                if (!bl) break block13;
                            }
                            catch (class_151 class_1513) {
                                throw RusherhackImpl21.a(class_1513);
                            }
                            if (n2 == 0) {
                            }
                            break block14;
                        }
                        catch (class_151 class_1514) {
                            throw RusherhackImpl21.a(class_1514);
                        }
                        n2 = c_64E3A0.field339(d, d2) ? 1 : 0;
                        if (!bl) break block13;
                    }
                    catch (class_151 class_1515) {
                        throw RusherhackImpl21.a(class_1515);
                    }
                    if (n2 != 0) {
                    }
                    break block14;
                }
                catch (class_151 class_1516) {
                    throw RusherhackImpl21.a(class_1516);
                }
                n3 = 3 >> 1;
            }
            n2 = super.mouseClicked(d, d2, n3) ? 1 : 0;
        }
        return n2 != 0;
    }

    @Override
    public boolean field481() {
        return super.field481();
    }

    @Override
    public void render(RenderContext renderContext, double d, double d2) {
        RusherhackImpl21 c_64E3A0;
        long l = j ^ 0x22F54EC6A93BL;
        RusherhackImpl21 c_64E3A02 = c_64E3A0 = iRenderer2D;
        IRenderer2D iRenderer2D = c_64E3A02.getPanel().getRenderer();
        c_64E3A02.getPanel().getFontRenderer();
        c_64E3A02.field149 = c_64E3A02.field581(d, d2);
        RusherhackImpl21 c_64E3A03 = c_64E3A0;
        super.render(renderContext, d, d2);
        iRenderer2D.drawOutlinedRectangle(c_64E3A03.getWidth() - 22.0, 2.0, 8.0, 8.0, 1.0f, ColorUtils.transparency(((Color)((ColorSetting)c_64E3A0.field144).getValue()).getRGB(), 1.0f), Color.BLACK.getRGB());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public RusherhackImpl21(PanelBase<?> panelBase, PanelItemBaseImpl c_007646, ColorSetting c_64E3A0) {
        super(panelBase, c_007646, c_64E3A03);
        long l = j ^ 0x7E3B949BF943L;
        boolean bl = ResizeableWindow$2.invoke86();
        RusherhackImpl21 c_64E3A02 = c_64E3A03;
        RusherhackImpl21 c_64E3A03 = c_64E3A0;
        c_64E3A0 = c_64E3A02;
        c_64E3A0.addSubItem((IPanelItem)new RusherhackImpl18(panelBase, c_64E3A0, (ColorSetting)((Object)c_64E3A03)));
        boolean bl2 = ((ColorSetting)((Object)c_64E3A03)).isThemeSyncAllowed();
        if (bl) {
            try {
                if (bl2) {
                    c_64E3A0.addSubItem((IPanelItem)new RusherhackImpl51(panelBase, c_64E3A0, (ColorSetting)((Object)c_64E3A03)));
                }
            }
            catch (class_151 class_1512) {
                throw RusherhackImpl21.a(class_1512);
            }
            bl2 = ((ColorSetting)((Object)c_64E3A03)).isRainbowAllowed();
        }
        try {
            if (!bl2) return;
            c_64E3A0.addSubItem((IPanelItem)new RusherhackImpl34(panelBase, c_64E3A0, (ColorSetting)((Object)c_64E3A03)));
            return;
        }
        catch (class_151 class_1513) {
            throw RusherhackImpl21.a(class_1513);
        }
    }

    static {
        RusherhackImpl21.j();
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
        Object object = RusherhackImpl21.l[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 61;
            case 1 -> 7;
            case 2 -> 33;
            case 3 -> 27;
            case 4 -> 9;
            case 5 -> 10;
            case 6 -> 35;
            case 7 -> 19;
            case 8 -> 38;
            case 9 -> 60;
            case 10 -> 47;
            case 11 -> 17;
            case 12 -> 8;
            case 13 -> 34;
            case 14 -> 15;
            case 15 -> 30;
            case 16 -> 21;
            case 17 -> 16;
            case 18 -> 59;
            case 19 -> 25;
            case 20 -> 37;
            case 21 -> 36;
            case 22 -> 56;
            case 23 -> 54;
            case 24 -> 48;
            case 25 -> 6;
            case 26 -> 12;
            case 27 -> 42;
            case 28 -> 63;
            case 29 -> 18;
            case 30 -> 4;
            case 31 -> 43;
            case 32 -> 62;
            case 33 -> 11;
            case 34 -> 46;
            case 35 -> 39;
            case 36 -> 13;
            case 37 -> 5;
            case 38 -> 1;
            case 39 -> 2;
            case 40 -> 40;
            case 41 -> 52;
            case 42 -> 24;
            case 43 -> 23;
            case 44 -> 58;
            case 45 -> 57;
            case 46 -> 49;
            case 47 -> 0;
            case 48 -> 45;
            case 49 -> 20;
            case 50 -> 3;
            case 51 -> 28;
            case 52 -> 50;
            case 53 -> 14;
            case 54 -> 41;
            case 55 -> 26;
            case 56 -> 32;
            case 57 -> 22;
            case 58 -> 55;
            case 59 -> 53;
            case 60 -> 29;
            case 61 -> 31;
            case 62 -> 51;
            default -> 44;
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
        RusherhackImpl21.m[n3] = new String(cArray);
        return n3;
    }

    private static void j() {
        Object[] objectArray = l;
        l[0] = "[48oZhG.:3@|W-q\"DtQ(+oApD*q\u0262";
        objectArray[1] = Boolean.TYPE;
        RusherhackImpl21.m[1] = "java/lang/Boolean";
        objectArray[2] = "\u0002\u0013UZQ\u0007\u001e\tW\u0006K\u0013\u000e\n\u001c\u0017O\u001b\b\u000fFZB\u0002\u0004OG\u001d\r\u0002\f\u000fW\u0018\r\"\f\u000fW\u0018j\u0006\b\fp\u0015P\u0017";
        objectArray[3] = "f\u0003-a1Kz\u0019/=+_j\u001ad,/Wl\u001f>a\"N`_?&mNh\u001f/#mwY\u0010$*/w}\u0014'";
        objectArray[4] = Void.TYPE;
        RusherhackImpl21.m[4] = "java/lang/Void";
        objectArray[5] = "dmWPF'xwU\f\\3ht\u001e\u001dX;nqDPU\"b1C\u001b@&bqWPw=gpB-Q&\u007fv^\u0019";
        objectArray[6] = "UWX\n\u0013\"IMZV\t6YN\u0011G\r>_KK\n\b:JI\u0011\u03cf";
        objectArray[7] = "X\\k\u001e%\u001bX\\|B)\u0014B\u0017|\\)\u0001Ef.\u0005y";
        objectArray[8] = "l6&N~(q#~l?%i%";
        objectArray[9] = "(j\u0000WM<4p\u0002\u000bW($sI\u001aS \"v\u0013WV$7tI\u0578";
        objectArray[10] = "Z\bv STF\u0012t|I@V\u0011?mNSPTbkUU\\\u0014v rDA\u000ex`F";
        objectArray[11] = "\u001e_ijVP\u0002Ek6LD\u0012F 'HL\u0014CzjMH\u0001A \u001e";
        objectArray[12] = Double.TYPE;
        RusherhackImpl21.m[12] = "java/lang/Double";
        objectArray[13] = Integer.TYPE;
        RusherhackImpl21.m[13] = "java/lang/Integer";
        objectArray[14] = "\u0005\u0011\u0003\u0012s\u001a\u0019\u000b\u0001Ni\u000e\t\bJ_m\u0006\u000f\r\u0010\u0012`\u001f\u0003M\u0011U/\u001f\u000b\r\u0001P/?\u000b\r\u0001PC\u000e\u0019\u0006";
        objectArray[15] = ",`lgI^0zn;SJ y%*WB&|\u007fgRF3~%\u026b";
        objectArray[16] = "\u0001{va^r\u001dat=Df\rb?,@n\u000bgeaMw\u0007'c*Bc\u000b{?\u0006~b\u0000mt=Iu\\M";
        objectArray[17] = Float.TYPE;
        RusherhackImpl21.m[17] = "java/lang/Float";
        objectArray[18] = "\u0004,N\u0006s)\u00186LZi=\b5\u0007Km5\u000e0]\u0006`,\u0002p[Mo8\u000e,\u0007Nn2\u001fp`nn2\u001f\fLFe9\u0019;[";
        objectArray[19] = "j={;9Dv'yg#Pf$2v'X`!h;\"\\u#2\u0148";
        objectArray[20] = "?D]cz\u0014#^_?`\u00003]\u0014.g\u00135\u0018O9a\r#\u0018y\"d\u000e\"cN$d\u0012";
        objectArray[21] = "8x\fR{L&p\u0016\u001d\u0019P!m";
        objectArray[22] = "-\rnU:&&\u0002\u007f\u001a[(-\t{@";
        objectArray[23] = "M5;ib\u007f\u001e6:\u0012\u0412\u000eDlscgb\u00114~w\u000e";
        objectArray[24] = "\b\b\rb5vQ\u0003\rxXu^\u000f=j<g^s^~\"k\\\n\bre*3";
        objectArray[25] = "\u0012W]]T\u0013MH\u0004P=\u01a5,\u0012X\u0011GNH\u001dF\u001f\f";
        objectArray[26] = "\\|j!ml\u0015hj-U=\ttT6?\u0015\u0019ujKo9[%s-ok\u001fc\u000fq.-Z'v\",1\u000b\u0018";
        objectArray[27] = "H\u0006Kb\"\rH\u0015\bp^\u0537x_\u0014lbN\u0011\u0010\u0007n=0H\f\u001b< Y\u0007\u001f\u0019c^\u0001HQ\u000e9dH\u0019\u0014\f\u0000";
        objectArray[28] = "%pW\rz\u0015ldW\u0001BBqhj\u000e$@x\u0014\u0003\u001c'C\"wQ\u001fzA\u001c";
        objectArray[29] = "4sNP&w#\u007fF\u0017\u001e\u0188],\u001f\u0011g>geNTe";
        objectArray[30] = "m/|\u0017\u00063mp~Rk\u0325\u0001~aBW$h1r@\bZ1-n\u0012\u00153~>lMkc;<sG\u00076c1g.";
        objectArray[31] = "\u0007O|\u001fl6QC;^\u0003 WN\\!IO\u000b\u00028\u0017:uBS}\u0015\u0003";
        objectArray[32] = "\u001c\u001cmu6BE\u0017mo[O\\=ju=D@\u0018Jp?IX\no\u0014b\u0014U\u0016jx7LX\u0002\u0003";
        objectArray[33] = "/s\u0000\u0011`Iy\u007fGP\u000fzVG1#\u000f\rot\u000b\u000fv[c3J";
        objectArray[34] = "\u0007y\u001c:dt\u0007&\u001e\u007f\tvkv_j{}\u0001%\u000192\u001d";
        objectArray[35] = "\u001d1Bi^sNo\u0011 >x\bANcBhs5\u0011iOp\u001f`Id[\u0019";
        objectArray[36] = "X\u0014\u0001Q*\u0010\u0003\u000f\u0014J\u0010\u0013H\u0004\u001bmm\u0003V\f\u0002G|%_\u0006\u0018Cv\u0010V\u0000d\u001as\u0013\u000e\u0013\rU`\u0011QmTI|CL\u0004\u001bZ~\u001c2]\u0007F,\u0001[\u0012\u0014Ds\u007f\u0002\u000e\b\u0016n\u0016M\u001d\nI\u0010\u0014XR\u000f\u0014+E\u000b\u000b\u000f*!O\f\u0014]\u0010h\u001eI\u0016d\u001b AKT^Rq\u0004Im^Qi@\r\u0014\rSu\u00112";
        objectArray[37] = "?Y|q|\bfR|k\u0011\u0005\u007f~r}t\t_St{X\u0000`Em}}d=\u0018`ax\bh@mu\u0011";
        objectArray[38] = "y\u001e%q-\u0006{\u00136\u007fCWEH=*2[&\u00103v2>x\u0017ae&] \u0019=eC";
        objectArray[39] = "a\u001a%`x83\u0019xbF4=\u001d\u000ei '\n\f&b+!=\u001b@e:k?\u0004>s=11a";
        objectArray[40] = "\u0010g\u001edUQ\u00108\u001c!8W\u0011z?<TD\u001c\u0006P>T\u0004\u0002o\u001f-V[|";
        objectArray[41] = "5\u00165\u0003C6g\u0015h\u0001}:i\u0011\n\u0000\u001b9i\u0017=\u0017}?}\b+W\u0012df\u001d0m";
        Object[] objectArray2 = objectArray;
        objectArray[42] = "Aw\u0006e)C\u0014?\u0016&EGWn\u0000a=RWj\u0000q4;\u001c7Xc|\u0001Uf\u001daEPG8\r$~\u0001\u0014a\r\u001at\u000b\u0013~_ =ZV|f";
    }

    private static Class H(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl21.G(l, l2);
            object = RusherhackImpl21.l[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl21.l[n] = clazz = Class.forName(m[n]);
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
        Field field = RusherhackImpl21.q(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl21.r(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field I(long l, long l2) {
        int n = RusherhackImpl21.G(l, l2);
        Object object = RusherhackImpl21.l[n];
        if (object instanceof String) {
            String string = m[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl21.H(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl21.H(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl21.q(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl21.l[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl21.r(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl21.l[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl21.H(1613816131052283L, 0L);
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
        Method method = RusherhackImpl21.q(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl21.r(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method J(long l, long l2) {
        int n = RusherhackImpl21.G(l, l2);
        Object object = RusherhackImpl21.l[n];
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
                clazz3 = RusherhackImpl21.H(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl21.H(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl21.q(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl21.l[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl21.H(1613816131052283L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl21.r(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl21.l[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl21.H(1613816131052283L, 0L);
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
            if (c == '\u00f0' || c == '\u00d9' || c == '\u00e1' || c == 'V') {
                field = RusherhackImpl21.I(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f0' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d9' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl21.J(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'S' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'h' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl21.i(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl21" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl21.class, "i", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T i(Object... args) { return null; }
}

