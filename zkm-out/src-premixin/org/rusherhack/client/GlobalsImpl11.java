/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Position
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.class_239$class_240
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.util.Mth
 *  net.minecraft.world.phys.shapes.CollisionContext
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.class_3959$class_242
 *  net.minecraft.class_3959$class_3960
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.client.player.LocalPlayer
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.client.player.LocalPlayer;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.world.IMixinClipContext;

/*
 * Exception performing whole class GlobalsImpl11 ignored.
 */
public final class member_0446
implements Globals {
    private static final Int2ObjectMap<Vec3[]> Module_E56D34;
    private static int C_03E7;
    private static final Map d;

    /*
     * Exception decompiling
     */
    public static Vec3 Module_0FEF57(Entity var0, boolean var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl82 : ILOAD - null : trying to set 14 previously set to 7
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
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

    public static BlockHitResult C_03B6(ClipContext object) {
        ClipContext class_39592 = object;
        object = (IMixinClipContext)class_39592;
        ClipContext class_39593 = class_39592;
        Vec3 VanillaChestLoot = ClipContext.getFrom();
        ClipContext class_39594 = class_39592;
        Vec3 PlayerWallHeadBlock = ClipContext.getTo();
        Object object2 = object;
        CollisionContext class_37262 = IMixinClipContext.getCollisionContext();
        Object object3 = object;
        ClipContext.class_242 BlockListReport = IMixinClipContext.getFluid();
        Object object4 = object;
        return member_0446.Rusherhack$53((Vec3)IMixinClipContext.getBlock(), (Vec3)object4, (ClipContext.class_3960)BlockListReport, (ClipContext.class_242)object3, class_37262);
    }

    public static BlockHitResult Module_C30314(ClipContext object, Predicate<BlockPos> predicate) {
        ClipContext class_39593 = object;
        object = (IMixinClipContext)class_39593;
        ClipContext class_39594 = class_39593;
        Vec3 VanillaChestLoot = ClipContext.getFrom();
        ClipContext class_39595 = class_39593;
        Object object2 = object;
        Predicate<BlockPos> predicate2 = predicate;
        Function<ClipContext, BlockHitResult> function = class_39592 -> {
            ClipContext class_39593 = class_39592;
            Vec3 VanillaChestLoot = ClipContext.getFrom();
            Vec3 PlayerWallHeadBlock = ClipContext.getTo();
            return member_0446.member_014B((Vec3)class_39592, PlayerWallHeadBlock);
        };
        BiFunction<Object, Object, BlockHitResult> biFunction = (arg_0, arg_1) -> member_0446.lambda$wrap$0(predicate2, (IMixinClipContext)object2, class_39595, arg_0, arg_1);
        ClipContext class_39596 = class_39595;
        Vec3 PlayerWallHeadBlock = ClipContext.getTo();
        return (BlockHitResult)BlockGetter.traverseBlocks((Vec3)((Vec3)class_39593), (Vec3)PlayerWallHeadBlock, (Object)class_39596, biFunction, function);
    }

    /*
     * Exception decompiling
     */
    public static BlockHitResult member_03CC(Vec3 var0, Vec3 var1, BlockPos var2, BlockState var3, ClipContext.class_3960 var4, ClipContext.class_242 var5, CollisionContext var6) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl182 : DSTORE - null : trying to set 17 previously set to 15
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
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
    public static boolean disconnectCommand(BlockPos var0, Direction var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl104 : ILOAD - null : trying to set 5 previously set to 6
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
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

    private static Vec3 member_011E(Vec3 VanillaChestLoot, AABB HorizontalDirectionalBlock) {
        Vec3 PlayerWallHeadBlock = VanillaChestLoot;
        VanillaChestLoot = HorizontalDirectionalBlock;
        AABB InfestedBlock = HorizontalDirectionalBlock = PlayerWallHeadBlock;
        float f = Mth.a((float)((float)((Vec3)InfestedBlock).x), (float)((float)((AABB)VanillaChestLoot).minX), (float)((float)((AABB)VanillaChestLoot).maxX));
        float f2 = Mth.a((float)((float)((Vec3)InfestedBlock).y), (float)((float)((AABB)VanillaChestLoot).minY), (float)((float)((AABB)VanillaChestLoot).maxY));
        float f3 = Mth.a((float)((float)((Vec3)InfestedBlock).z), (float)((float)((AABB)VanillaChestLoot).minZ), (float)((float)((AABB)VanillaChestLoot).maxZ));
        return new Vec3((double)f, (double)f2, (double)f3);
    }

    /*
     * Exception decompiling
     */
    public static float member_039C(BlockPos var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl35 : INVOKESTATIC - null : trying to set 2 previously set to 3
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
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
    private static /* synthetic */ BlockHitResult lambda$raycast$0(Predicate var0, IMixinClipContext var1, ClipContext var2, ClipContext var3, BlockPos var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl43 : ALOAD_3 - null : trying to set 2 previously set to 3
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static boolean m(AABB HorizontalDirectionalBlock, float f, float f2) {
        AABB InfestedBlock;
        block3: {
            int n;
            block2: {
                InfestedBlock = HorizontalDirectionalBlock;
                int n2 = member_0446.Rusherhack$109();
                HorizontalDirectionalBlock = LocalPlayer.bV();
                LocalPlayer class_7462 = Globals.mc.player;
                AABB WritableRegistry = InfestedBlock;
                n = AABB.d((Vec3)((Vec3)HorizontalDirectionalBlock));
                if (class_7462 != false) break block2;
                if (n == 0) break block3;
                n = 4 ^ 5;
            }
            return n != 0;
        }
        AABB IceBlock = HorizontalDirectionalBlock;
        AABB JukeboxBlock = IceBlock;
        Vec3 VanillaChestLoot = Vec3.directionFromRotation((float)f2, (float)f);
        AABB BlockParticleOption = IceBlock;
        AABB IronBarsBlock = InfestedBlock;
        Vec3 PlayerWallHeadBlock = Vec3.e((Vec3)Vec3.scale((double)Vec3.distanceTo((Vec3)AABB.getCenter())));
        AABB class_23810 = InfestedBlock;
        Vec3 VanillaEntityLoot = PlayerWallHeadBlock;
        Optional optional = AABB.b((Vec3)((Vec3)HorizontalDirectionalBlock), (Vec3)VanillaEntityLoot);
        return Optional.isPresent();
    }

    /*
     * Exception decompiling
     */
    public static Vec3 Rusherhack$17(BlockPos var0, @Nullable Direction var1, boolean var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl178 : ILOAD - null : trying to set 32 previously set to 18
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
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

    public static BlockHitResult C_0271(Vec3 VanillaChestLoot, Vec3 PlayerWallHeadBlock, ClipContext.class_3960 class_39602, ClipContext.class_242 BlockListReport, Entity class_12972) {
        Vec3 VanillaEntityLoot = VanillaChestLoot;
        VanillaChestLoot = class_12972;
        class_12972 = VanillaEntityLoot;
        CollisionContext class_37262 = CollisionContext.a((Entity)((Entity)VanillaChestLoot));
        ClipContext.class_242 NetherPortalBlock = BlockListReport;
        ClipContext.class_3960 class_39603 = class_39602;
        Vec3 PlayerHeadBlock = PlayerWallHeadBlock;
        return member_0446.Rusherhack$53((Vec3)class_12972, PlayerHeadBlock, class_39603, NetherPortalBlock, class_37262);
    }

    /*
     * Exception decompiling
     */
    public static BlockHitResult Rusherhack$53(Vec3 var0, Vec3 var1, ClipContext.class_3960 var2, ClipContext.class_242 var3, CollisionContext var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl304 : DCONST_1 - null : trying to set 12 previously set to 6
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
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

    private static int member_03A1(AABB HorizontalDirectionalBlock, double d2) {
        AABB InfestedBlock;
        AABB WritableRegistry = InfestedBlock = HorizontalDirectionalBlock;
        Object object = Double.hashCode(AABB.getXsize());
        int n = 31 * object;
        object = InfestedBlock + Double.hashCode(AABB.getYsize());
        int n2 = 31 * object;
        object = InfestedBlock + Double.hashCode(AABB.getZsize());
        object = 31 * object + Double.hashCode(d2);
        return object;
    }

    static {
        d = new HashMap(13);
        member_0446.EventImpl6(67);
        Module_E56D34 = new Int2ObjectOpenHashMap();
    }

    @Deprecated
    public static boolean Render$21(Vec3 VanillaChestLoot) {
        ClipContext class_39592;
        ClipContext class_39593 = class_39592;
        Globals.mc.player(LocalPlayer.bV(), VanillaChestLoot, ClipContext.class_3960.OUTLINE, ClipContext.class_242.NONE, (Entity)Globals.mc.player);
        BlockHitResult class_39652 = member_0446.C_03B6(class_39592);
        if (BlockHitResult.getType() != HitResult.class_240.MISS) {
            return (2 ^ 3) != 0;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    @Deprecated
    public static boolean member_01E8(BlockPos var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl82 : ICONST_1 - null : trying to set 5 previously set to 7
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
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
    public static Vec3 RusherhackImpl11(BlockPos var0, @Nullable Direction var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl35 : INVOKESTATIC - null : trying to set 2 previously set to 3
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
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

    private static BlockHitResult member_014B(Vec3 VanillaChestLoot, Vec3 PlayerWallHeadBlock) {
        Vec3 VanillaEntityLoot = VanillaChestLoot;
        VanillaChestLoot = PlayerWallHeadBlock;
        Vec3 PlayerHeadBlock = PlayerWallHeadBlock = VanillaEntityLoot;
        Vec3 PoweredBlock = VanillaChestLoot;
        BlockPos class_23382 = BlockPos.containing((Position)((Position)PoweredBlock));
        Direction class_23502 = Direction.getApproximateNearest((Vec3)Vec3.d((Vec3)VanillaChestLoot));
        return BlockHitResult.miss((Vec3)PoweredBlock, (Direction)class_23502, (BlockPos)class_23382);
    }

    private static /* synthetic */ double lambda$getSamplePoints$2(Vec3 VanillaChestLoot, Vec3 PlayerWallHeadBlock) {
        Vec3 VanillaEntityLoot = VanillaChestLoot;
        VanillaChestLoot = PlayerWallHeadBlock;
        PlayerWallHeadBlock = VanillaEntityLoot;
        Vec3 PlayerHeadBlock = VanillaChestLoot;
        return Vec3.g((Vec3)PlayerWallHeadBlock);
    }

    private static float C_0578(AABB HorizontalDirectionalBlock) {
        LocalPlayer class_7462 = Globals.mc.player;
        Vec3 VanillaChestLoot = LocalPlayer.bV();
        Vec3 PlayerWallHeadBlock = VanillaChestLoot;
        AABB InfestedBlock = HorizontalDirectionalBlock;
        return (float)Vec3.distanceTo((Vec3)member_0446.member_011E(VanillaChestLoot, InfestedBlock));
    }

    /*
     * Exception decompiling
     */
    public static Vec3[] member_01BF(AABB var0, double var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl211 : DCONST_1 - null : trying to set 4 previously set to 3
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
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

    public static boolean C_03CE(Entity class_12972, float f, float f2) {
        Entity class_12973;
        float f3 = f2;
        Entity class_12974 = class_12973 = class_12972;
        float f4 = f3;
        float f5 = f;
        return member_0446.m(Entity.getBoundingBox(), f5, f4);
    }

    public static float JsonConfigurationImpl(Entity class_12972) {
        Entity class_12973 = class_12972;
        return member_0446.C_0578(Entity.getBoundingBox());
    }

    /*
     * Exception decompiling
     */
    public static boolean B(BlockPos var0, float var1, float var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl25 : GETSTATIC - null : trying to set 1 previously set to 2
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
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

    public static void EventImpl6(int n) {
        C_03E7 = n;
    }

    public static int Rusherhack$9() {
        return C_03E7;
    }

    public static int Rusherhack$109() {
        int n = member_0446.Rusherhack$9();
        if (n == 0) {
            return 24;
        }
        return 0;
    }

    private static MatchException keyCodec(MatchException matchException) {
        return matchException;
    }

    private static /* synthetic */ BlockHitResult lambda$wrap$0(Predicate predicate, IMixinClipContext iMixinClipContext, ClipContext class_39592, Object object, Object object2) {
        return member_0446.lambda$raycast$0(predicate, iMixinClipContext, class_39592, (ClipContext)object, (BlockPos)object2);
    }

    private static /* synthetic */ double lambda$wrap$1(Vec3 VanillaChestLoot, Object object) {
        return member_0446.lambda$getSamplePoints$2(VanillaChestLoot, (Vec3)object);
    }
}

