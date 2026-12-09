/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_259;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$197;
import org.rusherhack.client.impl.Rusherhack$200;
import org.rusherhack.client.impl.Rusherhack$278;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.field36;
import org.rusherhack.client.impl.invoke34;
import org.rusherhack.client.impl.invoke43;
import org.rusherhack.client.impl.field435;
import org.rusherhack.client.impl.field454;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoWeb
extends ToggleableModule {
    private final NumberSetting<Integer> decode10;
    private final EnumSetting<Rusherhack$278> decode3;
    private final BooleanSetting field318;
    private final BooleanSetting field607;
    private final BooleanSetting field557;
    private final BooleanSetting field290;
    private int invoke26;
    private final BooleanSetting field580;
    private class_3965 string81;
    private final EnumSetting<Rusherhack$197> Z;
    private final ColorSetting field613;
    private final NumberSetting<Float> field300;
    private class_2338 field95;
    private final BooleanSetting field436;
    private final BooleanSetting field356;
    private List<class_2338> field147;
    private final NumberSetting<Float> method56;
    private final BooleanSetting field185;
    private final EnumSetting<Rusherhack$200> invoke105;
    private final NumberSetting<Integer> field406;
    private final NumberSetting<Float> string68;
    private final Timer field67;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    @Override
    public String getMetadata() {
        long l = a ^ 0x752E5FA5F333L;
        return this.Z.getDisplayValue();
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void field219(class_3965 class_39652, int n) {
        int n2;
        AutoWeb module_6775C7;
        block32: {
            class_1268 class_12682;
            int[] nArray;
            block30: {
                class_1268 class_12683;
                long l;
                block31: {
                    block29: {
                        block27: {
                            class_1268 class_12684;
                            block26: {
                                block25: {
                                    boolean bl;
                                    block24: {
                                        block23: {
                                            l = a ^ 0xBAB171D2E6L;
                                            nArray = AutoTotem.field156();
                                            module_6775C7 = this;
                                            try {
                                                try {
                                                    bl = RusherHackAPI.getRotationManager().isLookingAt((class_3965)var1_2);
                                                    if (nArray != null) break block23;
                                                    if (!bl) return;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw AutoWeb.a(class_1512);
                                                }
                                                AutoWeb module_6775C72 = module_6775C7;
                                                bl = module_6775C72.field67.ticksPassed((Integer)module_6775C72.field406.getValue());
                                            }
                                            catch (class_151 class_1513) {
                                                throw AutoWeb.a(class_1513);
                                            }
                                        }
                                        try {
                                            if (nArray != null) break block24;
                                            if (!bl) {
                                                return;
                                            }
                                        }
                                        catch (class_151 class_1514) {
                                            throw AutoWeb.a(class_1514);
                                        }
                                        bl = var2_3;
                                    }
                                    try {
                                        if (bl >= 45) break block25;
                                        class_12684 = class_1268.field_5808;
                                        break block26;
                                    }
                                    catch (class_151 class_1515) {
                                        throw AutoWeb.a(class_1515);
                                    }
                                }
                                class_12684 = class_1268.field_5810;
                            }
                            class_12683 = class_12684;
                            try {
                                AutoWeb module_6775C73;
                                block28: {
                                    try {
                                        try {
                                            try {
                                                module_6775C73 = module_6775C7;
                                                if (nArray != null) break block27;
                                                if (module_6775C73.invoke26 == -1) break block28;
                                            }
                                            catch (class_151 class_1516) {
                                                throw AutoWeb.a(class_1516);
                                            }
                                            module_6775C73 = module_6775C7;
                                            if (nArray != null) break block27;
                                        }
                                        catch (class_151 class_1517) {
                                            throw AutoWeb.a(class_1517);
                                        }
                                        if (!((Boolean)module_6775C73.field580.getValue()).booleanValue()) break block29;
                                    }
                                    catch (class_151 class_1518) {
                                        throw AutoWeb.a(class_1518);
                                    }
                                }
                                module_6775C73 = module_6775C7;
                            }
                            catch (class_151 class_1519) {
                                throw AutoWeb.a(class_1519);
                            }
                        }
                        module_6775C73.invoke26 = InventoryUtils.getSelectedHotbarSlot();
                    }
                    try {
                        try {
                            class_12682 = class_12683;
                            if (nArray != null) break block30;
                            if (class_12682 != class_1268.field_5808) break block31;
                        }
                        catch (class_151 class_15110) {
                            throw AutoWeb.a(class_15110);
                        }
                        InventoryUtils.setHotbarSlot((int)(var2_3 - 36));
                    }
                    catch (class_151 class_15111) {
                        throw AutoWeb.a(class_15111);
                    }
                }
                AutoWeb.e("K", (Object)var1_2, (Object)((Object)class_12683), (boolean)((5 >> 2)) != 0, (long)119926600832702340L, (long)l);
                module_6775C7.field67.reset();
                class_12682 = module_6775C7.field580.getValue();
            }
            try {
                n2 = (((Boolean)((Object)class_12682)).booleanValue()) ? 1 : 0;
                if (nArray != null) break block32;
                if (n2 == 0) return;
            }
            catch (class_151 class_15112) {
                throw AutoWeb.a(class_15112);
            }
            n2 = -1;
        }
        InventoryUtils.setHotbarSlot(module_6775C7.invoke26);
        module_6775C7.invoke26 = n2;
    }

// [decompilation] body replaced: obfuscated control flow
    @Nullable
    private class_1657 invoke13() {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    private List<class_2338> string106() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 18[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void string10(EventUpdate var1_2) {

    }
    @Subscribe
    private void field376(EventRender3D object) {
        Object object2;
        int[] nArray;
        long l;
        block10: {
            l = a ^ 0x679A5FE94690L;
            nArray = invoke34.field156();
            AutoWeb module_6775C7 = iterator;
            Iterator iterator = object;
            object = module_6775C7;
            try {
                try {
                    object2 = object;
                    if (nArray != null) break block10;
                    if (!((Boolean)((Setting)((Object)AutoWeb.e("\u00dd", (Object)object2, (long)-7646760403566390374L, (long)l))).getValue()).booleanValue()) return;
                }
                catch (class_151 class_1512) {
                    throw (Throwable)AutoWeb.e("K", (Object)class_1512, (long)-7644323864514579785L, (long)l);
                }
                object2 = object;
            }
            catch (class_151 class_1513) {
                throw (Throwable)AutoWeb.e("K", (Object)class_1513, (long)-7644323864514579785L, (long)l);
            }
        }
        try {
            if (AutoWeb.e("\u00dd", (Object)object2, (long)-7643524091606904187L, (long)l) == null) {
                return;
            }
        }
        catch (class_151 class_1514) {
            throw (Throwable)AutoWeb.e("K", (Object)class_1514, (long)-7644323864514579785L, (long)l);
        }
        IRenderer3D iRenderer3D = ((EventRender3D)((Object)iterator)).getRenderer();
        iRenderer3D.begin(((EventRender3D)((Object)iterator)).getMatrixStack());
        Iterator iterator = iterator = AutoWeb.e("\u00dd", (Object)object, (long)-7644850300379632028L, (long)l).iterator();
        while (true) {
            if (!iterator.hasNext()) break;
            class_2338 class_23382 = (class_2338)iterator.next();
            try {
                if (nArray != null) return;
                iterator = iterator;
                class_2338 class_23383 = class_23382;
                iRenderer3D.drawBox(class_23383, class_23383.equals(AutoWeb.e("\u00dd", (Object)object, (long)-7643524091606904187L, (long)l)), 5 >> 2, (int)((class_2338)((ColorSetting)((Object)AutoWeb.e("\u00dd", (Object)object, (long)-7649115215249811807L, (long)l))).getValueRGB()));
            }
            catch (class_151 class_1515) {
                throw (Throwable)AutoWeb.e("K", (Object)class_1515, (long)-7644323864514579785L, (long)l);
            }
        }
        iRenderer3D.end();
    }

    public AutoWeb() {
        super("AutoWeb", "Automatically places web", ModuleCategory.COMBAT);
        long l = a ^ 0x3A307421EA90L;
        long unused0 = 0x69BED7774DFD9477L ^ l;
        long unused1 = 0x31CB143FC5E09826L ^ l;
        AutoWeb module_6775C7 = this;
        long unused2 = 0x889B46BB1A4B555L ^ l;
        this.Z = new EnumSetting<field36>(CommandProcessingSink.$("Mode"), field36.ACTIVE);
        AutoWeb module_6775C72 = this;
        long unused3 = 0x742730369C768F55L ^ l;
        module_6775C7.invoke105 = new EnumSetting<field435>(PlayerInput.$("Target"), field435.HOLES);
        AutoWeb module_6775C73 = this;
        long unused4 = 0x6EFA68F621C271A0L ^ l;
        this.field300 = new NumberSetting<Float>(CommandProcessingSink.$("WebDistance"), Float.valueOf(2.5f), Float.valueOf(1.0f), Float.valueOf(6.0f)).setVisibility(() -> {
            l = a ^ 0x44103B61A32BL;            try {
                if (this.invoke105.getValue() == Rusherhack$200.HOLES) {
                    return (5 >> 2) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw AutoWeb.a(class_1512);
            }
            return false;
        });
        AutoWeb module_6775C74 = this;
        long unused5 = 0x538CD2D76BE5A2F3L ^ l;
        this.field290 = new BooleanSetting(PlayerInput.$("IgnoreOwnHole"), 3 >> 1).setVisibility(() -> {
            l = a ^ 0x32855E638F06L;            try {
                if (this.invoke105.getValue() == Rusherhack$200.HOLES) {
                    return (3 & 5) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw AutoWeb.a(class_1512);
            }
            return false;
        });
        AutoWeb module_6775C75 = this;
        long unused6 = 0x4DC69BEBA23B3D2FL ^ l;
        this.decode10 = new NumberSetting<Integer>(CommandProcessingSink.$("Height"), 3 >> 1, 3 & 5, 3).setVisibility(() -> {
            l = a ^ 0x46AE43E7893CL;            try {
                if (this.invoke105.getValue() != Rusherhack$200.HOLES) {
                    return (2 ^ 3) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw AutoWeb.a(class_1512);
            }
            return false;
        });
        AutoWeb module_6775C76 = this;
        AutoWeb module_6775C77 = this;
        long unused7 = 0x48FF84CB164856C7L ^ l;
        module_6775C77.method56 = new NumberSetting<Float>(PlayerInput.$("Range"), Float.valueOf(4.5f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        AutoWeb module_6775C78 = this;
        long unused8 = 0xBCBA31BC6C486E6L ^ l;
        module_6775C76.field406 = new NumberSetting<Integer>(CommandProcessingSink.$("Delay"), 3 ^ 3, 2 & 5, (int)20);
        AutoWeb module_6775C79 = this;
        long unused9 = 0x6B42632CFCB9AB69L ^ l;
        module_6775C78.field436 = new BooleanSetting(PlayerInput.$("StrictDir"), 5 >> 2);
        AutoWeb module_6775C710 = this;
        long unused10 = 0x73D409FC1E9138CEL ^ l;
        module_6775C76.field607 = new BooleanSetting(CommandProcessingSink.$("Raytrace"), 5 >> 3);
        AutoWeb module_6775C711 = this;
        long unused11 = 0x13C655C60A411BB5L ^ l;
        module_6775C76.field557 = new BooleanSetting(PlayerInput.$("Rotate"), (4 ^ 5) != 0);
        AutoWeb module_6775C712 = this;
        long unused12 = 0x1E6D5653D3900B46L ^ l;
        module_6775C76.string68 = new NumberSetting<Float>("Speed", Float.valueOf(180.0f), Float.valueOf(20.0f), Float.valueOf(180.0f)).incremental(1.0);
        AutoWeb module_6775C713 = this;
        long unused13 = 0x15CEE852D33EB739L ^ l;
        long unused14 = 0x38572C3F6A1D4204L ^ l;
        module_6775C76.decode3 = new EnumSetting<field454>(PlayerInput.$("Timing"), CommandProcessingSink.$("Rotation timing method used for placements"), field454.VANILLA);
        AutoWeb module_6775C714 = this;
        long unused15 = 0x61EE5C20848100BEL ^ l;
        long unused16 = 0x3486DD8FF6D0978BL ^ l;
        module_6775C76.field318 = new BooleanSetting(PlayerInput.$("Swap"), CommandProcessingSink.$("Automatically swaps to obsidian"), 3 >> 1);
        AutoWeb module_6775C715 = this;
        long unused17 = 0x61CEAE91350C3AA1L ^ l;
        long unused18 = 0x1C6FCA0641CB10D2L ^ l;
        module_6775C76.field580 = new BooleanSetting(PlayerInput.$("Silent"), CommandProcessingSink.$("Swap server side only"), (3 & 5) != 0);
        AutoWeb module_6775C716 = this;
        long unused19 = 0xB627BB5FCD3A2A3L ^ l;
        long unused20 = 0x4786A8768EDE9C97L ^ l;
        module_6775C76.field185 = new BooleanSetting(PlayerInput.$("Return"), CommandProcessingSink.$("Returns to the previous item you were holding"), 5 >> 2).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    l = a ^ 0x1925FDC45E01L;                    int[] nArray = AutoTotem.field156();
                    try {
                        try {
                            bl = (Boolean)this.field580.getValue();
                            if (nArray != null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw AutoWeb.a(class_1512);
                        }
                        return (3 & 5) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw AutoWeb.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        AutoWeb module_6775C717 = this;
        AutoWeb module_6775C718 = this;
        long unused21 = 0x1A2C1D4045415745L ^ l;
        module_6775C718.field356 = new BooleanSetting("AutoWeb", 3 >> 1);
        AutoWeb module_6775C719 = this;
        long unused22 = 0x7A17B44199CFFE8BL ^ l;
        module_6775C718.field613 = new ColorSetting("Color", ColorUtils.transparency(Color.CYAN, (int)((Color)((Object)50)))).setThemeSync((5 >> 2) != 0);
        AutoWeb module_6775C720 = this;
        module_6775C719.field67 = new Timer();
        AutoWeb module_6775C721 = this;
        AutoWeb.e("F", (Object)module_6775C717, new ArrayList(), (long)4172678022666502756L, (long)l);
        module_6775C717.setFocused((int)-1);
        Setting[] settingArray = new Setting[2];
        settingArray[3 & 4] = AutoWeb.e("\u00dd", (Object)this, (long)4174763779977218237L, (long)l);
        settingArray[3 >> 1] = AutoWeb.e("\u00dd", (Object)this, (long)4168345194840638938L, (long)l);
        AutoWeb.e("\u00dd", (Object)module_6775C717, (long)4173873780628690269L, (long)l).addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 ^ 3] = AutoWeb.e("\u00dd", (Object)this, (long)4167749307583005258L, (long)l);
        settingArray2[3 >> 1] = AutoWeb.e("\u00dd", (Object)this, (long)4171064345593473499L, (long)l);
        AutoWeb.e("\u00dd", (Object)this, (long)4174415974231961026L, (long)l).addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[5 >> 2];
        settingArray3[5 >> 3] = AutoWeb.e("\u00dd", (Object)this, (long)4168292111050308257L, (long)l);
        AutoWeb.e("\u00dd", (Object)this, (long)4170722788970053530L, (long)l).addSubSettings(settingArray3);
        Setting[] settingArray4 = new Setting[12];
        settingArray4[5 >> 3] = AutoWeb.e("\u00dd", (Object)this, (long)4172744088374273777L, (long)l);
        settingArray4[4 ^ 5] = AutoWeb.e("\u00dd", (Object)this, (long)4173385753511379728L, (long)l);
        settingArray4[2] = AutoWeb.e("\u00dd", (Object)this, (long)4173307477157036001L, (long)l);
        settingArray4[3] = AutoWeb.e("\u00dd", (Object)this, (long)4171240535538482275L, (long)l);
        settingArray4[4] = AutoWeb.e("\u00dd", (Object)this, (long)4174082101100335594L, (long)l);
        settingArray4[5] = AutoWeb.e("\u00dd", (Object)this, (long)4174835132113370336L, (long)l);
        settingArray4[6] = AutoWeb.e("\u00dd", (Object)this, (long)4169579256788059842L, (long)l);
        settingArray4[7] = AutoWeb.e("\u00dd", (Object)this, (long)4167054552458728667L, (long)l);
        settingArray4[8] = AutoWeb.e("\u00dd", (Object)this, (long)4167233973303397026L, (long)l);
        settingArray4[9] = AutoWeb.e("\u00dd", (Object)this, (long)4174415974231961026L, (long)l);
        settingArray4[10] = AutoWeb.e("\u00dd", (Object)this, (long)4173873780628690269L, (long)l);
        settingArray4[11] = AutoWeb.e("\u00dd", (Object)this, (long)4170722788970053530L, (long)l);
        this.registerSettings(settingArray4);
    }

    @Subscribe(stage=Stage.POST)
    private void field616(EventPlayerUpdate object) {
        block22: {
            Object object2;
            CallSite callSite;
            long l;
            block25: {
                block26: {
                    block24: {
                        Object object3;
                        CallSite callSite2;
                        block27: {
                            Object object4;
                            int[] nArray;
                            block23: {
                                Object object5;
                                block21: {
                                    Object object6;
                                    l = a ^ 0xC82079A945BL;
                                    nArray = invoke34.field156();
                                    AutoWeb module_6775C7 = object6;
                                    object6 = object;
                                    object = module_6775C7;
                                    try {
                                        try {
                                            object5 = object;
                                            if (nArray != null) break block21;
                                            if (((Setting)((Object)AutoWeb.e("\u00dd", (Object)object5, (long)5127821370526144272L, (long)l))).getValue() != field454.SEQUENTIAL) break block22;
                                        }
                                        catch (class_151 class_1512) {
                                            throw (Throwable)AutoWeb.e("K", (Object)class_1512, (long)5125814262750699644L, (long)l);
                                        }
                                        object5 = object;
                                    }
                                    catch (class_151 class_1513) {
                                        throw (Throwable)AutoWeb.e("K", (Object)class_1513, (long)5125814262750699644L, (long)l);
                                    }
                                }
                                if (AutoWeb.e("\u00dd", (Object)object5, (long)5126811103951634996L, (long)l) == null) break block22;
                                boolean bl = (3 >> 1) != 0;
                                object4 = callSite = AutoWeb.e("K", (Object)AutoWeb.e("z", (long)5123341179285616245L, (long)l), (boolean)bl, (boolean)bl, (long)5125518006703395780L, (long)l);
                                try {
                                    try {
                                        try {
                                            if (nArray != null) break block23;
                                            if (object4 < 36) break block24;
                                        }
                                        catch (class_151 class_1514) {
                                            throw (Throwable)AutoWeb.e("K", (Object)class_1514, (long)5125814262750699644L, (long)l);
                                        }
                                        object2 = object;
                                        if (nArray == null) {
                                        }
                                        break block25;
                                    }
                                    catch (class_151 class_1515) {
                                        throw (Throwable)AutoWeb.e("K", (Object)class_1515, (long)5125814262750699644L, (long)l);
                                    }
                                    object4 = (Boolean)((Setting)((Object)AutoWeb.e("\u00dd", (Object)object2, (long)5127245528929397654L, (long)l))).getValue();
                                }
                                catch (class_151 class_1516) {
                                    throw (Throwable)AutoWeb.e("K", (Object)class_1516, (long)5125814262750699644L, (long)l);
                                }
                            }
                            try {
                                try {
                                    try {
                                        if (object4 == null) break block26;
                                        callSite2 = callSite;
                                        object3 = InventoryUtils.getSelectedHotbarSlot() + 36;
                                        if (nArray != null) break block27;
                                    }
                                    catch (class_151 class_1517) {
                                        throw (Throwable)AutoWeb.e("K", (Object)class_1517, (long)5125814262750699644L, (long)l);
                                    }
                                    if (callSite2 == object3) break block26;
                                }
                                catch (class_151 class_1518) {
                                    throw (Throwable)AutoWeb.e("K", (Object)class_1518, (long)5125814262750699644L, (long)l);
                                }
                                callSite2 = callSite;
                                object3 = 45;
                            }
                            catch (class_151 class_1519) {
                                throw (Throwable)AutoWeb.e("K", (Object)class_1519, (long)5125814262750699644L, (long)l);
                            }
                        }
                        if (callSite2 == object3) break block26;
                    }
                    return;
                }
                object2 = object;
            }
            AutoWeb.e("\u00d2", (Object)object2, (Object)AutoWeb.e("\u00dd", (Object)object2, (long)5126811103951634996L, (long)l), (int)callSite, (long)5124824852540874796L, (long)l);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void onDisable() {
        block13: {
            int n;
            block15: {
                int[] nArray;
                block14: {
                    class_746 class_7462;
                    block12: {
                        long l = a ^ 0x52924A6F1501L;
                        nArray = AutoTotem.field156();
                        try {
                            try {
                                class_7462 = Globals.mc.field_1724;
                                if (nArray != null) break block12;
                                if (class_7462 == null) break block13;
                            }
                            catch (class_151 class_1512) {
                                throw AutoWeb.a(class_1512);
                            }
                            class_7462 = this.field185.getValue();
                        }
                        catch (class_151 class_1513) {
                            throw AutoWeb.a(class_1513);
                        }
                    }
                    try {
                        try {
                            n = (((Boolean)((Object)class_7462)).booleanValue()) ? 1 : 0;
                            if (nArray != null) break block14;
                            if (n == 0) break block13;
                        }
                        catch (class_151 class_1514) {
                            throw AutoWeb.a(class_1514);
                        }
                        n = this.invoke26;
                    }
                    catch (class_151 class_1515) {
                        throw AutoWeb.a(class_1515);
                    }
                }
                try {
                    try {
                        if (nArray != null) break block15;
                        if (n == -1) break block13;
                    }
                    catch (class_151 class_1516) {
                        throw AutoWeb.a(class_1516);
                    }
                    n = this.invoke26;
                }
                catch (class_151 class_1517) {
                    throw AutoWeb.a(class_1517);
                }
            }
            InventoryUtils.setHotbarSlot(n);
        }
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x7D3EB44C1020L;
        AutoWeb module_6775C7 = this;
        this.field147.clear();
        module_6775C7.field95 = null;
        module_6775C7.invoke26 = -1;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6E8A;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoWeb", exception);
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
            AutoWeb.c[n2] = AutoWeb.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoWeb.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoWeb" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5B0;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoWeb", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoWeb.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoWeb.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoWeb" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 25;
            case 1 -> 47;
            case 2 -> 53;
            case 3 -> 8;
            case 4 -> 48;
            case 5 -> 54;
            case 6 -> 59;
            case 7 -> 4;
            case 8 -> 20;
            case 9 -> 61;
            case 10 -> 6;
            case 11 -> 17;
            case 12 -> 13;
            case 13 -> 2;
            case 14 -> 33;
            case 15 -> 43;
            case 16 -> 34;
            case 17 -> 24;
            case 18 -> 44;
            case 19 -> 16;
            case 20 -> 62;
            case 21 -> 58;
            case 22 -> 52;
            case 23 -> 3;
            case 24 -> 60;
            case 25 -> 0;
            case 26 -> 38;
            case 27 -> 37;
            case 28 -> 21;
            case 29 -> 51;
            case 30 -> 27;
            case 31 -> 45;
            case 32 -> 56;
            case 33 -> 42;
            case 34 -> 39;
            case 35 -> 26;
            case 36 -> 15;
            case 37 -> 36;
            case 38 -> 50;
            case 39 -> 46;
            case 40 -> 12;
            case 41 -> 5;
            case 42 -> 9;
            case 43 -> 32;
            case 44 -> 30;
            case 45 -> 11;
            case 46 -> 1;
            case 47 -> 40;
            case 48 -> 28;
            case 49 -> 63;
            case 50 -> 49;
            case 51 -> 18;
            case 52 -> 31;
            case 53 -> 7;
            case 54 -> 29;
            case 55 -> 41;
            case 56 -> 23;
            case 57 -> 55;
            case 58 -> 14;
            case 59 -> 10;
            case 60 -> 35;
            case 61 -> 22;
            case 62 -> 19;
            default -> 57;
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
        AutoWeb.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "t}7U\bohg5\t\u0012{xd~\u0018\u0016s~a$U\u0013wkc~\u04e7";
        objectArray[1] = ",$Rs]\u001f,$E/Q\u00106oE1Q\u00051\u001e\u0014n\u0003N";
        objectArray[2] = Integer.TYPE;
        AutoWeb.k[2] = "java/lang/Integer";
        objectArray[3] = "\\\u0010'bvXB\u0018=-\u0014DE\u0005";
        objectArray[4] = Void.TYPE;
        AutoWeb.k[4] = "java/lang/Void";
        objectArray[5] = "\u0000AP#\bQ\u001c[R\u007f\u0012E\fX\u0019n\u0016M\n]C#\u0013I\u001f_\u0019\u041e";
        objectArray[6] = "WtCp\u0001gKnA,\u001bs[m\n=\u001c`](W;\u0007fQhCp wLrM0\u0014";
        objectArray[7] = "\u001fYm:yo\u0014V|u\u0018a\u001f]x/";
        objectArray[8] = "a\n\u0010\u0015\u0000B}\u0010\u0012I\u001aVm\u0013YX\u001dEkV\u0004^\u0006Cg\u0016\u0010\u00157Y{\u0015$^\u0006Cg\u0016\u0010";
        objectArray[9] = "\u0006((g\u0000P\u0006(?;\f_\u001cc?%\fJ\u001b\u0012m|\\";
        objectArray[10] = "6`x:kU*zzfqA:y1wvR<<lqmT0|x:[O6~zuws<fk}wG";
        objectArray[11] = "\u0010\u0014\u001bdE0\r\u0001CF\u0004=\u0015\u0007";
        objectArray[12] = "`P/\u007f4+Ii3e6wS}#f}fTn%# `Oh)c4+hy4y:k\\'";
        objectArray[13] = "k*I0\u000eX`%X\u007fiZu.X4R";
        objectArray[14] = "3.\u001aN((/4\u0018\u00122<?7S\u00036492\tN;-5r\u001b\u0005;)).\u0018N728)\u0011\u0005t\u001038\b\f?\u001e=(\u0018\u00075/%";
        objectArray[15] = "kT#zttwN!&n`gMj7jhaH0zgqm\b1 omw\b+6ldgR7zVme_!&OotS0";
        objectArray[16] = "{j\u0019KW\u0001pe\b\u0004*\u0019cb\u0001M";
        objectArray[17] = "R}X\u0017\f2NgZK\u0016&^d\u0011Z\u0012.XaK\u0017\u0017*Mc\u0011\u00e3";
        objectArray[18] = "L2Z\u00176+P(XK,?@+\u0013Z(7F.I\u0017%.JnN\\0*J.Z\u0017\u00071O/Oj!*W)S^";
        objectArray[19] = Boolean.TYPE;
        AutoWeb.k[19] = "java/lang/Boolean";
        objectArray[20] = "c\u0000\frqq\u007f\u001a\u000e.keo\u0019E?lvi\\\u00189wpe\u001c\frMqa\u0010\u000e.Pax\u0006\u00022d";
        objectArray[21] = "Tp075\u0004Jx*x}\u0004Pr2?t\u001f\u0010S)9w\u0014_\u007f\u0015#k\u0001Rx#$";
        objectArray[22] = "\u0007Vw\\\r\u0017\u001bLu\u0000\u0017\u0003\u000bO>\u0011\u0013\u000b\rJd\\\u001e\u0012\u0001\nv\u0017\u001e\u0016\u001dVu\\\u0012\r\fQ|\u0017Q/\u0007@e\u001e\u001a";
        objectArray[23] = "\u000b&\u0012<]\u000b\"\u001f\u000e&_W8\u000b\u001e%\u0014F?\u0018\u0018`I@$\u001e\u0014 ]\u000b\u0003\u000f\t:SK7Q";
        objectArray[24] = "Wu\r\bBUKo\u000fTXA[lDE\\I]i\u001e\bYMHkD\u041f";
        objectArray[25] = ";\u0014hd&]'\u000ej8<I7\r!);Z1Hl%9E5\bkd$Z;\u0005j9'A:\u0001!\t;E9\u0007a.\u0004Z;\u0005j9'A:\u0001\\#:C";
        objectArray[26] = "AG1%\u0002\u0016JH jj\u0016DG3";
        objectArray[27] = Float.TYPE;
        AutoWeb.k[27] = "java/lang/Float";
        objectArray[28] = "'\u0001VH'T,\u000eG\u0007KW\"\fEHg";
        objectArray[29] = Double.TYPE;
        AutoWeb.k[29] = "java/lang/Double";
        objectArray[30] = "Od\u0007mi\tS~\u00051s\u001dC}N t\u000eE8\u00157r\u0010S8#,w\u0013RC\u0014*w\u000f";
        objectArray[31] = "7\u0002\u000e~\fJ7\u0002\u0019\"\u0000E-I\u0019<\u0000P*8IaQ";
        objectArray[32] = ",'\f9o2,'\u001bec=6l\u001b{c(1\u001dO#4";
        objectArray[33] = "\u0004!;dgo\u0018;98}{\b8r)ys\u000e=(dtj\u0002})>|v\u0018}\u0015$c\u007f\u0005'38lO\u001f:09";
        objectArray[34] = ";l04\u001b\"'v2h\u000167uyy\u0005>1p#4\u0000:$ry\u01b7";
        objectArray[35] = "y\u001e";
        objectArray[36] = "Ul\u0001P\u0001pIv\u0003\f\u001bdYuH\u001d\u001fl_p\u0012P\u0012uS0!\u0012\u001cg[r\u0015";
        objectArray[37] = "&\u007ff?`\u0000:edcz\u0014*f/r~\u001c,cu?s\u0005 #Sda\u001d,\u007fIpq\u001e\b]H";
        objectArray[38] = "Z#V\u0001)tF9T]3`V:\u001fL7hP?E\u0001:q\\\u007fBV(uP<\u001ff\tdY0EF4ox0_N<dG";
        objectArray[39] = "i\u0017\u0000\u000bX?i\u0017\u0017WT0s\\\u0017IT%t-E\u0013\u0000a";
        objectArray[40] = "\u001f6\u0013\u0000\rN\u0001>\tOjO\u0010%\u0004\u0015LI";
        objectArray[41] = "VY7pW\u0010VY ,[\u001fL\u0012 2[\nKcqk\fH";
        objectArray[42] = "0iEK8y,sG\u0017\"m<p\f\u0006&e:uVK+|65W\u0011#`,5u\n8`;NV\f&\u007f";
        objectArray[43] = "Wi\u000b{,\u001cWi\u001c' \u0013M\"\u001c9 \u0006JSNgxB";
        objectArray[44] = "tiAqTvhsC-Nbxp\b<Jj~uRqOnkw\b\u026d";
        objectArray[45] = "]@6M2\u0001]@!\u0011>\u000eG\u000b!\u000f>\u001b@zsTfZ";
        objectArray[46] = "[F)\u0010W\u001b[F>L[\u0014A\r>R[\u0001F|l\u0006\n@";
        objectArray[47] = "3\u0007+?\u0019\u00053\u0007<c\u0015\n)L<}\u0015\u001f.=m$M";
        objectArray[48] = ".\u0006J!\u001b{.\u0006]}\u0017t4M]c\u0017a3<\f9C";
        objectArray[49] = "IW\u001c\u0006GBUM\u001eZ]VENUKY^CK\u000f\u0006TGO\u000b\bQFCCHUagXRD\u000fAZYkD\u0015IRRT";
        objectArray[50] = "Z&-|\u0001)F</ \u001b=V?d1\u001f5P:>|\u001a1E8d\u024a";
        objectArray[51] = "!\\T;PL=FVgJX-E\u001dvNP+@G;\u00e8";
        objectArray[52] = "7&\u001a5Z\u00137&\riV\u001c-m\rwV\t*\u001c]\"\u0001O";
        objectArray[53] = "\u0003\\x]B[\u001fFz\u0001XO\u000fE1\u0010_\\\t\u0000q\u001cDG\nG|\u0012DG\u0003@1=_Z\u0005Hv\u0010QZ\u0005Aq'I^\t";
        objectArray[54] = "BuS|2\u001f^oQ (\u000bNl\u001a1,\u0003Hi@|!\u001aD)R7!\u001eXuQ|-\u0005IrX7n>B`S>%\u000bOkQ\u001f/\u000eXkQ";
        objectArray[55] = "Hvioz(Tlk3`<Do \"d4BjzoJ";
        objectArray[56] = "L\u001eF:\u000e[L\u001eQf\u0002TVUQx\u0002AQ$\u0000'[\u0000";
        objectArray[57] = "W\u007f\rm\u0017cW\u007f\u001a1\u001blM4\u001a/\u001byJEKwI";
        objectArray[58] = "L\u0007!\u0017k\u0007P\u001d#Kq\u0013@\u001ehZu\u001bF\u001b2\u0017p\u001fS\u0019hx";
        objectArray[59] = "|x\u0016\"]mbp\fm0w{i\u00011\u0012lyk";
        objectArray[60] = "nW7A\u0013\u0018p_-\u000e[\u0018jU5IR\u0003*b.dR\u0018fZ$fH\u0003gB(OS";
        objectArray[61] = "\u0006w\u0016!C~\u001am\u0014}Yj\nn_l^y\f+\u0004{Xg\u001a+%f\\n\u001b";
        objectArray[62] = "*^B0/\\*^Ul#S0\u0015Ur#F7d\u0007,t\r";
        objectArray[63] = "z\u001850,\u0014f\u00027l6\u0000v\u0001|}2\bp\u0004&0?\u0011|D {0\u0005p\u0018|W\f\u0004{\u000e7l;\u0013&.";
        objectArray[64] = "^\u0018dkac^\u0018s7mlDSs)myC\"$p4=";
        objectArray[65] = "Vz0RH;J`2\u000eR/Zcy\u001fV'\\f#R[>P&2\n_ M{y\u000e_ ]m%R\u007f8\\f#._ ]m%O~";
        objectArray[66] = "\u0001}|6;bV=++/\u0004dG#m*i\u0005>v+,8\u0001G{*9;]:tk7?8";
        objectArray[67] = "8R{0#u;\\hfOdhTK|%ViDl`)b\u007f8\u007fl 3zVv<w\u007f\u0004\u0002a<5koFo:#\r";
        objectArray[68] = "[.=\u000b\u0003l\u001avg\u000eneLn9\u0017\u0002W\u001e)`@_\u0000\u0018.g\u001eSzX|(\n\u0004\u0000";
        objectArray[69] = "> P,7\u0010u+\u000fcT?H\u0015\"Z\bt> P,7\u0010u+\u000fc";
        objectArray[70] = "B\u0015\u001fX^yP\u000bEY:\u03f5?\u001dKM^c\\\u0010KCS\u0002";
        objectArray[71] = "}\u0013mun3=A\"a9I!B/{4%\u0013\u0016k!iI}\u0013mun3=A\"a9I'U1rip\u007f@(\u007fS";
        objectArray[72] = "l\u001e.;\u0002S5P'y9G\u0005\nseIPw\u0002tv\u0005ko] {\u0002\u0019gZ379";
        objectArray[73] = "WN@4\u001c\u0006\u0005\fGq\u0017a\u0005\u0014Kv\u0004\u001b\u000f\u0015AB\n\u001c\u0004\u0017C\u000eT\\\u0014\u0013Qo\u000e\u0007\tBV\u000eT\\\u0000I_i\u0006\u001e\u0007\fT\u000e";
        objectArray[74] = "y\u0006\u00054CNnJZc<~X&{\u0000q7y\u0006\u00054CNnJZc";
        objectArray[75] = "\t|ewN\f\u0012b$\u001c\u0418pSr$eL\u0016\t}q$ ";
        objectArray[76] = "|$b\u0006\t\u0003|u%\u0002c\u0019wd\\\f\u001f\bsbG\u000f\u0004\u001e\u001a!x\b\u0004Se$v\u001b\nb i!\u0011\u0005\tdg'\u0007c";
        objectArray[77] = "T7\u001b_ibY7S\u000f\u001bbR6|\\\u007fpR\u0010m\u007f\u001b4[)E\u0004d1U:K5";
        objectArray[78] = "%'hX&->9)3\u018fQ{2+X4hy<,B";
        objectArray[79] = "\u0005\u0016\u0005\u0015\u0001?\u001e\bD~\u0536C\u000e\fF\u0014\u001d,\u0003\f\u000eD";
        objectArray[80] = "-\u0013<Tg(\u007f\u0011bF\u0001\u001e[.\u0013=:<w\u0003;Ph>)\u0011";
        objectArray[81] = "$6bk V%3/~RT64=e>fbpb9RA#1\">lU)1e\u0002";
        objectArray[82] = "|A! =\u001fpG4y\fKyY<peG@W<`a!r\u000f'ymB\u007f\u000f)t\f";
        objectArray[83] = "x/\u001b\u0012dPi/\u0004\u000b\u0014hZ\u0006+8RoV\u00162u{Cz8\u0006\u0016jCe!";
        objectArray[84] = "\u0002O,MK|TM5Sr\u0198dT9L\u0018<\\A'GJ\u0002";
        objectArray[85] = " \u0016=O^\\dP-B9VtW!\u0015Ud \u0013yB\u00073 O\"\u0015\bL%A1\u001b9\n$W|\u0015VNbGqr";
        objectArray[86] = "S\t9\u0010_\u001b\u0012Qc\u00152\u0012DI=\f^ \u0013\t`R\u000fw\u0010\b!VU\u0018TN1[2";
        objectArray[87] = ",Bf*}i|\u0014dl{PX!P\u0015CP,Bf*}i|\u0014dl{";
        objectArray[88] = "f\u000fU<5*}\u0011\u0014W\u03b5VkU]/01m\n\u00158";
        objectArray[89] = "u(3\"\u001e\u0017q*3l\u000ep0w:p\u001b(%m*~\fpur2tQ\u000fp|!z`\u001c}i5r\u0003\u0011}g8\u0013";
        objectArray[90] = "\u00100\u000eet0PbAq#JLaLk.&~6\f:tq)5\nu$wP`Lsus)5\f5'wSu^z3 )";
        objectArray[91] = "q?\u0004\u0003w\u0015'o\u0003\u0015jq'cE!b\r2oI?w\u0018#m9];\f#7_\bd@3t9";
        objectArray[92] = "'Efk)~+Cs2\u0018>,^b;_.EV.)|!&[.'q@'Efk)~+Cs2\u0018";
        objectArray[93] = "^\u001e\u0007\tn\u0013B\u0017\nK\u001c\u016f,U\u0003AeHCPX@x\u0014,U\u0004\u0011mH\u001d\u000f^B Y,\u0000\n\u0004xHO\r\n\nu)@]D\u001f}JM]J\u0012\u001c";
        objectArray[94] = "ng\r5Ia4=^xXP99\n D\u0007jh_t(ih2\u0016%\u001932a[4";
        objectArray[95] = "iGGT\u0004$o\u0018\u000fCo\"b\u0011OA\n.b\u0006\\Ho ~\u0018\\\u0016Vxk\u0001Q,\u0002~v\u0002^K\u0004!>\u00155";
        objectArray[96] = "K\u000bbY\u0007C\u0016\\fW\u0004s\u000eUqR\u0002\u001er\bo\u0000\u001c\u0015\u0019La\u0006\ns";
        objectArray[97] = "VIlSDj\u0000KuM}\u02920Y6L\u0019uST6B\u0014\u0014";
        objectArray[98] = "\nA>#\u0010l\f\u001ev4{p\n\u0000\u0012:\u0000j\r\u001d(:\u0007zg\u0012|:\u0017bW\u001bv \u0016\u000b\nA>#\u0010l\f\u001ev4{";
        objectArray[99] = "Xm>w\u0016G_sfjdV\bh\u0010u\u001fA\u0001}-J\r]\u0018y\\~YW\u0015/.v^DY\u0014";
        objectArray[100] = "=J\u000e\u0004An$P\u0010Xzz*B\u0002hGuwVDQ\u001ep8\u000b~";
        objectArray[101] = "j,gz^nq2&\u0011\u0152\u00123/~v\u0001m6!mx";
        objectArray[102] = "]ca^\u00035HleS8%B|cSo{\u001c!9?F5\u001ba>\u0003\t(\u001f,";
        objectArray[103] = "M]eZaP\t\u001buW\u0006Z\u0019\u001cy\u0000jhMX!W:?M]eZaP\t\u001buW\u0006";
        objectArray[104] = "V\u0012~R7>[\u00126\u0002E*P\u0013\u001bX(4P46^.QQ^8\\$2\\^6QE:@V-J*7@\u001e}8";
        objectArray[105] = "*_ \u0010w)z@'[Mo)N?Z1x>z3]1t\"N%!\"x+\u001f O+(|S^\u001b<(>G5_2.(!";
        objectArray[106] = "T<3(\u001b,Cpl\u007fd\u0010w\u000bV\u0005d?B\u007ff=\u001d(\u000e 1";
        objectArray[107] = "(\\(\u001b\u0017\n2PyM+Y=GBDW_,Z\u007fEn_6RwNQ6!\u000b`\u0018\u0012\biDyQ+";
        objectArray[108] = "\u0012W{\u0017c\u0004\u000bMeKX\u0016\u0001TM\u0016(\nhC:\u0004<\u0017\u000bN:\n1v";
        objectArray[109] = "K\u001f\"1.\u0001\u0011\u0010wpB\f\u0015\u001bp2B]\u0000Kc.)\u0019\u000eMuH";
        objectArray[110] = "@6B7\fS\\?Ou~\u041a2}C9C\u000e]9\u0005)NiB<\u0007:BWV6\u0007}~\u0005\u0003;\u001a$\u001d\b\u00035\u0017E\u0012XM \u001f&\u001fXC-~&\u0004\u000b[~G~\u0011\u0012VDG}D\u0010S+B&E\r\u000fD";
        objectArray[111] = "J\u0004V\rYoI\u0004I\u0004R\u0000\u001fAXKtg\u0003;\b\tB=\u0014TLOR0sW\u0000KZa\u0010Z\u0000EW\u0000\u001f\nNP_c\u0012\n@]>9\u0017XV\u0005A<\u0019KX4\u0004qNAW_@\u007fHW1";
        objectArray[112] = "Th\u0007Z5FPj\u0007\u0014%!\u0017;\u001e\u00067!W'X\u0011-J\u0013)^\u0007K";
        objectArray[113] = "\u0007Nu\u000bz`UL+\u0019\u001cM{sY9\u001c6EV}\u0004qdG\bo";
        objectArray[114] = "Jn7\u0015L\u000eU#3\t)\u0000B6,\u0000n\u0010+3,\u0000\u0016\u001bV<m\u000e\u0012~Jn7\u0015L\u000eU#3\t)";
        objectArray[115] = "y=<\u0002<Tw64\u0013U\u016e\u000bte\t<\u00024zn\u0001-";
        objectArray[116] = "V\bnX\u001a\u000eU\bqQ\u0011a\u0005Zf\u0000\u001baV\u0007t\nD\u0007\u0003X8\u001a\u0007aUF4\u001b\u001b\n\u0011H2\r}";
        objectArray[117] = "!k_\u001fu\u0004{d\n^\u0019\u000bwnd[pR\u007f8]\u0002u\u001d\"\u0002\bWf\u0006za\u0005Wh\u000b\u001b";
        objectArray[118] = "s _u)-h>\u001e\u001e\u02c2Q~zWf,6x%\u001fq";
        objectArray[119] = ")4*xFQ38{.z\u0002</@-\u001e\u0004-2}&?\u00047:u-\u0000m+kv0\u0001P,k*qz";
        objectArray[120] = "\u0006E=\u001b\t\u001a\u0006\u0014z\u001fc\u0014\r\u0005\u0018\u001b\u0007\u0016\u000b\u0005.\u001a#\u001c\u001c\u0013*\f8\u001f\u0007\u0005CO\u0007\u0018\u0007H<J\t\u000b\ty";
        objectArray[121] = "7A08\u001fk,_qS\u0173\u0017-\u001a.(\u001c{lBt-q";
        objectArray[122] = "\"U-R^%&\u0006#\u000b2/3CILR-$R\u0012\r\b>3\u0002kXN8b\u0006\u0012UO-aZoZ\u000e#e?(]\t92YrR\\x^";
        objectArray[123] = "\u0001CFM\u0015w\u0019\u0017\u0005N-i\u001f\u0014[UU|\u001f\u0010[E\\\u0015Z\u0006M\u0011F.[\u001aZA-,\u0001\u001eZ\u001fR)\u000f\rT.\u0012n\u0015BV\u0015\u0013r\u0002\u0012=";
        objectArray[124] = "U\u001ed}>zN\u0000%\u0016\u044d\u0006\u000b\u000b'},?\t\u0005 g";
        objectArray[125] = "#0<3v\u001a8.}X\u0210fzo|!y\t\u007f4}<%fz3%?)\u0019\u007f=61\u0018\\2j<>s\u0018<l*X";
        objectArray[126] = "\"0Y\u00191.9.\u0018r\u0511R|%\u001a\u0019#k~+\u001d\u0003";
        objectArray[127] = "aw/I_\u0007`k8\u00194w\u000fE\u0019v\u000bG.34M\n[9c";
        objectArray[128] = "\u0017kR4F_\fu\u0013_\u0125#N2JnVDJ0J F";
        objectArray[129] = "nm\t\u0011):mm\u0016\u0018\"U:4\u0002(t$j(\bC0*l>n";
        objectArray[130] = "9\u0018Jy\u007fT}^Zt\u0018VyX_ c;=L\u0006 \"\u0002dII}\u0018W1ZR%{Z1T_D";
        objectArray[131] = "A/-ek\u001e\u0013#88\u000eZ\u0019{+4IJp&2:i\u0015\u000f#<)g$A/-ek\u001e\u0013#88\u000e";
        objectArray[132] = "d<z?\u000endm=;dacfh\u0013\u0018bg\u0000z,\\\u007f;<51X2\u0002l5-\u0000naa5#\r\u000fn1{6\u0005lc1u;d6fccc\u001b3hpmR";
        objectArray[133] = "\u0000;;G\f\u0003\u00035(\u0011`\u0014Q-\u000e\u001f\u0004\u0006QQm\u001fP\u001f\u0006h4\u001a\u001fB<";
        objectArray[134] = "\u0006!\rC\f$\u001d?L(\u04fcX[?\u0015K\u0010&\\!MV";
        objectArray[135] = "N}q 5\u0005Uc0K\u02d5yC'y30\u001eEx1$";
        objectArray[136] = "H!\u00030\u0014o\u0012.Vqxh\u000e%B \u0004n\bHB1\beI:[+\u00169r";
        objectArray[137] = "('k\"9d:91#]\u023aU>j-7{.,tw6";
        objectArray[138] = "\u0019\u001d9Z5{\u001dN7\u0003Yq\b\u000bKZ%\u007f\u0019\u0016kG\u0002y\u001f\u000bkPYc\u0005\u001czXft\u000eK{<cw^\u000ejZ9x\u000bO\u0006";
        objectArray[139] = "F\t\u0014D!\u0001]\u0017U/&}\u0018\u000fPU%B\u001e\u001f\u0005SOCGP\u0014EpEW\u0005\u0012/";
        objectArray[140] = "&z\u0004}0z=dE\u0016\u01d3\u0006|tEo2`&{\u0010.";
        objectArray[141] = ";[\u001c?_n=W_kg&[\\Y5\u00171)T^&[\n1\u000b\n+\\x9\f\u0019gg";
        objectArray[142] = "\u00186+z-'Nf,l0CNjjG<%Mjlp+C\u00188q$6,\u001b8n-=C";
        objectArray[143] = "Yt\u0017QcuBjV:_\t\u0004j\u000fY\u007fw\u0003tWD";
        objectArray[144] = "\u0001bmt\u0011K[8>9\u0000zV<ja\u001c-\u0005m>=pC\u00077vdA\u0019]d;u";
        objectArray[145] = "pA\u001ac\fj ^\u001d(6-sY\b\u0014Q*\u007fQ\u00059_*\u007fX\u0002R\u000forG\u0000k_9p\u0001\u0006R\\kpO_ Tlc\u0003dhGkdY\u000f,Imr?";
        objectArray[146] = "L\u0019\u0007\u001a\u001dhW\u0007Fq\u051e\u0014AC\u000f\t\u0018sG\u001cG\u001e";
        objectArray[147] = "X9I\u001c%#C'\bw\u054d_\u0006,\n\u001c7f\u0004\"\r\u0006";
        objectArray[148] = ",I9,\u000f~~Kg>itm\\9#\u0000w\u0017\t<&\u000e\"h\f25\u0000\u0013";
        objectArray[149] = "@K\u0001\u000etq\u0016I\u0018\u0010M\u02a7&Q\u0016\u0005-6X\u0007\u0014\u001c3";
        objectArray[150] = "NB\u0005`1JQ\u000f\u0001|TTK\u0019\nd\nSK\u0003\u000e\u00185GBA\u0006e:\u0006LEc";
        objectArray[151] = "&\u0011-\u000ex\u000b=\u000fle\u04fdwx\u0004n\u000ejNz\ni\u0014";
        objectArray[152] = "L\f{KC\u0002W\u0012: \u04b0~AVsXF\u0019G\t;O";
        objectArray[153] = "!!\u001c5\u001cP:?]^\u03cf,x~\\'\u0013C}%]:O";
        objectArray[154] = "v0k<q`vo#a\u001cr`.\tqf|k=Rg!s}i o&`1R";
        objectArray[155] = "W\u0010d\u0011$Z\u001f_}X\u001d\u0005]d{M~\u0005@OUV\u001d]\u001e\u001aeKrXE\u001bx\u0017\u001d\b\u0017_xK~\u0005\u0017Qu*";
        objectArray[156] = "_\u001fq\u0015|I\u0016\u0013v\u0011>#\u0125#4\u00100\u001e\u0001LpV \u0013fO<R(B\u0005B<\\%#";
        objectArray[157] = "[\u007fs%\u0012N\u00060!zsN^l,,$\u0019\u0000;t@\u0016\\\u000fc*>NP\u0003z";
        objectArray[158] = "o\u0012@6\u0012@t\f\u0001]\u014d<6HF`\u001bSr\u000eVm";
        objectArray[159] = "\u0001\u001bM\u0014 w\u001a\u0005\f\u007f\u02e6\u000b_\u000e\u000e\u001422]\u0000\t\u000e";
        objectArray[160] = "}s-\u0011'r<+w\u0014Js~2 \u000e1\u001e:&y\u000ep'c#6SJr60-\u000b)\u007f6> j";
        objectArray[161] = "IhX\t7\u001aRv\u0019b\u0223f\u0017}\u001b\t%_\u0015s\u001c\u0013";
        objectArray[162] = "}2\u0007vV7/>\u0012+3l*~\"#Wp!\u0002E.Pj}}@ CdL";
        objectArray[163] = "AxK}:yCvLgF;\u0012v,w=!\u0015k\u0016w:1\u007fdBw*)OmHm+@AxK}:yCvLgF";
        objectArray[164] = "[:e=<1\u001ab?8Q8Lza!=\n\u001c:>yQ&C?0+,&\u001cwmF";
        objectArray[165] = "\u0016>;M\u001b\u0019\u0007>$Tk$0\b\u0017n/3y!&G\f\n\u001a0&X\u0015";
        objectArray[166] = "SL{}\u0013J]Gslz\u052e!\u001b(k\u001e\u0014B\u0016(e\u0013u";
        objectArray[167] = "%w4$l\u000e>iuO\u015arxi,,p\f\u007fwt1";
        objectArray[168] = "Fz\f\rb=]dMf\u039fA\u0018oO\rpx\u001aaH\u0017";
        objectArray[169] = "\u0010kEC\r\u0011\u0007#Y\u0003f\u000b\u0003ZG\u0001]\u000b\t4\u001aN\u000fT";
        objectArray[170] = "K:\u001fVi^L:C\u0017\u0012\u0002JL\tG\u007f\u0005]\u0002\u0019\u001b|\u0013\np\u0011\u001co_1nBYv\u0002RcBW{c";
        objectArray[171] = "\u00166%Yfu^y<\u0010_6\u001fj4\u001e2\u0011\u0000z4\u001e>,\u0001\u0006dZe2\u0006ia\u0001d/Z\u0006<\u001f2t\u0002{3^<pg<,_%-\fx\"Y3K";
        Object[] objectArray2 = objectArray;
        objectArray[172] = "b!Z\fMK8.\u000fM!V?2\u001du\u0018\u00106r\u0010\u0012JR17\u001bu\u001b\\e2\u0007\u001e_Rc$a";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AutoWeb.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                AutoWeb.j[n] = clazz = Class.forName(k[n]);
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
        Field field = AutoWeb.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AutoWeb.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AutoWeb.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoWeb.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoWeb.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoWeb.o(clazz3, string2, clazz2)) != null) {
                    AutoWeb.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoWeb.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoWeb.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoWeb.D(536683631768209L, 0L);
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
        Method method = AutoWeb.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AutoWeb.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AutoWeb.C(l, l2);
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
                clazz3 = AutoWeb.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoWeb.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoWeb.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoWeb.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoWeb.D(536683631768209L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoWeb.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoWeb.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoWeb.D(536683631768209L, 0L);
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
            if (c == '\u00dd' || c == 'F' || c == 'z' || c == '\u00ef') {
                field = AutoWeb.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dd' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'F' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'z' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AutoWeb.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AutoWeb.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoWeb" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AutoWeb.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoWeb.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoWeb.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

