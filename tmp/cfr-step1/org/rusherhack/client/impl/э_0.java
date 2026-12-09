/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  baritone.api.BaritoneAPI
 *  baritone.api.IBaritone
 *  baritone.api.IBaritoneProvider
 *  baritone.api.command.manager.ICommandManager
 *  baritone.api.pathing.calc.IPathingControlManager
 *  baritone.api.pathing.goals.Goal
 *  baritone.api.pathing.goals.GoalBlock
 *  baritone.api.process.IBaritoneProcess
 *  baritone.api.process.ICustomGoalProcess
 *  net.minecraft.class_151
 *  net.minecraft.class_2338
 */
package org.rusherhack.client.impl;

import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.IBaritoneProvider;
import baritone.api.command.manager.ICommandManager;
import baritone.api.pathing.calc.IPathingControlManager;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.process.IBaritoneProcess;
import baritone.api.process.ICustomGoalProcess;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventBaritoneControl;
import org.rusherhack.client.impl.ź;
import org.rusherhack.client.impl.ǳ_0;
import org.rusherhack.client.impl.υ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;

/*
 * Renamed from org.rusherhack.client.impl.э
 */
public final class э_0
implements ǳ_0 {
    private static final Map d = new HashMap(13);

    @Override
    public void Ƚ(boolean bl) {
        boolean bl2 = bl;
        э_0 э_02 = this;
        Boolean bl3 = bl2;
        BaritoneAPI.getSettings().assumeStep.value = bl3;
    }

    @Override
    public void Ѱ(boolean bl) {
        boolean bl2 = bl;
        э_0 э_02 = this;
        Boolean bl3 = bl2;
        BaritoneAPI.getSettings().assumeExternalAutoTool.value = bl3;
    }

    @Override
    public void Ƙ(boolean bl) {
        boolean bl2 = bl;
        э_0 э_02 = this;
        Boolean bl3 = bl2;
        BaritoneAPI.getSettings().assumeWalkOnWater.value = bl3;
        Boolean bl4 = bl2;
        BaritoneAPI.getSettings().assumeWalkOnLava.value = bl4;
    }

    @Override
    public void ձ(double d2, double d3, double d4) {
        Setting[] settingArray = υ.ȯ();
        GoalBlock goalBlock = new GoalBlock((int)d2, (int)d3, (int)d4);
        IBaritoneProvider iBaritoneProvider = BaritoneAPI.getProvider();
        IBaritone iBaritone = IBaritoneProvider.getPrimaryBaritone();
        ICustomGoalProcess iCustomGoalProcess = IBaritone.getCustomGoalProcess();
        ICustomGoalProcess.setGoalAndPath((Goal)((Goal)goalBlock));
        ICustomGoalProcess iCustomGoalProcess2 = iCustomGoalProcess;
    }

    /*
     * Exception decompiling
     */
    public static String Ҩ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl110 : ALOAD_3 - null : trying to set 19 previously set to 23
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
    public void χ(class_2338 object) {
        э_0 э_02 = э_03;
        э_0 э_03 = object;
        object = э_02;
        э_03 = new GoalBlock((class_2338)э_03);
        IBaritoneProvider iBaritoneProvider = BaritoneAPI.getProvider();
        IBaritone iBaritone = IBaritoneProvider.getPrimaryBaritone();
        ICustomGoalProcess iCustomGoalProcess = IBaritone.getCustomGoalProcess();
        ICustomGoalProcess.setGoalAndPath((Goal)((Goal)э_03));
    }

    public э_0() {
        IBaritoneProvider iBaritoneProvider = BaritoneAPI.getProvider();
        IBaritone iBaritone = IBaritoneProvider.getPrimaryBaritone();
        IPathingControlManager iPathingControlManager = IBaritone.getPathingControlManager();
        IPathingControlManager.registerProcess((IBaritoneProcess)new ź());
    }

    @Subscribe
    private void Ѝ(EventUpdate object) {
        э_0 э_02 = object2;
        Object object2 = object;
        object = э_02;
        object2 = new EventBaritoneControl();
        Setting[] settingArray = υ.ȯ();
        EventBus eventBus = џ_0.Վ;
        EventBus.post((Event)object2);
        Object object3 = object2;
        Object object4 = object3;
        Object object5 = object3;
        ź.ͷ = EventCancellable.isCancelled();
        if (EventCancellable.isCancelled()) {
            ź.ͷ = 3 >> 1;
        }
    }

    @Override
    public void ӿ(String object) {
        э_0 э_02 = object2;
        Object object2 = object;
        object = э_02;
        IBaritoneProvider iBaritoneProvider = BaritoneAPI.getProvider();
        IBaritone iBaritone = IBaritoneProvider.getPrimaryBaritone();
        ICommandManager iCommandManager = IBaritone.getCommandManager();
        ICommandManager.execute((String)((String)object2));
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean ʦ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl114 : IRETURN - null : trying to set 13 previously set to 14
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

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c2;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c2 = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c2 = (char)(c2 | (char)(n3 & 0x3F));
                cArray[n++] = c2;
                continue;
            }
            if (i >= n2 - 2) continue;
            c2 = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F));
            cArray[n++] = c2;
        }
        return new String(cArray, 0, n);
    }
}

