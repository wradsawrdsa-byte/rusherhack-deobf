/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_151
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_2374
 *  net.minecraft.class_2382
 *  net.minecraft.class_243
 *  net.minecraft.class_2596
 *  net.minecraft.class_2680
 *  net.minecraft.class_2708
 *  net.minecraft.class_3532
 *  net.minecraft.class_3726
 *  net.minecraft.class_3959$class_242
 *  net.minecraft.class_3959$class_3960
 *  net.minecraft.class_3965
 *  net.minecraft.class_638
 *  net.minecraft.class_746
 */
package org.rusherhack.client.impl;

import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2374;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2680;
import net.minecraft.class_2708;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;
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
import org.rusherhack.client.impl.Ք;
import org.rusherhack.client.ц;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class Ŕ
implements IRotationManager,
Globals {
    private boolean ȉ;
    private float Ժ;
    private boolean м;
    private float ҋ;
    private boolean Ə;
    private float Ӝ;
    public float ѳ;
    private float ŧ;
    private boolean Ѵ;
    public float ɓ;
    private boolean ɔ;
    public float ű;
    private long ϋ;
    public float ȁ;
    private static int Ԑ;

    public boolean Ί() {
        int n = Ŕ.Ģ();
        if (this.м || this.ɔ) {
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
        Ŕ ŕ;
        float f7;
        float f8;
        float f9;
        Ŕ ŕ2;
        int n = Ŕ.Ω();
        Ŕ ŕ3 = ŕ2 = this;
        ŕ2.Ӝ = f9 = class_3532.method_15393((float)f);
        ŕ3.ҋ = f8 = class_3532.method_15393((float)f2);
        f = ŕ2.Ժ;
        f2 = ŕ3.ŧ;
        float f10 = class_3532.method_15381((float)class_3532.method_15393((float)ŕ3.Ժ), (float)ŕ2.Ӝ);
        if (f7 > 0.0f) {
            f += Math.min(f10, f3);
            ŕ = ŕ2;
        } else {
            if (f10 < 0.0f) {
                f += Math.max(f10, -f3);
            }
            ŕ = ŕ2;
        }
        f10 = class_3532.method_15381((float)class_3532.method_15393((float)ŕ.ŧ), (float)ŕ2.ҋ);
        if (f6 > 0.0f) {
            f2 += Math.min(f10, f3);
            v4 = ŕ2;
        } else {
            if (f10 < 0.0f) {
                f2 += Math.max(f10, -f3);
            }
            v4 = ŕ2;
        }
        v4.ȁ = f5 = f;
        Ŕ ŕ4 = ŕ2;
        Ŕ ŕ5 = ŕ2;
        ŕ5.ѳ = f4 = f2;
        int n2 = 3 >> 1;
        ŕ2.Ѵ = n2;
        ŕ5.ϋ = l = System.currentTimeMillis();
        ŕ2.м = bl = Ŕ.ǹ();
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void Љ(EventInputTick var1) {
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
    public void ř(class_243 var1, class_2338 var2, class_2350 var3, float var4) {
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
    private void Ȟ(EventPlayerUpdate var1) {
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
    public void updateRotation(class_2338 class_23382, class_2350 class_23502, float f) {
        Ŕ ŕ = ŕ2;
        class_746 class_7462 = Globals.mc.field_1724;
        Ŕ ŕ2 = class_746.method_33571();
        Ŕ ŕ3 = ŕ;
        float f2 = f;
        class_2350 class_23503 = class_23502;
        class_2338 class_23383 = class_23382;
        Ŕ.ř((class_243)ŕ2, class_23383, class_23503, f2);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void updateRotation(class_3965 var1, float var2) {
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
    public void updateRotation(class_1297 object, float f) {
        Object object2;
        Ŕ ŕ = object2;
        object2 = object;
        object = ŕ;
        boolean bl = 5 >> 2;
        object2 = RotationUtils.getRotations(ц.ʪ((class_1297)object2, bl));
        Object object3 = object;
        Ŕ.updateRotation((float)object2[2 & 5], (float)object2[3 & 5], f);
    }

    @Deprecated
    public boolean j(class_1297 class_12972, float f, float f2) {
        float f3 = f2;
        Ŕ ŕ = this;
        float f4 = f3;
        float f5 = f;
        return ц.Ώ(class_12972, f5, f4);
    }

    public class_3965 Ζ(class_2338 class_23382, float f, float f2) {
        Ŕ ŕ = ŕ2;
        class_746 class_7462 = Globals.mc.field_1724;
        Ŕ ŕ2 = class_746.method_33571();
        Ŕ ŕ3 = ŕ;
        float f3 = f2;
        float f4 = f;
        class_2338 class_23383 = class_23382;
        return Ŕ.Ї((class_243)ŕ2, class_23383, f4, f3);
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.ALL, priority=-999)
    private void Δ(EventPacket$Send var1) {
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
    private void Ԋ(EventPacket$Receive object) {
        int n = Ŕ.Ģ();
        Ŕ ŕ = class_25962;
        class_2596<?> class_25962 = object;
        object = ŕ;
        class_2596<?> class_25963 = class_25962;
        class_25962 = EventPacket.getPacket();
        if (class_25962 instanceof class_2708) {
            class_2708 cfr_ignored_0 = (class_2708)class_25962;
            int n2 = 3 & 4;
            ((Ŕ)object).ȉ = n2;
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean isLookingAt(class_2338 var1, class_2350 var2) {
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

    public boolean ǹ() {
        BooleanSetting booleanSetting = Ք.Έ.ү;
        Boolean bl = (Boolean)Setting.getValue();
        return Boolean.booleanValue();
    }

    @Override
    public class_3965 getLookRaycast(class_2338 object) {
        Ŕ ŕ = ŕ2;
        Ŕ ŕ2 = object;
        Object object2 = object = ŕ;
        Object object3 = object2;
        float f = ((Ŕ)object2).ű;
        float f2 = ((Ŕ)object).ɓ;
        return Ŕ.Ζ((class_2338)ŕ2, f2, f);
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
    public boolean isLookingAt(class_1297 object) {
        Ŕ ŕ = ŕ2;
        Ŕ ŕ2 = object;
        Object object2 = object = ŕ;
        Object object3 = object2;
        float f = ((Ŕ)object2).ű;
        float f2 = ((Ŕ)object).ɓ;
        return Ŕ.j((class_1297)ŕ2, f2, f);
    }

    public Ŕ() {
        long l;
        Ŕ.Ω();
        Ŕ ŕ = this;
        Ŕ ŕ2 = this;
        Ŕ ŕ3 = this;
        int n = 2 & 5;
        ŕ3.Ѵ = n;
        int n2 = 3 >> 2;
        ŕ3.Ə = n2;
        ŕ2.ϋ = l = 0L;
        int n3 = 3 & 4;
        ŕ2.ȉ = n3;
        int n4 = n3;
        ŕ.м = n4;
        int n5 = 3 >> 2;
        ŕ.ɔ = n5;
        EventBus eventBus = џ_0.Վ;
        EventBus.subscribe(this);
    }

    private class_3965 Ї(class_243 class_2432, class_2338 class_23382, float f, float f2) {
        int n = Ŕ.Ω();
        float f3 = f;
        Ŕ ŕ = this;
        class_243 class_2433 = class_2432;
        class_243 class_2434 = class_2433;
        class_243 class_2435 = class_243.method_1030((float)f2, (float)f3);
        class_243 class_2436 = class_2433;
        class_243 class_2437 = class_2433;
        class_243 class_2438 = class_243.method_1019((class_243)class_243.method_1021((double)class_243.method_1022((class_243)class_243.method_24953((class_2382)((class_2382)class_23382)))));
        class_2338 class_23383 = class_23382;
        class_3726 class_37262 = class_3726.method_16195((class_1297)((class_1297)Globals.mc.field_1724));
        class_3959.class_242 class_2422 = class_3959.class_242.field_1348;
        class_3959.class_3960 class_39602 = class_3959.class_3960.field_17559;
        class_2338 class_23384 = class_23383;
        class_638 class_6382 = Globals.mc.field_1687;
        class_2680 class_26802 = class_638.method_8320((class_2338)class_23383);
        class_23382 = ц.ό(class_2438, (class_243)class_23384, (class_2338)class_6382, class_26802, class_39602, class_2422, class_37262);
        if (class_23382 == null) {
            class_243 class_2439 = class_2432;
            class_243 class_24310 = class_2438;
            class_2338 class_23385 = class_2338.method_49638((class_2374)((class_2374)class_24310));
            class_2350 class_23502 = class_2350.method_58251((class_243)class_243.method_1020((class_243)class_2438));
            return class_3965.method_17778((class_243)class_24310, (class_2350)class_23502, (class_2338)class_23385);
        }
        return class_23382;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void ѵ(EventRenderEntity$State var1) {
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

    public boolean Ԅ() {
        int n = Ŕ.Ω();
        if (this.Ѵ || this.Ə) {
            return true;
        }
        return false;
    }

    @Subscribe(priority=1000, stage=Stage.PRE)
    private void Դ(EventUpdate object) {
        boolean bl;
        boolean bl2;
        Ŕ ŕ = object2;
        Object object2 = object;
        Object object3 = object = ŕ;
        ((Ŕ)object3).Ə = bl2 = ((Ŕ)object).Ѵ;
        int n = 5 >> 3;
        ((Ŕ)object3).ȉ = n;
        int n2 = n;
        ((Ŕ)object3).Ѵ = n2;
        ((Ŕ)object).ɔ = bl = ((Ŕ)object).м;
        int n3 = 3 ^ 3;
        ((Ŕ)object).м = n3;
    }

    public static void ӣ(int n) {
        Ԑ = n;
    }

    public static int Ģ() {
        return Ԑ;
    }

    public static int Ω() {
        int n = Ŕ.Ģ();
        if (n == 0) {
            return 45;
        }
        return 0;
    }

    static {
        if (Ŕ.Ģ() == 0) {
            Ŕ.ӣ(99);
        }
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }
}

