/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.IdentifierException
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Position
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.util.Mth
 *  net.minecraft.world.phys.shapes.CollisionContext
 *  net.minecraft.class_3959$class_242
 *  net.minecraft.class_3959$class_3960
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.player.LocalPlayer
 */
package org.rusherhack.client.impl;

import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.player.EventTravel;
import org.rusherhack.client.api.events.render.EventRenderEntity$State;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.impl.C_0584;
import org.rusherhack.client.member_0446;
import org.rusherhack.client.member_045F005F0030;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class RotationManagerImpl
implements IRotationManager,
Globals {
    private boolean Rusherhack$42;
    private float member_053A;
    private boolean C_043C;
    private float PopupWindow$5;
    private boolean Rusherhack$6;
    private float TextHudElementImpl;
    public float C_0473;
    private float C_0167;
    private boolean RusherhackImpl5;
    public float Module_B413A4;
    private boolean C_0254;
    public float C_0171;
    private long Renderer3DImpl;
    public float C_0201;
    private static int EventCancellableImpl2;

    public boolean Rusherhack$47() {
        int n = RotationManagerImpl.C_0122();
        if (this.C_043C || this.C_0254) {
            return true;
        }
        return false;
    }

    @Override
    public void updateRotation(float f, float f2, float f3) {
        boolean bl;
        long l;
        float f4;
        float f5;
        float f6;
        RotationManagerImpl member_0155;
        float f7;
        float f8;
        float f9;
        RotationManagerImpl local_01550032;
        int n = RotationManagerImpl.RusherhackImpl38();
        RotationManagerImpl local_01550033 = local_01550032 = this;
        local_01550032.TextHudElementImpl = f9 = Mth.f((float)f);
        local_01550033.PopupWindow$5 = f8 = Mth.f((float)f2);
        f = local_01550032.member_053A;
        f2 = local_01550033.C_0167;
        float f10 = Mth.degreesDifference((float)Mth.f((float)local_01550033.member_053A), (float)local_01550032.TextHudElementImpl);
        if (f7 > 0.0f) {
            f += Math.min(f10, f3);
            member_0155 = local_01550032;
        } else {
            if (f10 < 0.0f) {
                f += Math.max(f10, -f3);
            }
            member_0155 = local_01550032;
        }
        f10 = Mth.degreesDifference((float)Mth.f((float)member_0155.C_0167), (float)local_01550032.PopupWindow$5);
        if (f6 > 0.0f) {
            f2 += Math.min(f10, f3);
            v4 = local_01550032;
        } else {
            if (f10 < 0.0f) {
                f2 += Math.max(f10, -f3);
            }
            v4 = local_01550032;
        }
        v4.C_0201 = f5 = f;
        RotationManagerImpl local_01550034 = local_01550032;
        RotationManagerImpl local_01550035 = local_01550032;
        local_01550035.C_0473 = f4 = f2;
        int n2 = 3 >> 1;
        local_01550032.RusherhackImpl5 = n2;
        local_01550035.Renderer3DImpl = l = System.currentTimeMillis();
        local_01550032.C_043C = bl = RotationManagerImpl.C_01F9();
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void member_0409(EventInputTick var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl421 : RETURN - null : trying to set 10 previously set to 5
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    /*
     * Exception decompiling
     */
    public void Rusherhack$132(Vec3 var1, BlockPos var2, Direction var3, float var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl157 : FLOAD_0 - null : trying to set 10 previously set to 7
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    /*
     * Exception decompiling
     */
    @Subscribe(priority=-999)
    private void member_021E(EventPlayerUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl94 : ICONST_1 - null : trying to set 6 previously set to 8
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    @Override
    public void updateRotation(BlockPos class_23382, Direction class_23502, float f) {
        RotationManagerImpl member_0155 = local_01550032;
        LocalPlayer class_7462 = Globals.mc.player;
        RotationManagerImpl local_01550032 = LocalPlayer.bV();
        RotationManagerImpl local_01550033 = member_0155;
        float f2 = f;
        Direction class_23503 = class_23502;
        BlockPos class_23383 = class_23382;
        RotationManagerImpl.Rusherhack$132((Vec3)local_01550032, class_23383, class_23503, f2);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void updateRotation(BlockHitResult var1, float var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl55 : CHECKCAST - null : trying to set 3 previously set to 5
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    @Override
    public void updateRotation(Entity object, float f) {
        Object object2;
        RotationManagerImpl member_0155 = object2;
        object2 = object;
        object = member_0155;
        boolean bl = 5 >> 2;
        object2 = RotationUtils.getRotations(member_0446.Module_0FEF57((Entity)object2, bl));
        Object object3 = object;
        RotationManagerImpl.updateRotation((float)object2[2 & 5], (float)object2[3 & 5], f);
    }

    @Deprecated
    public boolean j(Entity class_12972, float f, float f2) {
        float f3 = f2;
        RotationManagerImpl member_0155 = this;
        float f4 = f3;
        float f5 = f;
        return member_0446.C_03CE(class_12972, f5, f4);
    }

    public BlockHitResult Module_CC6D98(BlockPos class_23382, float f, float f2) {
        RotationManagerImpl member_0155 = local_01550032;
        LocalPlayer class_7462 = Globals.mc.player;
        RotationManagerImpl local_01550032 = LocalPlayer.bV();
        RotationManagerImpl local_01550033 = member_0155;
        float f3 = f2;
        float f4 = f;
        BlockPos class_23383 = class_23382;
        return RotationManagerImpl.C_0407((Vec3)local_01550032, class_23383, f4, f3);
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.ALL, priority=-999)
    private void member_0394(EventPacket$Send var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl75 : ALOAD - null : trying to set 4 previously set to 6
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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
    private void Rusherhack$38(EventPacket$Receive object) {
        int n = RotationManagerImpl.C_0122();
        RotationManagerImpl member_0155 = class_25962;
        Packet<?> class_25962 = object;
        object = member_0155;
        Packet<?> class_25963 = class_25962;
        class_25962 = EventPacket.getPacket();
        if (class_25962 instanceof ClientboundPlayerPositionPacket) {
            ClientboundPlayerPositionPacket cfr_ignored_0 = (ClientboundPlayerPositionPacket)class_25962;
            int n2 = 3 & 4;
            ((RotationManagerImpl)object).Rusherhack$42 = n2;
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean isLookingAt(BlockPos var1, Direction var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl32 : ICONST_1 - null : trying to set 2 previously set to 3
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    public boolean C_01F9() {
        BooleanSetting booleanSetting = C_0584.RusherhackImpl31.member_04AF;
        Boolean bl = (Boolean)Setting.getValue();
        return Boolean.booleanValue();
    }

    @Override
    public BlockHitResult getLookRaycast(BlockPos object) {
        RotationManagerImpl member_0155 = local_01550032;
        RotationManagerImpl local_01550032 = object;
        Object object2 = object = member_0155;
        Object object3 = object2;
        float f = ((RotationManagerImpl)object2).C_0171;
        float f2 = ((RotationManagerImpl)object).Module_B413A4;
        return RotationManagerImpl.Module_CC6D98((BlockPos)local_01550032, f2, f);
    }

    /*
     * Exception decompiling
     */
    @Subscribe(priority=-999)
    private void l(EventTravel var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl86 : RETURN - null : trying to set 1 previously set to 3
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    @Override
    public boolean isLookingAt(Entity object) {
        RotationManagerImpl member_0155 = local_01550032;
        RotationManagerImpl local_01550032 = object;
        Object object2 = object = member_0155;
        Object object3 = object2;
        float f = ((RotationManagerImpl)object2).C_0171;
        float f2 = ((RotationManagerImpl)object).Module_B413A4;
        return RotationManagerImpl.j((Entity)local_01550032, f2, f);
    }

    public RotationManagerImpl() {
        long l;
        RotationManagerImpl.RusherhackImpl38();
        RotationManagerImpl member_0155 = this;
        RotationManagerImpl local_01550032 = this;
        RotationManagerImpl local_01550033 = this;
        int n = 2 & 5;
        local_01550033.RusherhackImpl5 = n;
        int n2 = 3 >> 2;
        local_01550033.Rusherhack$6 = n2;
        local_01550032.Renderer3DImpl = l = 0L;
        int n3 = 3 & 4;
        local_01550032.Rusherhack$42 = n3;
        int n4 = n3;
        member_0155.C_043C = n4;
        int n5 = 3 >> 2;
        member_0155.C_0254 = n5;
        EventBus eventBus = member_045F005F0030.Rusherhack$109;
        EventBus.subscribe(this);
    }

    private BlockHitResult C_0407(Vec3 VanillaChestLoot, BlockPos class_23382, float f, float f2) {
        int n = RotationManagerImpl.RusherhackImpl38();
        float f3 = f;
        RotationManagerImpl member_0155 = this;
        Vec3 PlayerWallHeadBlock = VanillaChestLoot;
        Vec3 VanillaEntityLoot = PlayerWallHeadBlock;
        Vec3 PlayerHeadBlock = Vec3.directionFromRotation((float)f2, (float)f3);
        Vec3 PoweredBlock = PlayerWallHeadBlock;
        Vec3 VanillaFishingLoot = PlayerWallHeadBlock;
        Vec3 LootTableProvider = Vec3.e((Vec3)Vec3.scale((double)Vec3.distanceTo((Vec3)Vec3.atCenterOf((Vec3i)((Vec3i)class_23382)))));
        BlockPos class_23383 = class_23382;
        CollisionContext class_37262 = CollisionContext.a((Entity)((Entity)Globals.mc.player));
        ClipContext.class_242 BlockListReport = ClipContext.class_242.NONE;
        ClipContext.class_3960 class_39602 = ClipContext.class_3960.OUTLINE;
        BlockPos class_23384 = class_23383;
        ClientLevel NarrationElementOutput = Globals.mc.level;
        BlockState class_26802 = ClientLevel.getBlockState((BlockPos)class_23383);
        class_23382 = member_0446.member_03CC(LootTableProvider, (Vec3)class_23384, (BlockPos)NarrationElementOutput, class_26802, class_39602, BlockListReport, class_37262);
        if (class_23382 == null) {
            Vec3 PotatoBlock = VanillaChestLoot;
            Vec3 class_24310 = LootTableProvider;
            BlockPos class_23385 = BlockPos.containing((Position)((Position)class_24310));
            Direction class_23502 = Direction.getApproximateNearest((Vec3)Vec3.d((Vec3)LootTableProvider));
            return BlockHitResult.miss((Vec3)class_24310, (Direction)class_23502, (BlockPos)class_23385);
        }
        return class_23382;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void EventImpl6(EventRenderEntity$State var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl50 : RETURN - null : trying to set 2 previously set to 3
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    public boolean ArgImpl12() {
        int n = RotationManagerImpl.RusherhackImpl38();
        if (this.RusherhackImpl5 || this.Rusherhack$6) {
            return true;
        }
        return false;
    }

    @Subscribe(priority=1000, stage=Stage.PRE)
    private void Rusherhack$103(EventUpdate object) {
        boolean bl;
        boolean bl2;
        RotationManagerImpl member_0155 = object2;
        Object object2 = object;
        Object object3 = object = member_0155;
        ((RotationManagerImpl)object3).Rusherhack$6 = bl2 = ((RotationManagerImpl)object).RusherhackImpl5;
        int n = 5 >> 3;
        ((RotationManagerImpl)object3).Rusherhack$42 = n;
        int n2 = n;
        ((RotationManagerImpl)object3).RusherhackImpl5 = n2;
        ((RotationManagerImpl)object).C_0254 = bl = ((RotationManagerImpl)object).C_043C;
        int n3 = 3 ^ 3;
        ((RotationManagerImpl)object).C_043C = n3;
    }

    public static void ListView$3(int n) {
        EventCancellableImpl2 = n;
    }

    public static int C_0122() {
        return EventCancellableImpl2;
    }

    public static int RusherhackImpl38() {
        int n = RotationManagerImpl.C_0122();
        if (n == 0) {
            return 45;
        }
        return 0;
    }

    static {
        if (RotationManagerImpl.C_0122() == 0) {
            RotationManagerImpl.ListView$3(99);
        }
    }

    private static IdentifierException elementCodec(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }
}

