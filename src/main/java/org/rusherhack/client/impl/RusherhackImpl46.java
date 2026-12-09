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
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.PanelItemBaseImpl;
import org.rusherhack.client.impl.RusherhackImpl30;
import org.rusherhack.client.impl.PanelBaseImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public abstract class RusherhackImpl46
extends RusherhackImpl30 {
    public final Animation x;
    private static Setting[] invoke88;
    private static final long g;
    private static final long t;
    private static final Object[] L;
    private static final String[] M;

    @Override
    public Color field71(boolean bl) {
        boolean bl2;
        block7: {
            boolean bl3;
            block8: {
                long l = g ^ 0x60F7162220EFL;
                String[] stringArray = PanelBaseImpl.invoke55();
                bl3 = bl;
                RusherhackImpl46 c_CB2D30 = this;
                try {
                    try {
                        bl2 = c_CB2D30.field461();
                        if (stringArray == null) break block7;
                        if (!bl2) break block8;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl46.e(class_1512);
                    }
                    return super.field71(bl3);
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl46.e(class_1513);
                }
            }
            bl2 = bl3;
        }
        try {
            if (bl2) {
                return PanelItemBaseImpl.field598;
            }
        }
        catch (class_151 class_1514) {
            throw RusherhackImpl46.e(class_1514);
        }
        return PanelItemBaseImpl.field66;
    }

    public boolean field481() {
        return (5 >> 2) != 0;
    }

    public void field460() {
        long l = g ^ 0x40E6D1F691D5L;
        this.x.setTween(Easing.SINE_PULSE).restart().setDuration(t).setDirection((3 ^ 3) != 0).play();
    }

    @Override
    public int field581(double d, double d2) {
        int n;
        block5: {
            block6: {
                long l = g ^ 0x75929584AA9DL;
                String[] stringArray = PanelBaseImpl.invoke55();
                try {
                    try {
                        n = this.x.isPlaying();
                        if (stringArray == null) break block5;
                        if (n != 0) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl46.e(class_1512);
                    }
                    int n2 = 5 >> 3;
                    return ColorUtils.interpolateColor(new Color(n2, n2, 2 & 5, n2).getRGB(), Color.RED.getRGB(), this.x.get());
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl46.e(class_1513);
                }
            }
            n = super.field581(d, d2);
        }
        return n;
    }

    public abstract boolean field461();

    public RusherhackImpl46(PanelBase<?> panelBase, PanelItemBaseImpl c_007646) {
        super(panelBase, c_0076462);
        RusherhackImpl46 c_CB2D30 = c_0076462;
        PanelItemBaseImpl c_0076462 = c_007646;
        c_007646 = c_CB2D30;
        PanelItemBaseImpl c_0076463 = c_007646;
        ((RusherhackImpl46)c_0076463).x = new Animation();
    }

    @Override
    public void render(RenderContext renderContext, double d, double d2) {
        RusherhackImpl46 c_CB2D30;
        block3: {
            RusherhackImpl46 c_CB2D302;
            block4: {
                long l = g ^ 0x295A9BD76826L;
                String[] stringArray = PanelBaseImpl.invoke55();
                RusherhackImpl46 c_CB2D303 = c_CB2D302 = this;
                c_CB2D303.x.get();
                if (!c_CB2D303.x.isPlaying()) {
                    // empty if block
                }
                try {
                    c_CB2D30 = c_CB2D302;
                    if (stringArray == null) break block3;
                    if (!c_CB2D30.field481()) break block4;
                }
                catch (class_151 class_1512) {
                    throw RusherhackImpl46.e(class_1512);
                }
                RusherhackImpl46 c_CB2D304 = c_CB2D302;
                IRenderer2D iRenderer2D = c_CB2D304.getPanel().getRenderer();
                int n = c_CB2D304.field149 = c_CB2D304.field581(d, d2);
                iRenderer2D.drawRectangle(0.0, 0.0, c_CB2D302.getWidth(), c_CB2D302.getHeight((5 >> 3) != 0), n);
            }
            c_CB2D30 = c_CB2D302;
        }
        super.render(renderContext, d, d2);
    }

    public static void Q(Setting[] settingArray) {
        invoke88 = settingArray;
    }

    public static Setting[] field618() {
        return invoke88;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        g = RusherhackImpl47.a(-1502414625560533714L, 4143537876486430369L, MethodHandles.lookup().lookupClass()).a(73826116756351L);
        long l = g ^ 0xA5EF39F3F94L;
        L = new Object[48];
        M = new String[48];
        RusherhackImpl46.g();
        if (RusherhackImpl46.field618() != null) {
            RusherhackImpl46.i("\u00da", (Object)new Setting[1], (long)-78142048904138378L, (long)l);
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 1428802881762632323L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                t = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static class_151 e(class_151 class_1512) {
        return class_1512;
    }

    private static int u(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (M[n3] != null) {
            return n3;
        }
        Object object = L[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 38;
            case 1 -> 3;
            case 2 -> 9;
            case 3 -> 61;
            case 4 -> 54;
            case 5 -> 57;
            case 6 -> 40;
            case 7 -> 52;
            case 8 -> 39;
            case 9 -> 51;
            case 10 -> 13;
            case 11 -> 27;
            case 12 -> 0;
            case 13 -> 16;
            case 14 -> 1;
            case 15 -> 8;
            case 16 -> 25;
            case 17 -> 26;
            case 18 -> 30;
            case 19 -> 7;
            case 20 -> 12;
            case 21 -> 49;
            case 22 -> 36;
            case 23 -> 44;
            case 24 -> 31;
            case 25 -> 32;
            case 26 -> 11;
            case 27 -> 63;
            case 28 -> 46;
            case 29 -> 50;
            case 30 -> 23;
            case 31 -> 48;
            case 32 -> 18;
            case 33 -> 19;
            case 34 -> 58;
            case 35 -> 22;
            case 36 -> 34;
            case 37 -> 55;
            case 38 -> 33;
            case 39 -> 56;
            case 40 -> 20;
            case 41 -> 15;
            case 42 -> 14;
            case 43 -> 2;
            case 44 -> 5;
            case 45 -> 45;
            case 46 -> 35;
            case 47 -> 47;
            case 48 -> 4;
            case 49 -> 60;
            case 50 -> 17;
            case 51 -> 62;
            case 52 -> 29;
            case 53 -> 28;
            case 54 -> 43;
            case 55 -> 37;
            case 56 -> 59;
            case 57 -> 10;
            case 58 -> 42;
            case 59 -> 24;
            case 60 -> 41;
            case 61 -> 21;
            case 62 -> 6;
            default -> 53;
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
        RusherhackImpl46.M[n3] = new String(cArray);
        return n3;
    }

    private static void g() {
        Object[] objectArray = L;
        L[0] = "a\u0002N^&v}\u0018L\u0002<bm\u001b\u0007\u0013;qk^H\u001e=no\u0004@\u001f:-O\u001e@\u001d5wg\u001fG";
        objectArray[1] = "\u00163&qAo\n)$-[{\u001a*o<\\h\u001co 1Zw\u00185(0]4< 26]}";
        objectArray[2] = "Ep@59*YjBi#>Ii\tx'6OlS5\"2Zn\tA";
        objectArray[3] = Long.TYPE;
        RusherhackImpl46.M[3] = "java/lang/Long";
        objectArray[4] = Boolean.TYPE;
        RusherhackImpl46.M[4] = "java/lang/Boolean";
        objectArray[5] = Double.TYPE;
        RusherhackImpl46.M[5] = "java/lang/Double";
        objectArray[6] = Integer.TYPE;
        RusherhackImpl46.M[6] = "java/lang/Integer";
        objectArray[7] = "%.4I&*946\u0015<>)7}\u000486/2'I5/#r&\u000ez/+26\u000bz\u000f+26\u000b\u001d+/1\u0011\u0006':";
        objectArray[8] = "5^o\\J\u0013)Dm\u0000P\u00079G&\u0011T\u000f?B|\\Y\u00163\u0002}\u001b\u0016\u0016;Bm\u001e\u00166;Bm\u001ez\u0007)I";
        objectArray[9] = "*\u0019\u000bIU\\*\u0019\u001c\u0015YS0R\u001c\u000bYF7#NR\t";
        objectArray[10] = "4\b /\n\f(\u0012\"s\u0010\u00188\u0011ib\u0014\u0010>\u00143/\u0011\u0014+\u0016i\u0223";
        objectArray[11] = "n\u0019\t\u007fw0r\u0003\u000b#m$b\u0000@2i,d\u0005\u001a\u007fd5hE\u001c4k!d\u0019@\u0018W o\u000f\u000b#`73/";
        objectArray[12] = Void.TYPE;
        RusherhackImpl46.M[12] = "java/lang/Void";
        objectArray[13] = "pk\\'\u0002\u0013lq^{\u0018\u0007|r\u0015j\u001c\u000fzwO'\u0019\u000bou\u0015\u00f9";
        objectArray[14] = "0(x\t\u001dLE\bs\u0006\f\u00038\u0010`\u0001\u0005JP";
        objectArray[15] = "OA@op<S[B3j(CX\t\"n E]Sok$P_\t\u011c";
        objectArray[16] = "<.'_\u0014\u000f\u0015\u0017;E\u0016S\u000f\u0003+F]B\b\u0010-\u0003\u0000D\u0013\u0016!C\u0014\u000f4\u0007<Y\u001aO\u0000Y";
        objectArray[17] = "*J:\u001cq^\u0003s&\u0006s\u0002\u0019g6\u00058\u0013\u001et0@e\u0015\u0005r<\u0000q^\"c!\u001a\u007f\u001e\u0016=";
        objectArray[18] = "'*?l!`:?gN`m\"9";
        objectArray[19] = "`\u001bu$ny|\u0001wxtml\u0002<is~jGg~u`|GQepc}<fcp\u007f";
        objectArray[20] = "e\u0000>6!:n\u000f/y@4e\u0004+#";
        objectArray[21] = "\\\u0014x\u0013\u00155\u0018M*\fz\u050ceMcCFu[\u000f-\u0015\u001d\u000b^\u0006,@\u00045\u001cHz\u001bz7\u0019\u0018+AEl\u0015Il|";
        objectArray[22] = "\u0015\u0015mQ>oQL?NQ<,I~Y4kF\u001di[*Q\u0012\u000fa[k;F\u0018cEQ";
        objectArray[23] = "\u0014:#EIz\u000f=#9Bz\r^;TTqq~!]\u0006w\u001a>z\b9rIe8ITiNeD";
        objectArray[24] = "\r\rn\u0007g\u0004R\u001e-T\u0001\u01f52_kX9G\r\u0004g\t~";
        objectArray[25] = "$)\r\t\u0006?drX6=\u0015\u001e\u0001>n;\u0010\u0003\u0001iJ\u00030g,\u0002\nXe";
        objectArray[26] = "n;!l%+u<!\u0010/+p\u007f/j)Fn;!l%+u<!\u0010";
        objectArray[27] = ">TwB7Bz\r%]X\f\u0007S$J$\fjH#J";
        objectArray[28] = "&=\u0000\\8\u001e=:\u0000 3\u001e?I\u001aZ!\u000f\"b\u0001 r\u0018#b\u0002FuK=>gEp\u0014?u\n^w\u0014C";
        objectArray[29] = "[ORXV\u0019@HR$]\u0019B;T^K\u001fB\u0016RB&N@\n\b\u0019_LX\u000b\f$CLY\u000bEIXKYw";
        objectArray[30] = "X\u000eMG*{C\tM;;meRCJ;pR6\u0010E'+\u0000O\u0012]&/=";
        objectArray[31] = "\u0010V{d\u0005R\u0013\u000ezfi\u051byXy`\r\u001bC\r!u\u000f";
        objectArray[32] = "puG+5\rs-F)Y\u001btl`<8\u001byl k'\t$-Yi?\b \u0010\u001b!fHg.Yo0\u0013\u0019";
        objectArray[33] = "Z\u0002,5p#\u001e[~*\u001f\u0451cZ9'\" \u001aX!&&\u001d";
        objectArray[34] = "<b*zG&i:?xwF\u001aKTu\u0012b37n Jw1";
        objectArray[35] = "o<:y\u0004Jt;:\u0005\fCcu]`L@vt0{K@\n";
        objectArray[36] = "D%b\u0016\u000bb\u001c(?\u001dzm\u0014;X\u0013\u001co\u001dG=\u001c\u0004f\u0000 :\u0005\u001ahy";
        objectArray[37] = "fzZ\u001e7C}}Zb(C\u007fB\u0006\u0012x\u0012}|D\\.I\u0003";
        objectArray[38] = "~c\u000b&p<9f\u0001>\u001c>;uE\u0007q9=u\\2x?A'Jb ,\u007fe\u00044{Rzl\u0005abl8\"S:\u001ci1#\u0006#\"+\u007fu]]'\"~ Dcel({:a`<y!\u0005:lm>\u001c\n'pl}!\u0007d\u007f(A";
        objectArray[39] = "\u00113oIZ\"DkzKjw\u0017*Kb \u0018F*\u007f\u0015W'\u001d&.Rj";
        objectArray[40] = "xs\u0016h\u0019L,2Z,!\u0279I~Vk]N'0D\u007fS,";
        objectArray[41] = "{z h\u0001\u001d?#rwn\u054fBsunQJ~dv<\r#";
        objectArray[42] = ",\u0017CU3\u001d%\u0019I\u000f\fF&\tD\u0017t@$\u001cU\u0000G@$\u0012Sm0[.M\u0014RkW\u007f\n)QpIxH\u0016\n|\u0018?u\u0012\u001d3\u001b>KPSe@@IU\u00034\u001a\u007f\u0012YRs'";
        objectArray[43] = "\b\u0015\r~s?LL_a\u001c\u046b1M\u0018l!<HO\u0000m%\u0001";
        objectArray[44] = "!Fx)y e\u001f*6\u0016G\u0018O-/)w$X.}u\u001e(^\u007fx*#%\u001dp<\u0016";
        objectArray[45] = "\u0001SL\u0006O@\u0002\u000bM\u0004#V\u0005Jt\u001dOE\b6\u0010\f\u001c\u0005\u0016\bRBJ^h";
        objectArray[46] = "g\bHI\u001a7`\u0011VGc?7\u0012l@\u0005<7\u0014[Wco%_MA\r( UU-";
        Object[] objectArray2 = objectArray;
        objectArray[47] = "\rq\t6[Q\u000e)\b47\u0124d\u007f\u000b2S\u0018^*S'Q";
    }

    private static Class v(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl46.u(l, l2);
            object = L[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl46.L[n] = clazz = Class.forName(M[n]);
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
        Field field = RusherhackImpl46.k(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl46.l(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field w(long l, long l2) {
        int n = RusherhackImpl46.u(l, l2);
        Object object = L[n];
        if (object instanceof String) {
            String string = M[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl46.v(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl46.v(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl46.k(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl46.L[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl46.l(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl46.L[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl46.v(1431845998961679L, 0L);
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
        Method method = RusherhackImpl46.k(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl46.l(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method x(long l, long l2) {
        int n = RusherhackImpl46.u(l, l2);
        Object object = L[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = M[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl46.v(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl46.v(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl46.k(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl46.L[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl46.v(1431845998961679L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl46.l(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl46.L[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl46.v(1431845998961679L, 0L);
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
            if (c == 'p' || c == 'h' || c == '\u00fe' || c == 'z') {
                field = RusherhackImpl46.w(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'p' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'h' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fe' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl46.x(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'W' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00da' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl46.f(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite i(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl46" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl46.class, "f", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T f(Object... args) { return null; }
    static <T> T i(Object... args) { return null; }
}

