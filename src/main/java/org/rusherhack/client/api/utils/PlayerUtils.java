/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class PlayerUtils
implements Globals {
    private static float field513;
    private static Setting[] method18;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public static PlayerInput getInput(class_746 class_7462) {
        long l = a ^ 0x5759B0083B3AL;
        try {
            if (class_7462 == null) {
                return null;
            }
        }
        catch (class_151 class_1512) {
            throw PlayerUtils.a(class_1512);
        }
        return new PlayerInput(class_7462);
    }

    public static double getEntityReach() {
        long l = a ^ 0x502191A339B5L;
        return Globals.mc.field_1724.method_55755();
    }

    public static double getCurrentSpeed() {
        class_1297 class_12972;
        class_310 class_3102;
        block11: {
            class_1297 class_12973;
            block9: {
                String string;
                block10: {
                    long l = a ^ 0x4E234761D13DL;
                    string = ItemUtils.invoke107();
                    try {
                        try {
                            class_12973 = Globals.mc.field_1724;
                            if (string != null) break block9;
                            if (class_12973 != null) break block10;
                        }
                        catch (class_151 class_1512) {
                            throw PlayerUtils.a(class_1512);
                        }
                        return 0.0;
                    }
                    catch (class_151 class_1513) {
                        throw PlayerUtils.a(class_1513);
                    }
                }
                try {
                    class_3102 = Globals.mc;
                    if (string != null) break block11;
                    class_12973 = class_3102.field_1724.method_5854();
                }
                catch (class_151 class_1514) {
                    throw PlayerUtils.a(class_1514);
                }
            }
            try {
                if (class_12973 != null) {
                    class_12972 = Globals.mc.field_1724.method_5854();
                }
            }
            catch (class_151 class_1515) {
                throw PlayerUtils.a(class_1515);
            }
            class_3102 = Globals.mc;
        }
        class_12972 = class_3102.field_1724;
        class_746 class_7462 = class_12972;
        class_746 class_7463 = class_7462;
        double d = class_7462.method_23317() - class_7463.field_6038;
        double d2 = class_7463.method_23321() - class_7462.field_5989;
        double d3 = d;
        double d4 = d2;
        return Math.sqrt(d3 * d3 + d4 * d4);
    }

    public static List<class_1799> getArmorStacks() {
        long l = a ^ 0x1C4B27DE9B03L;
        return PlayerUtils.getArmorStacks(Globals.mc.field_1724);
    }

    public static double getBlockReach() {
        long l = a ^ 0x3AADB8E488BBL;
        return Globals.mc.field_1724.method_55754();
    }

// [decompilation] body replaced: obfuscated control flow
    public static double[] getDirectionalSpeed(class_746 var0, float var1_2, double var2_3, float var4_4, float var5_6) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public static void setFallDistance(float f) {
        long l = a ^ 0x61B036FA3A02L;
        Globals.mc.field_1724.field_6017 = f;
        field513 = f;
    }

    public static PlayerInput getInput() {
        long l = a ^ 0x7467FB5811D1L;
        return new PlayerInput(Globals.mc.field_1724);
    }

    @Subscribe(priority=-999)
    private static void field32(EventMove eventMove) {
        block13: {
            block14: {
                boolean bl;
                block15: {
                    long l = a ^ 0x65545591E8B1L;
                    String string = ItemUtils.invoke107();
                    try {
                        try {
                            try {
                                try {
                                    if (string != null) break block13;
                                    if (eventMove.getY() < 0.0) {
                                    }
                                    break block14;
                                }
                                catch (class_151 class_1512) {
                                    throw PlayerUtils.a(class_1512);
                                }
                                bl = Globals.mc.field_1724.method_24828();
                                if (string != null) break block15;
                            }
                            catch (class_151 class_1513) {
                                throw PlayerUtils.a(class_1513);
                            }
                            if (!bl) {
                            }
                            break block14;
                        }
                        catch (class_151 class_1514) {
                            throw PlayerUtils.a(class_1514);
                        }
                        bl = Globals.mc.field_1724.method_6128();
                    }
                    catch (class_151 class_1515) {
                        throw PlayerUtils.a(class_1515);
                    }
                }
                try {
                    if (!bl) {
                        field513 -= (float)eventMove.getY();
                        return;
                    }
                }
                catch (class_151 class_1516) {
                    throw PlayerUtils.a(class_1516);
                }
            }
            field513 = 0.0f;
        }
    }

    public static float getFallDistance() {
        long l = a ^ 0x5B14C375BEAAL;
        return field513;
    }

    public static List<class_1799> getArmorStacks(class_1309 class_13092) {
        long l = a ^ 0x5538C00B19F8L;
        try {
            if (class_13092 == null) {
                return List.of();
            }
        }
        catch (class_151 class_1512) {
            throw PlayerUtils.a(class_1512);
        }
        class_1799[] class_1799Array = new class_1799[4];
        class_1799Array[2 & 5] = class_13092.method_6118(class_1304.field_6169);
        class_1799Array[2 ^ 3] = class_13092.method_6118(class_1304.field_6174);
        class_1799Array[2] = class_13092.method_6118(class_1304.field_6172);
        class_1799Array[3] = class_13092.method_6118(class_1304.field_6166);
        return PlayerUtils.b("E", (Object)class_1799Array, (long)-8859240815207229363L, (long)l);
    }

    public static double[] getDirectionalSpeed(float f, double d) {
        long l = a ^ 0x1DC3B4BF3187L;
        return PlayerUtils.b("E", (Object)PlayerUtils.b("U", (Object)Globals.mc, (long)-5948179994270756182L, (long)l), (float)f, (double)d, (long)-5947454363797710508L, (long)l);
    }

    public static class_2338 getEyeBlockPos() {
        long l = a ^ 0x2730248FC595L;
        return new class_2338(Globals.mc.field_1724.method_31477(), class_3532.method_15357(Globals.mc.field_1724.method_23320()), Globals.mc.field_1724.method_31479());
    }

    @Deprecated(forRemoval=true)
    public static boolean hasHorizontalInput() {
        PlayerInput playerInput;
        block5: {
            PlayerInput playerInput2;
            block6: {
                long l = a ^ 0x28376B8E8E39L;
                String string = ItemUtils.invoke107();
                playerInput = playerInput2 = PlayerUtils.getInput();
                try {
                    try {
                        if (string != null) break block5;
                        if (playerInput == null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw PlayerUtils.a(class_1512);
                    }
                    return (2 & 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw PlayerUtils.a(class_1513);
                }
            }
            playerInput = playerInput2;
        }
        return playerInput.hasHorizontalInput();
    }

    public static boolean isStuck() {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x629D4B8699EBL;
                String string = ItemUtils.invoke107();
                try {
                    try {
                        bl = ((IMixinEntity)((Object)Globals.mc.field_1724)).getStuckSpeedMultiplier().equals(class_243.field_1353);
                        if (string != null) break block5;
                        if (!bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw PlayerUtils.a(class_1512);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw PlayerUtils.a(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    public static double[] getDirectionalSpeed(class_746 object, float f, double d) {
        class_746 class_7462;
        long l = a ^ 0x54120FA720C7L;
        class_746 class_7463 = class_7462 = object;
        object = PlayerUtils.b("E", (Object)class_7463, (long)-4885428863266281247L, (long)l);
        return PlayerUtils.b("E", (Object)class_7463, (float)f, (double)d, (float)((PlayerInput)object).y(), (float)((PlayerInput)object).x(), (long)-4887960393801444921L, (long)l);
    }

    public static double[] getDirectionalSpeed(double d) {
        long l = a ^ 0x370CE9AD3988L;
        return PlayerUtils.b("E", (Object)PlayerUtils.b("U", (Object)Globals.mc, (long)-6522062182912746843L, (long)l), (float)PlayerUtils.b("U", (Object)Globals.mc, (long)-6522062182912746843L, (long)l).animations, (double)d, (long)-6523095676556963493L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static void field399(Setting[] settingArray) {
        method18 = settingArray;
    }

    public static Setting[] invoke30() {
        return method18;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x582E;
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/utils/PlayerUtils", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            PlayerUtils.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = PlayerUtils.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/utils/PlayerUtils" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 21;
            case 1 -> 47;
            case 2 -> 59;
            case 3 -> 14;
            case 4 -> 4;
            case 5 -> 35;
            case 6 -> 51;
            case 7 -> 62;
            case 8 -> 58;
            case 9 -> 30;
            case 10 -> 8;
            case 11 -> 10;
            case 12 -> 45;
            case 13 -> 46;
            case 14 -> 27;
            case 15 -> 37;
            case 16 -> 44;
            case 17 -> 18;
            case 18 -> 11;
            case 19 -> 49;
            case 20 -> 19;
            case 21 -> 3;
            case 22 -> 34;
            case 23 -> 23;
            case 24 -> 39;
            case 25 -> 29;
            case 26 -> 60;
            case 27 -> 61;
            case 28 -> 5;
            case 29 -> 7;
            case 30 -> 13;
            case 31 -> 9;
            case 32 -> 63;
            case 33 -> 50;
            case 34 -> 24;
            case 35 -> 0;
            case 36 -> 20;
            case 37 -> 40;
            case 38 -> 16;
            case 39 -> 31;
            case 40 -> 32;
            case 41 -> 36;
            case 42 -> 48;
            case 43 -> 1;
            case 44 -> 52;
            case 45 -> 2;
            case 46 -> 15;
            case 47 -> 57;
            case 48 -> 42;
            case 49 -> 56;
            case 50 -> 17;
            case 51 -> 22;
            case 52 -> 6;
            case 53 -> 53;
            case 54 -> 33;
            case 55 -> 12;
            case 56 -> 41;
            case 57 -> 38;
            case 58 -> 26;
            case 59 -> 55;
            case 60 -> 28;
            case 61 -> 43;
            case 62 -> 25;
            default -> 54;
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
        PlayerUtils.f[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = e;
        e[0] = "\u0001\u0000U<8[\u001f\bOsZG\u0018\u0015";
        objectArray[1] = "T-\u001f\u001a\u007f\u0012T-\bFs\u001dNf\bXs\bI\u0017Z\u0007\"B";
        objectArray[2] = "kc\bvV\u001akc\u001f*Z\u0015q(\u001f4Z\u0000vYMk\u000bG";
        objectArray[3] = "m`N\u0017_cm`YKSlw+YUSypZ\u000b\u000e\u000b3";
        objectArray[4] = "p\u0010Ok\fq|\u0018N E}|\u0012O*\u00050p\u0010N)\u000e}gQn,\u0018j`";
        objectArray[5] = "$R@i%\u0004QrKf4K0|@m0\u0011D";
        objectArray[6] = "N+P\u0003j*P#JL\u0005-V+_.-,P";
        objectArray[7] = ":T|3CD&N~oYP6M5~]X0Ho3PA<\bniX]&\bKqPH0TNiX]&";
        objectArray[8] = "G\u00171X\u0000yG\u0017&\u0004\fv]\\&\u001a\fcZ-tC\\";
        objectArray[9] = "g\u000fX\tmG{\u0015ZUwSk\u0016\u0011Ds[m\u0013K\t~BaSJSv^{SvSz_]\tVKl";
        objectArray[10] = "{8?'\n}p7.hwec0'!";
        objectArray[11] = "PS\u00001U&LI\u0002mO2\\JI|K:ZO\u00131F#V\u000f\u0012kN?L\u000f\b}M6\\U\u00141w?^X\u0002mn=OT\u0013";
        objectArray[12] = Boolean.TYPE;
        PlayerUtils.f[12] = "java/lang/Boolean";
        objectArray[13] = Float.TYPE;
        PlayerUtils.f[13] = "java/lang/Float";
        objectArray[14] = "Xr6X\u0003.Xr!\u0004\u000f!B9!\u001a\u000f4EHqC]u";
        objectArray[15] = Double.TYPE;
        PlayerUtils.f[15] = "java/lang/Double";
        objectArray[16] = Integer.TYPE;
        PlayerUtils.f[16] = "java/lang/Integer";
        objectArray[17] = "g\u001fi\u0012B&g\u001f~NN)}T~PN<z%.\r\u001f";
        objectArray[18] = "`\u001fK!po`\u001f\\}|`zT\\c|u}%\b;+";
        objectArray[19] = "&B4GkY:X6\u001bqM*[}\nuE,^'Gx\\ \u001e\u0014\u0005vN(\\ ";
        objectArray[20] = "J3";
        objectArray[21] = "\u001fl";
        objectArray[22] = "177\u000f#K\u0018\u000e+\u0015!\u0017\u0002\u001a;\u0016j\u0006\u0005\t=S7\u0000\u001e\u000f1\u0013#K9\u001e,\t-\u000b\r@";
        objectArray[23] = Void.TYPE;
        PlayerUtils.f[23] = "java/lang/Void";
        objectArray[24] = "\u001d!^T\u000bV\u001d!I\b\u0007Y\u0007jI\u0016\u0007L\u0000\u001b\u0018NU";
        objectArray[25] = "0Q\u001em!&;^\u000f\"@(0U\u000bx";
        objectArray[26] = "cS\u0019y\u0017:\u007fI\u001b%\r.oJP4\t&iO\ny\u0004?e\u000f\u001f4\u0006*\u007fR\u0011%\u0016aiO\n>\u00116\"h3>\u001d&bd\u0010#\f;u";
        objectArray[27] = "9#\u0000@%32,\u0011\u000fF>'*";
        objectArray[28] = "(BbDz'(Bu\u0018v(2\tu\u0006v=5x'X.y";
        objectArray[29] = "gs3h\u0005b{i14\u001fvkjz%\u001b~mo h\u0016ga/10\u0012y|rz6\u001bvqd&h2amo \u000b\u0018am";
        objectArray[30] = "W'\u0016\u007f14\u0016b\u000faA!\u000b&\u0014`-\u0013_gO:~D\u000f\"\ti9{\u0019\"\u001bxA.\u00021\u001a7\"4^`N\u0007";
        objectArray[31] = "\u000f\u0019~\\\f^\n\u0000(Yc\u0001\f\fw\r4R\\Q\"a\n\u0017\u0010\u000fk^\u001c\u0017\u0002\u001e";
        objectArray[32] = "T}\u0001N&=\u0010\u007f\u0000~;*Rs\u001f\u0012\ty\u0017*H~g*Va\u0004\u000e<5\u0017nxD?=_m\u0012\u0000n6U\u0013";
        objectArray[33] = "\u000bk%\u0014\u007f\u0006\u0019-l\u0017\u0003\u0000\n*u\u0016o2Zf(M\u0003\u0007\u001f;(\u001e2\u0002\u0006m-q";
        objectArray[34] = "!\u00023\n@kl\u000f0E-\u04b8\u001dB.ANn`\u0011,BO";
        objectArray[35] = "z8,\\vv 78\u0003\n~,y\bEpq0B Dv\u0018z\u007f!V:\u007f%w$Q\n$$o+\u00031$*7+?";
        objectArray[36] = "$&u\u0000\u0013\\i+vO~Ou+E\u0017\u0006]dWhLNEd4z\n\u0007F\u0018g?KBQ{=aL\u0006 ";
        objectArray[37] = ";\rt\u0013<+6\ru\u0019F}-\u0001 \u0011=\u00104\u001f(\b+w:\f7\u0005F $\u001br\u00148\u007f9\u00062u";
        objectArray[38] = ",9dBln>\u007f-A\u0010h-x4@|Z~=n\u0017\u0010=0coFnb-~/'";
        objectArray[39] = "R./;\u0001F\u0007l>gnQXs+i9\u0006\u0006$s\u0005\u0002\u0002\t{3f\u0010D@x";
        objectArray[40] = "Y\u0004z!#R\u0003Z}eRAi\u000e,'1H\u0014].$01";
        objectArray[41] = "DDRZ]r\u001f[\u0013U!l\u001cDNDv<D\u0017\u001b(\u0018o\u0005[VXCpDT";
        objectArray[42] = "m\b\b\u0000O=0X\bH/7hOz\u0010W!aLE\u0006W3p4\u0013\u0001R2w\u000b\u0005\u0001@#\u000f";
        objectArray[43] = "h\u0015\u0001{^F3\n@t\"X0\u0015\u001deu\bhGC\t\u001b[)\n\u0005y@Dh\u0005";
        objectArray[44] = "G?O\u0011]\u0002\u001c \u000e\u001e!\u001c\u001f?S\u000fvLGm\u000bc\u0018\u001f\u0006 K\u0013C\u0000G/";
        objectArray[45] = "QDq>\u007fCC\u00028=\u0003EP\u0005!<ow\u0007Bza; T\u0001<5{\u001fB\u0001.$\u0003";
        objectArray[46] = "$\u0016\fXgw6PE[\u001bq%W\\ZwCr\u0017\f\u0007+\u0014x[[\u0006zj'FFF\u001b";
        objectArray[47] = "K\u0013\\M.cYU\u0015NReJR\fO>W\u001c\u0017P\u0017c\u0000MJ\u0007FbcW\u0016V\u0012R";
        objectArray[48] = "6'2@=\u0013m8sOA\rn'.^\u0016]6tt2x\u000ew86B#\u001167";
        objectArray[49] = ".\u0017:FR\tc\u001a9\t?\u001a\u007f\u001a\u0007VE\u0018y\u001a*PY\u001cv=3ZR\u0019\u0012\nv\u0007Z\tq\u00180NYu#\nqTF\bp\brU?\u001cj\u001b%O\u0000\nj\t47QH*_ LN\bi\u0000K";
        objectArray[50] = "\u0003|$\"\u007fT\u0011:m!\u0003R\u0002=t o`Tx(x<7\u0005%\u007f)3T\u001fy.}\u0003";
        objectArray[51] = "\u000b2l$d<\u0019t%'\u0018:\ns<&t\bZ2c|%_\u000ew!/``\u0018w3>\u0018";
        objectArray[52] = "\u0003=fkqX\u0006$0n\u001e\u0007\u0000(o:IWY~;Vw\u0011\u001c+sia\u0011\u000e:";
        objectArray[53] = "'N+0+}\"W}5D)(J&j(\u001b\u007f\r}4{L,N;c<s:N)rD";
        objectArray[54] = ".NFApO-\u0011\u001b\"tXN\u0016F\u001apU7\u0015\u0019G\u0013";
        objectArray[55] = "xk\u0000]d{%;\u0000\u0015\u0004a{1rM|gt/M[|ueW\u001b\\ytbh\r\\ke\u001a";
        objectArray[56] = "_=[\u0018x\u001b\u00120XW\u0015\b\u000e0c\u0013p\u0000\u0019\u0017V\u0000~\u0004\u0018LP\u0007lW\u001b6\u0014\u0005mg\u0003t\u0012\nv\u001e\u0000+Oi";
        objectArray[57] = "\u000f}_MjlU#X\t\u001b~?w\tKxvB$\u000bHy\u000f";
        objectArray[58] = "ll{ \f71<{hl*i\n`5\r?h+\t0\u0014+`(6&\u00149qP`!\u00118vov!\u0003)\u000e";
        objectArray[59] = "<\u001e\u001enZh:RAh5\u04a8\u0002\\@f_hm\\\u0010nQ\u000f";
        objectArray[60] = "\u0005CD;j\u0003\u0016F\u0002(ZP\t\u0000\"6'T\u0007'\u0001'7S!\u0001\u001d6;G\u0000\u001d\u00140ZP\u0015A\u001f0a]\u0015@\u0015J";
        objectArray[61] = "\u007f?\u0010\u001f\u0017g22\u0013Pz\u03cfC \f\u0017\u001fb#*\b\u0016C\u001b,p\u0001\u0017\u001bx;p[\u0001z";
        objectArray[62] = "?\u0013O\u0003\\5-U\u0006\u0000 82C\u001b\nwhk\u0017@fI..@\u0007Y_.<Q";
        objectArray[63] = "hF2l2\u0015z\u0000{oN\u0013i\u0007bn\"!?E>4rv5\u00178j7\u000bf\u0015;kN";
        objectArray[64] = "u8/iM>85,& -$5\u0012yZ/\"5?\u007fF+-\u0012&uM.I%c(E>*7%aFBx%d{Y?+'gz +140`\u001f=1&!\u0018\u0011.s*'eB,p+^)Lx*0#zN{+I0%\u0018{\"2/e[$I";
        objectArray[65] = "\u0015Y1\u0004\u0004#H\t1Ld9\u000e\u001f?}\r:\n\u000b;B\u001b:\u0018\u001aC\u0014\u001c?\u0019\u001d|\u0002\u001c-\be";
        objectArray[66] = "2WHFAz\u007fZK\t,icZxQT{r&\t\f\u0016:\u007fESR\u0011~\u000e";
        objectArray[67] = "(ORF^BeBQ\t3W\u0014\u0000\u001cILWo\u0003E^O>*\u0001]HZE)XJK3";
        objectArray[68] = "r<\n\u001f*W}pE\u0018UYuA\u001fE5\u0002q8J\u0007$^";
        objectArray[69] = "XQdLc$]H2I\fpWUi\u0016`B\u0000\u00122K5\u0015SQt\u001ft*EQf\u000e\f";
        objectArray[70] = "f&{9\u0001\u001899~c;\u0012h\"E\u0004R\u0005x0l;D\u0005j!\u0014";
        objectArray[71] = "\tB\u0012^tj\u0004B\u0013T\u000e?\u0007^KTYh]\u000e\u00148a [UU\u0003l Z_";
        objectArray[72] = "^\u0016\u0012g\u0003LLP[d\u007fJ_WBe\u0013x\u000f\u0016\u001d?C/[S_l\u0007\u0010MSM}\u007f";
        Object[] objectArray2 = objectArray;
        objectArray[73] = "\u000f\f\u0011_L\u0001UR\u0016\u001b=\u0002VLk\u0004G\u0003MPM\u001fT\u0006~QS\u001eAb\u000fGLX\\\u001cPZQ\u0018=";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = PlayerUtils.e(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                PlayerUtils.e[n] = clazz = Class.forName(f[n]);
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
        Field field = PlayerUtils.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = PlayerUtils.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = PlayerUtils.e(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = PlayerUtils.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PlayerUtils.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PlayerUtils.c(clazz3, string2, clazz2)) != null) {
                    PlayerUtils.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PlayerUtils.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PlayerUtils.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PlayerUtils.f(1784418207517005L, 0L);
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
        Method method = PlayerUtils.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = PlayerUtils.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = PlayerUtils.e(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = PlayerUtils.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PlayerUtils.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PlayerUtils.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        PlayerUtils.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PlayerUtils.f(1784418207517005L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PlayerUtils.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PlayerUtils.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PlayerUtils.f(1784418207517005L, 0L);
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
            if (c == 'U' || c == 'j' || c == '\u00fe' || c == 's') {
                field = PlayerUtils.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'U' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'j' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fe' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = PlayerUtils.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ff' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'E' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = PlayerUtils.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/utils/PlayerUtils" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(PlayerUtils.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(PlayerUtils.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

