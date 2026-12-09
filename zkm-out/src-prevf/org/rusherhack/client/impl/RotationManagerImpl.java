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
        local_01550032.TextHudElementImpl = f9 = class_3532.method_15393((float)f);
        local_01550033.PopupWindow$5 = f8 = class_3532.method_15393((float)f2);
        f = local_01550032.member_053A;
        f2 = local_01550033.C_0167;
        float f10 = class_3532.method_15381((float)class_3532.method_15393((float)local_01550033.member_053A), (float)local_01550032.TextHudElementImpl);
        if (f7 > 0.0f) {
            f += Math.min(f10, f3);
            member_0155 = local_01550032;
        } else {
            if (f10 < 0.0f) {
                f += Math.max(f10, -f3);
            }
            member_0155 = local_01550032;
        }
        f10 = class_3532.method_15381((float)class_3532.method_15393((float)member_0155.C_0167), (float)local_01550032.PopupWindow$5);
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
    public void Rusherhack$132(class_243 var1, class_2338 var2, class_2350 var3, float var4) {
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
    public void updateRotation(class_2338 class_23382, class_2350 class_23502, float f) {
        RotationManagerImpl member_0155 = local_01550032;
        class_746 class_7462 = Globals.mc.field_1724;
        RotationManagerImpl local_01550032 = class_746.method_33571();
        RotationManagerImpl local_01550033 = member_0155;
        float f2 = f;
        class_2350 class_23503 = class_23502;
        class_2338 class_23383 = class_23382;
        RotationManagerImpl.Rusherhack$132((class_243)local_01550032, class_23383, class_23503, f2);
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
        RotationManagerImpl member_0155 = object2;
        object2 = object;
        object = member_0155;
        boolean bl = 5 >> 2;
        object2 = RotationUtils.getRotations(member_0446.Module_0FEF57((class_1297)object2, bl));
        Object object3 = object;
        RotationManagerImpl.updateRotation((float)object2[2 & 5], (float)object2[3 & 5], f);
    }

    @Deprecated
    public boolean j(class_1297 class_12972, float f, float f2) {
        float f3 = f2;
        RotationManagerImpl member_0155 = this;
        float f4 = f3;
        float f5 = f;
        return member_0446.C_03CE(class_12972, f5, f4);
    }

    public class_3965 Module_CC6D98(class_2338 class_23382, float f, float f2) {
        RotationManagerImpl member_0155 = local_01550032;
        class_746 class_7462 = Globals.mc.field_1724;
        RotationManagerImpl local_01550032 = class_746.method_33571();
        RotationManagerImpl local_01550033 = member_0155;
        float f3 = f2;
        float f4 = f;
        class_2338 class_23383 = class_23382;
        return RotationManagerImpl.C_0407((class_243)local_01550032, class_23383, f4, f3);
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
        class_2596<?> class_25962 = object;
        object = member_0155;
        class_2596<?> class_25963 = class_25962;
        class_25962 = EventPacket.getPacket();
        if (class_25962 instanceof class_2708) {
            class_2708 cfr_ignored_0 = (class_2708)class_25962;
            int n2 = 3 & 4;
            ((RotationManagerImpl)object).Rusherhack$42 = n2;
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

    public boolean C_01F9() {
        BooleanSetting booleanSetting = C_0584.RusherhackImpl31.member_04AF;
        Boolean bl = (Boolean)Setting.getValue();
        return Boolean.booleanValue();
    }

    @Override
    public class_3965 getLookRaycast(class_2338 object) {
        RotationManagerImpl member_0155 = local_01550032;
        RotationManagerImpl local_01550032 = object;
        Object object2 = object = member_0155;
        Object object3 = object2;
        float f = ((RotationManagerImpl)object2).C_0171;
        float f2 = ((RotationManagerImpl)object).Module_B413A4;
        return RotationManagerImpl.Module_CC6D98((class_2338)local_01550032, f2, f);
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
        RotationManagerImpl member_0155 = local_01550032;
        RotationManagerImpl local_01550032 = object;
        Object object2 = object = member_0155;
        Object object3 = object2;
        float f = ((RotationManagerImpl)object2).C_0171;
        float f2 = ((RotationManagerImpl)object).Module_B413A4;
        return RotationManagerImpl.j((class_1297)local_01550032, f2, f);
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

    private class_3965 C_0407(class_243 class_2432, class_2338 class_23382, float f, float f2) {
        int n = RotationManagerImpl.RusherhackImpl38();
        float f3 = f;
        RotationManagerImpl member_0155 = this;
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
        class_23382 = member_0446.member_03CC(class_2438, (class_243)class_23384, (class_2338)class_6382, class_26802, class_39602, class_2422, class_37262);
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

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }
}

