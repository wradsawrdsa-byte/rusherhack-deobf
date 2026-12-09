/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1294;
import net.minecraft.class_1303;
import net.minecraft.class_151;
import net.minecraft.class_1531;
import net.minecraft.class_1533;
import net.minecraft.class_1540;
import net.minecraft.class_1541;
import net.minecraft.class_1542;
import net.minecraft.class_1676;
import net.minecraft.class_20;
import net.minecraft.class_2388;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_6734;
import net.minecraft.class_677;
import net.minecraft.class_711;
import net.minecraft.class_727;
import net.minecraft.class_758;
import net.minecraft.class_8253;
import net.minecraft.class_9381;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.gui.IMixinGui;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRenderBlockEntity;
import org.rusherhack.client.api.events.render.EventRenderEntity;
import org.rusherhack.client.api.events.render.EventRenderEntity$Armor;
import org.rusherhack.client.api.events.render.EventRenderEntity$ItemFrameParts;
import org.rusherhack.client.api.events.render.EventRenderScreen$Background;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.impl.Rusherhack$52;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.events.game.EventCancellableImpl16;
import org.rusherhack.client.impl.events.game.render.Render$14;
import org.rusherhack.client.impl.events.game.render.Render$15;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl7;
import org.rusherhack.client.impl.events.game.render.Render$16;
import org.rusherhack.client.impl.events.game.render.Render$22;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl14;
import org.rusherhack.client.impl.events.game.render.Render$27;
import org.rusherhack.client.impl.events.game.render.Render$28;
import org.rusherhack.client.impl.events.game.render.EventRenderFog;
import org.rusherhack.client.impl.field337;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class NoRender
extends ToggleableModule {
    private final BooleanSetting invoke97;
    private final BooleanSetting field292;
    private double invoke74;
    private final BooleanSetting field415;
    private final BooleanSetting field432;
    private final NullSetting field611;
    private double field319;
    private final BooleanSetting field406;
    private final NumberSetting<Float> method27;
    private final BooleanSetting field614;
    private final BooleanSetting field82;
    private final BooleanSetting field187;
    private final NumberSetting<Integer> method11;
    private int b;
    private final BooleanSetting G;
    private final BooleanSetting field268;
    private final NullSetting field111;
    private final BooleanSetting field344;
    private final BooleanSetting invoke134;
    private final BooleanSetting field155;
    private final BooleanSetting string26;
    public static NoRender field166;
    private final BooleanSetting field300;
    private final BooleanSetting field404;
    private final BooleanSetting string47;
    private final BooleanSetting field443;
    private final NumberSetting<Float> field551;
    private final BooleanSetting invoke107;
    private final NullSetting field175;
    private final BooleanSetting field394;
    private final BooleanSetting field417;
    private final BooleanSetting field622;
    private final BooleanSetting field151;
    private final NullSetting field372;
    private double invoke72;
    private final NumberSetting<Integer> field40;
    private final BooleanSetting string84;
    private final BooleanSetting string50;
    private final BooleanSetting field68;
    private final BooleanSetting field269;
    private final NullSetting decode5;
    private final BooleanSetting decode9;
    private final BooleanSetting field515;
    private final BooleanSetting field354;
    private final BooleanSetting field624;
    private final BooleanSetting field419;
    private final Setting<Integer> field334;
    private final BooleanSetting field289;
    private final BooleanSetting invoke139;
    public final BooleanSetting field416;
    private final BooleanSetting invoke102;
    private final BooleanSetting field601;
    private final BooleanSetting string65;
    private final BooleanSetting field182;
    private final BooleanSetting invoke26;
    private final BooleanSetting invoke132;
    private static final long a;
    private static final String[] c;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map j;
    private static final Object[] k;
    private static final String[] l;

    @Subscribe
    private void invoke79(EventRenderEntity$Armor object) {
        long l = a ^ 0x3C05A16DA226L;
        NoRender module_6562B6 = object2;
        Object object2 = object;
        object = module_6562B6;
        try {
            if (((Boolean)((NoRender)object).G.getValue()).booleanValue()) {
                ((EventCancellable)object2).setCancelled(3 >> 1);
            }
        }
        catch (class_151 class_1512) {
            throw NoRender.a(class_1512);
        }
    }

    public void field397(CallbackInfo object) {
        long l = a ^ 0x67A9E6557489L;
        NoRender module_6562B6 = module_6562B62;
        NoRender module_6562B62 = object;
        object = module_6562B6;
        try {
            if (((Boolean)object.field269.getValue()).booleanValue()) {
                NoRender.e("C", (Object)module_6562B62, (long)5159509874844833124L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw NoRender.a(class_1512);
        }
    }

    @Subscribe
    private void field576(Render$16 object) {
        long l = a ^ 0x7874F0312160L;
        NoRender module_6562B6 = object2;
        Object object2 = object;
        object = module_6562B6;
        try {
            if (((Boolean)((NoRender)object).invoke26.getValue()).booleanValue()) {
                ((EventCancellable)object2).setCancelled((3 & 5) != 0);
            }
        }
        catch (class_151 class_1512) {
            throw NoRender.a(class_1512);
        }
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void invoke106(EventCancellableImpl14 var1_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Nonsensical loop would be emitted - failure
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:438)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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

    @Subscribe
    private void field353(Render$28 object) {
        long l = a ^ 0x26083AB4B131L;
        NoRender module_6562B6 = object2;
        Object object2 = object;
        object = module_6562B6;
        try {
            if (((Boolean)((NoRender)object).field300.getValue()).booleanValue()) {
                ((EventCancellable)object2).setCancelled(3 >> 1);
            }
        }
        catch (class_151 class_1512) {
            throw NoRender.a(class_1512);
        }
    }

    @Subscribe
    private void field478(EventCancellableImpl7 object) {
        long l = a ^ 0xCA518F68790L;
        NoRender module_6562B6 = object2;
        Object object2 = object;
        object = module_6562B6;
        try {
            if (((Boolean)((NoRender)object).field354.getValue()).booleanValue()) {
                ((EventCancellable)object2).setCancelled(3 >> 1);
            }
        }
        catch (class_151 class_1512) {
            throw NoRender.a(class_1512);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void field431(EventRenderEntity var1_1) {

    }
    @Subscribe
    private void field65(Render$15 object) {
        long l = a ^ 0x1D38A5EE0136L;
        NoRender module_6562B6 = object2;
        Object object2 = object;
        object = module_6562B6;
        try {
            if (((Boolean)((NoRender)object).decode9.getValue()).booleanValue()) {
                ((EventCancellable)object2).setCancelled((2 ^ 3) != 0);
            }
        }
        catch (class_151 class_1512) {
            throw NoRender.a(class_1512);
        }
    }

    @Subscribe
    private void field518(EventCancellableImpl16 object) {
        long l = a ^ 0x7E9FA3DC587FL;
        NoRender module_6562B6 = object2;
        Object object2 = object;
        object = module_6562B6;
        try {
            if (((Boolean)((NoRender)object).field187.getValue()).booleanValue()) {
                ((EventCancellable)object2).setCancelled((2 ^ 3) != 0);
            }
        }
        catch (class_151 class_1512) {
            throw NoRender.a(class_1512);
        }
    }

    @Subscribe(stage=Stage.PRE)
    private void field19(EventRender2D object) {
        long l = a ^ 0x530EF0C3D4EBL;
        String string = field337.field608();
        NoRender module_6562B6 = object2;
        Object object2 = object;
        Object object3 = object = module_6562B6;
        NoRender.e("\u00ff", (Object)object3, (int)(2 & 5), (long)-1734393719753091568L, (long)l);
        if (((Boolean)((Setting)((Object)NoRender.e("r", (Object)object3, (long)-1741375742202789652L, (long)l))).getValue()).booleanValue()) {
            block8: {
                Object object4;
                block9: {
                    object2 = ((IMixinGui)((Object)Globals.mc.field_1705)).getOverlayMessageString();
                    try {
                        try {
                            if (!((Boolean)((Setting)((Object)NoRender.e("r", (Object)object, (long)-1739051774305386196L, (long)l))).getValue()).booleanValue()) break block8;
                            object4 = object2;
                            if (string == null) break block9;
                        }
                        catch (class_151 class_1512) {
                            throw NoRender.e("\u00c5", (Object)class_1512, (long)-1738969511361294965L, (long)l);
                        }
                        if (object4 == null) break block8;
                    }
                    catch (class_151 class_1513) {
                        throw NoRender.e("\u00c5", (Object)class_1513, (long)-1738969511361294965L, (long)l);
                    }
                    object4 = object2;
                }
                try {
                    long unused0 = 0x21858881AB5D176EL ^ l;
                    if (!object4.getString().toLowerCase().contains(ContextAction.$("2b2t.org"))) {
                        return;
                    }
                }
                catch (class_151 class_1514) {
                    throw NoRender.e("\u00c5", (Object)class_1514, (long)-1738969511361294965L, (long)l);
                }
            }
            Globals.mc.field_1705.method_1758(null, (boolean)((class_2561)(5 >> 3)));
        }
    }

    @Subscribe
    private void field49(EventRenderEntity$ItemFrameParts object) {
        int n;
        String string;
        block8: {
            block9: {
                long l = a ^ 0x517228C67396L;
                string = Search.field608();
                NoRender module_6562B6 = object2;
                Object object2 = object;
                object = module_6562B6;
                try {
                    n = ((Boolean)((NoRender)object).invoke139.getValue()).booleanValue();
                    if (string == null) break block8;
                    if (n != 0) break block9;
                }
                catch (class_151 class_1512) {
                    throw NoRender.a(class_1512);
                }
                return;
            }
            n = Rusherhack$52.i[((EventRenderEntity$ItemFrameParts)object2).getPart().ordinal()];
        }
        switch (n) {
            case 1: {
                boolean bl;
                block6: while (true) {
                    bl = false;
                    do {
                        if (bl) continue block6;
                        bl = (Boolean)((NoRender)object).string84.getValue();
                    } while (string == null);
                    break;
                }
                ((EventCancellable)object2).setCancelled(bl);
                return;
            }
            case 2: {
                ((EventCancellable)object2).setCancelled((Boolean)((NoRender)object).string50.getValue());
            }
        }
    }

    public NoRender() {
        super("NoRender", "Prevents rendering of certain things", ModuleCategory.RENDER);
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x63FB56C9FB1FL;
                    long unused0 = 0x463ECA78984B488DL ^ l;
                    long unused1 = 0x83D54CB4B2D1537L ^ l;
                    NoRender module_6562B6 = this;
                    long unused2 = 0x6D0C66919104A020L ^ l;
                    this.field372 = new NullSetting("Player");
                    NoRender module_6562B62 = this;
                    long unused3 = 0x26226C2081064513L ^ l;
                    module_6562B6.field182 = new BooleanSetting("Overlays", (3 & 5) != 0);
                    NoRender module_6562B63 = this;
                    long unused4 = 0x12F916680291511CL ^ l;
                    this.decode9 = new BooleanSetting("Bobbing", 3 >> 2);
                    NoRender module_6562B64 = this;
                    long unused5 = 0x16BA7F93E9A600B1L ^ l;
                    this.field344 = new BooleanSetting("Hurtcam", 3 >> 2);
                    NoRender module_6562B65 = this;
                    long unused6 = 0x15B5BE6A0694C943L ^ l;
                    this.field292 = new BooleanSetting("Blindness", 3 >> 1);
                    NoRender module_6562B66 = this;
                    long unused7 = 0x481AF6161CB57330L ^ l;
                    this.field300 = new BooleanSetting("TotemPop", 3 >> 1);
                    NoRender module_6562B67 = this;
                    long unused8 = 0x2D14178C3E3AA9DAL ^ l;
                    this.field111 = new NullSetting("|8");
                    NoRender module_6562B68 = this;
                    long unused9 = 0x1B64C1611EF6B03AL ^ l;
                    this.field404 = new BooleanSetting("Background", 5 >> 3);
                    NoRender module_6562B69 = this;
                    long unused10 = 0x77ED360D2316B5ADL ^ l;
                    this.field417 = new BooleanSetting("Scoreboard", (2 & 5) != 0);
                    NoRender module_6562B610 = this;
                    long unused11 = 0x7D5733B8D24B1733L ^ l;
                    this.field419 = new BooleanSetting("PotionOverlay", 3 >> 1);
                    NoRender module_6562B611 = this;
                    long unused12 = 0x764633DA182BF8C0L ^ l;
                    this.invoke107 = new BooleanSetting("PotionInventory", 3 >> 2);
                    NoRender module_6562B612 = this;
                    long unused13 = 0x126E8D83D8EBB4E1L ^ l;
                    this.field268 = new BooleanSetting("ToastNotifications", (4 ^ 5) != 0);
                    NoRender module_6562B613 = this;
                    long unused14 = 0x74140B842E97F908L ^ l;
                    this.field614 = new BooleanSetting("ActionText", 5 >> 2);
                    NoRender module_6562B614 = this;
                    long unused15 = 0x4BB5351CCC84805BL ^ l;
                    this.string65 = new BooleanSetting("Only2b2t", 3 >> 1);
                    NoRender module_6562B615 = this;
                    long unused16 = 0x7D84935C5CCBAEECL ^ l;
                    this.decode5 = new NullSetting("Entities");
                    NoRender module_6562B616 = this;
                    long unused17 = 0x552BBEF9990D3FE6L ^ l;
                    this.field406 = new BooleanSetting("NoCluster", (3 ^ 3) != 0);
                    NoRender module_6562B617 = this;
                    long unused18 = 0x6289457B01A5E31L ^ l;
                    this.field551 = new NumberSetting<Float>("Range", Float.valueOf(3.0f), Float.valueOf(1.0f), Float.valueOf(10.0f));
                    NoRender module_6562B618 = this;
                    long unused19 = 0x1602AD77414B1283L ^ l;
                    this.field334 = new NumberSetting<Integer>("Opacity", (int)100, 3 ^ 3, (int)255);
                    NoRender module_6562B619 = this;
                    long unused20 = 0x2B6C4D5180AF2739L ^ l;
                    this.G = new BooleanSetting("Armor", (2 & 5) != 0);
                    NoRender module_6562B620 = this;
                    long unused21 = 0x721850885E13F8AEL ^ l;
                    this.invoke139 = new BooleanSetting("ItemFrames", 3 >> 2);
                    NoRender module_6562B621 = this;
                    long unused22 = 0x22FE113C0908CC4L ^ l;
                    long unused23 = 0x5ECC9DBBA94530E0L ^ l;
                    this.method27 = new NumberSetting<Float>("OccludeDistance", "Item frames further than this distance will be hidden", Float.valueOf(180.0f), Float.valueOf(0.0f), Float.valueOf(180.0f)).incremental(1.0);
                    NoRender module_6562B622 = this;
                    long unused24 = 0xC00762C9D4857C4L ^ l;
                    this.string84 = new BooleanSetting("Entity", (2 ^ 3) != 0);
                    NoRender module_6562B623 = this;
                    long unused25 = 0x39C0C324AEB28C2FL ^ l;
                    this.string50 = new BooleanSetting("Item", (2 ^ 3) != 0);
                    NoRender module_6562B624 = this;
                    long unused26 = 0xD2CE8067276CE05L ^ l;
                    this.field82 = new BooleanSetting("MapDecorations", (2 & 5) != 0);
                    NoRender module_6562B625 = this;
                    long unused27 = 0x313DE1E41642457FL ^ l;
                    this.field601 = new BooleanSetting("FallingBlocks", (3 & 4) != 0);
                    NoRender module_6562B626 = this;
                    long unused28 = 0x729675A892366A26L ^ l;
                    this.invoke134 = new BooleanSetting("Items", (2 & 5) != 0);
                    NoRender module_6562B627 = this;
                    long unused29 = 0x43876CCAFE2E67C3L ^ l;
                    this.string26 = new BooleanSetting("RidingEntity", (2 & 5) != 0);
                    NoRender module_6562B628 = this;
                    long unused30 = 0x17734EEA63264938L ^ l;
                    this.string47 = new BooleanSetting("ArmorStands", (2 & 5) != 0);
                    NoRender module_6562B629 = this;
                    long unused31 = 0x31027CA8E08911DFL ^ l;
                    this.invoke97 = new BooleanSetting("Projectiles", (3 ^ 3) != 0);
                    NoRender module_6562B630 = this;
                    long unused32 = 0xEF886F09E69B9F5L ^ l;
                    this.field415 = new BooleanSetting("q!", 5 >> 3);
                    NoRender module_6562B631 = this;
                    long unused33 = 0x184647B559AF85F9L ^ l;
                    this.field175 = new NullSetting("World");
                    NoRender module_6562B632 = this;
                    long unused34 = 0x17CADC98E04B39A6L ^ l;
                    this.field187 = new BooleanSetting("Weather", (4 ^ 5) != 0);
                    NoRender module_6562B633 = this;
                    long unused35 = 0x6ED4C7C083E76871L ^ l;
                    this.field416 = new BooleanSetting("EndFlashes", 5 >> 2);
                    NoRender module_6562B634 = this;
                    long unused36 = 0x6A79F531967B9A3FL ^ l;
                    this.field394 = new BooleanSetting("Fog", (3 ^ 3) != 0);
                    NoRender module_6562B635 = this;
                    long unused37 = 0x30121F278D97480BL ^ l;
                    this.field354 = new BooleanSetting("CaveCulling", 3 >> 2);
                    NoRender module_6562B636 = this;
                    long unused38 = 0x2AB2DA6249B05CC2L ^ l;
                    this.field289 = new BooleanSetting("BeaconBeams", (3 & 4) != 0);
                    NoRender module_6562B637 = this;
                    long unused39 = 0x734F70309C01786FL ^ l;
                    this.field624 = new BooleanSetting("BlockEntityLimit", 5 >> 3);
                    NoRender module_6562B638 = this;
                    long unused40 = 0x5D68BE3F7D2853FAL ^ l;
                    this.method11 = new NumberSetting<Integer>("Limit", (int)1000, 3 >> 2, (int)5000);
                    NoRender module_6562B639 = this;
                    long unused41 = 0x75EF1E0A7E27735L ^ l;
                    this.field40 = new NumberSetting<Integer>("Range", (int)256, 3 >> 2, (int)256);
                    NoRender module_6562B640 = this;
                    long unused42 = 0x999DD48C4E99E2DL ^ l;
                    this.field269 = new BooleanSetting("SignText", 3 >> 2);
                    NoRender module_6562B641 = this;
                    long unused43 = 0x22FD2A7C21072854L ^ l;
                    this.field611 = new NullSetting("Particles");
                    NoRender module_6562B642 = this;
                    long unused44 = 0x5CAD1A45FD786677L ^ l;
                    this.field155 = new BooleanSetting("Fireworks", 3 >> 1);
                    NoRender module_6562B643 = this;
                    long unused45 = 0x1358525234BFBFF2L ^ l;
                    this.invoke102 = new BooleanSetting("Barriers", (2 & 5) != 0);
                    NoRender module_6562B644 = this;
                    long unused46 = 0x247446C1990E9D6EL ^ l;
                    this.field622 = new BooleanSetting("Explosions", (3 ^ 3) != 0);
                    NoRender module_6562B645 = this;
                    long unused47 = 0x498E7168E20637DDL ^ l;
                    this.field432 = new BooleanSetting("BlockBreak", 3 >> 2);
                    NoRender module_6562B646 = this;
                    long unused48 = 0x7B3C92946A019431L ^ l;
                    this.invoke26 = new BooleanSetting("Eating", 3 >> 2);
                    NoRender module_6562B647 = this;
                    long unused49 = 0xB717A02D3C329EAL ^ l;
                    this.field443 = new BooleanSetting("Criticals", (2 & 5) != 0);
                    NoRender module_6562B648 = this;
                    long unused50 = 0x1536A9093C783C93L ^ l;
                    this.field515 = new BooleanSetting("PotionEffects", (3 ^ 3) != 0);
                    NoRender module_6562B649 = this;
                    long unused51 = 0x285AFBE24D0B49C6L ^ l;
                    this.field68 = new BooleanSetting("TotemPops", (2 & 5) != 0);
                    NoRender module_6562B650 = this;
                    long unused52 = 0x6FA948885280585FL ^ l;
                    this.field151 = new BooleanSetting("Sprinting", 3 >> 2);
                    NoRender module_6562B651 = this;
                    long unused53 = 0x4DE8C94F05BCCDF5L ^ l;
                    this.invoke132 = new BooleanSetting("FallingLeaves", (3 ^ 3) != 0);
                    NoRender module_6562B652 = this;
                    module_6562B652.b = 3 ^ 3;
                    field166 = module_6562B652;
                    Setting[] settingArray = new Setting[5];
                    settingArray[3 >> 2] = this.field182;
                    settingArray[3 >> 1] = this.decode9;
                    settingArray[2] = this.field344;
                    settingArray[3] = this.field292;
                    settingArray[4] = this.field300;
                    NoRender.e("C", (Object)module_6562B652.field372, (Object)settingArray, (long)-4031826547544988590L, (long)l);
                    String string = Search.field608();
                    Setting[] settingArray2 = new Setting[6];
                    settingArray2[3 & 4] = this.field404;
                    settingArray2[4 ^ 5] = this.field417;
                    settingArray2[2] = this.field419;
                    settingArray2[3] = this.invoke107;
                    settingArray2[4] = this.field268;
                    settingArray2[5] = this.field614;
                    NoRender.e("C", (Object)this.field111, (Object)settingArray2, (long)-4031826547544988590L, (long)l);
                    String string2 = string;
                    try {
                        try {
                            Setting[] settingArray3 = new Setting[8];
                            settingArray3[5 >> 3] = this.G;
                            settingArray3[4 ^ 5] = this.invoke139;
                            settingArray3[2] = this.field601;
                            settingArray3[3] = this.invoke134;
                            settingArray3[4] = this.string26;
                            settingArray3[5] = this.string47;
                            settingArray3[6] = this.invoke97;
                            settingArray3[7] = this.field415;
                            NoRender.e("C", (Object)this.decode5, (Object)settingArray3, (long)-4031826547544988590L, (long)l);
                            Setting[] settingArray4 = new Setting[7];
                            settingArray4[5 >> 3] = this.field187;
                            settingArray4[3 & 5] = this.field416;
                            settingArray4[2] = this.field394;
                            settingArray4[3] = this.field289;
                            settingArray4[4] = this.field354;
                            settingArray4[5] = this.field624;
                            settingArray4[6] = this.field269;
                            NoRender.e("C", (Object)this.field175, (Object)settingArray4, (long)-4031826547544988590L, (long)l);
                            Setting[] settingArray5 = new Setting[10];
                            settingArray5[5 >> 3] = this.field155;
                            settingArray5[2 ^ 3] = this.invoke102;
                            settingArray5[2] = this.field622;
                            settingArray5[3] = this.field432;
                            settingArray5[4] = this.invoke26;
                            settingArray5[5] = this.field443;
                            settingArray5[6] = this.field515;
                            settingArray5[7] = this.field68;
                            settingArray5[8] = this.field151;
                            settingArray5[9] = this.invoke132;
                            NoRender.e("C", (Object)this.field611, (Object)settingArray5, (long)-4031826547544988590L, (long)l);
                            Setting[] settingArray6 = new Setting[2];
                            settingArray6[2 & 5] = this.method11;
                            settingArray6[3 >> 1] = this.field40;
                            NoRender.e("C", (Object)this.field624, (Object)settingArray6, (long)-4031826547544988590L, (long)l);
                            Setting[] settingArray7 = new Setting[4];
                            settingArray7[3 >> 2] = this.method27;
                            settingArray7[2 ^ 3] = this.string84;
                            settingArray7[2] = this.string50;
                            settingArray7[3] = this.field82;
                            NoRender.e("C", (Object)this.invoke139, (Object)settingArray7, (long)-4031826547544988590L, (long)l);
                            Setting[] settingArray8 = new Setting[5 >> 2];
                            settingArray8[5 >> 3] = this.string65;
                            NoRender.e("C", (Object)this.field614, (Object)settingArray8, (long)-4031826547544988590L, (long)l);
                            Setting[] settingArray9 = new Setting[5];
                            settingArray9[3 ^ 3] = this.field372;
                            settingArray9[3 & 5] = this.field111;
                            settingArray9[2] = this.decode5;
                            settingArray9[3] = this.field175;
                            settingArray9[4] = this.field611;
                            NoRender.e("C", (Object)this, (Object)settingArray9, (long)-4027589329993374609L, (long)l);
                            if (string2 != null) break block4;
                            if (!Setting.string87()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw NoRender.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw NoRender.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    @Subscribe
    private void method33(EventRenderFog object) {
        block9: {
            boolean bl;
            block8: {
                long l = a ^ 0x7314B0824505L;
                String string = Search.field608();
                NoRender module_6562B6 = object2;
                Object object2 = object;
                object = module_6562B6;
                try {
                    try {
                        bl = (Boolean)((NoRender)object).field394.getValue();
                        if (string == null) break block8;
                        if (bl) {
                        }
                        break block9;
                    }
                    catch (class_151 class_1512) {
                        throw NoRender.a(class_1512);
                    }
                    bl = ((EventRenderFog)object2).u().equals((Object)class_758.class_4596.field_60102);
                }
                catch (class_151 class_1513) {
                    throw NoRender.a(class_1513);
                }
            }
            try {
                if (bl) {
                    Object object3 = object2;
                    ((EventRenderFog)object3).field485(-1.0f);
                    ((EventRenderFog)object3).field541(1000000.0f);
                }
            }
            catch (class_151 class_1514) {
                throw NoRender.a(class_1514);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(stage=Stage.PRE)
    private void field426(EventRenderBlockEntity object) {
        block13: {
            block14: {
                block11: {
                    boolean bl;
                    block10: {
                        long l = a ^ 0x47EAC431B5C1L;
                        String string = Search.field608();
                        NoRender module_6562B6 = object2;
                        Object object2 = object;
                        object = module_6562B6;
                        try {
                            try {
                                bl = (Boolean)((NoRender)object).field624.getValue();
                                if (string == null) break block10;
                                if (!bl) break block11;
                            }
                            catch (class_151 class_1512) {
                                throw NoRender.a(class_1512);
                            }
                            bl = ((EventRenderBlockEntity)object2).isWorldRender();
                        }
                        catch (class_151 class_1513) {
                            throw NoRender.a(class_1513);
                        }
                    }
                    if (bl) break block14;
                }
                return;
            }
            try {
                block12: {
                    try {
                        Object object3 = object;
                        if (((NoRender)object3).b >= (Integer)((NoRender)object3).method11.getValue()) break block12;
                        if (!(Globals.mc.field_1724.method_73189().method_1022(class_243.method_24953(((EventRenderBlockEntity)object2).getBlockEntity().method_11016())) > (double)((Integer)((NoRender)object).field40.getValue()).intValue())) break block13;
                    }
                    catch (class_151 class_1514) {
                        throw NoRender.a(class_1514);
                    }
                }
                ((EventCancellable)object2).setCancelled((4 ^ 5) != 0);
                return;
            }
            catch (class_151 class_1515) {
                throw NoRender.a(class_1515);
            }
        }
        ((NoRender)object).b += 5 >> 2;
    }

    public void string17(CallbackInfo object) {
        long l = a ^ 0x27E039C1BF60L;
        NoRender module_6562B6 = module_6562B62;
        NoRender module_6562B62 = object;
        object = module_6562B6;
        try {
            if (((Boolean)object.field289.getValue()).booleanValue()) {
                NoRender.e("C", (Object)module_6562B62, (long)-8326308344987132275L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw NoRender.a(class_1512);
        }
    }

    @Subscribe
    private void field71(EventRenderScreen$Background object) {
        long l = a ^ 0x3E2D098BB560L;
        NoRender module_6562B6 = object2;
        Object object2 = object;
        object = module_6562B6;
        try {
            if (((Boolean)((NoRender)object).field404.getValue()).booleanValue()) {
                ((EventCancellable)object2).setCancelled((3 & 5) != 0);
            }
        }
        catch (class_151 class_1512) {
            throw NoRender.a(class_1512);
        }
    }

    @Subscribe
    private void field561(Render$14 object) {
        long l = a ^ 0xF1B937764DAL;
        NoRender module_6562B6 = object2;
        Object object2 = object;
        object = module_6562B6;
        try {
            if (((Boolean)((NoRender)object).field344.getValue()).booleanValue()) {
                ((EventCancellable)object2).setCancelled(5 >> 2);
            }
        }
        catch (class_151 class_1512) {
            throw NoRender.a(class_1512);
        }
    }

    public void invoke60(CallbackInfoReturnable<Iterable<class_20>> callbackInfoReturnable) {
        block9: {
            boolean bl;
            long l;
            block8: {
                l = a ^ 0x5A900613D04FL;
                String string = Search.field608();
                CallbackInfoReturnable<Iterable<class_20>> callbackInfoReturnable2 = callbackInfoReturnable3;
                CallbackInfoReturnable<Iterable<class_20>> callbackInfoReturnable3 = callbackInfoReturnable;
                callbackInfoReturnable = callbackInfoReturnable2;
                try {
                    try {
                        bl = (Boolean)callbackInfoReturnable.invoke139.getValue();
                        if (string == null) break block8;
                        if (bl) {
                        }
                        break block9;
                    }
                    catch (class_151 class_1512) {
                        throw NoRender.a(class_1512);
                    }
                    bl = (Boolean)callbackInfoReturnable.field82.getValue();
                }
                catch (class_151 class_1513) {
                    throw NoRender.a(class_1513);
                }
            }
            try {
                if (bl) {
                    NoRender.e("C", callbackInfoReturnable3, List.of(), (long)-2057920545386271773L, (long)l);
                }
            }
            catch (class_151 class_1514) {
                throw NoRender.a(class_1514);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void invoke108(EventUpdate object) {
        block5: {
            block4: {
                long l = a ^ 0x7354CC0A8A34L;
                String string = Search.field608();
                NoRender module_6562B6 = object2;
                Object object2 = object;
                object = module_6562B6;
                try {
                    boolean bl;
                    try {
                        bl = (Boolean)((NoRender)object).field292.getValue();
                        if (string == null) break block4;
                        if (!bl) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw NoRender.a(class_1512);
                    }
                    bl = Globals.mc.field_1724.method_6016(class_1294.field_5916);
                }
                catch (class_151 class_1513) {
                    throw NoRender.a(class_1513);
                }
            }
            Globals.mc.field_1724.method_6016(class_1294.field_5919);
            Globals.mc.field_1724.method_6016(class_1294.field_38092);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void string6(Render$27 var1_1) {

    }
    @Subscribe
    private void decode2(Render$22 object) {
        long l = a ^ 0x67D2C21B8467L;
        NoRender module_6562B6 = object2;
        Object object2 = object;
        object = module_6562B6;
        try {
            if (((Boolean)((NoRender)object).field622.getValue()).booleanValue()) {
                ((EventCancellable)object2).setCancelled((4 ^ 5) != 0);
            }
        }
        catch (class_151 class_1512) {
            throw NoRender.a(class_1512);
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6CF9;
        if (e[n2] == null) {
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
                throw new RuntimeException("org/rusherhack/client/impl/NoRender", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes("ISO-8859-1");
            NoRender.e[n2] = NoRender.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = NoRender.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/NoRender" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6AF2;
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
                throw new RuntimeException("org/rusherhack/client/impl/NoRender", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            NoRender.i[n2] = n3;
        }
        return i[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = NoRender.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/NoRender" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (NoRender.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 58;
            case 1 -> 53;
            case 2 -> 44;
            case 3 -> 17;
            case 4 -> 45;
            case 5 -> 9;
            case 6 -> 21;
            case 7 -> 56;
            case 8 -> 54;
            case 9 -> 32;
            case 10 -> 26;
            case 11 -> 25;
            case 12 -> 43;
            case 13 -> 3;
            case 14 -> 20;
            case 15 -> 49;
            case 16 -> 24;
            case 17 -> 27;
            case 18 -> 52;
            case 19 -> 15;
            case 20 -> 29;
            case 21 -> 22;
            case 22 -> 63;
            case 23 -> 61;
            case 24 -> 48;
            case 25 -> 12;
            case 26 -> 62;
            case 27 -> 4;
            case 28 -> 28;
            case 29 -> 41;
            case 30 -> 46;
            case 31 -> 16;
            case 32 -> 55;
            case 33 -> 5;
            case 34 -> 31;
            case 35 -> 59;
            case 36 -> 37;
            case 37 -> 39;
            case 38 -> 0;
            case 39 -> 19;
            case 40 -> 57;
            case 41 -> 35;
            case 42 -> 14;
            case 43 -> 50;
            case 44 -> 8;
            case 45 -> 36;
            case 46 -> 34;
            case 47 -> 11;
            case 48 -> 38;
            case 49 -> 18;
            case 50 -> 51;
            case 51 -> 30;
            case 52 -> 2;
            case 53 -> 33;
            case 54 -> 42;
            case 55 -> 13;
            case 56 -> 40;
            case 57 -> 23;
            case 58 -> 10;
            case 59 -> 1;
            case 60 -> 6;
            case 61 -> 60;
            case 62 -> 7;
            default -> 47;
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
        NoRender.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "\u0010ue#7N\u0010ur\u007f;A\n>ra;T\rO&8b\u0003\u001d|p~)xJ%(;";
        objectArray[1] = "v8,(\u001c\u001a}7=g}\u0014v<9=";
        objectArray[2] = Boolean.TYPE;
        NoRender.l[2] = "java/lang/Boolean";
        objectArray[3] = "E U\u00111FY:WM+RI9\u001c\\,AO|AZ7GC<U\u0011\u0010V^&[Q$";
        objectArray[4] = "[!(\u0010\tRG;*L\u0013FW8a]\u0017NQ=;\u0010\u0012JD?a\u034e";
        objectArray[5] = "\u0002\u001f(% /\t\u00109j]7\u001a\u00170#";
        objectArray[6] = "&\u0004WU=&:\u001eU\t'2*\u001d\u001e\u0018#:,\u0018DU&>9\u001a\u001e\u001e96'\u0002CU(2$\u0013\u001e\t*=-\u0013BU\n%,\u0018D)*=-\u0013B= 4";
        objectArray[7] = Float.TYPE;
        NoRender.l[7] = "java/lang/Float";
        objectArray[8] = Void.TYPE;
        NoRender.l[8] = "java/lang/Void";
        objectArray[9] = ".9#V\u007fj%62\u0019\u0013i+40V?";
        objectArray[10] = "NHDt+CRRF(1WBQ\r95_DTWt0[QV\r\u0156";
        objectArray[11] = "`{=fo\u0013|a?:u\u0007lbt+r\u0014j')-i\u0012fg=f_\t`e?)s5j}.!s\u0001";
        objectArray[12] = "$%WBX\r$%@\u001eT\u0002>n@\u0000T\u00179\u001f\u0012Y\u0004";
        objectArray[13] = "d~^cyHxd\\?c\\hg\u0017.dOn\"\\;nS\u007f\"M4{X%IO(eIHmW.nQgm[!n";
        objectArray[14] = ";k`\u001aLj\u0012R|\u0000N6\bFl\u0003\u0005'\u000fUjFX!\u0014Sf\u0006Lj3B{\u001cB*\u0007\u001c";
        objectArray[15] = "\u001e\u00197IoS\u0015\u0016&\u0006\bQ\u0000\u001d&M3";
        objectArray[16] = Integer.TYPE;
        NoRender.l[16] = "java/lang/Integer";
        objectArray[17] = "BW^L\u0012\u001d^M\\\u0010\b\tNN\u0017\u0001\u000f\u001aH\u000bJ\u0007\u0014\u001cDK^L.\u001dAIj\u0007\u0014\u001cDK^";
        objectArray[18] = "\u0004\u001dL\u001fh0\u0018\u0007NCr$\b\u0004\u0005Rv,\u000e\u0001_\u001f{5\u0002A^Es)\u0018AbE\u007f(>\u001bB]i";
        objectArray[19] = "e\u0010i\u0001ABy\nk][Vi\t L_^o\fz\u0001RGcL{F\u001d@c\fj@D\u0019i\r`[VO~LM@]Co\u001aznPCc\r`";
        objectArray[20] = "V\u0011N'\u0001fJ\u000bL{\u001brZ\b\u0007j\u001ca\\MZl\u0007gP\rN'=fT\u0001L{ vM\u0017@g\u0014";
        objectArray[21] = Double.TYPE;
        NoRender.l[21] = "java/lang/Double";
        objectArray[22] = "\u0016SA=4k\nICa.\u007f\u001aJ\bp*w\u001cOR='n\u0010\u000f@v'j\fSC=+q\u001dTJvhS\u0016ES\u007f#";
        objectArray[23] = "1By\u0011y\u001b\u0018{e\u000b{G\u0002ou\b0V\u0005|sMmP\u001ez\u007f\ry\u001b9kb\u0017w[\r5";
        objectArray[24] = "\tKI\u0013#i\u0015QKO9}\u0005R\u0000^=u\u0003WZ\u00130l\u000f\u0017HX0h\u0013KK\u0013<s\u0002LBX\u007fQ\t][Q4_\u0007MKZ>n\u001f";
        objectArray[25] = "xnKJ\u0014FsaZ\u0005|F}nI";
        objectArray[26] = "evX_\u0016\fylZ\u0003\f\u0018io\u0011\u0012\b\u0010ojK_\r\u0014zh\u0011\u0014\u0012\u001cdpL_\u0003\u0018ga\u0011\u0003\u0001\u0017naM_\u04c4";
        objectArray[27] = "DD\u00058\u001d\\DD\u0012d\u0011S^\u000f\u0012z\u0011FY~C%I\u0001";
        objectArray[28] = "9a}wI79aj+E8#*j5E-$[;j\u001df";
        objectArray[29] = "\u0014>LN=b\u0014>[\u00121m\u000eu[\f1x\t\u0004\nSi=";
        objectArray[30] = "#}oC&\r#}x\u001f*\u000296x\u0001*\u0017>G)Y{T";
        objectArray[31] = "Wu\f\u0006^\u0019Wu\u001bZR\u0016M>\u001bDR\u0003JOO\u0018\u0000";
        objectArray[32] = "JGLs\u001dDJG[/\u0011KP\f[1\u0011^W}\u000fiF";
        objectArray[33] = "h:\u0002\u000e\u0003Uh:\u0015R\u000fZrq\u0015L\u000fOu\u0000G\u0012W\u000b";
        objectArray[34] = ".V\\3\nY.VKo\u0006V4\u001dKq\u0006C3l\u001b,W";
        objectArray[35] = "k\u001fXK0\u0005w\u0005Z\u0017*\u0011g\u0006\u0011\u0006.\u0019a\u0003KK#\u0000mCx\t-\u0012e\u0001L";
        objectArray[36] = "\u000eP\u000f\u001dRW\u0012J\rAHC\u0002IFPLK\u0004L\u001c\u001dAR\b\f\rEEL\u0015QFAEL\u0005G\u001a\u001deT\u0004L\u001caEL\u0005G\u001avNV\bV\u0011";
        objectArray[37] = ",V\u001b\u0014h%,J\u001b_k:4A\u000e_\u007f{\"W\u0011\u0014v<;M\u0012\u0014r;)A\u001fNr:-\n\u001f[w9!E\u001fQ5\u0016\"H\u0010Xz6(m\u0012\\t";
        objectArray[38] = "q%%\u0004+,q%2X'#kn2F'6l\u001fc\u001eu";
        objectArray[39] = "\u0007U^Jn&\u0007UI\u0016b)\u001d\u001eI\bb<\u001ao\u0018W;}";
        objectArray[40] = "L>|R\u0004>L>k\u000e\b1Vuk\u0010\b$Q\u0004:IQa";
        objectArray[41] = "KyAI\u0017\u0005KyV\u0015\u001b\nQ2V\u000b\u001b\u001fVC\u0007TIT";
        objectArray[42] = "NqQBY\\RkS\u001eCHBh\u0018\u000fG@DmBBJYH-S\u001aNGUp\u0018\u001eNGEfDBn_DmB>NGEfD.GFBhs\u0002_@Uz";
        objectArray[43] = "G(4$\u0011\u0018G(#x\u001d\u0017]c#f\u001d\u0002Z\u0012s8E";
        objectArray[44] = "xt:pc\u0019xt-,o\u0016b?-2o\u0003eN|k8A";
        objectArray[45] = "%}r]\u0005W.rc\u0012hS.nWYZN*rgY";
        objectArray[46] = "X\u0013L\u00109+D\tNL#?T\n\u0005]'7R\u000f_\u0010*.^OJ](;D\u0012DL8pP\u0014B\u0010\u0002\u0013^\u0019BP\f+^";
        objectArray[47] = "!x'&dV?p=i\u0006J8m";
        objectArray[48] = ":\u0000Yi7\u007f:\u001cY\"4`\"\u0017L\" !4\u0001Si)f-\u001bPi-a?\u0017]3-`;\\]&(c7\u0013],jL4\u001eR%%l>;P!+]0\u0006K5*n7\u001e[";
        objectArray[49] = "V4o9P\bV4xe\\\u0007L\u007fx{\\\u0012K\u000e*%\u0004U";
        objectArray[50] = "W%:#|_W%-\u007fpPMn-apEJ\u001fx5)\u0006";
        objectArray[51] = "\u00130\"r\u0012)\u000f* .\b=\u001f)k?\f5\u0019,1r\u0001,\u0015l *\u00052\b1k.\u00052\u0018'7r%*\u0019,1\u000e\u00052\u0018'7\u0019\u000e(\u00156<x)(\u0019/\u0003.\u00011\u0019\u0012$.\u0014/X\u0012$.\u0014";
        objectArray[52] = "#ncP*\u001c?ta\f0\b/w*\u001d4\u0000)rpP9\u0019%2a\b=\u00078o*\f=\u0007(yvP\u001d\u001f)rp,=\u0007(yv;6\u001d%h}Z\u0011\u001d)qB\f9\u0004)Le\f,\u001a";
        objectArray[53] = "p#J&0Ql9Hz*E|:\u0003k.Mz?Y&+Io=\u0003\u0145";
        objectArray[54] = "f@";
        objectArray[55] = "\u0010\u0002PT'j\f\u0018R\b=~\u001c\u001b\u0019\u00199v\u001a\u001eCT<r\u000f\u001c\u0019\u001f#z\u0011\u0004DT2~\u0012\u0015\u0019\b0q\u001b\u0015ET\u045b";
        objectArray[56] = "\u0006,f}Z{\u001a6d!@o\n5/0Dg\f0u}Ac\u00192/6^k\u0007*r}Oo\u0004;/!M`\r;s}\u056b";
        objectArray[57] = "\u001ap";
        objectArray[58] = "L+TLxnJvTB\u001f\u019es-XMs6\u0011sT_p";
        objectArray[59] = "MV6ol\\K\u000b6a\u000b\u0461rP:ng\u0004\u0010\u000e6|d";
        objectArray[60] = "# TPC29%\r\u0006r%2=[S\u0016Nf&UQJ04$TSr";
        objectArray[61] = "\r~\u0002C%5U?\u0000BD$[)%S.\u0016Z9\u0002O\"\"LE\u0011O*0R?\u001c\\$17x\u0003K+uI*\u0001J)M";
        objectArray[62] = "+Q\u0007(v -\f\u0007&\u0011\u0514\u0014W\u000b)}xv\t\u0007;~";
        objectArray[63] = "Um\u001c\u000fsKIj\u0013TL\u0013Ar\u001d\u000b !\u00156GVL\u000fOo\u001eSq\u0013H`El!\u0010\u0015g\rW5\fW4}";
        objectArray[64] = "/iez~r)4et\u0019\u038a\u0010oi{u*r1eiv";
        objectArray[65] = "$H\u001e\u0003D^\"\u0015\u001e\r#\u024f\u001bN\u0012\u0002O\u0006y\u0010\u001e\u0010L";
        objectArray[66] = "rp\n\u0015m2s%R\u0013\u0016#bx\u000f\u0013Av3-ZE\u0016<{tP\u0012j!adP";
        objectArray[67] = "E6tAGa\u0014~nZ.w\u001c(q^G{%&qNC\u001dB5wYCqC/)U.";
        objectArray[68] = "\fxPyau\n%Pw\u0006\u03e63~\\xj-Q Pji";
        objectArray[69] = "lBf\u0007\nB*G!\u0018\u001d8\u0084z&[\u0000\u00055\u0007%\u0018\u0015C8";
        objectArray[70] = "w\u007f^\u0004\u001bQq\"^\n|\u01f9HyR\u0005\u0010\t*'^\u0017\u0013";
        objectArray[71] = "k6'\u0000\u0001$mk'\u000ef\u0194T0+\u0001\n|6n'\u0013\t";
        objectArray[72] = "L4\u0014\u0000(.Ji\u0014\u000eO\u03c6s`\u0019S&7Ht\u0005\u0011u";
        objectArray[73] = "$K\u0004VU)\"\u0016\u0004X2\u04e1\u001bM\bW^qy\u0013\u0004E]";
        objectArray[74] = "U\"\r|.\u0003S\u007f\rrI\u0442j$\u0001}%[\bz\ro&";
        objectArray[75] = "P{~!\u000fuL|qz0-Dd\u007f%\\\u001f\u0013$.\u007f\u000bHSt\u007f&B&We. 01Jy|}\r-Mv'B";
        objectArray[76] = "6J\rm@00\u0017\rc'\u053b\tL\u0001lKhk\u0012\r~H";
        objectArray[77] = "\u0013V\u000ey\u001e(B\u001e\u0014bw*DK\u0012f0:-\u0016\u0015i\u001d9A\u0017\u000f7\u0011T\u0013V\u000ey\u001e(B\u001e\u0014bw";
        objectArray[78] = ")[zn9n#Ox<G-E\n\";%z=T\u007f9x\u0001~R\u007fg<y \u000f}:G";
        objectArray[79] = "qZ#I7\u007fw\u0007#GP\u0115N\\/H<',\u0002#Z?";
        objectArray[80] = "Q\u0004_J\u0006HV\u0012\u0004\u000f}\u0019R\u0004^[*N\nS\u0002\n}\u0014L\u0010J\f\u0011LP\u0012X";
        objectArray[81] = "\u0014\u001av@Z\u001d\u0012GvN=\u010d+\u001czAQEIBvSR";
        objectArray[82] = "29\u0006x\u001d.ld\u0004%f*n\u001e_e\u000b,B3CwfmjdZa\u001e37f\u0007\u001a";
        objectArray[83] = "d` \u0016\u001c?c3qN-\u01d7\u00058g\u000eB\u007fa,x\tDE";
        objectArray[84] = ";;\r\u001cU\u001af+\u0013X>\u001102\u0015\r[\u001d0%\u0006\u0004>\u001d0`\u0006\u0010\u0005\t,\"U`S\u00124%\u0004\n\u000e\u0002*ao";
        objectArray[85] = "3*g+=1+wdl[o4\u0011{)?b\u0015#z?6tOwf11c#v|o=\u000e";
        objectArray[86] = "|nU\u000b[\u0014z3U\u0005<2ChY\nPL!6U\u0018S";
        objectArray[87] = "MF\u0015_O\u0007K\u001b\u0015Q(\u055dr@\u0019^D_\u0010\u001e\u0015LG";
        objectArray[88] = "D(Wk]6E}\u000fm&'T Rmqt\u0004t\b\u0001W1Tv[}J+Dv";
        objectArray[89] = "uTP{Kes\tPu,\u018eJR\\z@=(\fPhC";
        objectArray[90] = "s\\mm1zu\u0001mcV\u03a9L\u000e:6hu|\u001ay;2";
        objectArray[91] = "x\u0005@[\u0001LxY\u0004Y\nt&G\u0014\u0003\u0002\u001d%=\u0012\b\u0007OyFC\u001f\u0003\u0018A";
        objectArray[92] = "V>?\u000f=\u0015Un\u007f\u0016\r\u0002Isg\u0011vo\tdiH\u007fSI?6\u0016\rVJld\u0018aWP2hu";
        objectArray[93] = "P?F['TPzzG)\u0001S/-\u0017pU\u000fyzN4PE,BNq";
        objectArray[94] = "\t4\u001c\u001fVF\u000fi\u001c\u00111\u016c6`\u0015\u0017MD\\=\u0005\t\t";
        objectArray[95] = "Y|\tH$~\u001fyNW3\u0004\u0001DI\u0014.9\u00009JW;\u007f\r";
        objectArray[96] = "8]F\u001d$.>\u0000F\u0013C\u0399\u0007[J\u001c/ve\u0005F\u000e,";
        objectArray[97] = "z\u0003M%z9y\n_)J$y\u0003]o63n7Qh6?r\u0003G\u0014%?z\u0011Yn(,t\u0010<)7;{TB{5:yl";
        objectArray[98] = "Uk,8\u0004?R}w}\u007fnVk-)(9\b7qt\u007fc[k;.\u0014fPgs";
        objectArray[99] = "\u007f\u0014Z\u000f\u00108yIZ\u0001w\u022c@\u0012V\u000e\u001b`\"LZ\u001c\u0018";
        objectArray[100] = "pv\u000f\u000f\u0016Fv+\u000f\u0001q\u0168O$XTOI\u007f0\u001bY\u0015";
        objectArray[101] = "{&\u000f\u0001U_}{\u000f\u000f2\\Du\u000e\b\t\u000e?$\u0019\f^";
        objectArray[102] = "J\u001f#&(ZCDs<\u0015W_\u0001\u0001\"iYN\fL\"%\tHM6!uIQ}";
        objectArray[103] = "psI,\u0001\u001fv.I\"f\u03ceO'D\u007f\u000f\u0006t3X=\\";
        objectArray[104] = "bD}6\u0003l;Br8\u007fsk_c+8c\u0002\u0007l6\u001ckgC##F\rbD}6\u0003l;Br8\u007f";
        objectArray[105] = "Tq\u0006R)L]&L\u0007\u0011\u0011J@FS!F\u001czO\u0004k\u0013$";
        objectArray[106] = "8wS\t=r?a\bLF#;wR\u0018\u0011tc \fLF.%cFO*v9aT";
        objectArray[107] = "\u0012\t\u0016t\u0001.UJ\u0000qq{\u0005\u000e\u001a.\u001dIQKBpO\u001e\u0013\u0016\u0003'\n%QI\u001fpq";
        objectArray[108] = "YAq\u001an`\bGv\u001c\u0004\u046be\u0014nVgh\u0000P!C=\u000eXUyI<p\nWxK\u0004";
        objectArray[109] = "\u000bt:K\u0005&\r):Eb\u01e34rhJ\b(]t5J\u0006";
        objectArray[110] = "OzNY\"\u0002HjL\t\u0018Q\\vqHuDUcGsuEJcY[CBKkPY\u0018CN5QXiD\u000ffM6";
        objectArray[111] = "\b:1\u007f\u0005\bZeg&YaV{2|\u0004\bU\u00014w\u0001Z\tze`\u0005\r1";
        objectArray[112] = "Y\u000f\u0010\u00181\r_R\u0010\u0016V\u0195f\t\u001c\u0019:U\u0004W\u0010\u000b9";
        objectArray[113] = "Z6\u0006!K_\\k\u0006/,\u026ce0\n @\u0007\u0007n\u00062C";
        objectArray[114] = "@(}%}mA}%#\u0006|P x#Q/\u0000t-OwjPvq3jp@v";
        objectArray[115] = "\u001c&7>L\u0007\u0002&\u007f.\"\b\u0014#'&N:Doz}\"\u000bIn=qX\b\u0019.$A";
        objectArray[116] = "E'3U}`H/\"\\\u0003rE2%IDb,<2G84Wm%Co\fE'3U}`H/\"\\\u0003";
        objectArray[117] = "Z#+F\u001eo\\~+Hy\u01b7eq|\u001dG`Ue?\u0010\u001d";
        objectArray[118] = "D\u000b#XbsH\u0010'\u0019S//Hx\\1xW\u0016%^l\u0003\u0014\u0010%\u0000({JM']S";
        objectArray[119] = ";EhAK\u001dc\u0004j@*\nl\u0002JEN\u0018l~-FMXsBm\u001d\u0012\u0006\u0001";
        objectArray[120] = "\u0014\u0013\"\u0019Aj\u0012N\"\u0017&\u0545+\u0015.\u0018J2IK\"\nI";
        objectArray[121] = "%\u000f\u0003-S_#R\u0003#4\u0553\u001a\t\u000f,X\u0007xW\u0003>[";
        objectArray[122] = "k)i\u0002Z\u00162ajB\u0001/\u049a\u0013(E\u000bM5zz\u001a]\u0014i\u0013";
        objectArray[123] = "\u0002D\"2\u001aQ\u0004\u0019\"<}\u03d4=B.3\u0011\t_\u001c\"!\u0012";
        objectArray[124] = "5eQxdQ-8R?\u0002\u0001$}`de\u0005*LL|c\u00128\u0001P{nS91\u00178xVI";
        objectArray[125] = "U^W{Ld\r\u001fUz-\u01f8o\\QtGq\u0003]K*K\u001cR\u0018Ny\u0015b\u0000\u001aO{-";
        objectArray[126] = "o-f\u0001XA;\"6W8G35\u0013W^W3-<ST<g3:TUPf)dX8\u0001#,7\u0006FS!-5>";
        objectArray[127] = "tiHGh)ji\u0000W\u0006&|lX_j\u0014.+\u0001\b7ChsY[9~ttV\u0000\u0006";
        objectArray[128] = "98\u0018\u0004\bE?e\u0018\no\u048b\u0006>\u0014\u0005\u0003\u001dd`\u0018\u0017\u0000";
        objectArray[129] = ":R@PMm<\u000f@^*\u03f8\u0005TLQF5g\n@CE";
        objectArray[130] = "\u0015?xr\u0005i\u0013bx|b\u0462*9ts\u000e1Hgxa\r";
        objectArray[131] = "M` \u0006\u0005RM%\u001c\u0019\u0013\u0017CxgtS\u0000M!nH\u0013[\u0012\u007f\u001cM\u0010\b@qpL\nVL\u001c";
        objectArray[132] = "KI\u000f\b@hM\u0014\u000f\u0006'\u0404tO\u0003\tK0\u0016\u0011\u000f\u001bH";
        objectArray[133] = "8gB$\u0001Q>:B*f\u03c3\u0007aN%\n\te?B7\t";
        objectArray[134] = ")L\u000e\u000bw\u001b7LF\u001b\u0019\u0014!I\u001e\u0013u&r\rGJ\u0019\u00004TE\u0019e\u001d.DEt \u000b._\u0013\u0018!\u0011pS~";
        objectArray[135] = "4\u00031Rp62^1\\\u0017\u02d1\u000b\u0005=S{ni[1Ax";
        objectArray[136] = "\u001e^QPA\u001a\u0018\u0003Q^&\u0529!X]QJBC\u0006QCI";
        objectArray[137] = "!:\u0005Hs\fy{\u0007I\u0012\u03af\u001b8\u0003Gx\u0019w9\u0019\u0019tt";
        objectArray[138] = "\u000e<\u000b1A,\ba\u000b?&\u03f21:\u00070JtSd\u000b\"I";
        objectArray[139] = "\u0018\r\u0010L\u0001-\u001eP\u0010Bf\u04c6'\u000b\u001cM\nuEU\u0010_\t";
        objectArray[140] = "\u0019gI vs\u001f:I.\u0011\u0251&3@(mqLnP6)";
        objectArray[141] = "E$\u0016$`\bCy\u0016*\u0007\u02c8zp\u001bwn\u0011Ad\u00075=";
        objectArray[142] = "1\u0010=nj\u000b.Qa8R\n,\u0011\u0001<.\f;\u000b\u000586\f,mb;5L3Q\"`j\u0012AP&4=I?\u0002$5?q";
        objectArray[143] = "FE\u0012v&x\u001fC\u001dxZwB]\u0018z\u0004pBG\u001c\u0006fkVY\u0017c\"$C\u0003q";
        objectArray[144] = "i7\r&'7nv^:I)y4i=3'r'2z*xv3J$wz+H";
        objectArray[145] = "\u0016+\u001b4nB\u0011xJl_\u04e6wvT.f[\u0012mG7!8";
        objectArray[146] = "\u0018>*A<:\u001f(q\u0004Gk\u001b>+P\u0010<Ciu\u0002Gf\u0016>=W,c\u001d2u";
        objectArray[147] = "[_f-\f!DQu&m>]\u0002n0:i\u0003U6\\\b)L\u0010d6\u0016)\u0004\u0000";
        objectArray[148] = "t\u0000rV\fCr]rXk\u0148K\u0006~W\u0007\u001b)XrE\u0004";
        objectArray[149] = "(i\u0002V~Ns?\u000f]z7~<\u0011`*MmQT\u0000{\u000etiT\\?\f\u007fQ";
        objectArray[150] = "x5f\u001b.*u=w\u0012P'w8S\u00034;|Dg\u00003})?6\u00177*\u0011";
        objectArray[151] = "\u0003X\fy\u0013E\u0005\u0005\fwt\u0275<^\u0000x\u0018\u001d^\u0000\fj\u001b";
        objectArray[152] = "L|qvp_\u001dzvp\u001a\u04f4p)n:yW\u0015m!/#1Mhy%\"O\u001fjx'\u001a";
        objectArray[153] = "My;j\u0005\u0004Rw(ad\u0010G57|\b\"\u0013ti#d\u0013\u001ax-+\u001e\u0010J84\u001b";
        objectArray[154] = "^\u001f\"\u0003i9XB\"\r\u000e\u03d2a\u0019.\u0002ba\u0003G\"\u0010a";
        objectArray[155] = "@c=\u000b_\rKr5\u000f9fmL\u001b\"c<@c=\u000b_\rKr5\u000f";
        objectArray[156] = "35v\b\u0001G5hv\u0006f\u055b\f3z\t\n\u001fnmv\u001b\t";
        objectArray[157] = "\u0011uY EH\u000e{J+$W\u0017(Q=s\u0000I}\bQXE\u0014>_7\u0019AO7";
        objectArray[158] = ",\u0003\f?;,+\u0015Wz@}/\u0003\r.\u0017*wTQy@p1\u0017\u0019y,(-\u0015\u000b";
        objectArray[159] = "h\u001a2F{\"oIc\u001eJ3\tKi\u001b#(2_uYpX";
        objectArray[160] = "\u007f0\u000f\u0003\u001e{x&TFe*|0\u000e\u00122}$gVNe'b$\u001aE\t\u007f~&\b";
        objectArray[161] = "$K5E\u0006\u001a'\u001bu\\6\u0005/\u0007dXZ7\u007fD?\u000e6\u0006rJ~\u000fL\u0005\"\ng?\n\u00122\u0018bZN]'B\u0004";
        objectArray[162] = "gp4$4m:v$qP\u051b\\v5v2/$(htoT";
        objectArray[163] = "K ,}\r\u000fM},sj\u0399t& |\u0006W\u0016x,n\u0005";
        objectArray[164] = ">N<P\fv\u007fJgYfu/N>L\nG{\rc\u001bfm=\r9E\u0017j|^%+_j X3G^p~T^\u0016\u001bu-\n D\u0019t/2";
        objectArray[165] = "Jwfr\u0017<L*f|p\u017duqjs\u001cd\u0017/fa\u001f";
        objectArray[166] = "c){[\u0018*dz*\u0003)\u050e\u0002x \u0006@ 9l<D\u0013P";
        objectArray[167] = "@xa3Z7F%a==\u018b\u007f~m2Qo\u001d a R";
        objectArray[168] = "vt\u000e[azp)\u000eU\u0006\u0557I&Y\u00008uy2\u001a\rb";
        objectArray[169] = "\u0017X\t!\u0000-I\u0005\u000b|{>K]K*\u001a3W;I:\u001b<\u0016BG|Bn,\u0002M!\u00118@\u0003W\u007f\u001dU";
        objectArray[170] = "#\u0015\u0019\u0004_9%H\u0019\n89\u001c\u001c\f\u0001C)cW\u0014\u0011FP,R\u001d\u0015A/gJ\r\u00108";
        objectArray[171] = "m\u0007ABJRkZAL-\u024cR\u0001MCA\n0_AQB";
        objectArray[172] = ":(Ls~qk.Ku\u0014b\u0006&]sfp>&\u0018O";
        objectArray[173] = "\u0017)(\u001f\u0019o\u0011t(\u0011~\u01b9({\u007fD@`\u0018o<I\u001a";
        objectArray[174] = "0I|m\u0006>6\u0014|ca\u00bd\u000f\u001due\u001d<e@e{Y";
        objectArray[175] = "-.lS&sq?hPGw!^2\n+c+/-\u00048h";
        Object[] objectArray2 = objectArray;
        objectArray[176] = "\u001b\u0015v7~S\u001cF'oO\u0499zD-j&YAP1(u)";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = NoRender.C(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                NoRender.k[n] = clazz = Class.forName(NoRender.l[n]);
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
        Field field = NoRender.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = NoRender.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = NoRender.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = NoRender.l[n];
            int n2 = string.indexOf(8);
            Class clazz = NoRender.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NoRender.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NoRender.o(clazz3, string2, clazz2)) != null) {
                    NoRender.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NoRender.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NoRender.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NoRender.D(134485913759780L, 0L);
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
        Method method = NoRender.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = NoRender.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = NoRender.C(l, l2);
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
                String string2 = NoRender.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = NoRender.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NoRender.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NoRender.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        NoRender.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NoRender.D(134485913759780L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NoRender.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NoRender.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NoRender.D(134485913759780L, 0L);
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
            if (c == 'r' || c == '\u00ff' || c == '\u00a4' || c == '\u00ea') {
                field = NoRender.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'r' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ff' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = NoRender.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'C' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = NoRender.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/NoRender" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(NoRender.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(NoRender.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(NoRender.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

