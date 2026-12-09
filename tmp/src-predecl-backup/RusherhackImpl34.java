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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.ColorSetting$RainbowMode;
import org.rusherhack.client.api.ui.panel.IPanelItem;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.client.impl.PanelItemBaseImpl;
import org.rusherhack.client.impl.ClickableImpl;
import org.rusherhack.client.impl.RusherhackImpl8;
import org.rusherhack.client.impl.RusherhackImpl16;
import org.rusherhack.client.impl.RusherhackImpl46;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.EnumSetting$2;
import org.rusherhack.client.impl.NumberSetting$2;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl34
extends RusherhackImpl46 {
    private final ColorSetting string43;
    private static final long h = RusherhackImpl47.a(-3078743126104600317L, 5917305173455151620L, MethodHandles.lookup().lookupClass()).a(204588269514989L);
    private static final String[] i;
    private static final String[] j;
    private static final Map l;
    private static final long m;
    private static final Object[] q;
    private static final String[] r;

    @Override
    public boolean isVisible() {
        boolean bl;
        block5: {
            block6: {
                long l = h ^ 0xB75AE848421L;
                boolean bl2 = ClickableImpl.string13();
                try {
                    try {
                        bl = this.string43.isThemeSync();
                        if (bl2) break block5;
                        if (!bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl34.a(class_1512);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl34.a(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        int n2;
        block12: {
            RusherhackImpl34 c_9C50B3;
            int n3;
            block13: {
                boolean bl;
                ColorSetting colorSetting;
                block14: {
                    block15: {
                        long l = h ^ 0x2BE304D283A6L;
                        boolean bl2 = ClickableImpl.string13();
                        n3 = n;
                        c_9C50B3 = this;
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                n2 = c_9C50B3.field339(d, d2);
                                                if (bl2) break block12;
                                                if (n2 == 0) break block13;
                                            }
                                            catch (class_151 class_1512) {
                                                throw RusherhackImpl34.a(class_1512);
                                            }
                                            n2 = n3;
                                            if (bl2) break block12;
                                        }
                                        catch (class_151 class_1513) {
                                            throw RusherhackImpl34.a(class_1513);
                                        }
                                        if (n2 != 0) break block13;
                                    }
                                    catch (class_151 class_1514) {
                                        throw RusherhackImpl34.a(class_1514);
                                    }
                                    RusherhackImpl34 c_9C50B32 = c_9C50B3;
                                    colorSetting = c_9C50B32.string43;
                                    bl = c_9C50B32.string43.isRainbow();
                                    if (bl2) break block14;
                                }
                                catch (class_151 class_1515) {
                                    throw RusherhackImpl34.a(class_1515);
                                }
                                if (bl) break block15;
                            }
                            catch (class_151 class_1516) {
                                throw RusherhackImpl34.a(class_1516);
                            }
                            bl = (3 >> 1) != 0;
                            break block14;
                        }
                        catch (class_151 class_1517) {
                            throw RusherhackImpl34.a(class_1517);
                        }
                    }
                    bl = false;
                }
                colorSetting.setRainbow(bl);
                return (5 >> 2) != 0;
            }
            n2 = super.mouseClicked(d, d2, n3) ? 1 : 0;
        }
        return n2 != 0;
    }

    @Override
    public String string124() {
        long l = h ^ 0x5D2BB97C5F4L;
        long unused0 = 0x7C2B7A94EF40C9E7L ^ l;
        return "Rainbow";
    }

    @Override
    public boolean field461() {
        long l = h ^ 0x6CA2CA2AAE32L;
        return this.string43.isRainbow();
    }

    public RusherhackImpl34(PanelBase<?> panelBase, PanelItemBaseImpl object, ColorSetting object2) {
        long l = h ^ 0x62A5BA4CC59DL;
        RusherhackImpl34 c_9C50B3 = object3;
        Object object3 = object2;
        Object object4 = object2 = c_9C50B3;
        ((RusherhackImpl34)object4).string43 = object3;
        long unused0 = 0x25C17C450D493679L ^ l;
        object = new EnumSetting$2((RusherhackImpl34)object2, "Override", ColorSetting$RainbowMode.DEFAULT, (ColorSetting)object3);
        long unused1 = 0x16AE81ED7B52A78DL ^ l;
        object3 = new NumberSetting$2((RusherhackImpl34)object2, "Offset", 3 ^ 3, 5 >> 3, (int)m, (ColorSetting)object3);
        ((PanelItemBase)object4).addSubItem((IPanelItem)new RusherhackImpl8(panelBase, (PanelItemBaseImpl)object2, (EnumSetting<?>)object));
        Object object5 = object2;
        ((PanelItemBase)object2).addSubItem((IPanelItem)new RusherhackImpl16(panelBase, (PanelItemBaseImpl)object2, (NumberSetting<?>)object3));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        q = new Object[29];
        r = new String[29];
        RusherhackImpl34.h();
        l = new HashMap(13);
        long l = h ^ 0x15688ADD9D77L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u00c2F;\u00bb\u00f5\u00d9\u00d5x>\u009c\u0010\u00b7\u0007\u0087\u00c5{\u0010\u00b1RK\u00bb(h\u009d\u00a2oVd+\u009d\u0090\u00fb\u00c6 \u00e8\u0007/\u00a2\u00f4\u0096\u00b2\rpD\u0092\u00e6Q\u00eb\u00d9u\n\u00bc\u00ef\u0000\u0099V\u00e7\u00b6Z\u0004\u00f8b\u0010\u00a0OR";
        int n2 = "\u00c2F;\u00bb\u00f5\u00d9\u00d5x>\u009c\u0010\u00b7\u0007\u0087\u00c5{\u0010\u00b1RK\u00bb(h\u009d\u00a2oVd+\u009d\u0090\u00fb\u00c6 \u00e8\u0007/\u00a2\u00f4\u0096\u00b2\rpD\u0092\u00e6Q\u00eb\u00d9u\n\u00bc\u00ef\u0000\u0099V\u00e7\u00b6Z\u0004\u00f8b\u0010\u00a0OR".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = RusherhackImpl34.b(byArray3).intern();
            if ((n4 += n3) >= n2) break;
            n3 = string.charAt(n4);
        }
        i = stringArray;
        j = new String[3];
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        int n6 = 1;
        while (true) {
            if (n6 >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l2 = -1959927424653050105L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                m = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                break;
            }
            byArray5 = byArray5;
            byArray5[n6] = (byte)(l << n6 * 8 >>> 56);
            ++n6;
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4EB8;
        if (j[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])RusherhackImpl34.l.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    RusherhackImpl34.l.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl34", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = i[n2].getBytes("ISO-8859-1");
            RusherhackImpl34.j[n2] = RusherhackImpl34.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return j[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RusherhackImpl34.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl34" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int y(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (r[n3] != null) {
            return n3;
        }
        Object object = q[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 21;
            case 1 -> 39;
            case 2 -> 54;
            case 3 -> 15;
            case 4 -> 8;
            case 5 -> 45;
            case 6 -> 47;
            case 7 -> 46;
            case 8 -> 33;
            case 9 -> 16;
            case 10 -> 55;
            case 11 -> 59;
            case 12 -> 20;
            case 13 -> 6;
            case 14 -> 50;
            case 15 -> 7;
            case 16 -> 51;
            case 17 -> 29;
            case 18 -> 27;
            case 19 -> 52;
            case 20 -> 12;
            case 21 -> 17;
            case 22 -> 4;
            case 23 -> 9;
            case 24 -> 0;
            case 25 -> 61;
            case 26 -> 53;
            case 27 -> 22;
            case 28 -> 60;
            case 29 -> 36;
            case 30 -> 18;
            case 31 -> 48;
            case 32 -> 23;
            case 33 -> 43;
            case 34 -> 28;
            case 35 -> 38;
            case 36 -> 35;
            case 37 -> 19;
            case 38 -> 5;
            case 39 -> 49;
            case 40 -> 57;
            case 41 -> 44;
            case 42 -> 62;
            case 43 -> 34;
            case 44 -> 58;
            case 45 -> 3;
            case 46 -> 25;
            case 47 -> 32;
            case 48 -> 30;
            case 49 -> 40;
            case 50 -> 10;
            case 51 -> 42;
            case 52 -> 11;
            case 53 -> 24;
            case 54 -> 2;
            case 55 -> 13;
            case 56 -> 26;
            case 57 -> 1;
            case 58 -> 63;
            case 59 -> 56;
            case 60 -> 14;
            case 61 -> 41;
            case 62 -> 37;
            default -> 31;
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
        RusherhackImpl34.r[n3] = new String(cArray);
        return n3;
    }

    private static void h() {
        Object[] objectArray = q;
        q[0] = "\u001cQ~2N1\u0000K|nT%\u0010H7\u007fP-\u0016Mm2U)\u0003O7\u0134";
        objectArray[1] = Boolean.TYPE;
        RusherhackImpl34.r[1] = "java/lang/Boolean";
        objectArray[2] = "c} X!A\u007fg\"\u0004;Uodi\u0015?]ia3X:Y|ci'";
        objectArray[3] = "mwY\t#VmwNU/Yw<NK/LpM\u001c\u0012\u007f";
        objectArray[4] = "\n'N`+Q\u0016=L<1E\u0006>\u0007-5M\u0000;]`8T\f{Z+-P\f;N`\u001aK\t:[\u001d<P\u0011<G)";
        objectArray[5] = ".\u0006,=_-2\u001c.aE9\"\u001fepA1$\u001a?=L((Z>z\u0003/(\u001a/|Zv\"\u001b%gH 5Z\b|C,$\f?RN,(\u001b%";
        objectArray[6] = "\u0003 f&b{\b/wi\u001fc\u001b(~ ";
        objectArray[7] = "\fW@$\u0007\u0014\u0007XQk`\u0016\u0012SQ [";
        objectArray[8] = Integer.TYPE;
        RusherhackImpl34.r[8] = "java/lang/Integer";
        objectArray[9] = "\u0019\u0019Dd3t\u0005\u0003F8)`\u0015\u0000\r)-h\u0013\u0005Wd q\u001fEV#oq\u0017\u0005F&oQ\u0017\u0005F&\bu\u0013\u0006a+2d";
        objectArray[10] = "\t\\:\bB\u007f\u0015F8TXk\u0005EsE\\c\u0003@)\bQz\u000f\u0000(O\u001ez\u0007@8J\u001eC6O3C\\C\u0012K0";
        objectArray[11] = Void.TYPE;
        RusherhackImpl34.r[11] = "java/lang/Void";
        objectArray[12] = "j-kN\u001bov7i\u0012\u0001{f4\"\u0003\u0005s`1xN\bjlq\u007f\u0005\u001dnl1kN*ui0~3\fnq6b\u0007MHd6b\u0002\u0006mH0h\u0005";
        objectArray[13] = "JH\u0003t*\u001aVR\u0001(0\u000eFQJ94\u0006@T\u0010t9\u001fL\u0014\u0011.1\u0003V\u0014\u000b82\nFN\u0017t\u000b\fWU\b6:\u000eW";
        objectArray[14] = "9T\u0000TGH%N\u0002\b]\\5MI\u0019YT3H\u0013T\\P&JI\u0127";
        objectArray[15] = Double.TYPE;
        RusherhackImpl34.r[15] = "java/lang/Double";
        objectArray[16] = "5)\u001eW^i>&\u000f\u0018?g5-\u000bB";
        objectArray[17] = "*\\'R0^0Dn0\u011ce;H?W9[pN70";
        objectArray[18] = "l)bU\u0013]).9\u0016oRUk;\u001f\rB'7jU\u001f;oj0M\u0016I3;z_o";
        objectArray[19] = "y\\|Vh{!Qo\u0010\u0010\"9lwCu.\u0019AqE\u00103-Qp\u0016.x+Y\u0017";
        objectArray[20] = "\u001a\u0019cH\u0012IVHcY~]N\u0010gI9M'J&X\f\u001e\u0016\r \u001eG#\u001a\u0019cH\u0012IVHcY~";
        objectArray[21] = "8x\t\u0006\u007fEx4\u0011\u001d\u001dKj$ \u0007wcz%\u001ez\"Ay'\u001a\u0019v\u001a6!{J O;q\u001d\nqRjH";
        objectArray[22] = "00\u0011\"LT=l\u001d-7}M\u0019i\u0016sm\u0000gGz^Jej\u001bvQ";
        objectArray[23] = "\u0002\u0018F\u001dh\u001f\u0006\n\u001bG\u0002\u030ek\u001aKPz\u0010R\nA_?q\u0002\u0013YZcH\u0012\u0019V\u001f\u0002\u0001\u0004\u0012L\u001a<J\u0002\u001a+";
        objectArray[24] = "&`\t2\u001e6cgRqb\u01e5\u001f#\u0007#\u001a('{\n0\\";
        objectArray[25] = "pO\u001f\u0012Ym2XE\u00165#K\b\u0014\u0014\tlrD\u0007G\u0004\u000fw]\u001fJV6;NLG5";
        objectArray[26] = "u\u0018\u0018\tF\u0017-\u0015\u000bO>N5.\u001a\u0010XE)\u000bs\u0001QN)LMJWFN";
        objectArray[27] = "\u0011-DVn\u001aI W\u0010\u0016YG=uGwD@&P.fMK&\u0017\u0010-KCA\u0014B}ZRyLOn\u001c*";
        Object[] objectArray2 = objectArray;
        objectArray[28] = ".*{bw`v$9c\u0018>\u001fw/<$q&;<o)\u0012#\"$b{+o1wo\u0018";
    }

    private static Class z(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl34.y(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl34.q[n] = clazz = Class.forName(r[n]);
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
        Field field = RusherhackImpl34.m(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl34.n(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field A(long l, long l2) {
        int n = RusherhackImpl34.y(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = r[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl34.z(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl34.z(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl34.m(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl34.q[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl34.n(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl34.q[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl34.z(1129910864364186L, 0L);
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
        Method method = RusherhackImpl34.m(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl34.n(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method B(long l, long l2) {
        int n = RusherhackImpl34.y(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = r[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl34.z(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl34.z(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl34.m(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl34.q[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl34.z(1129910864364186L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl34.n(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl34.q[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl34.z(1129910864364186L, 0L);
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
            if (c == '\u00db' || c == '\u00d5' || c == '\u00dd' || c == '\u00ee') {
                field = RusherhackImpl34.A(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00db' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d5' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl34.B(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'w' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl34.g(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl34" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl34.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle1() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl34.class, "g", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
    static <T> T g(Object... args) { return null; }
}

