/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.IntOpenHashSet
 *  it.unimi.dsi.fastutil.ints.IntSet
 *  net.minecraft.class_1923
 *  net.minecraft.class_1937
 *  net.minecraft.class_1972
 *  net.minecraft.class_2246
 *  net.minecraft.class_2338
 *  net.minecraft.class_2382
 *  net.minecraft.class_2680
 *  net.minecraft.class_2826
 *  net.minecraft.class_5321
 *  net.minecraft.class_638
 *  net.minecraft.class_6880
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.awt.Color;
import java.io.File;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_1972;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2382;
import net.minecraft.class_2680;
import net.minecraft.class_2826;
import net.minecraft.class_5321;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.world.EventChunk$Load;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.impl.Ń;
import org.rusherhack.client.impl.Ɛ;
import org.rusherhack.client.impl.ƨ;
import org.rusherhack.client.impl.Ȃ;
import org.rusherhack.client.impl.Ї;
import org.rusherhack.client.impl.Ԏ;
import org.rusherhack.client.Ĺ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.MathUtils;

/*
 * Renamed from org.rusherhack.client.impl.ш
 */
public final class ш_0
extends ToggleableModule {
    private static final File ɚ;
    private final BooleanSetting Ϣ;
    private final ColorSetting Ó;
    public final HashSet<class_1923> ȋ;
    private boolean Ͱ;
    private final EnumSetting<Ń> Ⱥ;
    private static final File ɘ;
    private final HashSet<class_1923> В;
    private final NullSetting Ң;
    private final BooleanSetting Ԡ;
    private final BooleanSetting ļ;
    private final BooleanSetting ą;
    private final BooleanSetting ʱ;
    private final ColorSetting ɮ;
    private final BooleanSetting Ԗ;
    private final NumberSetting<Integer> ț;
    private final NullSetting s;
    private final IntSet ѕ;
    public final EnumSetting<Ї> ǽ;
    public static ш_0 ï;
    public final HashMap<class_5321<class_1937>, HashSet<class_1923>> ǫ;
    private final BooleanSetting Ү;
    private final BooleanSetting ÿ;
    private final ColorSetting ա;
    private final BooleanSetting ɍ;
    private final NumberSetting<Float> ƫ;
    private static final long a;
    private static final Map e;

    @Subscribe
    private void Ͳ(EventQuit object) {
        ш_0 ш_02 = object2;
        Object object2 = object;
        Object object3 = object = ш_02;
        Object object4 = object3;
        HashMap<class_5321<class_1937>, HashSet<class_1923>> hashMap = ((ш_0)object3).ǫ;
        HashMap.clear();
        HashSet<class_1923> hashSet = ((ш_0)((Object)hashMap)).ȋ;
        HashSet.clear();
    }

    private /* synthetic */ boolean lambda$onUpdate$2(class_1923 object) {
        String[] stringArray = Ɛ.ʰ();
        ш_0 ш_02 = ш_03;
        ш_0 ш_03 = object;
        object = ш_02;
        HashMap<class_5321<class_1937>, HashSet<class_1923>> hashMap = ((ш_0)object).ǫ;
        class_638 class_6382 = Globals.mc.field_1687;
        HashSet hashSet = (HashSet)HashMap.get(class_638.method_27983());
        if (!HashSet.contains(ш_03)) {
            return 5 >> 2;
        }
        return false;
    }

    static {
        File file;
        a = 97739241685534L;
        e = new HashMap(13);
        File file2 = file;
        ((File)((Object)RusherHackAPI.getConfigPath()))(Path.toFile(), WindowViewHandlerBase.$("|zlr"));
        ɘ = file;
        ɚ = new File(ɘ, MathUtils.$("pI{U"));
    }

    public ModuleCommand ԏ() {
        ш_0 ш_02 = this;
        return new Ȃ(ш_02, ш_02);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void onEnable() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl21 : ALOAD_0 - null : trying to set 0 previously set to 1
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

    private static /* synthetic */ void lambda$onChunkLoad$4(AtomicBoolean atomicBoolean, class_2382 class_23822, class_2680 object) {
        AtomicBoolean atomicBoolean2 = atomicBoolean;
        atomicBoolean = object;
        Object object2 = object = atomicBoolean2;
        AtomicBoolean.set((3 & 5) != 0);
    }

    private static /* synthetic */ boolean lambda$checkBiomePalette$5(class_6880 class_68802) {
        class_6880 class_68803 = class_68802;
        return class_6880.method_40225((class_5321)class_1972.field_9451);
    }

    /*
     * Exception decompiling
     */
    public void ά(class_1923 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl276 : RETURN - null : trying to set 15 previously set to 2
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
    private void Ҋ(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl89 : ALOAD_1 - null : trying to set 14 previously set to 7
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
    private void ϓ(EventPacket$Receive var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl61 : RETURN - null : trying to set 4 previously set to 5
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

    private static /* synthetic */ boolean lambda$onChunkLoad$3(class_2680 class_26802) {
        class_2680 class_26803 = class_26802;
        return class_2680.method_26204().equals(class_2246.field_27120);
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void ĝ(EventRender3D var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl136 : INVOKESTATIC - null : trying to set 24 previously set to 14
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
    public AbstractCommand createCommand() {
        ш_0 ш_02 = this;
        return ш_0.ԏ();
    }

    /*
     * Exception decompiling
     */
    private void ț(class_2338 var1, class_2680 var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl83 : ILOAD - null : trying to set 16 previously set to 11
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
    private boolean i(class_2826 var1, boolean var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl101 : ALOAD_0 - null : trying to set 14 previously set to 9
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
    @Subscribe(stage=Stage.ON)
    private void ĸ(EventChunk$Load var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl129 : RETURN - null : trying to set 14 previously set to 15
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

    public ш_0() {
        ш_0 ш_02 = this;
        ш_0 ш_03 = ш_02;
        super(MathUtils.$("hyQ_NiHwU"), WindowViewHandlerBase.$("!pqpqjIw\fnIzlr"), ModuleCategory.WORLD);
        ш_0 ш_04 = this;
        ш_02.ǽ = new EnumSetting<Ї>(MathUtils.$("QIxC"), Ї.PALETTE);
        ш_0 ш_05 = this;
        ш_04.Ϣ = new BooleanSetting(WindowViewHandlerBase.$(" w|j\f"), (3 & 4) != 0);
        ш_0 ш_06 = this;
        ш_02.ą = new BooleanSetting(MathUtils.$("]JyThU"), WindowViewHandlerBase.$("(u\fkjIkIw\fnIzlr"), (3 ^ 3) != 0);
        ш_0 ш_07 = this;
        ш_02.ɍ = new BooleanSetting(MathUtils.$("usSrB"), (3 & 5) != 0);
        ш_0 ш_08 = this;
        ш_02.Ԗ = new BooleanSetting(WindowViewHandlerBase.$("Zx"), (3 & 4) != 0);
        ш_0 ш_09 = this;
        ш_02.ļ = new BooleanSetting(MathUtils.$("jsA"), 5 >> 3);
        ш_0 ш_010 = this;
        ш_02.Ү = new BooleanSetting(WindowViewHandlerBase.$("Zlr9v"), (3 ^ 3) != 0);
        ш_0 ш_011 = this;
        ш_02.ʱ = new BooleanSetting(MathUtils.$("`nCoN"), WindowViewHandlerBase.$("Pwk\fjIw\fnIj\fzpw9w\r|909||9Y"), 5 >> 2);
        ш_0 ш_012 = this;
        ш_02.Ң = new NullSetting(MathUtils.$("tyHxCnOChRuH{U"));
        ш_0 ш_013 = this;
        ш_02.s = new NullSetting(WindowViewHandlerBase.$("Zuk"));
        ш_0 ш_014 = this;
        int n = 64;
        ш_02.ɮ = new ColorSetting(MathUtils.$("ijCnQsTpB"), ColorUtils.transparency(Color.GREEN, n));
        ш_0 ш_015 = this;
        int n2 = 64;
        ш_02.Ó = new ColorSetting(WindowViewHandlerBase.$("W\fm|"), ColorUtils.transparency(Color.RED, n2));
        ш_0 ш_016 = this;
        int n3 = 64;
        ш_02.ա = new ColorSetting(MathUtils.$("crB"), ColorUtils.transparency(Color.GRAY, n3));
        ш_0 ш_017 = this;
        ш_02.Ⱥ = new EnumSetting<Ń>(WindowViewHandlerBase.$("@%||"), Ń.VOID);
        ш_0 ш_018 = this;
        ((ш_0)((Object)new NumberSetting<Integer>((String)MathUtils.$((String)"_SoRsKEjyPyJ"), Integer.valueOf((int)(3 >> 2)), Integer.valueOf((int)-64), Integer.valueOf((int)320)))).ț = NumberSetting.setVisibility(() -> {
            EnumSetting<Ń> enumSetting = this.Ⱥ;
            Ń ń = (Ń)((Object)((Object)Setting.getValue()));
            return Ń.equals((Object)Ń.CUSTOM);
        });
        ш_0 ш_019 = this;
        ш_0 ш_020 = this;
        ш_0 ш_021 = this;
        ш_021.Ԡ = new BooleanSetting(WindowViewHandlerBase.$("_ u"), (4 ^ 5) != 0);
        ш_0 ш_022 = this;
        ш_020.ÿ = new BooleanSetting(MathUtils.$("iiRpOrC"), (3 & 5) != 0);
        ш_0 ш_023 = this;
        ш_022.ƫ = new NumberSetting<Float>(WindowViewHandlerBase.$(">p\rm"), Float.valueOf(2.0f), Float.valueOf(1.0f), Float.valueOf(5.0f));
        ш_0 ш_024 = this;
        ш_020.ǫ = new HashMap();
        ш_0 ш_025 = this;
        ш_019.ȋ = new HashSet();
        ш_0 ш_026 = this;
        ш_019.В = new HashSet();
        int n4 = 3 & 4;
        ш_019.Ͱ = n4;
        ш_019.ѕ = new IntOpenHashSet();
        ï = this;
        џ_0 џ_02 = џ_0.π;
        ƨ ƨ2 = џ_0.Ɣ();
        ш_0 ш_027 = this;
        IFieldRegistry$Accessor iFieldRegistry$Accessor = () -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl39 : INVOKESTATIC - null : trying to set 3 previously set to 5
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
        };
        ƨ.registerField(ш_027, MathUtils.$("NiHwU"), iFieldRegistry$Accessor);
        File file = ɚ;
        File.mkdirs();
        BooleanSetting booleanSetting = this.ą;
        Setting[] settingArray = new Setting[4];
        settingArray[3 >> 2] = this.ɍ;
        settingArray[3 & 5] = this.Ԗ;
        settingArray[2] = this.ļ;
        settingArray[3] = this.Ү;
        Setting.addSubSettings(settingArray);
        NullSetting nullSetting = this.Ң;
        Setting[] settingArray2 = new Setting[5];
        settingArray2[3 ^ 3] = this.s;
        settingArray2[3 & 5] = this.Ⱥ;
        settingArray2[2] = this.ț;
        settingArray2[3] = this.Ԡ;
        settingArray2[4] = this.ÿ;
        Setting.addSubSettings(settingArray2);
        NullSetting nullSetting2 = this.s;
        Setting[] settingArray3 = new Setting[3];
        settingArray3[3 & 4] = this.ɮ;
        settingArray3[3 >> 1] = this.Ó;
        settingArray3[2] = this.ա;
        Setting.addSubSettings(settingArray3);
        BooleanSetting booleanSetting2 = this.ÿ;
        Setting[] settingArray4 = new Setting[4 ^ 5];
        settingArray4[3 ^ 3] = this.ƫ;
        Setting.addSubSettings(settingArray4);
        ш_0 ш_028 = this;
        Setting[] settingArray5 = new Setting[5];
        settingArray5[5 >> 3] = this.ǽ;
        settingArray5[5 >> 2] = this.Ϣ;
        settingArray5[2] = this.ą;
        settingArray5[3] = this.ʱ;
        settingArray5[4] = this.Ң;
        Module.registerSettings(settingArray5);
        џ_0 џ_03 = џ_0.π;
        Ĺ ĺ = џ_0.ȴ();
        Ĺ.registerProcessee(new Ԏ());
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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

    private static /* synthetic */ void lambda$wrap$0(AtomicBoolean atomicBoolean, Object object, Object object2) {
        ш_0.lambda$onChunkLoad$4(atomicBoolean, (class_2382)object, (class_2680)object2);
    }
}

