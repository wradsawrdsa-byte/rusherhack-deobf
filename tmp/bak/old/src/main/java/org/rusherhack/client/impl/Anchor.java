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
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_3959;
import org.rusherhack.client.GlobalsImpl12;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.HoleESP;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class Anchor
extends ToggleableModule {
    private int v;
    private final NumberSetting<Float> field50;
    private final BooleanSetting M;
    private final BooleanSetting field386;
    private final BooleanSetting method55;
    private final NumberSetting<Integer> field628;
    private final BooleanSetting field221;
    private final BooleanSetting field113;
    private final NumberSetting<Float> S;
    private final BooleanSetting field108;
    private final NumberSetting<Integer> field361;
    private final NumberSetting<Integer> field257;
    private final NumberSetting<Integer> field21;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

// [decompilation] body replaced: obfuscated control flow
    @Subscribe(priority=-69)
    private void invoke64(EventMove var1_2) {

    }
    private boolean method46(class_1297 class_12972, class_2338 object) {
        long l = a ^ 0x523DAF64599BL;
        Anchor module_3CE849 = object2;
        Object object2 = object;
        object = module_3CE849;
        try {
            if (Globals.mc.field_1687.method_17742(new class_3959(Globals.mc.field_1724.method_73189(), class_243.method_24953((class_2382)object2), class_3959.class_3960.field_17558, class_3959.class_242.field_1348, class_12972)).method_17783() == class_239.class_240.field_1333) {
                return (3 & 5) != 0;
            }
        }
        catch (class_151 class_1512) {
            throw Anchor.a(class_1512);
        }
        return false;
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x25D1A9B80442L;
        this.v = 3 ^ 3;
    }

    public Anchor() {
        super("Anchor", "Stops your movement when you are over a hole", ModuleCategory.COMBAT);
        long l = a ^ 0x32D112871AEBL;
        long unused0 = 0x32BF5DCB2928B195L ^ l;
        long unused1 = 0x3F28682BF435487EL ^ l;
        Anchor module_3CE849 = this;
        long unused2 = 0x95AA78F826B4E7AL ^ l;
        this.field628 = new NumberSetting<Integer>("Height", 2, 3 & 5, 5);
        Anchor module_3CE8492 = this;
        long unused3 = 0x3D7F9477BA57085DL ^ l;
        module_3CE849.field113 = new BooleanSetting("Center", (3 & 5) != 0);
        Anchor module_3CE8493 = this;
        long unused4 = 0x645F240194EFCC11L ^ l;
        this.field108 = new BooleanSetting("RayTrace", (4 ^ 5) != 0);
        Anchor module_3CE8494 = this;
        long unused5 = 0x4D71DDDA20211573L ^ l;
        this.field257 = new NumberSetting<Integer>("Range", 2 & 5, 3 >> 2, 3);
        Anchor module_3CE8495 = this;
        long unused6 = 0x45B3A4B69BC7BB6FL ^ l;
        this.field50 = new NumberSetting<Float>("Speed", Float.valueOf(0.2f), Float.valueOf(0.1f), Float.valueOf(0.25f));
        Anchor module_3CE8496 = this;
        long unused7 = 0x45DF31AD5210A1F0L ^ l;
        this.M = new BooleanSetting("Descend", (3 ^ 3) != 0);
        Anchor module_3CE8497 = this;
        long unused8 = 0x7721D0EC261B8FD3L ^ l;
        this.S = new NumberSetting<Float>("Speed", Float.valueOf(0.1f), Float.valueOf(0.1f), Float.valueOf(1.0f));
        Anchor module_3CE8498 = this;
        long unused9 = 0x2CC6607100BD35A0L ^ l;
        long unused10 = 0x665F6AEFD88234DL ^ l;
        this.field221 = new BooleanSetting("Doubles", "Descend into double holes", 5 >> 3);
        Anchor module_3CE8499 = this;
        long unused11 = 0x36718769EF6B96A1L ^ l;
        this.method55 = new BooleanSetting("AutoDisable", (3 & 4) != 0);
        Anchor module_3CE84910 = this;
        long unused12 = 0x6BA408C4D1CD21B1L ^ l;
        long unused13 = 0xC5D58B3D633E920L ^ l;
        this.field386 = new BooleanSetting("PitchControl", "Only descend while looking at set pitch", (3 & 4) != 0);
        Anchor module_3CE84911 = this;
        long unused14 = 0x3F068DEAB6421CB0L ^ l;
        this.field21 = new NumberSetting<Integer>("Pitch", (int)45, (int)-90, (int)90);
        Anchor module_3CE84912 = this;
        long unused15 = 0x582082073FE4B97DL ^ l;
        this.field361 = new NumberSetting<Integer>("Delay", (int)30, 5 >> 3, (int)60);
        this.v = 2 & 5;
        Setting[] settingArray = new Setting[3];
        settingArray[5 >> 3] = this.field257;
        settingArray[3 >> 1] = this.field108;
        settingArray[2] = this.field50;
        Anchor.e("\u00c0", (Object)this.field113, (Object)settingArray, (long)-2460774531309364003L, (long)l);
        Setting[] settingArray2 = new Setting[2 ^ 3];
        settingArray2[3 & 4] = this.S;
        Anchor.e("\u00c0", (Object)this.M, (Object)settingArray2, (long)-2460774531309364003L, (long)l);
        Setting[] settingArray3 = new Setting[3 >> 1];
        settingArray3[3 >> 2] = this.field21;
        Anchor.e("\u00c0", (Object)this.field386, (Object)settingArray3, (long)-2460774531309364003L, (long)l);
        Setting[] settingArray4 = new Setting[7];
        settingArray4[3 & 4] = this.field628;
        settingArray4[3 & 5] = this.field113;
        settingArray4[2] = this.M;
        settingArray4[3] = this.field221;
        settingArray4[4] = this.method55;
        settingArray4[5] = this.field386;
        settingArray4[6] = this.field361;
        Anchor.e("\u00c0", (Object)this, (Object)settingArray4, (long)-2466151089757465746L, (long)l);
    }

    private boolean string87(class_2338 object) {
        boolean bl;
        block16: {
            block17: {
                boolean bl2;
                block14: {
                    long l = a ^ 0x7819E69AB32AL;
                    int[] nArray = AutoTotem.field156();
                    Anchor module_3CE849 = object2;
                    Object object2 = object;
                    object = module_3CE849;
                    try {
                        block15: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                bl2 = HoleESP.method11((class_2338)object2);
                                                if (nArray != null) break block14;
                                                if (!bl2) {
                                                }
                                                break block15;
                                            }
                                            catch (class_151 class_1512) {
                                                throw Anchor.a(class_1512);
                                            }
                                            bl = (Boolean)((Anchor)object).field221.getValue();
                                            if (nArray != null) break block16;
                                        }
                                        catch (class_151 class_1513) {
                                            throw Anchor.a(class_1513);
                                        }
                                        if (bl) {
                                        }
                                        break block17;
                                    }
                                    catch (class_151 class_1514) {
                                        throw Anchor.a(class_1514);
                                    }
                                    bl = HoleESP.field543((class_2338)object2);
                                    if (nArray != null) break block16;
                                }
                                catch (class_151 class_1515) {
                                    throw Anchor.a(class_1515);
                                }
                                if (!bl) break block17;
                            }
                            catch (class_151 class_1516) {
                                throw Anchor.a(class_1516);
                            }
                        }
                        bl2 = true;
                    }
                    catch (class_151 class_1517) {
                        throw Anchor.a(class_1517);
                    }
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7C09;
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
                throw new RuntimeException("org/rusherhack/client/impl/Anchor", exception);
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
            Anchor.c[n2] = Anchor.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Anchor.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Anchor" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x605D;
        if (g[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = f[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Anchor", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Anchor.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Anchor.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Anchor" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (k[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 60;
            case 1 -> 43;
            case 2 -> 46;
            case 3 -> 0;
            case 4 -> 18;
            case 5 -> 40;
            case 6 -> 38;
            case 7 -> 44;
            case 8 -> 32;
            case 9 -> 59;
            case 10 -> 62;
            case 11 -> 10;
            case 12 -> 2;
            case 13 -> 33;
            case 14 -> 7;
            case 15 -> 51;
            case 16 -> 1;
            case 17 -> 56;
            case 18 -> 6;
            case 19 -> 5;
            case 20 -> 55;
            case 21 -> 41;
            case 22 -> 48;
            case 23 -> 49;
            case 24 -> 12;
            case 25 -> 34;
            case 26 -> 29;
            case 27 -> 11;
            case 28 -> 27;
            case 29 -> 61;
            case 30 -> 36;
            case 31 -> 35;
            case 32 -> 17;
            case 33 -> 24;
            case 34 -> 15;
            case 35 -> 25;
            case 36 -> 30;
            case 37 -> 14;
            case 38 -> 28;
            case 39 -> 26;
            case 40 -> 50;
            case 41 -> 4;
            case 42 -> 19;
            case 43 -> 22;
            case 44 -> 52;
            case 45 -> 20;
            case 46 -> 54;
            case 47 -> 37;
            case 48 -> 23;
            case 49 -> 9;
            case 50 -> 57;
            case 51 -> 31;
            case 52 -> 21;
            case 53 -> 45;
            case 54 -> 3;
            case 55 -> 8;
            case 56 -> 16;
            case 57 -> 63;
            case 58 -> 13;
            case 59 -> 47;
            case 60 -> 42;
            case 61 -> 39;
            case 62 -> 58;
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
        Anchor.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "LCr(\u00142PYpt\u000e&@Z;e\n.F_a(\u000f*S];G";
        objectArray[1] = "\r0U7^\u0000\r0BkR\u000f\u0017{BuR\u001a\u0010\n\u0013*\u0000Q";
        objectArray[2] = Boolean.TYPE;
        Anchor.k[2] = "java/lang/Boolean";
        objectArray[3] = "\u0015\t\u0000yk!\t\u0013\u0002%q5\u0019\u0010I4v&\u001fU\u00142m \u0013\u0015\u0000yJ1\u000e\u000f\u000e9~";
        objectArray[4] = "+X\u001co\u000bB W\r jL+\\\tz";
        objectArray[5] = "\u0005\\Pxa\"\u0019FR${6\tE\u00195\u007f>\u000f@Cxz:\u001aB\u0019\u045a";
        objectArray[6] = "/9}T]G3#\u007f\bGS# 4\u0019@@%ei\u001f[F)%}Tm]/'\u007f\u001bAa%?n\u0013AU";
        objectArray[7] = "\u0003|f\u001f\u0018{\bswPtx\u0006qu\u001fX";
        objectArray[8] = "C\u0001:MyN_\u001b8\u0011cZO\u0018s\u0000gRI\u001d)MbV\\\u001fs\u01ce";
        objectArray[9] = "G\u0012";
        objectArray[10] = "v^@\u0002\u0005\u0016v^W^\t\u0019l\u0015W@\t\fkd\u0005\u0019Y";
        objectArray[11] = ".\b:t4X.\b-(8W4C-68B32}cl\bd\u000e\";*B\u001f^wli";
        objectArray[12] = "<`b->=<`uq22&+uo2'!Z%:fmvfzb '\r7\"1";
        objectArray[13] = "\u0019sp52m\u0019sgi>b\u00038gw>w\u0004I7\"i1";
        objectArray[14] = "\u0004G\u001a\u007fgB\u0004G\r#kM\u001e\f\r=kX\u0019}\\b3\u000f\tN\u000f\"ytX\u0016^";
        objectArray[15] = "G|4]u{G|#\u0001yt]7#\u001fyaZFrG+";
        objectArray[16] = "l?\u0016\u0013L\u001al?\u0001O@\u0015vt\u0001Q@\u0000q\u0005P\u000e\u0019A";
        objectArray[17] = "b`\u001d\u001ds@b`\nA\u007fOx+\n_\u007fZ\u007fZZ\u0002.";
        objectArray[18] = ",G~/t\t,Gisx\u00066\fimx\u00131}=5/";
        objectArray[19] = "\u001e\u0000-vrn\u001e\u0000:*~a\u0004K:4~t\u0003:ok'";
        objectArray[20] = "VwjX\u0013\u0002Jmh\u0004\t\u0016Zn#\u0015\r\u001e\\kyX\u0000\u0007P+J\u001a\u000e\u0015Xi~";
        objectArray[21] = "$\u0019&rVU$\u00191.ZZ>R10ZO9#ae\u000e\u0005";
        objectArray[22] = "*974+[!6&{C[/95";
        objectArray[23] = Float.TYPE;
        Anchor.k[23] = "java/lang/Float";
        objectArray[24] = "]'b\u0006\u001cht\u001e~\u001c\u001e4n\nn\u001fU%i\u0019hZ\b#r\u001fd\u001a\u001chU\u000ey\u0000\u0012(aP";
        objectArray[25] = Void.TYPE;
        Anchor.k[25] = "java/lang/Void";
        objectArray[26] = "\u000e0POu@\u0005?A\u0000\u0012B\u00104AK)";
        objectArray[27] = Integer.TYPE;
        Anchor.k[27] = "java/lang/Integer";
        objectArray[28] = "V\f\u0011`dLJ\u0016\u0013<~XZ\u0015X-zP\\\u0010\u0002`wIPP\u0010+wML\f\u0013`{V]\u000b\u001a+8tV\u001a\u0003\"szX\n\u0013)yK@";
        objectArray[29] = "\u0017\bL\u0016&O\u000b\u0012NJ<[\u001b\u0011\u0005[;H\u001dTX] N\u0011\u0014L\u0016\u001aO\u0015\u0018NJ\u0007_\f\u000eBV3";
        objectArray[30] = "M\"\u0004uUOQ8\u0006)O[A;M8KSG>\u0017uFJK~\u0016/NVQ~*/BWw$\n7T";
        objectArray[31] = "^\u001c\u0006%t'U\u0013\u0017j\t?F\u0014\u001e#";
        objectArray[32] = "\u0010j^\t,R\fp\\U6F\u001cs\u0017D2N\u001avM\t?W\u00166_B?S\nj\\\t=H\u0012uXI:\t\u001ej^\t\u001cK\u0010{Ru;A\u001aj\\I=B";
        objectArray[33] = "KO&7iQWU$ksEGVozwMAS57zTM\u0013'|zPQO$7vK@H-|5iKY4u~";
        objectArray[34] = "bAWu=)KxKo?uQl[ltdV\u007f]))bMyQi=)jhLs3i^6";
        objectArray[35] = "a\u0006@\nN)}\u001cBVT=m\u001f\tGP5k\u001aS\n~";
        objectArray[36] = "Rp\\sQ0Y\u007fM<2=Ly";
        objectArray[37] = Double.TYPE;
        Anchor.k[37] = "java/lang/Double";
        objectArray[38] = "\u0011C\u001b,h\u000e\rY\u0019pr\u001a\u001dZRau\t\u001b\u001f\tvs\u0017\r\u001f1cn\u0013+E\u0015ni";
        objectArray[39] = "r0E\u001cw4r0R@{;h{R^{.o\n\u0003\u0001\"";
        objectArray[40] = "k@<\"sKwZ>~i_gYuomWa\\/\"`Nm\u001c>zdPpAu|m_}W)\"DHa\\/AnHa";
        objectArray[41] = "\\7J7\u001cV@-Hk\u0006BP.\u0003z\u0002JV+Y7\u000fSZkK|\u000fWF7H7\u0003LW0A|@w\\\"Ju\u000bBQ)HT\u0001GF)H";
        objectArray[42] = "\u0012\u0016\u001dN5S\u0012\u0016\n\u00129\\\b]\n\f9I\u000f,XRa\r";
        objectArray[43] = "AF\u001fzuq\u0001\u0013\u0012t\u0016\u0153}F\u001fg.jD\u0017Oej";
        objectArray[44] = "-\u001dV\u001e\u001c\f{\u000fS\u0005a\f+\u001d\u000e\u0007\r>|]SY\\i\u007fZW\u0007\u0003S?\u000b\u0001\u001aa";
        objectArray[45] = "O\u0004.sp+\u0014\u000f#>\u001f\u0011(\u0017=!\u007f2R\u001a,6&MG\u001105!/Y\u0014'(\u001f";
        objectArray[46] = "$\u0012\u0015f\u0001Lo\fN/d\u0018r\u0018/ \u000e*s\b\b<\u0002\u001eet\u0012&\u001d\fg\u000e\u00174\r\u001d\u001e\u0014\u0005`Y\u0001#\u0018\u0012%\u0014q";
        objectArray[47] = "Q\u0017h+?\u001f\u0010\u0012cjY\u0010\r\u0001o}5\"YB0*bu\tCc'cI\u000fF0~Y";
        objectArray[48] = "_(H7\t9\u0001!G/y%W,V(>5>*B/\u001d+S8@|\u0016[_(H7\t9\u0001!G/y";
        objectArray[49] = "\u0006JI*^QYO\u000f|'~#a~\u0004{5\u0006JI*^QYO\u000f|";
        objectArray[50] = "66:\u0013;\u007f)<)\u0015B<U)(\r0ji<-\u0015r\u00101/(\u001d8,$*0_B";
        objectArray[51] = "38v?)vx&-vL$d\"Im(6d^,h|1ie}x<1\t";
        objectArray[52] = "Q(Gz\u0014Q\u0011}Jtw\u00d4mw\u0014\"\u0010]Ve\u000fvH";
        objectArray[53] = "\b FsIzHuK}*\u055d4 Fn\u0012a\rq\u0016lV";
        objectArray[54] = "\u0010^\u0005\u001cYyFL\u0000\u0007$y\u0016^]\u0005HKA\u001e\rX\u0014\u001cBS_\u0000V,AAR\u001b$";
        objectArray[55] = "f\u0015dU\t\u001b}\u0017\"Qx\u0007m\n;Z/P2W`6\u0014\bf\u000e!U\u0003\u0006t\r";
        objectArray[56] = "$\u001fC^~)g\u0003A\u000b\u000e}~\u0019K\tgqG\u0017K\u0019c\u0017 \u000fM\u0006|'#\u001d@\u001d\u000e";
        objectArray[57] = "F\u0017d\tKgDTv^t\u019b{Vq[\u0011?\u001b\u0019n_\u000e\u0001";
        objectArray[58] = "FS1d&!\u0010A4\u007f[!@Si}7\u0013\u0012\u00140*jDD]du\"%\u0014J1b[";
        objectArray[59] = "6x{D[1v)-Y9nb?\"DU\\6{z\u0013\u0007\u000bm*(GIf\u007f({L924z%A\u0003re,8#";
        objectArray[60] = "^&\u0013kI\u001d\b4\u0016p4\u001dX&KrX/\u000fa\u0010/\rxLk\u0017.[\u001eT:@o4";
        objectArray[61] = "JJ>^G\u0018\u001a]kI>\u001cND3VR.\u0019\u0004b\f\u0005yI[>QA\u0003DJ)\b>\u0010QU<H_@F\u0000+1";
        objectArray[62] = "l>BMs`'a\u0013\u0010Ngz|. 7-+;\u0010F/||z\u007f@?!*pBL(dg\u0000";
        objectArray[63] = "v\u000b\u0019z=A&\u001cLmDN~\u0014\u0010y\u0013\u0019$DN\u0015=\u0011#B\u001bs%@t\u0003";
        objectArray[64] = "4\u0015@\u001f\b|w\tBJx<`\u0010QH?,\tM]G\u001a09NOJ\u0001B4\u0015@\u001f\b|w\tBJx";
        objectArray[65] = "lN:Oi\u000e/KuB\u0018\u0018pYd@udwG6\u0019hY{PsT\u0018";
        objectArray[66] = "M0y\u001bTI\ret\u00157\u0170q0y\u0006\u000fRHa)\u0004K";
        objectArray[67] = "[t'd\\\u0013\u0010+v9a\u0014M6H\t\u0018^\u001cquo\u0000\u000fK0\u001ai\u0010R\u001d:'e\u0007\u0017PJ";
        objectArray[68] = "*h[\u001f7i>#UYKu tL\u001a\u0015r nHf$w*j\u001b\u0004:r=w%";
        objectArray[69] = "Q\u0010\\l\u0005\u001a\u0011EQbf\u03b8m\u0010\\q^\u0001TA\fs\u001a";
        objectArray[70] = "\u000f\fYb \u0010Y\u001e\\y]\u0010\t\f\u0001{1\"^KZ%bu\u001dA]'2\u0013\u0005\u0010\nf]";
        objectArray[71] = "H]\f/\u007f\u000b\b\b\u0001!\u001c\u03b2tX\u0006q{\u000bN\u0018W'fiM\u0010_*nYN\u0002R1\u001c";
        objectArray[72] = "w.4\u001cCw7,5T,k&%*\u0000{<|t~l\u001cc=8!\u001e\\a<p";
        objectArray[73] = "nkJ8\b;7nL[\u0176\u00035m\r<W9u<[!5:}4V)\u00059o9M[";
        objectArray[74] = "\u001d\n!\u000b\u0011H\u0006\bg\u000f`T\u0016\u0015~\u00047\u0003HB&h\u000bFO\u0006g\r]TJ\u001d";
        objectArray[75] = "kq%\tYub=(X;fy7\u0019H\n3(#\u007fP[diL`\u0000\u00074|*xQPu\u0013";
        objectArray[76] = "xt\u0018F\u0019dfdX\u001eb6er\u0001Zb$0'_M\u0004<ap\u001e\"\u001bl= \u000bD\u0003=jad[Sa:t\u0002C\u00026{\u001b\u001d\u0013^fn}\u0005B\t'\u0001";
        objectArray[77] = "&i\u007fLnUf<rB\r\u023d\u001ai\u007fQ5N#8/Sq";
        objectArray[78] = "\u0014\u0010Fg}\u0002KEIc\u0014QqD\u0015xf\u0007MQ\u0010`$}\u0015B\u0015hnA\u0000G\r*\u0014";
        objectArray[79] = "\n\u000b 5!GJ^-;B[6Ux8&U[Gzk-";
        objectArray[80] = "4\u0001aW\u007f4j\bnO\u000f73\u001d\\Lk+8a`Le2%\frN69U";
        objectArray[81] = "]\u00011\u007fWnAG3|mvVT0y\u0011aA`<~\u0011m]T*\u0002\u000bwBF(x\u000eeRWQb\u001c1\u0006Kln\u000btK;";
        objectArray[82] = "\f/MX+&\n*\u001e\u0001\u0011t\u0004|E\tF#^*\u001aex$\t,\u001bY~!Zu";
        objectArray[83] = "r\u0006Q&\u001d#2S\\(~\u0089NY\u0002~\u0019/uK\u0019*A";
        objectArray[84] = "\u001bow-j\u001eKx\":\u0013\u0011\u0013p~.DFI \"BjNN&u$r\u001f\u0019g";
        objectArray[85] = "0SvAP5p\u0006{O3\u052c\f\f%\u0019T97\u001e>M\f";
        objectArray[86] = ".cZ?[nwf\\\\\u054bVue\u001d;\u0004l54K&fowgC>\\/&1^\\";
        objectArray[87] = "d;V%,d$j\u00008N;0|\u000f%\"\td8W|\u007f^?i\u0005&>3-kV-N<4j\u000b2#.69\u0000B,77d\u001f/>5doo{ug:bU;$1'\u0000";
        objectArray[88] = "3CXKO;w\u0015\u0019S5o$SDLY]x\u001e\u0015+Of5O^\u001a\u000b0tW$QYv)U\u0015\u0015\u000f71/";
        objectArray[89] = "Z\"&q\u001cH\u0019?<4\u007fB\u00040!#(\u0015Z`x\u007f\u007f\u0013\u001a>{,\u001bP\u0007$>";
        objectArray[90] = "'\u0012%:` 3Y+|\u001c, \r&.[<I\u00067-el+\u00182:xR'\u0012%:` 3Y+|\u001c";
        objectArray[91] = "R\u00103]&/\u0012E>SE\u03e0nO`\u0005\"#U]{Qz";
        objectArray[92] = "j#pG?\u007f.u1_E+}3l@)\u0019)w4\u001aE'b\"c^$wuwt'";
        objectArray[93] = "v(\u0014\u0005\f; :\u0011\u001eq;p(L\u001c\u001d\t&j\u0010FL^r8B\u0002O<l=U\u001fq";
        objectArray[94] = "KQ!Og\u0013\u0000\u000ep\u0012Z\u0014]\u0013L\"#^\fTsD;\u000f[\u0015\u001cB+R\r\u001f!N<\u0017@o";
        objectArray[95] = "\u0017d\bg\u0017\u0012Na\u000e\u0004\u04f3*LbOcH\u0010\f3\u0019~*\u0013\u0004;\u0014v\u001a\u0010\u00166\u000f\u0004";
        objectArray[96] = "3Ao?T+s\u0014b17\u0012\u000f\u001e<gP'4\f'3\b";
        objectArray[97] = "\u0015)]\u001fZ9U|P\u00119\u041b)i\u000e\u0015\\aU$\\@U[\u0010.U\u001f[aP\u007f\u0003\u00029bXw\u000e\n\taJz\u0015x";
        objectArray[98] = "cpo\u0006|-6 ~PA&e\u001auNz \u007fhnL<$";
        objectArray[99] = "zPQ+p4:\u0005\\%\u0013?FS\u0001|m4w\f\u00015yVy\rP2qg&\r\u0019&\u0013";
        objectArray[100] = "uc$nO\nbm6m1\ft~.`]> =q;\u000biw<<hPX$s)x1Xse\u007fa[\u0019vn>\u0007";
        objectArray[101] = "\u0012,\u0018@33YsI\u001d\u000e \u0004nt-w~U)JKo/\u0002h%";
        objectArray[102] = "5\u0017\u0014Y\u0003\fuB\u0019W`+\t\u0017\u0014DX\u00170FDF\u001c";
        Object[] objectArray2 = objectArray;
        objectArray[103] = "_C.\u0011#l\u001f\u0016#\u001f@\u0243c\u001c}I'`X\u000ef\u001d\u007f";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Anchor.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                Anchor.j[n] = clazz = Class.forName(k[n]);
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
        Field field = Anchor.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Anchor.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Anchor.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = Anchor.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Anchor.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Anchor.o(clazz3, string2, clazz2)) != null) {
                    Anchor.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Anchor.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Anchor.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Anchor.D(342041018753871L, 0L);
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
        Method method = Anchor.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Anchor.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Anchor.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = k[n];
                int n3 = string2.indexOf(8);
                clazz3 = Anchor.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Anchor.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Anchor.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Anchor.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Anchor.D(342041018753871L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Anchor.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Anchor.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Anchor.D(342041018753871L, 0L);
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
            if (c == '\u00a4' || c == '\u00e3' || c == '\u00c3' || c == 'y') {
                field = Anchor.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e3' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Anchor.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'R' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Anchor.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Anchor" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Anchor.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Anchor.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle2() {
        try {
            return MethodHandles.lookup().findStatic(Anchor.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

