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
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1511;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2586;
import net.minecraft.class_2595;
import net.minecraft.class_2611;
import net.minecraft.class_2627;
import net.minecraft.class_3719;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.ColorSetting$RainbowMode;
import org.rusherhack.client.api.system.Colors;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.api.system.Entities;
import org.rusherhack.client.api.system.IRelationManager;
import org.rusherhack.client.impl.Rusherhack$6;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ColorSetting$9;
import org.rusherhack.client.impl.Rusherhack$164;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class Colors
extends Module
implements Colors {
    private final ColorSetting field52;
    public final NumberSetting<Integer> method58;
    public final ColorSetting field221;
    private final ColorSetting field598;
    private final ColorSetting invoke54;
    private final ColorSetting field101;
    private final ColorSetting field246;
    private final EnumSetting<Rusherhack$164> field312;
    private final ColorSetting e;
    private final NullSetting invoke82;
    private final ColorSetting field269;
    private final ColorSetting field543;
    private final ColorSetting field599;
    public final NumberSetting<Float> field591;
    private final ColorSetting F;
    private final ColorSetting field376;
    private final ColorSetting field585;
    private final NullSetting field454;
    private final ColorSetting string132;
    private final NullSetting string34;
    public static Colors invoke11;
    private final ColorSetting string106;
    private final ColorSetting invoke80;
    public final ColorSetting field249;
    private final ColorSetting field279;
    private final ColorSetting field563;
    private final ColorSetting field526;
    private final NullSetting method28;
    public final NumberSetting<Integer> string103;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map j;
    private static final Object[] k;
    private static final String[] l;

    @Override
    public ColorSetting primaryColor() {
        long l = a ^ 0x5BDC889A7342L;
        return RusherhackImpl49.field381.invoke130().getClickGuiTheme().getColorSetting();
    }

    @Override
    public Color getEntityColor(class_1297 object, Colors$ColorMode colors$ColorMode) {
        int n;
        block76: {
            Object object2;
            block77: {
                Setting[] settingArray;
                block74: {
                    block75: {
                        block72: {
                            Entities entities;
                            block73: {
                                block70: {
                                    block71: {
                                        block68: {
                                            block69: {
                                                block66: {
                                                    block67: {
                                                        block64: {
                                                            block65: {
                                                                block60: {
                                                                    block61: {
                                                                        int n2;
                                                                        block62: {
                                                                            int n3;
                                                                            block63: {
                                                                                int n4;
                                                                                block58: {
                                                                                    block59: {
                                                                                        long l = a ^ 0x37ECB00A8B1DL;
                                                                                        Colors module_6E4AC5 = object2;
                                                                                        object2 = object;
                                                                                        object = module_6E4AC5;
                                                                                        entities = RusherHackAPI.entities();
                                                                                        settingArray = Rusherhack$6.invoke63();
                                                                                        IRelationManager iRelationManager = RusherHackAPI.getRelationManager();
                                                                                        n4 = n3 = iRelationManager.isFriend(((class_1297)object2).method_5477().getString());
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        if (settingArray == null) break block58;
                                                                                                        if (n4 == 0) {
                                                                                                        }
                                                                                                        break block59;
                                                                                                    }
                                                                                                    catch (class_151 class_1512) {
                                                                                                        throw Colors.a(class_1512);
                                                                                                    }
                                                                                                    n4 = iRelationManager.isEnemy(((class_1297)object2).method_5477().getString());
                                                                                                    if (settingArray == null) break block58;
                                                                                                }
                                                                                                catch (class_151 class_1513) {
                                                                                                    throw Colors.a(class_1513);
                                                                                                }
                                                                                                if (n4 == 0) break block59;
                                                                                            }
                                                                                            catch (class_151 class_1514) {
                                                                                                throw Colors.a(class_1514);
                                                                                            }
                                                                                            n4 = 4 ^ 5;
                                                                                            break block58;
                                                                                        }
                                                                                        catch (class_151 class_1515) {
                                                                                            throw Colors.a(class_1515);
                                                                                        }
                                                                                    }
                                                                                    n4 = 0;
                                                                                }
                                                                                int n5 = n4;
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    n = object2 instanceof class_1657;
                                                                                                    if (settingArray == null) break block60;
                                                                                                    if (n == 0) break block61;
                                                                                                }
                                                                                                catch (class_151 class_1516) {
                                                                                                    throw Colors.a(class_1516);
                                                                                                }
                                                                                                n2 = n3;
                                                                                                if (settingArray == null) break block62;
                                                                                            }
                                                                                            catch (class_151 class_1517) {
                                                                                                throw Colors.a(class_1517);
                                                                                            }
                                                                                            if (n2 != 0) break block63;
                                                                                        }
                                                                                        catch (class_151 class_1518) {
                                                                                            throw Colors.a(class_1518);
                                                                                        }
                                                                                        n = n5;
                                                                                        if (settingArray == null) break block60;
                                                                                    }
                                                                                    catch (class_151 class_1519) {
                                                                                        throw Colors.a(class_1519);
                                                                                    }
                                                                                    if (n == 0) break block61;
                                                                                }
                                                                                catch (class_151 class_15110) {
                                                                                    throw Colors.a(class_15110);
                                                                                }
                                                                            }
                                                                            n2 = n3;
                                                                        }
                                                                        try {
                                                                            if (n2 != 0) {
                                                                                return ((Colors)object).field249.getValue();
                                                                            }
                                                                        }
                                                                        catch (class_151 class_15111) {
                                                                            throw Colors.a(class_15111);
                                                                        }
                                                                        return ((Colors)object).field221.getValue();
                                                                    }
                                                                    n = colors$ColorMode.equals((Object)Colors$ColorMode.DISTANCE);
                                                                }
                                                                try {
                                                                    if (settingArray == null) break block64;
                                                                    if (n != 0) {
                                                                    }
                                                                    break block65;
                                                                }
                                                                catch (class_151 class_15112) {
                                                                    throw Colors.a(class_15112);
                                                                }
                                                                float f = MathUtils.clamp(((class_1297)object2).method_5739(Globals.mc.field_1724), 0.0f, 100.0f) / 100.0f;
                                                                return new Color(ColorUtils.interpolateColor(((Colors)object).field599.getValueRGB(), ((Colors)object).field376.getValueRGB(), f));
                                                            }
                                                            n = object2 instanceof class_1657;
                                                        }
                                                        try {
                                                            try {
                                                                if (settingArray == null) break block66;
                                                                if (n != 0) {
                                                                }
                                                                break block67;
                                                            }
                                                            catch (class_151 class_15113) {
                                                                throw Colors.a(class_15113);
                                                            }
                                                            return ((Colors)object).field585.getValue();
                                                        }
                                                        catch (class_151 class_15114) {
                                                            throw Colors.a(class_15114);
                                                        }
                                                    }
                                                    n = entities.isPassiveMob((class_1297)object2) ? 1 : 0;
                                                }
                                                try {
                                                    try {
                                                        if (settingArray == null) break block68;
                                                        if (n != 0) {
                                                        }
                                                        break block69;
                                                    }
                                                    catch (class_151 class_15115) {
                                                        throw Colors.a(class_15115);
                                                    }
                                                    return ((Colors)object).field269.getValue();
                                                }
                                                catch (class_151 class_15116) {
                                                    throw Colors.a(class_15116);
                                                }
                                            }
                                            n = entities.isNeutralMob((class_1297)object2) ? 1 : 0;
                                        }
                                        try {
                                            try {
                                                if (settingArray == null) break block70;
                                                if (n != 0) {
                                                }
                                                break block71;
                                            }
                                            catch (class_151 class_15117) {
                                                throw Colors.a(class_15117);
                                            }
                                            return ((Colors)object).invoke80.getValue();
                                        }
                                        catch (class_151 class_15118) {
                                            throw Colors.a(class_15118);
                                        }
                                    }
                                    n = entities.isHostileMob((class_1297)object2) ? 1 : 0;
                                }
                                try {
                                    try {
                                        if (settingArray == null) break block72;
                                        if (n != 0) {
                                        }
                                        break block73;
                                    }
                                    catch (class_151 class_15119) {
                                        throw Colors.a(class_15119);
                                    }
                                    return ((Colors)object).field543.getValue();
                                }
                                catch (class_151 class_15120) {
                                    throw Colors.a(class_15120);
                                }
                            }
                            n = entities.isVehicleEntity((class_1297)object2) ? 1 : 0;
                        }
                        try {
                            try {
                                if (settingArray == null) break block74;
                                if (n != 0) {
                                }
                                break block75;
                            }
                            catch (class_151 class_15121) {
                                throw Colors.a(class_15121);
                            }
                            return ((Colors)object).string132.getValue();
                        }
                        catch (class_151 class_15122) {
                            throw Colors.a(class_15122);
                        }
                    }
                    n = object2 instanceof class_1511;
                }
                try {
                    try {
                        if (settingArray == null) break block76;
                        if (n != 0) {
                        }
                        break block77;
                    }
                    catch (class_151 class_15123) {
                        throw Colors.a(class_15123);
                    }
                    return ((Colors)object).field101.getValue();
                }
                catch (class_151 class_15124) {
                    throw Colors.a(class_15124);
                }
            }
            n = object2 instanceof class_1542;
        }
        try {
            if (n != 0) {
                return ((Colors)object).field526.getValue();
            }
        }
        catch (class_151 class_15125) {
            throw Colors.a(class_15125);
        }
        return ((Colors)object).invoke54.getValue();
    }

    public Colors() {
        super("Colors", "Configure various color settings", ModuleCategory.CLIENT);
        long l = a ^ 0xB8E138E4CD1L;
        long unused0 = 0x5C0414F4F5647662L ^ l;
        long unused1 = 0xD55305D73871608L ^ l;
        Colors module_6E4AC5 = this;
        long unused2 = 0x45BA602F58A09E61L ^ l;
        this.field598 = new ColorSetting$9(this, "Theme", Color.WHITE).setShouldSerialize((3 & 4) != 0).setThemeSyncAllowed((3 & 4) != 0);
        Colors module_6E4AC52 = this;
        long unused3 = 0x4E5171B04F514437L ^ l;
        module_6E4AC5.invoke82 = new NullSetting("Rainbow Settings");
        Colors module_6E4AC53 = this;
        long unused4 = 0x2B7C1FE996FE5268L ^ l;
        this.field312 = new EnumSetting<Rusherhack$164>("Mode", Rusherhack$164.RAINBOW);
        Colors module_6E4AC54 = this;
        long unused5 = 0x75DCA8D4F536151EL ^ l;
        this.field591 = new NumberSetting<Float>("Speed", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(5.0f));
        Colors module_6E4AC55 = this;
        long unused6 = 0x4A665FD309BF7652L ^ l;
        this.method58 = new NumberSetting<Integer>("Saturation", (int)50, 3 ^ 3, (int)100).setVisibility(() -> {
            long l = a ^ 0x678F86A312A3L;
            return ((Rusherhack$164)((Object)((Object)this.field312.getValue()))).equals((Object)Rusherhack$164.RAINBOW);
        });
        Colors module_6E4AC56 = this;
        long unused7 = 0x13AE5CE39FCF3361L ^ l;
        this.string103 = new NumberSetting<Integer>("Brightness", (int)100, 3 ^ 3, (int)100).setVisibility(() -> {
            long l = a ^ 0x478E22DC2B1DL;
            return ((Rusherhack$164)((Object)((Object)this.field312.getValue()))).equals((Object)Rusherhack$164.RAINBOW);
        });
        Colors module_6E4AC57 = this;
        long unused8 = 0x5BB0D805E4B238BCL ^ l;
        this.e = new ColorSetting("Start", Color.BLUE).setRainbowAllowed((5 >> 3) != 0).setAlphaAllowed((2 & 5) != 0).setThemeSyncAllowed((3 ^ 3) != 0).setVisibility(() -> {
            long l = a ^ 0x32A7023BA206L;
            return ((Rusherhack$164)((Object)((Object)this.field312.getValue()))).equals((Object)Rusherhack$164.GRADIENT);
        });
        Setting[] settingArray = Rusherhack$6.invoke63();
        try {
            Colors module_6E4AC58 = this;
            long unused9 = 0x68846AA70AA8BFBFL ^ l;
            this.field279 = new ColorSetting("End", Color.CYAN).setRainbowAllowed((2 & 5) != 0).setAlphaAllowed((3 & 4) != 0).setThemeSyncAllowed((3 & 4) != 0).setVisibility(() -> {
                long l = a ^ 0x257CA892444CL;
                return ((Rusherhack$164)((Object)((Object)this.field312.getValue()))).equals((Object)Rusherhack$164.GRADIENT);
            });
            Colors module_6E4AC59 = this;
            long unused10 = 0x83E41FDD9BC1DD7L ^ l;
            module_6E4AC59.field454 = new NullSetting("Entities");
            Colors module_6E4AC510 = this;
            long unused11 = 0x4EDE33D612C15B01L ^ l;
            this.field249 = new ColorSetting("Friends", Color.CYAN).setAlphaAllowed((3 ^ 3) != 0);
            Colors module_6E4AC511 = this;
            long unused12 = 0x98F014FBD0B5BADL ^ l;
            module_6E4AC510.field221 = new ColorSetting("Enemies", new Color((int)125, 5 >> 3, 3 ^ 3)).setAlphaAllowed((2 & 5) != 0);
            Colors module_6E4AC512 = this;
            long unused13 = 0x5D2E72E8B902EABCL ^ l;
            this.field585 = new ColorSetting("Players", Color.RED).setAlphaAllowed(5 >> 3);
            Colors module_6E4AC513 = this;
            long unused14 = 0x38E6C9D2472161FAL ^ l;
            this.field543 = new ColorSetting("Hostiles", Color.RED).setAlphaAllowed(3 >> 2);
            Colors module_6E4AC514 = this;
            long unused15 = 0x40609A33D86B1B63L ^ l;
            this.field269 = new ColorSetting("Passives", Color.GREEN).setAlphaAllowed((3 & 4) != 0);
            Colors module_6E4AC515 = this;
            long unused16 = 0x3DC651C98167F0DDL ^ l;
            this.invoke80 = new ColorSetting("Neutrals", Color.ORANGE).setAlphaAllowed((3 & 4) != 0);
            Colors module_6E4AC516 = this;
            long unused17 = 0x7BED99739A81146BL ^ l;
            this.field101 = new ColorSetting("EndCrystals", Color.MAGENTA).setAlphaAllowed(3 >> 2);
            Colors module_6E4AC517 = this;
            long unused18 = 0x648C2856A48E6A2BL ^ l;
            this.string132 = new ColorSetting("Vehicles", Color.YELLOW).setAlphaAllowed(5 >> 3);
            Colors module_6E4AC518 = this;
            long unused19 = 0x60A72AE5884E8DF5L ^ l;
            this.field526 = new ColorSetting("Items", Color.YELLOW).setAlphaAllowed(5 >> 3);
            Colors module_6E4AC519 = this;
            long unused20 = 0x7A43CE5E80A67755L ^ l;
            this.invoke54 = new ColorSetting("Misc", Color.GRAY).setAlphaAllowed((3 ^ 3) != 0);
            Colors module_6E4AC520 = this;
            long unused21 = 0x2146E1F560DCF27EL ^ l;
            this.string34 = new NullSetting("Block Entities");
            Colors module_6E4AC521 = this;
            long unused22 = 0x51206D34BAF9D620L ^ l;
            this.string106 = new ColorSetting("Chests", new Color((int)255, (int)178, 2 & 5)).setAlphaAllowed((3 ^ 3) != 0);
            Colors module_6E4AC522 = this;
            long unused23 = 0x4562AB742575ED23L ^ l;
            this.field52 = new ColorSetting("EnderChests", new Color((int)145, 3 & 4, (int)255)).setAlphaAllowed(5 >> 3);
            Colors module_6E4AC523 = this;
            long unused24 = 0x7D1ABC21D4218631L ^ l;
            this.field246 = new ColorSetting("ShulkerBoxes", new Color((int)255, 3 >> 2, (int)175)).setAlphaAllowed((2 & 5) != 0);
            Colors module_6E4AC524 = this;
            long unused25 = 0x3C961BB9E3DDE44EL ^ l;
            this.field563 = new ColorSetting("Barrels", new Color((int)150, (int)100, (int)50)).setAlphaAllowed((3 & 4) != 0);
            Colors module_6E4AC525 = this;
            long unused26 = 0x3B2641A3D161DF2BL ^ l;
            this.F = new ColorSetting("Misc", Color.GRAY).setAlphaAllowed((3 ^ 3) != 0);
            Colors module_6E4AC526 = this;
            long unused27 = 0x2251C32D0599E047L ^ l;
            this.method28 = new NullSetting("Distance Colors");
            Colors module_6E4AC527 = this;
            long unused28 = 0x7B2B8BD2C88C0B21L ^ l;
            this.field376 = new ColorSetting("Far", Color.GREEN).setAlphaAllowed(5 >> 3);
            Colors module_6E4AC528 = this;
            long unused29 = 0x6055700F2744B26EL ^ l;
            this.field599 = new ColorSetting("Close", Color.RED).setAlphaAllowed((2 & 5) != 0);
            Setting[] settingArray2 = new Setting[6];
            settingArray2[3 ^ 3] = this.field312;
            settingArray2[3 & 5] = this.field591;
            settingArray2[2] = this.method58;
            settingArray2[3] = this.string103;
            settingArray2[4] = this.e;
            settingArray2[5] = this.field279;
            this.invoke82.addSubSettings(settingArray2);
            Setting[] settingArray3 = new Setting[10];
            settingArray3[5 >> 3] = this.field249;
            settingArray3[5 >> 2] = this.field221;
            settingArray3[2] = this.field585;
            settingArray3[3] = this.field543;
            settingArray3[4] = this.field269;
            settingArray3[5] = this.invoke80;
            settingArray3[6] = this.field101;
            settingArray3[7] = this.string132;
            settingArray3[8] = this.field526;
            settingArray3[9] = this.invoke54;
            this.field454.addSubSettings(settingArray3);
            Setting[] settingArray4 = new Setting[5];
            settingArray4[5 >> 3] = this.string106;
            settingArray4[3 >> 1] = this.field52;
            settingArray4[2] = this.field246;
            settingArray4[3] = this.field563;
            settingArray4[4] = this.F;
            this.string34.addSubSettings(settingArray4);
            Setting[] settingArray5 = new Setting[2];
            settingArray5[5 >> 3] = this.field376;
            settingArray5[2 ^ 3] = this.field599;
            this.method28.addSubSettings(settingArray5);
            Setting[] settingArray6 = new Setting[5];
            settingArray6[3 & 4] = this.field598;
            settingArray6[3 >> 1] = this.invoke82;
            settingArray6[2] = this.field454;
            settingArray6[3] = this.string34;
            settingArray6[4] = this.method28;
            this.registerSettings(settingArray6);
            invoke11 = this;
            if (Setting.string140()) {
                Colors.d("Y", (Object)new Setting[5], (long)2445556101907386069L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw Colors.a(class_1512);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public int getRainbowColor(ColorSetting var1_2, int var2_3) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    @Override
    public Color getBlockEntityColor(class_2586 class_25862, Colors$ColorMode object) {
        boolean bl;
        block27: {
            block28: {
                Setting[] settingArray;
                block25: {
                    block26: {
                        block23: {
                            block24: {
                                block21: {
                                    block22: {
                                        long l = a ^ 0x7B936D44E270L;
                                        settingArray = Rusherhack$6.invoke63();
                                        Colors module_6E4AC5 = object2;
                                        Object object2 = object;
                                        object = module_6E4AC5;
                                        try {
                                            bl = ((Enum)object2).equals((Object)Colors$ColorMode.DISTANCE);
                                            if (settingArray == null) break block21;
                                            if (bl) {
                                            }
                                            break block22;
                                        }
                                        catch (class_151 class_1512) {
                                            throw Colors.a(class_1512);
                                        }
                                        object2 = Globals.mc.field_1724.method_73189();
                                        class_2338 class_23382 = class_25862.method_11016();
                                        double d = MathUtils.clamp(MathUtils.distance(((class_243)object2).field_1352, ((class_243)object2).field_1351, ((class_243)object2).field_1350, (double)class_23382.method_10263() + 0.5, (double)class_23382.method_10264() + 0.5, (double)class_23382.method_10260() + 0.5), 0.0, 100.0) / 100.0;
                                        return new Color(ColorUtils.interpolateColor(((Colors)object).field599.getValueRGB(), ((Colors)object).field376.getValueRGB(), d));
                                    }
                                    bl = class_25862 instanceof class_2595;
                                }
                                try {
                                    try {
                                        if (settingArray == null) break block23;
                                        if (bl) {
                                        }
                                        break block24;
                                    }
                                    catch (class_151 class_1513) {
                                        throw Colors.a(class_1513);
                                    }
                                    return ((Colors)object).string106.getValue();
                                }
                                catch (class_151 class_1514) {
                                    throw Colors.a(class_1514);
                                }
                            }
                            bl = class_25862 instanceof class_2611;
                        }
                        try {
                            try {
                                if (settingArray == null) break block25;
                                if (bl) {
                                }
                                break block26;
                            }
                            catch (class_151 class_1515) {
                                throw Colors.a(class_1515);
                            }
                            return ((Colors)object).field52.getValue();
                        }
                        catch (class_151 class_1516) {
                            throw Colors.a(class_1516);
                        }
                    }
                    bl = class_25862 instanceof class_2627;
                }
                try {
                    try {
                        if (settingArray == null) break block27;
                        if (bl) {
                        }
                        break block28;
                    }
                    catch (class_151 class_1517) {
                        throw Colors.a(class_1517);
                    }
                    return ((Colors)object).field246.getValue();
                }
                catch (class_151 class_1518) {
                    throw Colors.a(class_1518);
                }
            }
            bl = class_25862 instanceof class_3719;
        }
        try {
            if (bl) {
                return ((Colors)object).field563.getValue();
            }
        }
        catch (class_151 class_1519) {
            throw Colors.a(class_1519);
        }
        return ((Colors)object).F.getValue();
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xBA0;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Colors", exception);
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
            Colors.c[n2] = Colors.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Colors.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Colors" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x533C;
        if (i[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = g[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Colors", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Colors.i[n2] = n3;
        }
        return i[n2];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Colors.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Colors" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (Colors.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 45;
            case 1 -> 32;
            case 2 -> 5;
            case 3 -> 49;
            case 4 -> 0;
            case 5 -> 56;
            case 6 -> 63;
            case 7 -> 1;
            case 8 -> 38;
            case 9 -> 61;
            case 10 -> 60;
            case 11 -> 20;
            case 12 -> 28;
            case 13 -> 11;
            case 14 -> 48;
            case 15 -> 37;
            case 16 -> 2;
            case 17 -> 17;
            case 18 -> 30;
            case 19 -> 44;
            case 20 -> 46;
            case 21 -> 57;
            case 22 -> 13;
            case 23 -> 14;
            case 24 -> 54;
            case 25 -> 53;
            case 26 -> 55;
            case 27 -> 24;
            case 28 -> 7;
            case 29 -> 9;
            case 30 -> 29;
            case 31 -> 50;
            case 32 -> 25;
            case 33 -> 62;
            case 34 -> 12;
            case 35 -> 34;
            case 36 -> 16;
            case 37 -> 31;
            case 38 -> 59;
            case 39 -> 35;
            case 40 -> 22;
            case 41 -> 42;
            case 42 -> 33;
            case 43 -> 19;
            case 44 -> 43;
            case 45 -> 39;
            case 46 -> 4;
            case 47 -> 36;
            case 48 -> 23;
            case 49 -> 10;
            case 50 -> 8;
            case 51 -> 27;
            case 52 -> 51;
            case 53 -> 47;
            case 54 -> 15;
            case 55 -> 52;
            case 56 -> 40;
            case 57 -> 41;
            case 58 -> 26;
            case 59 -> 18;
            case 60 -> 58;
            case 61 -> 6;
            case 62 -> 3;
            default -> 21;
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
        Colors.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "im\u0014e\u001a6uw\u00169\u0000\"et](\u0004*cq\u0007e\t3o1\u0000.\u001c7oq\u0014e+,jp\u0001\u0018\r7rv\u001d,";
        objectArray[1] = "2H)\u001c\u0014\r/]q>U\u00007[";
        objectArray[2] = ">cL4${\"yNh>o2z\u0005y:g4\u007f_4?c!}\u0005\u017c";
        objectArray[3] = "K\\\u001e\u001c;uK\\\t@7zQ\u0017\t^7oVf[\u0007g";
        objectArray[4] = "\u001e\u0002Ee\u0019\n\u001e\u0002R9\u0015\u0005\u0004IR'\u0015\u0010\u00038\u0003xG[";
        objectArray[5] = Integer.TYPE;
        Colors.l[5] = "java/lang/Integer";
        objectArray[6] = "]\u0018A\u0017>#]\u0018VK2,GSVU29@\"\u0006\bc";
        objectArray[7] = "\u0000Efo\u000e\u0002\u0000Eq3\u0002\r\u001a\u000eq-\u0002\u0018\u001d\u007f%uU";
        objectArray[8] = "\u000ec\u001cEM@\u0012y\u001e\u0019WT\u0002zU\bPG\u0004?\u000e\u001fVY\u0012?6\nK]4e\u0012\u0007L";
        objectArray[9] = Double.TYPE;
        Colors.l[9] = "java/lang/Double";
        objectArray[10] = "0/z}\u001a\u0013,5x!\u0000\u0007<630\u0004\u000f:3i}\u0001\u000b/13\u020a";
        objectArray[11] = "Q\u0000N\u000fV_x9R\u0015T\u0003b-B\u0016\u001f\u0012e>DSB\u0014~8H\u0013V_Y)U\tX\u001fmw";
        objectArray[12] = "\u0013+U\u001d8U\u000f1WA\"A\u001f2\u001cP&I\u00197F\u001d+P\u0015wAJ9T\u00194\u001cp%L\u0013+A\u0017\tO\u00106@~%D\u0019";
        objectArray[13] = "g~\u0007!y>g~\u0010}u1}5\u0010cu$zDA;'";
        objectArray[14] = "\u001b{ryz\u000b\u0010tc6\u001b\u0005\u001b\u007fgl";
        objectArray[15] = Boolean.TYPE;
        Colors.l[15] = "java/lang/Boolean";
        objectArray[16] = "'\r]\u0003B\u0017'\rJ_N\u0018=FJAN\r:7\u001b\u0018\u0017H";
        objectArray[17] = "\u0018X\u000e5\f?\u0004B\fi\u0016+\u0014AGx\u00118\u0012\u0004\u001co\u0017&\u0004\u0004*t\u0012%\u0005\u007f\u001dr\u00129";
        objectArray[18] = "#^06\u000fh?D2j\u0015|/Gy{\u0011t)B#6\u001cm%\u0002\u0010t\u0012\u007f-@$";
        objectArray[19] = "yH8MPHyH/\u0011\\Gc\u0003/\u000f\\Rdr}Q\u0004\u0016";
        objectArray[20] = "bQ\u001fl6MbQ\b0:Bx\u001a\b.:W\u007fkYwm\u0015";
        objectArray[21] = "IbZ!E8UxX}_,E{\u0013l[$C~I!V=O>ozD%CbunT&g@t";
        objectArray[22] = "T\"&\u0016w\rH8$Jm\u0019X;o[i\u0011^>5\u0016d\bR~2Av\f^=o}k\fR$(]v";
        objectArray[23] = "C**\u0004Z'_0(X@3O3cID;I69\u0004I\"Ev>S[&I5ccz7@99CG<a9#KO7^";
        objectArray[24] = "\u0012\\2hlL\u0019S#'\u0011T\nT*n";
        objectArray[25] = Float.TYPE;
        Colors.l[25] = "java/lang/Float";
        objectArray[26] = "T1QxdaH+S$~uX(\u00185z}^-Bx\u007fyK/\u0018\u04e0";
        objectArray[27] = "H$sj\\DT>q6FPD=:'ACBxg!ZEN8sj}TS\"}*I";
        objectArray[28] = "sva\u0015p4olcIj \u007fo(Xm3y*u^v5uja\u0015G/iiU^v5uja";
        objectArray[29] = " bJvqN<xH*kZ,{\u0003;lI*>^=wO&~JvMN#|~=wO&~J";
        objectArray[30] = "F%`WFeo\u001c|MD9u\blN\u000f(r\u001bj\u000bR.i\u001dfKFeN\f{QH%zR";
        objectArray[31] = Void.TYPE;
        Colors.l[31] = "java/lang/Void";
        objectArray[32] = "&x%kZc-w4$=a8|4o\u0006";
        objectArray[33] = "U\u0014.0W[I\u000e,lMOY\rg}IG_\b=0D^SH<jLBIH&|OKY\u0012:0uB[\u001f,ll@J\u0013=";
        objectArray[34] = "\"X@\u0003&->BB_<9.A\tN;*(\u0004TH ,$D@\u0003\u001a- HB_\u0007=9^NC3";
        objectArray[35] = "8n3L8:&f)\u0003p:<l1Dy!|M*Bz*3a\u0016Xf?>f _";
        objectArray[36] = "\u001e\u007fl\n\u001b\"\u0002enV\u00016\u0012f%G\u0005>\u0014c\u007f\n\b'\u0018#mA\b#\u0004\u007fn\n\n8\u001c`jJ\ry\u0010\u007fl\n+;\u001en`v\f1\u0014\u007fnJ\n2";
        objectArray[37] = "k\u0000\"w9Pw\u001a +#Dg\u0019k:'La\u001c1w*Um\\#<*Qq\u0000 w&J`\u0007)<ehk\u001605.";
        objectArray[38] = "Y\by\u0011%\u0013p1e\u000b'Oj%u\bl^m6sM1Xv0\u007f\r%\u0013Q!b\u0017+Se\u007f";
        objectArray[39] = "J\u0006sWn]V\u001cq\u000btIF\u001f:\u001apA@\u001a`W}XLZr\u001c}\\P\u0006qWqGA\u0001x\u001c2eJ\u0010a\u0015ykD\u0000q\u001esZ\\";
        objectArray[40] = "Xc|sYHSlm<1H]c~";
        objectArray[41] = "67W~J&\u001f\u000eKdHz\u0005\u001a[g\u0003k\u0002\t]\"^m\u0019\u000fQbJ&>\u001eLxDf\n@";
        objectArray[42] = "\u0014{!`\u001b\u0006\ba#<\u0001\u0012\u0018bh-\u0005\u001a\u001eg2`\u0436";
        objectArray[43] = "x_J2\u0012&dEHn\b2tF\u0003\u007f\f:rCY2\t>gA\u0003\u04bc";
        objectArray[44] = "Tw@)H\u0019HmBuR\rXn\tdV\u0005^kS)[\u001cR+Rn\u0014\u0018S`Jb\u0014%omBj_";
        objectArray[45] = "AD.Si\u0001]^,\u000fs\u0015M]g\u001ew\u001dKX=Sz\u0004G\u0018:\u0018o\u0000GX.SX\u001bBY;.~\u0000Z_'\u001a?&O_'\u001ft\u0003cY-\u0018";
        objectArray[46] = Long.TYPE;
        Colors.l[46] = "java/lang/Long";
        objectArray[47] = "W^\u001c\u0015^\u0003\"s\u0001\u0000\u0006!c~\u0019\u0006\u0013";
        objectArray[48] = "k\u00054EPY:Cv\f:\u03d0Q^q\u0001Q].R(\u0003V";
        objectArray[49] = "n?_(\u0014\u0000~|T(i\fc.u*\u0003>b>R6\u000f\ntBU3X\f?~GmV\u001c\u000f&\\g\u0012\u0000c'D>Pe";
        objectArray[50] = "I\u001fUgi\"ICMb\n\u05745SNb7/SOQ60K";
        objectArray[51] = "\\TG\u001e\rPF\u0011O\tw#od6133\"T\u0001T\u0005\u0015\u001dND\\\u0012";
        objectArray[52] = "-@MW\u0010H{GL\u0005.\u000bK\u0019I\u0019AY+\t\n\u0010\u0011'+G\u0006\u0007PG;\u0004\u000fW.";
        objectArray[53] = "[hW\nX \u0014l\u0016nJ.\u0017B\b\u0016Q*\"o\b\tN.\u0007\u000b\u0005\u0014O)\u0017j\u0013\u001eH\u007fk;\u000fUU*\bt\u000b\u00141";
        objectArray[54] = "\t\\TQ\u007fyFX\u00155ywEa\u0006Qkwcp%5-x[^\u000f\t*'\u0003Ao";
        objectArray[55] = "sloQ(5}c5MO:fH`R3!tjHH%[q`w\u0015v+&ef\u0017O2gpgS.$mw1/";
        objectArray[56] = "\u001b{\u001e<~>T\u007f_Xl0WCE?j9GCH\"v4OyW5\u00174QfO$v\"[a\u0019X'>\u0010|L;h:Q\u0018";
        objectArray[57] = "+Kq\u000e=%z\r3GW\u04a5\u0011Ch\r34r\flL";
        objectArray[58] = "\u0014\u0011`T%\u0007W\n>\\F}w3Iz\u000b:\u0014\u0011`T%\u0007W\n>\\";
        objectArray[59] = "\u001b-qH7cHp<\u001dP`Kz(M\u00077\u0011*u!nu\u0014urXk2Wv";
        objectArray[60] = "\u0011\u0019q3:/@_3zP:+\u0011h04>H^lq";
        objectArray[61] = ".^z\u000fq?>\u001dq\u000f\f\u055bOJq\u000ef&.\\{\t0Z";
        objectArray[62] = "w\u0018eq2lm]mfH>p\u001b4g3S`X0~5#7\t#~H:s\u00187\u007f),y\u001fa\u0003";
        objectArray[63] = "`cG|\\L:e\u0012l\"\u00137`M`N!c$\u00179\u0019va~OfBJf!\u0017y\"";
        objectArray[64] = "\u0005hA\u0001u'Fs\u001f\t\u0016_uLc&JS<:E\u000fwy\u0001y^Q\u007f";
        objectArray[65] = "\u001aW\u001a5 3K\u0011X|J\u0102 _\u00036.\"C\u0010\u0007w";
        objectArray[66] = ")\u0005\u001e?O?xC\\v%\u00be\u0013\r\u0007<A.pB\u0003}";
        objectArray[67] = "\u0019\u0013g\u0001_\u0006\u0010\u001fz\u00014M\u0013_D\u0007OW\u0014B~\u0007HG~Dj\u0001\b_@Qq\\O6\u0019\u0013g\u0001_\u0006\u0010\u001fz\u00014";
        objectArray[68] = ",ls\u0001\u001f\\,0k\u0004|\u03fdP $^DV9 xFA";
        objectArray[69] = "*##o\u0002li8}ga\u001eI\u0001\u001d\u000eX:|)/3\u001b!\"!";
        objectArray[70] = "fV\u0010\u001b%Q7\u0010RROg\\^\t\u0018+@?\u0011\rY";
        objectArray[71] = "M\t4\u001ed\u0005\u001cOvW\u000e\u02e3wS>Zd\u0003\u001dI \u001f?";
        objectArray[72] = "{\u0007|ALZ*A>\b&\u0278A\u000feBBK\"@a\u0003";
        objectArray[73] = ",pW\u0014RI{uF\u0016k\\-bMI\u0007n}\"\u0012\u0011kT}#CT\u0015\\0u_.";
        objectArray[74] = "KGD]\u001e@\u001a\u0001\u0006\u0014t\u00ccqE\u0006\u001fLR\t\u0014@]\u0005";
        objectArray[75] = "e\u0005}\u0010e24C?Y\u000f\u0472_\rd\u0013k#<B`R";
        objectArray[76] = "I2LkHkZ!\u000eb#8N2niB1I)KZl\u001d#1V0AkZ-V`IWC4T|\\jGvTc#7Y.H\u007f\u001e3\u001b.W\u0000C-C2K=GoC-4;A5B.\b<\u001em]N";
        objectArray[77] = ">:=%V@05g91O+\u00188 MO45\u001a<[.<6%a\b^k34c1G*&5'PQ !c[";
        objectArray[78] = "\u0011\u0013h.\u000ey@Ly$b\u02c0.Qr/\u000bs\u0012C,!\u001bC";
        objectArray[79] = "lD,]\u0005C=\u0002n\u0014o\u04e2VL5^\u000bR5\u00031\u001f";
        objectArray[80] = "; !<u\u00199%<i\u0018\u0003/s-#d\u00148G!$d\u0018$s7Xc\u001dsu|dqC}eL<jI9y =r\u0010{\u001c";
        objectArray[81] = "t\u0019.\u0017>z7\u0002p\u001f]\r\t/\fvd,\"\u0013\"K'7|\u001b";
        objectArray[82] = "\t[fTH|X\u001d$\u001d\"\u05283\u0004,\u0011Eo\u0003\r \fE";
        objectArray[83] = "]]\bq&\n\f\u001bJ8L\u0450g\u0002B4+\u0019W\u000bN)+";
        objectArray[84] = "jLi;\u001c^h\u0014<3yPy\tK3\u001dXn.m(\u0005^r\u001a\u0000d\u001a\u0004p\u001cc+\u001eE\u0014";
        objectArray[85] = "\t\u0007\u001b{8{ZZV._xYPB~\b/\u0003\u0000\u001e\u0012am\u0006_\u0018kd*E\\";
        objectArray[86] = "{o\"J\u0006\f8t|Bek\u000fHM\u0012\u000e^#gpQ\u0015\u0000+";
        objectArray[87] = "G\u0002dk\u001dq\u0000Ee6~fUX~g9v<\\yj\u0002g\u0001X;j\u001d\u0018G\u0002dk\u001dq\u0000Ee6~";
        objectArray[88] = "=\r\u0019\u0019h\u001dlK[P\u0002\u04da\u0007\u0005\u0000\u001af\fdJ\u0004[";
        objectArray[89] = "`2$`r+3*d4\u0012<)=qiiQ9~upo!n/fp\u00128*>rqs. 9$\r";
        objectArray[90] = "kIX/(FyU\u0019)VPkNx=2VzSE6\u0013V`[M=,?i\t\u0013`g\u000fm_Y,V";
        objectArray[91] = "} 2\u007f7\u001bxy;nU\u0012z`0s9 .%h-kw-c:o+Mweo\u007fU";
        objectArray[92] = "tU9\u0013?o%\u0013{ZU\u04d0N] \u00101~-\u0012$Q";
        objectArray[93] = "\u0006\u0019|\u0014y~\u0015\n>\u001d\u0012#\n\u0019i\u0005j%\b\fx\u0012Y%\b\u0002~\u007f) \u000e\u0004dC.\u007fV\u001b\u0004Dp \r\u00058C/x\u0012e:\u0004, R\u001c?Co#l^f\u001ds\"PY9ElB";
        objectArray[94] = "@Q[[\u00156\u0011\u0017\u0019\u0012\u007f\u05c2z\u000e\u0011\u001e\u0018%J\u0007\u001d\u0003\u0018";
        objectArray[95] = ": \u0003kn\u000eu$B\u000f|\u0000v\u0019Qna\u0007m<qkc\nu.T\u000fn\u0017t)Dnx\u001ds\u007f8?dVn*[p`\u0017\n";
        objectArray[96] = "\u000f`P\t!HUf\u0005\u0019_\u0017XcZ\u00153%\f'\u0000Lcr\u000e}X\u0013?N\t\"\u0000\f_";
        objectArray[97] = "1Fb\u0012H'+K`\u001f!\u0010\u0019l@?f\u0015PLm\u0011F#=V`\u0013K";
        objectArray[98] = "\u001d\u0012\u0017\r\u001dzR\u0016Vi\u001btQ/E\r\tt-HG\u0006\u0015z\u0010\u000b\\X\u001d\u0019";
        objectArray[99] = "3\u0019Y\nm&p\u0002\u0007\u0002\u000eP[;pk7pe\u0013UVtk;\u001b";
        objectArray[100] = "Q\u000362\u000en\u0000Et{d\u007fk\u00015z\u000bs\u0015@}dY\u0016QB<e\u0001h\u0010\n\"7d";
        objectArray[101] = "\u001dn:tB+\u001be:i$(\u0011d ic8x;?fE6D<`>ZV\u001dn:tB+\u001be:i$";
        objectArray[102] = "`'b\u001aTQ1a S>\u027aZ/{\u0019Z@9`\u007fX";
        objectArray[103] = "<x\u0011\u0002OH,;\u001a\u00022B0y>\u0014VP0\u0005\tC_P u^\u0012LP]";
        objectArray[104] = "\\\u0017v0\u0007[\u0013\u00137T\u0001U\u0010.$5\bR\u000b\u000b\n:\u0000C\u0001\bMo\fZ\r\u0014qhS\u0002\u0012t";
        objectArray[105] = "\u0002&\u000f\u0011/\u0017S`MXE\u057d8.\u0016\u0012!\u0006[a\u0012S";
        objectArray[106] = "\u0015\u0004D Y\u000fDB\u0006i3\u03c7/\f]#W\u001eLCYb";
        objectArray[107] = "`hED5?#s\u001bLVM\u0003NgcV;2lKFkx)2C";
        objectArray[108] = "]\u0006;Rvc\u0019Q8^\u0018>\r@!Xt\f_\u0007x\u000f)[Q\u0006|V\u007f6\u0002[1\u0003\u0018";
        objectArray[109] = "(R\u0016gFiy\u0014T.,\u024e\u0012\tS#Gmm\u0005\n!@";
        objectArray[110] = "\u001da\u0018\u007f\fXL'Z6f\u021e'i\u0001|\u0002ID&\u0005=";
        objectArray[111] = "K\u000b:3\u0003V\u0004\u000f{W\u0011X\u00074a:\u000fX \u0019g<#Q\u001f\u000f~:\u00065\u0012\u0012\u007f=\u0016T\u0004\u0018xkj\u0005\u0018Se>\tJ\u001c\u0012\u0001";
        objectArray[112] = "\u0010\u0019 [Y\rCDm\u000e>\u000e@Ny^iY\u001a\u001e'2\u0000\u001b\u001fA#K\u0005\\\\B";
        objectArray[113] = "\u000bj)S=mZ,k\u001aW\u03c21b0P3|R-4\u0011";
        objectArray[114] = "8H&.Yx\"E$#0x ^+-K\u00150\u001d/4MegL<40|#](5Qj)Z~I";
        objectArray[115] = "C\u000e\u00046<5_\u0011P1X<R\u000ero98\\=Dj\u00043R\u0017T\u000b&jV\u001d\\j$2\u0003\u00159";
        objectArray[116] = "XBgyQ7\u0003\u0016>'m6\u0002\u0016f?m=\u001c\u001f\u007f8P9^\u001f`G\r'\u0006\u0003|z\te\u0006\u001c\u0003'\u0017=\u001a\u0000>#U=\u0005\u007fc=\r!\u0019Bg\u007f\r>f";
        objectArray[117] = "J\u000e's5m\u001bHe:_\u021fp\u0006>p;|\u0013I:1";
        objectArray[118] = "\u0016O.tl\u0010M\u001bw*P\u0016I\t6#6\u0011Ert1n\u0018\u0016\u000bqv-\u001b(L1t2DQIv71z\u0016\tt(n\u0003\u0013N7+PDSL(t)A\u0014\u000f+Jn\u0001\u0016\u0010t3kFU\u0013Jt+DJL3ql\u0007Irt1n\u0018\u0016\u000bqv-\u001b(";
        objectArray[119] = "S*\f\u0000T&\u0014m\r]7!Ls\u0002\u001di&Li\u0006aW5Hh\u0014\\SwHwk";
        objectArray[120] = "D[dI\u0014\u0013\u0015\u001d&\u0000~\u055a~S}J\u001a\u0002\u001d\u001cy\u000b";
        objectArray[121] = "ft*&\fln9|:v}f5L4\fsm&\u0017(Hcd7w8\u000bj4I";
        objectArray[122] = "wg5 t9m\"=7\u000e\\@XK\u0018IY\tgsj||6}6bk";
        objectArray[123] = "\t6\u000fCAmXpM\n+\u027d3>\u0016@O|Pq\u0012\u0001";
        objectArray[124] = "+\u0017;l\u000b_9\u000bzjuK \u0010 o\u0014K=l/q\u0017X!\u0002!~MDF";
        objectArray[125] = "Z\u001a!4\u001f\n\u0000\u001ct$aU\r\u0019+(\rgY]qqY0[\u0007).\u0001\f\\Xq1a";
        objectArray[126] = "\"7'\u000e|/\u007f<\"\u0004\u001a<\u007f5(\u0010Mk!bp|'hd5\"Dc?g9";
        objectArray[127] = "\f[Lq\u0002S]\u001d\u000e8h\u020c6SUr\fBU\u001cQ3";
        objectArray[128] = "/-:~@Ttyc |Uuy;8|\u0000j.<~\u0005\u0005-m?@BE/r`9G\u0002lq^~\u0007\u0000s.'{@Cp\u0010`;B\\/ie|\u0001_\u0011";
        objectArray[129] = "\"\tN\u0011Zhm\r\u000fuHfn4\u0014\u000eRas\u000e\u0014\tB\u000bu\u001a\u0012IZ5`\u0001O\u000e3;qQ\u0011\u001cPtu\u0010u";
        objectArray[130] = "<\u0000\u001fdfa&\r\u001di\u000fC\u0007\"7BBJ\u0001k\u001ahkk4\u0006\u0000eif";
        objectArray[131] = "(OU\u000191)M\u000f\u0004PrP\u0011Z\u000b? 0\u0001\u0019\u0002o^0O\u0015\u0015.> \f\u001cEP";
        objectArray[132] = "Mv@\u000e&\u0015I \nB\u0017DY\u0000\u0017SrT\"-OOx[B=\fF(%K7\u000fTkD]=\b\u0002\u0017";
        objectArray[133] = "f\tpodf5\u00110;\u0004P\u0017 \u0010KBW\u001b{|p8q6\u0001/hx%";
        objectArray[134] = "H\u001b^QI.R^VF3^l,*b~Wje\u0018]\u000bcLZ\u0002\u0018\u0003t";
        objectArray[135] = "\f;MG\u0016\\\u00024\u0017[qS\u0019\u0001FB\nS\u001c4j^\u001b2\u000e7U\u0003HBY2D\u0001q[\u0018'EE\u0010M\u0012 \u00139";
        objectArray[136] = "\u001e-\u0014:Q<\u0018&\u0014'7 \u001d?-#S<\u0016CH(U \u001b\u007fOw\r?{";
        objectArray[137] = "W\r)T\u0012#\u0006Kk\u001dx\u01c4mVl\u0010\u0013'\u0012Z5\u0012\u0014";
        objectArray[138] = "PMa|\u0003:C^#uhiWMVm\u0001j[\\\u007fk2Ip1fg\u0007cQ\nt|Uc:N{'\n:CR{w\u0002\u0006ZKyk\u0017;^\tyth=XSxwT:\u0007\u000bg\u0017";
        objectArray[139] = "{D\u001a3\t\u001d*\u0002Xzc\u0454A\u001f_w\b\u0019>\u0013\u0006u\u000f";
        objectArray[140] = "H\u001a\u0007$Q~\u000b\u0001Y,2\u0012<5,\u0002mCH\u001a\u0007$Q~\u000b\u0001Y,";
        objectArray[141] = "m\riK6c.Cp\u001dOFSpD<\u0013\rm\riK6c.Cp\u001d";
        objectArray[142] = "'\u0010Cmw\"vV\u0001$\u001d\u056a\u001d\u0018Zny3~W^/";
        objectArray[143] = "\u0019\u0016\u0002~\u0006:Z\r\\veX`<1Re>K\u0012\f|X}PL\u0004";
        objectArray[144] = "@!\\\u00164E\u0017$M\u0014\rPA3FKab\u0011p\u001d\u001d\rYB5\u001c\u0015}\u000eG$\u001e,mOL3Y\u0011i\rL,&";
        objectArray[145] = "\u00018\u0004+t\u000f\u000f7^7\u0013\u0000\u0014\u0004\u000b5r\n\u000b7+3o\u0000\u0013+f9}\u001bUc\u0016nx\nWZ\u000f/m\u000b\u0013;\u0019%j]o";
        objectArray[146] = "`\u001cRjU./\u0018\u0013\u000eS ,%\u0000oZ'7\u0000,iP P\u0001\u00176N7o\u001bR>YM";
        objectArray[147] = "\u001fM\fG4k\u001eJXZ\u000fr\u001f)\u000eIde\u0012TSBao";
        objectArray[148] = "f|>!B_b*tms\u000er\tup\u001e\teGo/\u0002\u0000w'\u007fl\u000bP\t.uo\u0019\u0013h8\u007fhOo";
        Object[] objectArray2 = objectArray;
        objectArray[149] = "{'O!My*x^+!\u01e6DeU Hsxw\u000b.XC l\u0001jD/!tX(!";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Colors.i(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                Colors.k[n] = clazz = Class.forName(Colors.l[n]);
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
        Field field = Colors.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Colors.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = Colors.i(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = Colors.l[n];
            int n2 = string.indexOf(8);
            Class clazz = Colors.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Colors.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Colors.e(clazz3, string2, clazz2)) != null) {
                    Colors.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Colors.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Colors.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Colors.j(1033690497610746L, 0L);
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
        Method method = Colors.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Colors.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = Colors.i(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = Colors.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = Colors.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Colors.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Colors.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        Colors.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Colors.j(1033690497610746L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Colors.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Colors.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Colors.j(1033690497610746L, 0L);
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
            if (c == 'V' || c == '\u00b5' || c == 'a' || c == '\u00da') {
                field = Colors.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'V' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00b5' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'a' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Colors.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Y' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Colors.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Colors" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Colors.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Colors.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Colors.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T d(Object... args) {
        return null;
    }
    private static <T> T a(Object... args) {
        return null;
    }
    private static <T> T b(Object... args) {
        return null;
    }
    private static <T> T c(Object... args) {
        return null;
    }
    private static <T> T e(Object... args) {
        return null;
    }
    private static <T> T f(Object... args) {
        return null;
    }
    private static <T> T i(Object... args) {
        return null;
    }
    private static <T> T j(Object... args) {
        return null;
    }
    private static <T> T k(Object... args) {
        return null;
    }
    private static <T> T l(Object... args) {
        return null;
    }
}

