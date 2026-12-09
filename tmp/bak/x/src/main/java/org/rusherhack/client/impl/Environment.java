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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Environment
extends ToggleableModule {
    public final BooleanSetting decrypt7;
    private final BooleanSetting field511;
    public final BooleanSetting field165;
    private final BooleanSetting field202;
    private final ColorSetting field439;
    private final BooleanSetting field433;
    public final ColorSetting field174;
    public final ColorSetting string86;
    public final BooleanSetting field534;
    private final BooleanSetting field366;
    public final BooleanSetting field446;
    private final ColorSetting field572;
    public final ColorSetting field319;
    private final ColorSetting invoke23;
    public static Environment field552;
    public final ColorSetting field281;
    public final BooleanSetting string105;
    public final BooleanSetting field449;
    public final ColorSetting l;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    public Environment() {
        super("Environment", "Modifies the environment", ModuleCategory.WORLD);
        long l = a ^ 0x2F8E60B54782L;
        Environment module_15DF97 = this;
        long unused0 = 0x5B3A816D6E66C39AL ^ l;
        long unused1 = 0x3840EDDA97364A23L ^ l;
        Environment module_15DF972 = this;
        long unused2 = 0x1D8C86C8C96D8C11L ^ l;
        long unused3 = 0x367876EC164A61E6L ^ l;
        module_15DF97.decrypt7 = new BooleanSetting("World", "Changes the color of the world", (3 & 4) != 0);
        Environment module_15DF973 = this;
        long unused4 = 0x123CCC7B87FDB39L ^ l;
        module_15DF972.field319 = new ColorSetting("Color", Color.CYAN).setAlphaAllowed((3 ^ 3) != 0);
        Environment module_15DF974 = this;
        long unused5 = 0x4449C4DF0142C25DL ^ l;
        module_15DF97.field202 = new BooleanSetting("Fog", (3 ^ 3) != 0);
        Environment module_15DF975 = this;
        long unused6 = 0x34154DD4D03CCA00L ^ l;
        module_15DF97.field433 = new BooleanSetting("Overworld", (3 & 5) != 0);
        Environment module_15DF976 = this;
        long unused7 = 0x323CB0BE9A702C7BL ^ l;
        module_15DF97.field572 = new ColorSetting("Color", Color.CYAN);
        Environment module_15DF977 = this;
        long unused8 = 0x5F817319221CD57L ^ l;
        module_15DF97.field511 = new BooleanSetting("Nether", (4 ^ 5) != 0);
        Environment module_15DF978 = this;
        long unused9 = 0x20AD3D3372E005BL ^ l;
        module_15DF97.field439 = new ColorSetting("Color", Color.CYAN);
        Environment module_15DF979 = this;
        long unused10 = 0x621BDEB79E8AC9CFL ^ l;
        module_15DF97.field366 = new BooleanSetting("End", (4 ^ 5) != 0);
        Environment module_15DF9710 = this;
        long unused11 = 0x20AD3D3372E005BL ^ l;
        module_15DF97.invoke23 = new ColorSetting("Color", Color.CYAN);
        Environment module_15DF9711 = this;
        long unused12 = 0x780D4FAEEDB26374L ^ l;
        long unused13 = 0x2DD97EFF8A0C7A9EL ^ l;
        module_15DF97.field449 = new BooleanSetting("Sky", "Changes the color of the sky", (3 ^ 3) != 0);
        Environment module_15DF9712 = this;
        long unused14 = 0x12E71138E040BBD6L ^ l;
        module_15DF97.field534 = new BooleanSetting("Overworld", (4 ^ 5) != 0);
        Environment module_15DF9713 = this;
        long unused15 = 0x20AD3D3372E005BL ^ l;
        module_15DF97.field174 = new ColorSetting("Color", Color.CYAN).setAlphaAllowed((2 & 5) != 0);
        Environment module_15DF9714 = this;
        long unused16 = 0x42C92DACADEE6218L ^ l;
        module_15DF97.string105 = new BooleanSetting("Nether", (4 ^ 5) != 0);
        Environment module_15DF9715 = this;
        long unused17 = 0x20AD3D3372E005BL ^ l;
        module_15DF97.string86 = new ColorSetting("Color", Color.CYAN).setAlphaAllowed(5 >> 3);
        Environment module_15DF9716 = this;
        long unused18 = 0x652E585740DDAC5BL ^ l;
        module_15DF97.field165 = new BooleanSetting("End", (2 ^ 3) != 0);
        Environment module_15DF9717 = this;
        long unused19 = 0x20AD3D3372E005BL ^ l;
        module_15DF97.l = new ColorSetting("Color", Color.CYAN).setAlphaAllowed((3 ^ 3) != 0);
        Environment module_15DF9718 = this;
        long unused20 = 0x4FB09124B0CC6A20L ^ l;
        long unused21 = 0x1BF97D8EAF9A410FL ^ l;
        module_15DF97.field446 = new BooleanSetting("Cloud", "Changes the color of clouds", (2 & 5) != 0);
        Environment module_15DF9719 = this;
        long unused22 = 0x67841679D1A79B28L ^ l;
        module_15DF97.field281 = new ColorSetting("Color", Color.CYAN).setAlphaAllowed((3 ^ 3) != 0);
        field552 = module_15DF97;
        Setting[] settingArray = new Setting[2 ^ 3];
        settingArray[2 & 5] = this.field319;
        Environment.d("\u00d8", (Object)module_15DF97.decrypt7, (Object)settingArray, (long)-7238219340902893751L, (long)l);
        Setting[] settingArray2 = new Setting[3];
        settingArray2[3 >> 2] = this.field433;
        settingArray2[5 >> 2] = this.field511;
        settingArray2[2] = this.field366;
        Environment.d("\u00d8", (Object)this.field202, (Object)settingArray2, (long)-7238219340902893751L, (long)l);
        Setting[] settingArray3 = new Setting[5 >> 2];
        settingArray3[2 & 5] = this.field572;
        Environment.d("\u00d8", (Object)this.field433, (Object)settingArray3, (long)-7238219340902893751L, (long)l);
        Setting[] settingArray4 = new Setting[4 ^ 5];
        settingArray4[2 & 5] = this.field439;
        Environment.d("\u00d8", (Object)this.field511, (Object)settingArray4, (long)-7238219340902893751L, (long)l);
        Setting[] settingArray5 = new Setting[2 ^ 3];
        settingArray5[2 & 5] = this.invoke23;
        Environment.d("\u00d8", (Object)this.field366, (Object)settingArray5, (long)-7238219340902893751L, (long)l);
        Setting[] settingArray6 = new Setting[3];
        settingArray6[2 & 5] = this.field534;
        settingArray6[3 & 5] = this.string105;
        settingArray6[2] = this.field165;
        Environment.d("\u00d8", (Object)this.field449, (Object)settingArray6, (long)-7238219340902893751L, (long)l);
        Setting[] settingArray7 = new Setting[3 >> 1];
        settingArray7[3 & 4] = this.field174;
        Environment.d("\u00d8", (Object)this.field534, (Object)settingArray7, (long)-7238219340902893751L, (long)l);
        Setting[] settingArray8 = new Setting[3 >> 1];
        settingArray8[3 >> 2] = this.string86;
        Environment.d("\u00d8", (Object)this.string105, (Object)settingArray8, (long)-7238219340902893751L, (long)l);
        Setting[] settingArray9 = new Setting[5 >> 2];
        settingArray9[2 & 5] = this.l;
        Environment.d("\u00d8", (Object)this.field165, (Object)settingArray9, (long)-7238219340902893751L, (long)l);
        Setting[] settingArray10 = new Setting[3 >> 1];
        settingArray10[3 & 4] = this.field281;
        Environment.d("\u00d8", (Object)this.field446, (Object)settingArray10, (long)-7238219340902893751L, (long)l);
        Setting[] settingArray11 = new Setting[3];
        settingArray11[3 & 4] = this.decrypt7;
        settingArray11[3 & 5] = this.field449;
        settingArray11[2] = this.field446;
        Environment.d("\u00d8", (Object)this, (Object)settingArray11, (long)-7237679917136424733L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static String a(byte[] byArray) {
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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x39B5;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Environment", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes("ISO-8859-1");
            Environment.c[n2] = Environment.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Environment.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Environment" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 20;
            case 1 -> 58;
            case 2 -> 55;
            case 3 -> 5;
            case 4 -> 22;
            case 5 -> 28;
            case 6 -> 26;
            case 7 -> 56;
            case 8 -> 37;
            case 9 -> 18;
            case 10 -> 33;
            case 11 -> 40;
            case 12 -> 53;
            case 13 -> 44;
            case 14 -> 62;
            case 15 -> 4;
            case 16 -> 59;
            case 17 -> 14;
            case 18 -> 29;
            case 19 -> 57;
            case 20 -> 15;
            case 21 -> 31;
            case 22 -> 13;
            case 23 -> 12;
            case 24 -> 16;
            case 25 -> 39;
            case 26 -> 36;
            case 27 -> 38;
            case 28 -> 35;
            case 29 -> 45;
            case 30 -> 27;
            case 31 -> 41;
            case 32 -> 49;
            case 33 -> 2;
            case 34 -> 9;
            case 35 -> 52;
            case 36 -> 51;
            case 37 -> 61;
            case 38 -> 47;
            case 39 -> 50;
            case 40 -> 24;
            case 41 -> 43;
            case 42 -> 48;
            case 43 -> 21;
            case 44 -> 3;
            case 45 -> 7;
            case 46 -> 10;
            case 47 -> 60;
            case 48 -> 1;
            case 49 -> 42;
            case 50 -> 6;
            case 51 -> 30;
            case 52 -> 19;
            case 53 -> 23;
            case 54 -> 25;
            case 55 -> 11;
            case 56 -> 46;
            case 57 -> 8;
            case 58 -> 17;
            case 59 -> 63;
            case 60 -> 54;
            case 61 -> 0;
            case 62 -> 34;
            default -> 32;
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
        Environment.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "\u000fp\u0012\u001af\u000b\u0012eJ8'\u0006\nc";
        objectArray[1] = "D\u001f9\u0002.ZX\u0005;^4NH\u0006pO0FN\u0003*\u00025B[\u0001p\u04ac";
        objectArray[2] = ">0q%yM\"*sycY2)8hgQ4,b%jH8len\u007fL8,q%HW=-dXnL%+xl";
        objectArray[3] = "\u000f8\\@\u001d\u0012\u0013\"^\u001c\u0007\u0006\u0003!\u0015\r\u0000\u0015\u0005dH\u000b\u001b\u0013\t$\\@<\u0002\u0014>R\u0000\b";
        objectArray[4] = "T{*xnN}B6bl\u0012gV&a'\u0003`E $z\u0005{C,dnN\\R1~`\u000eh\f";
        objectArray[5] = Void.TYPE;
        Environment.g[5] = "java/lang/Void";
        objectArray[6] = Boolean.TYPE;
        Environment.g[6] = "java/lang/Boolean";
        objectArray[7] = "U@7:]\u0011IZ5fG\u0005YY~w@\u0016_\u001c#q[\u0010S\\7:m\u000bU^5uA7_F$}A\u0003";
        objectArray[8] = "4p\"g8~(j ;\"j8ik*%y>,' $ou@,'.F:l$./y\u0019c6,";
        objectArray[9] = "u51V(U~: \u0019UMm=)P";
        objectArray[10] = "\u000eb\b\u0019_\u0014\u0012x\nEE\u0000\u0002{ATA\b\u0004~\u001b\u0019L\u0011\b>\tRL\u0015\u0014b\n\u0019@\u000e\u0005e\u0003R\u0003,\u000et\u001a[H";
        objectArray[11] = "\u0005\u001bJ>ep,\"V$g,66F',=1%@bq;*#L\"ep\r2Q8k09l";
        objectArray[12] = "Jv*<ETAy;s)WO{9<\u0005";
        objectArray[13] = "%F7v\u0005e9\\5*\u001fq)_~;\u001by/Z$v\u0016`#\u001a6=\u0016d?F5v\u001a\u007f.A<=Y]%P%4\u0012S+@5?\u0018b3";
        objectArray[14] = "\u0004\u001b^u~\u0002\u0018\u0001\\)d\u0016\b\u0002\u00178c\u0005\u000eGZ4a\u001a\n\u0007]ui\u000f\b\fI/e\u0018\u0005\u001a\u0017\u0018c\u001a\u0006\bW?I\u000f\b\fI/e\u0018\u0005";
        objectArray[15] = "W]q\u001fXP\\R`P9^WYd\n";
        objectArray[16] = "e'Mf+Ea,_\u000f\u000fs\u0011\u0010=25R19Z6>@";
        objectArray[17] = "&\u0018%0\u0013j+\u0004 ^\u012f\u0006b\t?a\t7g\t.>";
        objectArray[18] = "MF\u000b\u0014\u001f:\u001eLV\u001b/n\u001bD0\u0006E\\\u001aT\u0017\u001aIh\f(T\u0002V<\u001cIQ\u0018\u0013dw\u0013\f\u0007^d\u0012\u0019\u000e\u0016\u0011\u0007";
        objectArray[19] = "h\u0014,7Y_e\b)Y\u02513,\u00056fC\u0002)\u0005'9";
        objectArray[20] = ",<;up\b)<**\tBx,\u0002.qY|\u0019/.nFx<Kve[z5{6j[*Pr&y\u0006law&hY\u0015";
        objectArray[21] = "-\u001e\u0010H*Q \u0002\u0015&\u0451=mX\u0017\u0018(_?\\EH";
        objectArray[22] = "\u001bef\r\u001c-\u0016ycc\u03b9A_t|\\\u0006pZtm\u0003";
        objectArray[23] = "XD23@=UX7]\u029aQ\u0018\u00025cB3J\u0006g3";
        objectArray[24] = "9<n=*_4 kS\u01a43yzim(Q+~;=";
        objectArray[25] = "\t|E3/y[9G%\u0015i7z[(o(I/\u0002%uE\t#C-x;\\zN7\u0015";
        objectArray[26] = "b \u001bq\u0016M95\u0018tnI1?\u001cv\u0012^&\u000b\u0010q\u0012R:?\u0006\rQJ%k\u0016lTP`3}6\tO-3\u0018<\u000b^bP";
        objectArray[27] = "20Yk~0?,\\\u0005\u01b5\\rv^;|> r\fk";
        objectArray[28] = "G\u0014(XQ\u0017J\b-6\u04fe{\u0007R/\bS\u0019UV}X";
        objectArray[29] = "d!;})\u000bi=>\u0013\u04bdg 0!,3V%00s";
        objectArray[30] = "Z#\u0001G?@W?\u0004)\u02f5,\u001e2\u001b\u0016%\u001d\u001b2\nI";
        objectArray[31] = "iB\u0000I(\nd^\u0005'\u03e8f)\u0004\u0007\u0019*\u0004{\u0000UI";
        objectArray[32] = "lz\u0003'\u0019baf\u0006I\u04ae\u000elz\u0003'\u0019baf\u0006";
        objectArray[33] = "&W/GJ{j\\+T6<\u007fB;Tq,\u0016\u001a*[Y'&Z%[\tB&W/GJ{j\\+T6";
        objectArray[34] = "I\u001a\u001a4\u00184D\u0006\u001fZ\u045aX\t\\\u001dd\u001a:[XO4";
        objectArray[35] = "&\u0018xC\u001f2+\u0004}-\u01c1^b\tb\u0012\u0005og\tsM";
        objectArray[36] = "_t+wox\u000e12eSE)\u0014\u0010XS+T17(1z\u0011(%";
        objectArray[37] = "jDG\u0018m\u001fgXBv\u0423s*\u0002@Ho\u0011x\u0006\u0012\u0018";
        objectArray[38] = "d%?`FZi9:\u000e\u04316 4%1\\\u0007%44n";
        objectArray[39] = "\u000e\u001fpI3j\u0003\u0003u'4\u0006J\u000ej\u0018)7O\u000e{G";
        objectArray[40] = "1\u0006h7_(?\rn\"b{XT5/\u0018:&\u0001l\"\u0002Wf\r-*\u000f)3T 0b";
        objectArray[41] = "\u0014<k\u001fY^\u0019 nq\u041f2TzlO[P\u0006~>\u001f";
        Object[] objectArray2 = objectArray;
        objectArray[42] = "\u0000\u0004sJgi\r\u0018v$\u04a9\u0005@Bt\u001aeg\u0012F&J";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Environment.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                Environment.f[n] = clazz = Class.forName(g[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field o(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field p(Class clazz, String string, Class clazz2) {
        Field field = Environment.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Environment.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Environment.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = Environment.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Environment.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Environment.o(clazz3, string2, clazz2)) != null) {
                    Environment.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Environment.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Environment.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Environment.D(1108203447212795L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method o(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method p(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Environment.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Environment.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Environment.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = Environment.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Environment.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Environment.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Environment.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Environment.D(1108203447212795L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Environment.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Environment.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Environment.D(1108203447212795L, 0L);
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

    private static MethodHandle h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'P' || c == '\u00a2' || c == 'T' || c == 'v') {
                field = Environment.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'P' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a2' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Environment.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Environment.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Environment" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Environment.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Environment.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

