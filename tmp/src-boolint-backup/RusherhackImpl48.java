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
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.panel.IPanelItem;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.PanelItemBaseImpl;
import org.rusherhack.client.impl.RusherhackImpl6;
import org.rusherhack.client.impl.BindSetting$2;
import org.rusherhack.client.impl.RusherhackImpl8;
import org.rusherhack.client.impl.RusherhackImpl14;
import org.rusherhack.client.impl.RusherhackImpl16;
import org.rusherhack.client.impl.RusherhackImpl21;
import org.rusherhack.client.impl.RusherhackImpl28;
import org.rusherhack.client.impl.RusherhackImpl41;
import org.rusherhack.client.impl.RusherhackImpl46;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.RusherhackImpl53;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.interfaces.IToggleable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.OptionSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public abstract class RusherhackImpl48
extends RusherhackImpl46 {
    private final IFeature field541;
    private static int invoke69;
    private static final long h;
    private static final Object[] N;
    private static final String[] O;

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        int n2;
        block12: {
            RusherhackImpl48 c_D22D0D;
            block13: {
                long l = h ^ 0x7E7862E69692L;
                int n3 = BindSetting$2.field329();
                c_D22D0D = iFeature;
                try {
                    try {
                        try {
                            n2 = c_D22D0D.field339(d, d2);
                            if (n3 != 0) break block12;
                            if (n2 == 0) break block13;
                        }
                        catch (class_151 class_1512) {
                            throw RusherhackImpl48.b(class_1512);
                        }
                        n2 = n;
                        if (n3 != 0) break block12;
                    }
                    catch (class_151 class_1513) {
                        throw RusherhackImpl48.b(class_1513);
                    }
                    if (n2 == 0) {
                    }
                    break block13;
                }
                catch (class_151 class_1514) {
                    throw RusherhackImpl48.b(class_1514);
                }
                IFeature iFeature = c_D22D0D.Y();
                try {
                    try {
                        n2 = iFeature instanceof IToggleable;
                        if (n3 != 0) break block12;
                        if (n2 != 0) {
                        }
                        break block13;
                    }
                    catch (class_151 class_1515) {
                        throw RusherhackImpl48.b(class_1515);
                    }
                    ((IToggleable)((Object)iFeature)).toggle();
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1516) {
                    throw RusherhackImpl48.b(class_1516);
                }
            }
            n2 = super.mouseClicked(d, d2, n) ? 1 : 0;
        }
        return n2 != 0;
    }

    @Override
    public boolean field461() {
        boolean bl;
        block5: {
            block6: {
                long l = h ^ 0x3939AC1EBB06L;
                int n = BindSetting$2.field219();
                RusherhackImpl48 c_D22D0D = iFeature;
                IFeature iFeature = c_D22D0D.field541;
                try {
                    try {
                        bl = iFeature instanceof IToggleable;
                        if (n == 0) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl48.b(class_1512);
                    }
                    return ((IToggleable)((Object)iFeature)).isToggled();
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl48.b(class_1513);
                }
            }
            bl = true;
        }
        return bl;
    }

    public RusherhackImpl48(PanelBase<?> iClickable, PanelItemBaseImpl c_007646, IFeature iFeature) {
        super((PanelBase<?>)object, c_007646);
        block3: {
            long l = h ^ 0x5891E17D361CL;
            int n = BindSetting$2.field329();
            RusherhackImpl48 c_D22D0D = object;
            Object object = iClickable;
            iClickable = c_D22D0D;
            IFeature iFeature2 = iFeature;
            IFeature iFeature3 = iFeature2;
            ((RusherhackImpl48)iClickable).field541 = iFeature2;
            if (n == 0) {
                try {
                    if (!(iFeature3 instanceof IFeatureConfigurable)) break block3;
                    iFeature3 = iFeature;
                }
                catch (class_151 class_1512) {
                    throw RusherhackImpl48.b(class_1512);
                }
            }
            object = (IFeatureConfigurable)iFeature3;
            ((RusherhackImpl48)iClickable).string111(object.getSettings());
        }
    }

    @Override
    public boolean isVisible() {
        boolean bl;
        block11: {
            block12: {
                boolean bl2;
                block9: {
                    long l = h ^ 0x5EEEC8B09115L;
                    int n = BindSetting$2.field219();
                    RusherhackImpl48 c_D22D0D = iFeature;
                    IFeature iFeature = c_D22D0D.field541;
                    try {
                        block10: {
                            try {
                                try {
                                    try {
                                        bl2 = iFeature instanceof IHideable;
                                        if (n == 0) break block9;
                                        if (bl2) {
                                        }
                                        break block10;
                                    }
                                    catch (class_151 class_1512) {
                                        throw RusherhackImpl48.b(class_1512);
                                    }
                                    bl = ((IHideable)((Object)iFeature)).isHidden();
                                    if (n == 0) break block11;
                                }
                                catch (class_151 class_1513) {
                                    throw RusherhackImpl48.b(class_1513);
                                }
                                if (bl) break block12;
                            }
                            catch (class_151 class_1514) {
                                throw RusherhackImpl48.b(class_1514);
                            }
                        }
                        bl2 = true;
                    }
                    catch (class_151 class_1515) {
                        throw RusherhackImpl48.b(class_1515);
                    }
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    public RusherhackImpl48(PanelBase<?> panelBase, IFeature object) {
        RusherhackImpl48 c_D22D0D = object2;
        Object object2 = object;
        object = c_D22D0D;
    }

    public IFeature Y() {
        long l = h ^ 0x2DD4A92792B6L;
        return this.field541;
    }

    @Override
    public String string124() {
        long l = h ^ 0x5049DDA3D0C0L;
        return this.field541.getDisplayName();
    }

// [decompilation] body replaced: obfuscated control flow
    public void string111(List<Setting<?>> var1_1) {

    }
    public static void field342(int n) {
        invoke69 = n;
    }

    public static int field625() {
        return invoke69;
    }

    public static int field90() {
        int n = RusherhackImpl48.field625();
        try {
            if (n == 0) {
                return 97;
            }
        }
        catch (class_151 class_1512) {
            throw RusherhackImpl48.b(class_1512);
        }
        return 0;
    }

    static {
        h = RusherhackImpl47.a(3713968355883768702L, 725590100513427263L, MethodHandles.lookup().lookupClass()).a(55285015780994L);
        long l = h ^ 0x6CE1AB0D8270L;
        N = new Object[46];
        O = new String[46];
        RusherhackImpl48.h();
        if (RusherhackImpl48.field90() != 0) {
            RusherhackImpl48.field342(97);
        }
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static int y(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (O[n3] != null) {
            return n3;
        }
        Object object = N[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 17;
            case 1 -> 57;
            case 2 -> 23;
            case 3 -> 49;
            case 4 -> 47;
            case 5 -> 60;
            case 6 -> 48;
            case 7 -> 19;
            case 8 -> 15;
            case 9 -> 41;
            case 10 -> 34;
            case 11 -> 45;
            case 12 -> 52;
            case 13 -> 2;
            case 14 -> 22;
            case 15 -> 11;
            case 16 -> 3;
            case 17 -> 24;
            case 18 -> 4;
            case 19 -> 50;
            case 20 -> 59;
            case 21 -> 5;
            case 22 -> 42;
            case 23 -> 56;
            case 24 -> 39;
            case 25 -> 28;
            case 26 -> 12;
            case 27 -> 30;
            case 28 -> 35;
            case 29 -> 18;
            case 30 -> 44;
            case 31 -> 33;
            case 32 -> 51;
            case 33 -> 61;
            case 34 -> 1;
            case 35 -> 10;
            case 36 -> 9;
            case 37 -> 7;
            case 38 -> 62;
            case 39 -> 43;
            case 40 -> 55;
            case 41 -> 14;
            case 42 -> 53;
            case 43 -> 40;
            case 44 -> 0;
            case 45 -> 54;
            case 46 -> 16;
            case 47 -> 29;
            case 48 -> 26;
            case 49 -> 36;
            case 50 -> 21;
            case 51 -> 25;
            case 52 -> 37;
            case 53 -> 27;
            case 54 -> 20;
            case 55 -> 38;
            case 56 -> 13;
            case 57 -> 31;
            case 58 -> 63;
            case 59 -> 46;
            case 60 -> 58;
            case 61 -> 32;
            case 62 -> 8;
            default -> 6;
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
        RusherhackImpl48.O[n3] = new String(cArray);
        return n3;
    }

    private static void h() {
        Object[] objectArray = N;
        N[0] = "n\nAcQqr\u0010C?Keb\u0013\b.Omd\u0016RcJiq\u0014\b\u0558";
        objectArray[1] = "\u0014`{gkf\u0014`l;gi\u000e+l%g|\tZ>|7";
        objectArray[2] = ";l\"k/M'v 75Y7uk&2J10,+)]&x$&8KzW\r,9]5|) ";
        objectArray[3] = Boolean.TYPE;
        RusherhackImpl48.O[3] = "java/lang/Boolean";
        objectArray[4] = "m\u000fh\u0010\u00151q\u0015jL\u000f%a\u0016!]\u000b-g\u0013{\u0010\u000e)r\u0011!\u042f";
        objectArray[5] = Integer.TYPE;
        RusherhackImpl48.O[5] = "java/lang/Integer";
        objectArray[6] = "G/K\u001e\u000bf[5IB\u0011rK6\u0002S\u0016aMsJU\u0018g]/I\u001e0UM<XE\u000bv";
        objectArray[7] = "GVH\u007f S[LJ#:GKO\u00012=TM\nF?&CZBN27U\u0006m{>5ADAN3>C";
        objectArray[8] = "\r{sRF<\u0013si\u001d$ \u0014n";
        objectArray[9] = Void.TYPE;
        RusherhackImpl48.O[9] = "java/lang/Void";
        objectArray[10] = "vz8B.\u001cj`:\u001e4\bzcq\u000f3\u001b|&9\t=\u001dlz:B\u0015/|i+\u0019.\fZg1\n5\u000elz>\u000e0\f";
        objectArray[11] = "4iPh}((sR4g<8p\u0019%c4>uChf0+w\u0019\u011b";
        objectArray[12] = Double.TYPE;
        RusherhackImpl48.O[12] = "java/lang/Double";
        objectArray[13] = "F= \u0017zSZ'\"K`GJ$iZdOL!3\u0017iV@a2P&VH!\"U&vH!\"UARL\"\u0005X{C";
        objectArray[14] = "bBn 9;~Xl|#/n['m''h^} *>d\u001e|ge>l^lbe\u0007]Qgk'\u0007yUd";
        objectArray[15] = "\u001aBy\\D\u0005\u0006X{\u0000^\u0011\u0016[0\u0011Z\u0019\u0010^j\\W\u0000\u001c\u001ek\u001b\u0018\u0000\u0014^{\u001e\u0018 \u0014^{\u001et\u0011\u0006U";
        objectArray[16] = "y\u00077[\u000f\u0007g\u000f-\u0014h\u0006v\u0014 NN\u0000";
        objectArray[17] = "g@\u000f\b8ylO\u001eGYwgD\u001a\u001d";
        objectArray[18] = "2Rj!~!,Zpn\u001c=6Xy$\u00185+[O%$";
        objectArray[19] = "=:\u0010|s^! \u0012 iJ1#Y1nY7f\u00047u_;&\u0010|MB!<$7u_;&\u0010";
        objectArray[20] = "Xd2xi\u001eFl(7\u0004\u0004^i!z3\u0002]k";
        objectArray[21] = "r|Zy\u0007?nfX%\u001d+~e\u00134\u001a8x N2\u0001>t`Zy&>ogS0&/izT9\u0012";
        objectArray[22] = "K8<_[\u0005W\">\u0003A\u0011G!u\u0012F\u0002Ad2\u001f]\u0015V,:\u0012L\u0003\n\u0003\u0015\u0010D\u0015@";
        objectArray[23] = "_rl$CvT}}k>nGzt\"";
        objectArray[24] = ".BYHX\u007f N\u0005uX\u001e}AR\u0004Bs\"AS\u00112'z\u0013O\u0005_xz\u0012Zu";
        objectArray[25] = "\u007f~\u0006:]\u001cqrZ\u0007\u03b9}.=\u0019j\rFv-\u001fi7Cs=\u0010uEC,1Q\u0007";
        objectArray[26] = "xl\u001bz&uy-\u001c=\u001aw%8<8p_59\u0002Es.s$\u001f p}\")g{|`8&\u0015{#lyT";
        objectArray[27] = "\u0010TPAZr\u0011\u0015W\u0006fvL\u0010t\u0017\u0000tElE\u0013\rt\u0010\u0016CA\ft!";
        objectArray[28] = "WoZ\u0017\u0019QCr[\u0017dOT~.H\u001fX]k\u0013o\rET\u0002\fX\u0003\u001c[z\u0002PY_9";
        objectArray[29] = "Y}g@T#\u001e6u\u0002*?\u001bLo\u0013F3\u0006\f4DK7\u0004`s\u0015\u001bb`";
        objectArray[30] = "\u001a<-\u00123AOv|\u0006U\u030e*=;\u000b+M\u0011m*\t6q\u001av)\u001ciJJg+\u0001UK\u0011l)\u00069\f@<|b";
        objectArray[31] = "=p>A\u0015yeko\u0002i\u024a\u00075\u007f\u0004\u0004x<mo\u0002\u0007B";
        objectArray[32] = "!cU*KD|m\u001f+3\\z|\u0001.^ #u\u0010;AR#*\u001cz3";
        objectArray[33] = "W\"(2r{L`$\u007f\u0019pP+)Bsd\u0000%(3ksM0U";
        objectArray[34] = "fwk4^]h{7\t\u0477<1-3gZMaw3j4\u0002j4}{F\u000258<\t";
        objectArray[35] = "UR\u001a\u001aQC\u0005\b\u001a\u0017?S\u0014X_\u001dCU\u00125O\rBB\u0003XTON\u000fh";
        objectArray[36] = "m_x\u00019\u000bnZ5P_\\?OQ\u0007#O3Ue\u0011_\u000e5\fd\u0004.^o\fij";
        objectArray[37] = "\u0014\u0006S%oy\u000fD_h\u0004t\u0017\u0004h8th~E\u00154mp\u0012\u0002Dd8\u0014";
        objectArray[38] = "I\u00183|mP\u0011\u0003b?\u0011\u02d1s]r9|QH\u0005b?\u007fk";
        objectArray[39] = "\u0017dn|xJJj$}\u0000OPH2soJFxU&;OBp9aj\u001f\u0017\u0014";
        objectArray[40] = "Nt?\"w\u0005@xc\u001f\u013ad\u001f7 r'_G'&q\u001d";
        objectArray[41] = "bB\u00034,K2[K*I[rp\u001f65K\t\u0007A/ ^e@\u0010\u007fu:";
        objectArray[42] = "9\u00057\u0004gz5\u0011pF]{8\u0017U\\&o4\u0001iV\u0010p8\u000e`]!oU\u00061\u0003=p5[mD;\u0014";
        objectArray[43] = "--,b ,#!p_\u048fM{ $52<-u{0";
        objectArray[44] = "\u0015u\u0018\u0016w\\Fa]\u0001\n\u0002\u0015lg\u0010v\f\u001fv[ha\u0012\u0001jE\u00191\u000bIt ";
        Object[] objectArray2 = objectArray;
        objectArray[45] = "V\u001dE&vJX\u0011\u0019\u001bM+\u0000\u0010MqdZVE\u0012t\u001c";
    }

    private static Class z(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl48.y(l, l2);
            object = N[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl48.N[n] = clazz = Class.forName(O[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field m(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field n(Class clazz, String string, Class clazz2) {
        Field field = RusherhackImpl48.m(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl48.n(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field A(long l, long l2) {
        int n = RusherhackImpl48.y(l, l2);
        Object object = N[n];
        if (object instanceof String) {
            String string = O[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl48.z(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl48.z(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl48.m(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl48.N[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl48.n(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl48.N[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl48.z(1216359543941328L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method m(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method n(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = RusherhackImpl48.m(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl48.n(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method B(long l, long l2) {
        int n = RusherhackImpl48.y(l, l2);
        Object object = N[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = O[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl48.z(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl48.z(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl48.m(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl48.N[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl48.z(1216359543941328L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl48.n(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl48.N[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl48.z(1216359543941328L, 0L);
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

    private static MethodHandle g(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ba' || c == 'e' || c == '\u00de' || c == 'f') {
                field = RusherhackImpl48.A(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ba' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'e' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00de' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl48.B(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'U' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'r' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object g(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RusherhackImpl48.g(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite j(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl48" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl48.class, "g", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T g(Object... args) { return null; }
    static <T> T j(Object... args) { return null; }
}

