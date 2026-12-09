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
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.panel.IPanelItem;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.client.impl.PanelItemBaseImpl;
import org.rusherhack.client.impl.ResizeableWindow$2;
import org.rusherhack.client.impl.Rusherhack$80;
import org.rusherhack.client.impl.RusherhackImpl28;
import org.rusherhack.client.impl.RusherhackImpl30;
import org.rusherhack.client.impl.RusherhackImpl41;
import org.rusherhack.client.impl.RusherhackImpl46;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.OptionSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.Version;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl8
extends RusherhackImpl41 {
    private RusherhackImpl28 string20;
    private static final long j = RusherhackImpl47.a(-7504377433454858032L, 6348139193521014809L, MethodHandles.lookup().lookupClass()).a(87262966914445L);
    private static final String l;
    private static final Object[] m;
    private static final String[] q;

    @Override
    public String string103() {
        long l = j ^ 0x278339219F5BL;
        return ((Setting)this.field144).getDisplayValue();
    }

    public RusherhackImpl8(PanelBase<?> panelBase, PanelItemBaseImpl c_007646, StringSetting object) {
        RusherhackImpl8 c_2BDEC8 = object2;
        Object object2 = object;
        object = c_2BDEC8;
    }

    public RusherhackImpl8(PanelBase<?> iClickable, PanelItemBaseImpl c_007646, Setting setting, boolean bl) {
        super((PanelBase<?>)object, c_007646, (Setting)setting);
        long l = j ^ 0x5CDC36244447L;
        RusherhackImpl8 c_2BDEC8 = object;
        Object object = iClickable;
        iClickable = c_2BDEC8;
        ((RusherhackImpl8)iClickable).string20 = null;
        if (bl) {
            object = new StringSetting(Version.$(RusherhackImpl8.l), "");
            ((RusherhackImpl8)iClickable).string20 = new RusherhackImpl28(((PanelItemBase)iClickable).panel, (PanelItemBaseImpl)iClickable, (StringSetting)object);
            ((PanelItemBase)iClickable).addSubItem((IPanelItem)((RusherhackImpl8)iClickable).string20);
        }
        IClickable iClickable2 = iClickable;
        ((PanelItemBase)iClickable).addSubItem((IPanelItem)new Rusherhack$80((RusherhackImpl8)iClickable2, ((PanelItemBase)iClickable).panel, (PanelItemBaseImpl)iClickable2));
    }

    public static /* synthetic */ Setting string140(RusherhackImpl8 c_2BDEC8) {
        long l = j ^ 0x1188598F5D35L;
        return c_2BDEC8.field144;
    }

    public static /* synthetic */ Setting invoke126(RusherhackImpl8 c_2BDEC8) {
        long l = j ^ 0x4A13CA2BB761L;
        return c_2BDEC8.field144;
    }

    public RusherhackImpl8(PanelBase<?> panelBase, PanelItemBaseImpl c_007646, EnumSetting<?> object) {
        RusherhackImpl8 c_2BDEC8 = object2;
        Object object2 = object;
        object = c_2BDEC8;
    }

    public RusherhackImpl8(PanelBase<?> panelBase, PanelItemBaseImpl c_007646, OptionSetting object) {
        RusherhackImpl8 c_2BDEC8 = object2;
        Object object2 = object;
        object = c_2BDEC8;
    }

    @Override
    public void render(RenderContext object, double d, double d2) {
        long l = j ^ 0x427FDF436BD6L;
        RusherhackImpl8 c_2BDEC8 = object2;
        Object object2 = object;
        Object object3 = object = c_2BDEC8;
        ((PanelItemBase)object3).getPanel().getRenderer();
        ((PanelItemBase)object3).getPanel().getFontRenderer();
        ((RusherhackImpl30)object3).field149 = ((RusherhackImpl46)object3).field581(d, d2);
        super.render((RenderContext)object2, d, d2);
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public boolean mouseClicked(double var1_2, double var3_3, int var5_4) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    @Override
    public void field210(IFontRenderer object) {
        RusherhackImpl8 c_2BDEC8 = object2;
        Object object2 = object;
        object = c_2BDEC8;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        m = new Object[40];
        q = new String[40];
        RusherhackImpl8.j();
        long l = j ^ 0x6B6779D9F5ADL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("N\u0002\u00b2\u0083\u00ad\u0094\u0087\u00c3".getBytes("ISO-8859-1"));
                RusherhackImpl8.l = RusherhackImpl8.b(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String b(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static int G(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (q[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 5;
            case 1 -> 41;
            case 2 -> 37;
            case 3 -> 28;
            case 4 -> 50;
            case 5 -> 8;
            case 6 -> 40;
            case 7 -> 32;
            case 8 -> 33;
            case 9 -> 20;
            case 10 -> 15;
            case 11 -> 23;
            case 12 -> 18;
            case 13 -> 29;
            case 14 -> 48;
            case 15 -> 52;
            case 16 -> 61;
            case 17 -> 6;
            case 18 -> 58;
            case 19 -> 60;
            case 20 -> 53;
            case 21 -> 4;
            case 22 -> 36;
            case 23 -> 0;
            case 24 -> 44;
            case 25 -> 12;
            case 26 -> 16;
            case 27 -> 49;
            case 28 -> 17;
            case 29 -> 47;
            case 30 -> 13;
            case 31 -> 25;
            case 32 -> 21;
            case 33 -> 30;
            case 34 -> 9;
            case 35 -> 22;
            case 36 -> 39;
            case 37 -> 45;
            case 38 -> 26;
            case 39 -> 55;
            case 40 -> 24;
            case 41 -> 43;
            case 42 -> 10;
            case 43 -> 38;
            case 44 -> 57;
            case 45 -> 54;
            case 46 -> 11;
            case 47 -> 34;
            case 48 -> 63;
            case 49 -> 2;
            case 50 -> 27;
            case 51 -> 7;
            case 52 -> 31;
            case 53 -> 42;
            case 54 -> 56;
            case 55 -> 35;
            case 56 -> 62;
            case 57 -> 3;
            case 58 -> 51;
            case 59 -> 1;
            case 60 -> 14;
            case 61 -> 59;
            case 62 -> 19;
            default -> 46;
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
        RusherhackImpl8.q[n3] = new String(cArray);
        return n3;
    }

    private static void j() {
        Object[] objectArray = m;
        m[0] = "\f1Z\u001d\u001b8\u0010+XA\u0001,\u0000(\u0013P\u0005$\u0006-I\u001d\u0000 \u0013/\u0013\u0532";
        objectArray[1] = "e+\u0005&FNy1\u0007z\\Zi2Lk[Iow\u0011m@Oc7\u0005&g^~-\u000bfS";
        objectArray[2] = "r\u0018\u000evJ{y\u0017\u001f97cj\u0010\u0016p";
        objectArray[3] = "\u0005>w\u000e/9\u0019$uR5-\t'>C1%\u000f\"d\u000e4!\u001a >z";
        objectArray[4] = Double.TYPE;
        RusherhackImpl8.q[4] = "java/lang/Double";
        objectArray[5] = Integer.TYPE;
        RusherhackImpl8.q[5] = "java/lang/Integer";
        objectArray[6] = " \u001bM}=S<\u0001O!'G,\u0002\u00040#O*\u0007^}.V&G_:aV.\u0007O?av.\u0007O?\u0006R*\u0004h2<C";
        objectArray[7] = "[A,Y\t\u0006G[.\u0005\u0013\u0012WXe\u0014\u0017\u001aQ]?Y\u001a\u0003]\u001d>\u001eU\u0003U].\u001bU#U].\u001b9\u0012GV";
        objectArray[8] = "QH%V\"*MR'\n8>]Ql\u001b<6[T6V92NVl\u025a";
        objectArray[9] = "ny\u001a\u0010\u0013Yrc\u0018L\tMb`S]\rEde\t\u0010\u0000\\h%\u000f[\u000fHdySX\u000eBu%4x\u000eBuY\u0018P\u0005Isn\u000f";
        objectArray[10] = "P\u0012ZqH0L\bX-R$\\\u000b\u0013<V,Z\u000eIq[5VNO:T!Z\u0012\u0013\u0016h Q\u0004X-_7\r$";
        objectArray[11] = "\u0007+W\u0000|)\u001b1U\\f=\u000b2\u001eMb5\r7D\u0000g1\u00185\u001e\u020d";
        objectArray[12] = Boolean.TYPE;
        RusherhackImpl8.q[12] = "java/lang/Boolean";
        objectArray[13] = "\\\\_d_z@F]8EnPE\u0016)B}V\u0000K/Y{Z@_dhaFCk/Y{Z@_";
        objectArray[14] = Void.TYPE;
        RusherhackImpl8.q[14] = "java/lang/Void";
        objectArray[15] = "s\u0010\u00029]zo\n\u0000eGn\u007f\tKtCfy\f\u00119Fbl\u000eK\u014a";
        objectArray[16] = "\u0003e\u0003I\nT\u001f\u007f\u0001\u0015\u0010@\u000f|J\u0004\u0014H\ty\u0010I\u0011L\u001c{J\u0492";
        objectArray[17] = "x\"\u0005-lFx\"\u0012q`Ibi\u0012o`\\e\u0018@60";
        objectArray[18] = "=*K)\u0016<!0Iu\f(13\u0002d\b 76X)\u00059;vYnJ936IkJ\u0000\u00029Bb\b\u0000&=A";
        objectArray[19] = "\u001fxY\t8\u0017\u0003b[U\"\u0003\u0013a\u0010D%\u0010\u0015$KS#\u000e\u0003$hB8\u0011\u0019eP";
        objectArray[20] = "=g\u000bS\u001bD!}\t\u000f\u0001P1~B\u001e\u0005X7{\u0018S\u0000\\\"yB\u0499";
        objectArray[21] = "cG\u000f(~\u0007hH\u001eg\u001f\tcC\u001a=";
        objectArray[22] = "\u0011z7arrNk\"c\t\u040a.1!8xgU|`hb\u0016";
        objectArray[23] = "P/q\u0018\u000ef^`xZ|z\u0007zaM\u0019v\u0007m\u001b\u0011\u0001z\u0001`eO\u001a{\u001a\u0011";
        objectArray[24] = "`r~ 3lr?&R\u01d0\u0011pp'58\u007f5fl";
        objectArray[25] = "dx[kLh:t\u0003dt/1tU\u007ftj7\"W#M8$tI";
        objectArray[26] = "6Vu%t\rt\u0003(7\u000b\u056e\f\\u,m\u0016s\u0001%/si7Y:;t\u0016j\t9%\u000bR~\u0007&ed\u0011i\b']";
        objectArray[27] = "C[(1\u000f4\u001dWp>7d\u0012M\u0013(Qf\u001b1v.\u0007dG\b$=Qz\u007f";
        objectArray[28] = "1a~GH\u001dcz,\t(\u011fX5=WY\u0000#x|\u0007Cqix$WY\u000f7c%L(";
        objectArray[29] = ")>\u0001}Rbw2Yrj4y89p\u0000\u001ci9\u0007\r\u0001 o>\u001aj\u0012\"i8b<\u0017<u%\u001cb\f=nT";
        objectArray[30] = "1/Ni!ct|Y0\u001e\u0197\u000f*E2s `iR=r";
        objectArray[31] = "/16x\u000f*!~?:};sd&-\u0018:xs\\q\u00006~~\"/\u001b7e\u000f";
        objectArray[32] = "\rBja\u0015\u001b_Y8/u\u0308d\u001do`\u0013\b\u001b@?c\rw_\u0018 w\n\b\u0002H#iuG\u001cF `\u000e\n]\u0016:\u0011";
        objectArray[33] = "E\u001cf\u0000N}M\u000e1\u0001\u007fn)_aC\u0015+M\u000f:\u0000BB\u0013\\*[\u0016&C\u0007i\f\u007f";
        objectArray[34] = "Y\u007f^4w9\u000bd\fz\u0017\u01210+\u001d$f$Kf\\t|U";
        objectArray[35] = "\u0000,\u001c\u0006xME:WawN\u0003\u0010D\u001a`G\u0016-{\b|^\u0012\\\u001fXjI\u00168O\u0003)\u001e\u007f";
        objectArray[36] = "!5p?2/z5p \f+K'a`e\"t<q5cB #61l};3c7\f";
        objectArray[37] = "\u0012,g\u0016vF@?1\bN\u0010B?\u0019\u001e(\u0003u.1\u0015#\u0005B9WG*\u001eI|>\u0010<O\u001fC";
        objectArray[38] = ".^A9\nU|M\u0017'2\u0003~M+;T\u0000~K\u001c,2Sq\r\u0016*K\u0010qC\u000fV";
        Object[] objectArray2 = objectArray;
        objectArray[39] = "Rh\u001a2\u0006q\th\u001a-8\u01208|\u000e3R \u0000{\u0007:\u0000";
    }

    private static Class H(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl8.G(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl8.m[n] = clazz = Class.forName(q[n]);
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
        Field field = RusherhackImpl8.q(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl8.r(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field I(long l, long l2) {
        int n = RusherhackImpl8.G(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = q[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl8.H(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl8.H(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl8.q(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl8.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl8.r(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl8.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl8.H(1508849646463083L, 0L);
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
        Method method = RusherhackImpl8.q(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl8.r(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method J(long l, long l2) {
        int n = RusherhackImpl8.G(l, l2);
        Object object = m[n];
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
                clazz3 = RusherhackImpl8.H(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl8.H(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl8.q(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl8.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl8.H(1508849646463083L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl8.r(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl8.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl8.H(1508849646463083L, 0L);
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
            if (c == '\u00f4' || c == '\u00f3' || c == '\u00d3' || c == '\u00c3') {
                field = RusherhackImpl8.I(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f3' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl8.J(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl8.i(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl8" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl8.class, "i", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T i(Object... args) { return null; }
}

