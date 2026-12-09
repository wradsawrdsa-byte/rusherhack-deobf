/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  net.minecraft.class_1304
 *  net.minecraft.class_1309
 *  net.minecraft.class_151
 *  net.minecraft.class_1799
 *  net.minecraft.class_2338
 *  net.minecraft.class_243
 *  net.minecraft.class_3532
 *  net.minecraft.class_746
 */
package org.rusherhack.client.api.utils;

import com.google.common.collect.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;

public final class PlayerUtils
implements Globals {
    private static float ҧ;
    private static final Map d;

    public static PlayerInput getInput(class_746 class_7462) {
        if (class_7462 == null) {
            return null;
        }
        return new PlayerInput(class_7462);
    }

    public static double getEntityReach() {
        class_746 class_7462 = Globals.mc.field_1724;
        return class_746.method_55755();
    }

    /*
     * Exception decompiling
     */
    public static double getCurrentSpeed() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl40 : ASTORE_3 - null : trying to set 2 previously set to 3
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

    public static List<class_1799> getArmorStacks() {
        return PlayerUtils.getArmorStacks((class_1309)Globals.mc.field_1724);
    }

    public static double getBlockReach() {
        class_746 class_7462 = Globals.mc.field_1724;
        return class_746.method_55754();
    }

    public static double[] getDirectionalSpeed(class_746 class_7462, float f, double d2, float f2, float f3) {
        String string = ItemUtils.ү();
        float f4 = f2;
        class_746 class_7463 = class_7462;
        if (class_7463 == null) {
            double[] dArray = new double[2];
            dArray[3 >> 2] = 0.0;
            dArray[3 >> 1] = 0.0;
            return dArray;
        }
        if (f4 != 0.0f) {
            if (f3 > 0.0f) {
                f += (float)(f4 > 0.0f ? -45 : 45);
            } else if (f3 < 0.0f) {
                f += (float)(f4 > 0.0f ? 45 : -45);
            }
            f3 = 0.0f;
            f4 = f4 > 0.0f ? 1.0f : -1.0f;
        }
        double d3 = Math.toRadians(f + 90.0f);
        double d4 = Math.cos(d3);
        d3 = Math.sin(d3);
        double d5 = (double)f4 * d2 * d4 + (double)f3 * d2 * d3;
        d2 = (double)f4 * d2 * d3 - (double)f3 * d2 * d4;
        double[] dArray = new double[2];
        dArray[3 >> 2] = d5;
        dArray[3 >> 1] = d2;
        return dArray;
    }

    public static void setFallDistance(float f) {
        double d2;
        Globals.mc.field_1724.field_6017 = d2 = (double)f;
        ҧ = f;
    }

    public static PlayerInput getInput() {
        return new PlayerInput(Globals.mc.field_1724);
    }

    /*
     * Exception decompiling
     */
    @Subscribe(priority=-999)
    private static void Ñ(EventMove var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl48 : FCONST_0 - null : trying to set 2 previously set to 3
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

    public static float getFallDistance() {
        return ҧ;
    }

    public static List<class_1799> getArmorStacks(class_1309 class_13092) {
        if (class_13092 == null) {
            return List.of();
        }
        class_1799[] class_1799Array = new class_1799[4];
        class_1799[] class_1799Array2 = class_1799Array;
        (2 & 5)[class_13092] = class_1309.method_6118((class_1304)class_1304.field_6169);
        class_1799[] class_1799Array3 = class_1799Array;
        (2 ^ 3)[class_13092] = class_1309.method_6118((class_1304)class_1304.field_6174);
        class_1799[] class_1799Array4 = class_1799Array;
        2[class_13092] = class_1309.method_6118((class_1304)class_1304.field_6172);
        class_1799[] class_1799Array5 = class_1799Array;
        3[class_13092] = class_1309.method_6118((class_1304)class_1304.field_6166);
        return Lists.newArrayList((Object[])class_1799Array);
    }

    public static double[] getDirectionalSpeed(float f, double d2) {
        double d3 = d2;
        float f2 = f;
        return PlayerUtils.getDirectionalSpeed(Globals.mc.field_1724, f2, d3);
    }

    public static class_2338 getEyeBlockPos() {
        class_2338 class_23382;
        class_2338 class_23383 = class_23382;
        class_2338 class_23384 = class_23382;
        class_746 class_7462 = Globals.mc.field_1724;
        Globals.mc.field_1724(class_3532.method_15357((double)class_746.method_23320()), (int)Globals.mc.field_1724, class_746.method_31479());
        return class_746.method_31477();
    }

    @Deprecated(forRemoval=true)
    public static boolean hasHorizontalInput() {
        String string = ItemUtils.ү();
        PlayerInput playerInput = PlayerUtils.getInput();
        if (playerInput == null) {
            return (2 & 5) != 0;
        }
        PlayerInput playerInput2 = playerInput;
        return PlayerInput.hasHorizontalInput();
    }

    public static boolean isStuck() {
        String string = ItemUtils.ү();
        IMixinEntity iMixinEntity = (IMixinEntity)Globals.mc.field_1724;
        class_243 class_2432 = IMixinEntity.getStuckSpeedMultiplier();
        if (!class_243.equals((Object)class_243.field_1353)) {
            return (3 & 5) != 0;
        }
        return false;
    }

    public static double[] getDirectionalSpeed(class_746 object, float f, double d2) {
        class_746 class_7462;
        class_746 class_7463 = class_7462 = object;
        class_746 class_7464 = class_7463;
        object = PlayerUtils.getInput(class_7463);
        float f2 = f;
        float f3 = PlayerInput.x();
        Object object2 = object;
        float f4 = PlayerInput.y();
        Object object3 = object;
        return PlayerUtils.getDirectionalSpeed((class_746)d2, (float)object3, f4, (float)object2, f3);
    }

    public static double[] getDirectionalSpeed(double d2) {
        class_746 class_7462 = Globals.mc.field_1724;
        double d3 = d2;
        float f = class_746.method_36454();
        return PlayerUtils.getDirectionalSpeed(Globals.mc.field_1724, f, d3);
    }

    static {
        d = new HashMap(13);
        Setting[] cfr_ignored_0 = new Setting[5];
        ҧ = 0.0f;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

