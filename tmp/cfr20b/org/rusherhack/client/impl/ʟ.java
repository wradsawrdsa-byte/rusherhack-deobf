/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_151
 *  net.minecraft.class_1922
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_243
 *  net.minecraft.class_2680
 *  net.minecraft.class_638
 *  net.minecraft.class_746
 *  org.rusherhack.client.api.Globals
 *  org.rusherhack.client.api.events.client.EventTimerSpeed
 *  org.rusherhack.client.api.events.network.EventPacket$Receive
 *  org.rusherhack.client.api.events.network.EventPacket$Send
 *  org.rusherhack.client.api.events.player.EventMove
 *  org.rusherhack.client.api.events.player.EventPlayerUpdate
 *  org.rusherhack.client.api.feature.module.Module
 *  org.rusherhack.client.api.feature.module.ModuleCategory
 *  org.rusherhack.client.api.feature.module.ToggleableModule
 *  org.rusherhack.client.api.utils.InputBuilder
 *  org.rusherhack.client.api.utils.objects.PlayerInput
 *  org.rusherhack.client.api.utils.objects.Scrollbar
 *  org.rusherhack.client.impl.Ű
 *  org.rusherhack.client.impl.Ȫ
 *  org.rusherhack.core.event.subscribe.Subscribe
 *  org.rusherhack.core.setting.BooleanSetting
 *  org.rusherhack.core.setting.EnumSetting
 *  org.rusherhack.core.setting.NumberSetting
 *  org.rusherhack.core.setting.Setting
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_638;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventTimerSpeed;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.Ű;
import org.rusherhack.client.impl.Ȫ;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class ʟ
extends ToggleableModule {
    private int ş;
    private double Ą;
    public static ʟ Ň;
    private final BooleanSetting Ơ;
    public static boolean ȝ;
    private final BooleanSetting ɏ;
    public final EnumSetting<Ȫ> ɇ;
    private final BooleanSetting ˡ;
    private final BooleanSetting Ɵ;
    private int ң;
    private float ӻ;
    private final NumberSetting<Float> ι;
    private double ó;
    private final BooleanSetting ɕ;
    private boolean C;
    private static final Map e;

    /*
     * Exception decompiling
     */
    public double b() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl62 : DLOAD - null : trying to set 1 previously set to 3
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
    @Subscribe
    private void բ(EventPlayerUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl140 : RETURN - null : trying to set 7 previously set to 9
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
    @Subscribe
    private void ʆ(EventPacket.Send var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl91 : RETURN - null : trying to set 3 previously set to 7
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
    private static /* synthetic */ boolean lambda$onMotionUpdate$5(class_1297 var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl42 : ICONST_0 - null : trying to set 1 previously set to 2
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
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

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void м(PlayerInput var1_2, EventMove var2_3, double var3_4) {
        block24: {
            block16: {
                block25: {
                    block22: {
                        block23: {
                            block19: {
                                block21: {
                                    block20: {
                                        block17: {
                                            block18: {
                                                block15: {
                                                    v0 = this;
                                                    this = var1_2 /* !! */ ;
                                                    var1_2 /* !! */  = v0;
                                                    v1 = this;
                                                    v2 = v1;
                                                    v3 = v1;
                                                    var0_1 = PlayerInput.y();
                                                    var8_5 = PlayerInput.x();
                                                    v4 = Ű.Ã();
                                                    var9_6 = class_746.method_36454();
                                                    var7_7 = Globals.mc.field_1724;
                                                    cfr_temp_0 = var0_1 - 0.0f;
                                                    v5 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                    if (var7_7 != null) {
                                                        if (v5 == false) {
                                                            cfr_temp_1 = var8_5 - 0.0f;
                                                            v5 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
                                                            if (var7_7 != null) {
                                                                if (v5 == false) {
                                                                    v6 = var2_3;
                                                                    v7 = v8;
                                                                    v9 = v8;
                                                                    EventMove.getMotion()(0.0, class_243.method_10214(), 0.0);
                                                                    EventMove.setMotion((class_243)((class_243)var2_3));
                                                                    return;
                                                                } else {
                                                                    ** GOTO lbl-1000
                                                                }
                                                            }
                                                        } else lbl-1000:
                                                        // 3 sources

                                                        {
                                                            v5 = (cfr_temp_2 = var0_1 - 0.0f) == 0.0f ? 0 : (cfr_temp_2 > 0.0f ? 1 : -1);
                                                        }
                                                    }
                                                    if (var7_7 == null) break block15;
                                                    if (v5 == false) break block16;
                                                    cfr_temp_3 = var8_5 - 1.0f;
                                                    v5 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 > 0.0f ? 1 : -1);
                                                }
                                                if (var7_7 == null) break block17;
                                                if (v5 < 0) break block18;
                                                v10 = var0_1;
                                                if (var7_7 != null) {
                                                    v10 = v10 > 0.0f ? -45.0f : 45.0f;
                                                }
                                                var9_6 += v10;
                                                var8_5 = 0.0f;
                                                v11 = var0_1;
                                                break block19;
                                            }
                                            v12 = var8_5;
                                            v13 = -1.0f;
                                            if (var7_7 == null) break block20;
                                            cfr_temp_4 = v12 - v13;
                                            v5 = cfr_temp_4 == 0.0f ? 0 : (cfr_temp_4 < 0.0f ? -1 : 1);
                                        }
                                        if (v5 > 0) break block21;
                                        v12 = var9_6;
                                        v13 = var0_1;
                                    }
                                    if (var7_7 != null) {
                                        v13 = v13 > 0.0f ? 45.0f : -45.0f;
                                    }
                                    var9_6 = v12 + v13;
                                    var8_5 = 0.0f;
                                }
                                v11 = var0_1;
                            }
                            v14 = (cfr_temp_5 = v11 - 0.0f) == 0.0f ? 0 : (cfr_temp_5 > 0.0f ? 1 : -1);
                            if (var7_7 == null) break block22;
                            if (v14 <= 0) break block23;
                            var0_1 = 1.0f;
                            v15 = var9_6;
                            break block24;
                        }
                        v16 = var0_1;
                        if (var7_7 == null) break block25;
                        cfr_temp_6 = v16 - 0.0f;
                        v14 = cfr_temp_6 == 0.0f ? 0 : (cfr_temp_6 < 0.0f ? -1 : 1);
                    }
                    if (v14 >= 0) break block16;
                    v16 = -1.0f;
                }
                var0_1 = v16;
            }
            v15 = var9_6;
        }
        var10_8 = Math.cos(Math.toRadians(v15 + 90.0f));
        var12_9 = Math.sin(Math.toRadians(var9_6 + 90.0f));
        var14_10 = (double)var0_1 * var3_4 * var10_8 + (double)var8_5 * var3_4 * var12_9;
        var3_4 = (double)var0_1 * var3_4 * var12_9 - (double)var8_5 * var3_4 * var10_8;
        v17 = var2_3;
        v18 = v19;
        v20 = v19;
        var2_3((double)EventMove.getMotion(), class_243.method_10214(), var3_4);
        EventMove.setMotion((class_243)((class_243)var14_10));
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void ʸ(EventPacket.Receive var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl95 : ICONST_5 - null : trying to set 6 previously set to 8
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
    public void onDisable() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl51 : RETURN - null : trying to set 2 previously set to 3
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
    @Subscribe
    private void ɪ(EventMove var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl428 : ALOAD - null : trying to set 28 previously set to 31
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

    public ʟ() {
        super(Scrollbar.$((String)"o>Y+X"), InputBuilder.$((String)"gYQLPZ\\D\t@AQ\tDEUPQ["), ModuleCategory.MOVEMENT);
        float f;
        int n;
        ʟ ʟ2 = this;
        this.ɇ = new EnumSetting(Scrollbar.$((String)"S*Y"), (Enum)Ȫ.STRAFE);
        ʟ ʟ3 = this;
        new BooleanSetting((String)InputBuilder.$((String)"g]F@W]"), (Boolean)Boolean.valueOf((3 ^ 3) != 0)).ɕ = BooleanSetting.setVisibility(() -> {
            EnumSetting<Ȫ> enumSetting = this.ɇ;
            Ȫ ȫ = (Ȫ)Setting.getValue();
            return Ȫ.equals((Object)Ȫ.STRAFE);
        });
        ʟ ʟ6 = this;
        ʟ6 = this;
        ʟ6 = ʟ6;
        new BooleanSetting((String)Scrollbar.$((String)"R\tN!I XH<U-H"), (Boolean)Boolean.valueOf((3 & 4) != 0)).Ơ = BooleanSetting.setVisibility(() -> {
            EnumSetting<Ȫ> enumSetting = this.ɇ;
            Ȫ ȫ = (Ȫ)Setting.getValue();
            return Ȫ.equals((Object)Ȫ.ON_GROUND);
        });
        ʟ ʟ9 = this;
        ʟ9 = this;
        ʟ9 = ʟ9;
        new NumberSetting((String)InputBuilder.$((String)"zDLQM"), (Number)Float.valueOf((float)5.0f), (Number)Float.valueOf((float)0.0f), (Number)Float.valueOf((float)10.0f)).ι = NumberSetting.setVisibility(() -> {
            EnumSetting<Ȫ> enumSetting = this.ɇ;
            Ȫ ȫ = (Ȫ)Setting.getValue();
            return Ȫ.equals((Object)Ȫ.VANILLA);
        });
        ʟ ʟ10 = this;
        boolean bl = 2 ^ 3;
        ʟ ʟ12 = this;
        ʟ12 = ʟ12;
        new BooleanSetting((String)Scrollbar.$((String)"h'Q+N"), (Boolean)Boolean.valueOf((boolean)bl)).ɏ = BooleanSetting.setVisibility(() -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl45 : ICONST_0 - null : trying to set 2 previously set to 4
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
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
        });
        ʟ ʟ13 = this;
        this.ˡ = new BooleanSetting(InputBuilder.$((String)"u\\@FgYF@Z]"), Boolean.valueOf((3 & 4) != 0));
        ʟ ʟ14 = this;
        new BooleanSetting((String)Scrollbar.$((String)"k/H+N"), (Boolean)Boolean.valueOf((boolean)(3 >> 2))).Ɵ = BooleanSetting.setVisibility(() -> {
            Setting[] settingArray = Ű.Ã();
            EnumSetting<Ȫ> enumSetting = this.ɇ;
            Ȫ ȫ = (Ȫ)Setting.getValue();
            if (!Ȫ.equals((Object)Ȫ.ENTITY)) {
                return (3 & 5) != 0;
            }
            return false;
        });
        ʟ ʟ17 = this;
        ʟ17 = ʟ17;
        ʟ17 = this;
        ʟ17.ş = n = 3 & 4;
        int n2 = 3 & 4;
        ʟ17.C = n2;
        ʟ15.ӻ = f = 1.0f;
        Ň = ʟ15;
        Setting[] settingArray = new Setting[7];
        settingArray[3 & 4] = this.ɇ;
        settingArray[3 & 5] = this.ɕ;
        settingArray[2] = this.Ơ;
        settingArray[3] = this.ι;
        settingArray[4] = this.ɏ;
        settingArray[5] = this.ˡ;
        settingArray[6] = this.Ɵ;
        Module.registerSettings((Setting[])settingArray);
    }

    static {
        e = new HashMap(13);
        ȝ = 3 ^ 3;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void м(EventTimerSpeed var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl21 : RETURN - null : trying to set 2 previously set to 3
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

    public void onEnable() {
        double d;
        double d2;
        int n;
        ʟ ʟ2 = this;
        ʟ ʟ3 = this;
        ʟ3.ң = n = 2;
        ȝ = 3 & 4;
        this.Ą = d2 = 0.0;
        ʟ3.ó = d = ʟ.b();
    }

    public String getMetadata() {
        EnumSetting<Ȫ> enumSetting = this.ɇ;
        return EnumSetting.getDisplayValue();
    }

    private boolean Ŝ(class_746 object) {
        Setting[] settingArray = Ű.Ã();
        ʟ ʟ2 = ʟ3;
        ʟ ʟ3 = object;
        object = ʟ2;
        if (ʟ3 == null) {
            return 5 >> 3;
        }
        ʟ ʟ4 = ʟ3;
        class_2338 class_23382 = class_746.method_24515();
        ʟ3 = class_2338.method_10086((int)2);
        class_638 class_6382 = Globals.mc.field_1687;
        class_2680 class_26802 = class_638.method_8320((class_2338)((class_2338)ʟ3));
        class_2350 class_23502 = class_2350.field_11033;
        ʟ ʟ5 = ʟ3;
        return class_2680.method_26206((class_1922)((class_1922)Globals.mc.field_1687), (class_2338)((class_2338)ʟ5), (class_2350)class_23502);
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
}

