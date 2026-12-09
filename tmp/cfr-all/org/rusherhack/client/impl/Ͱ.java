/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_151
 *  net.minecraft.class_1923
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_243
 *  net.minecraft.class_265
 */
package org.rusherhack.client.impl;

import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1923;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_265;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.EntityUtils;
import org.rusherhack.client.impl.L;
import org.rusherhack.client.impl.ſ_0;
import org.rusherhack.client.impl.ȳ_0;
import org.rusherhack.client.impl.ɡ;
import org.rusherhack.client.impl.ʧ;
import org.rusherhack.client.impl.җ_0;
import org.rusherhack.client.impl.ҙ_0;
import org.rusherhack.client.Ĺ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.core.utils.TriConsumer;

/*
 * Exception performing whole class analysis ignored.
 */
public final class Ͱ
extends ToggleableModule {
    private final BooleanSetting Щ;
    public final BooleanSetting ȭ;
    private final BooleanSetting ʠ;
    private final BooleanSetting ɠ;
    private final NumberSetting<Double> ԡ;
    public final ɡ Ǥ;
    public static Ͱ Ҡ;
    private final BooleanSetting m;
    private final BooleanSetting ɘ;
    private final BooleanSetting ů;
    private final BooleanSetting y;
    public final ȳ_0 Ϭ;
    private final NumberSetting<Double> Ӟ;
    private final BooleanSetting ǡ;
    public final BooleanSetting ƚ;
    public final ConcurrentHashMap<class_1923, ҙ_0> Ϲ;
    public final BooleanSetting թ;
    private final BooleanSetting Ι;
    private final NullSetting Ő;
    public boolean ǭ;
    private final BooleanSetting ȹ;
    private final Timer з;
    public final ColorSetting Ӻ;
    public final ʧ ժ;
    public final ſ_0 Â;
    private final EnumSetting<L> Ӝ;
    public final BooleanSetting Ā;
    private final NumberSetting<Double> Ŗ;
    private final NumberSetting<Float> ʭ;
    public final BooleanSetting ҍ;
    private static String ö;
    private static final long a;
    private static final Map e;
    private static final long j;

    private static /* synthetic */ void lambda$onRender3D$6(float f, IRenderer3D iRenderer3D, class_1297 class_12972, Integer n) {
        class_1297 class_12973 = class_12972;
        float f2 = f;
        Integer n2 = n;
        int n3 = Integer.intValue();
        NumberSetting<Integer> numberSetting = җ_0.ʐ.Ȓ;
        n = ColorUtils.transparency((int)((Integer)Setting.getValue()), Integer.intValue());
        float f3 = f2;
        class_243 class_2432 = EntityUtils.interpolateEntityVec(class_12973, f3);
        class_1297 class_12974 = class_12973;
        class_12973 = class_243.method_1031((double)0.0, (double)(class_1297.method_5751() / 2.0f), (double)0.0);
        IRenderer3D iRenderer3D2 = iRenderer3D;
        class_243 class_2433 = җ_0.ձ();
        class_1297 class_12975 = class_12973;
        NumberSetting<Float> numberSetting2 = җ_0.ʐ.Җ;
        int n4 = Integer.intValue();
        Integer n5 = n;
        float f4 = Float.floatValue();
        IRenderer3D.drawLine((class_243)((Float)Setting.getValue()), (class_243)f4, (float)n5, n4);
    }

    private static /* synthetic */ void lambda$onRender3D$5(IRenderer3D object, class_2338 class_23382, class_265 class_2652, Integer object2) {
        IRenderer3D iRenderer3D = object;
        object = object2;
        object2 = iRenderer3D;
        Object object3 = object;
        int n = Integer.intValue();
        NumberSetting<Integer> numberSetting = җ_0.ʐ.Ȓ;
        object = ColorUtils.transparency((int)((Integer)Setting.getValue()), Integer.intValue());
        Object object4 = object2;
        class_243 class_2432 = җ_0.ձ();
        class_2338 class_23383 = class_23382;
        class_243 class_2433 = class_2338.method_46558();
        NumberSetting<Float> numberSetting2 = җ_0.ʐ.Җ;
        int n2 = Integer.intValue();
        Object object5 = object;
        float f = Float.floatValue();
        IRenderer3D.drawLine((class_243)((Float)Setting.getValue()), (class_243)f, (float)object5, n2);
    }

    private static /* synthetic */ void lambda$new$0(List list, class_2338 object, class_265 class_2652, Integer n) {
        List list2 = list;
        list = object;
        Object object2 = object = list2;
        List.add(list);
    }

    /*
     * Exception decompiling
     */
    private void Ʊ(TriConsumer<class_2338, class_265, Integer> var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl25 : INVOKESTATIC - null : trying to set 16 previously set to 7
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

    private /* synthetic */ void lambda$onRender3D$3(IRenderer3D iRenderer3D, class_2338 object, class_265 class_2652, Integer n) {
        Ͱ ͱ2 = ͱ3;
        Ͱ ͱ3 = object;
        object = ͱ2;
        IRenderer3D iRenderer3D2 = iRenderer3D;
        class_265 class_2653 = class_2652;
        Ͱ ͱ4 = ͱ3;
        double d2 = class_2338.method_10263();
        Ͱ ͱ5 = ͱ3;
        double d3 = class_2338.method_10264();
        Ͱ ͱ6 = ͱ3;
        double d4 = class_2338.method_10260();
        BooleanSetting booleanSetting = ((Ͱ)object).y;
        int n2 = Integer.intValue();
        Integer n3 = n;
        boolean bl = Boolean.booleanValue();
        Boolean bl2 = (Boolean)Setting.getValue();
        BooleanSetting booleanSetting2 = ((Ͱ)object).Ι;
        boolean bl3 = Boolean.booleanValue();
        IRenderer3D.drawShape((class_265)((Boolean)Setting.getValue()), (double)bl3, (double)booleanSetting2, (double)bl2, bl, (boolean)n3, n2);
    }

    /*
     * Exception decompiling
     */
    public Ͱ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl874 : INVOKESTATIC - null : trying to set 26 previously set to 23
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
    public boolean ӎ(class_2338 var1, class_2248 var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl406 : IFEQ - null : trying to set 36 previously set to 32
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
    private void ո(BiConsumer<class_1297, Integer> var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl9 : INVOKESTATIC - null : trying to set 4 previously set to 2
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

    private /* synthetic */ void lambda$onRender3D$4(IRenderer3D iRenderer3D, float f, class_1297 class_12972, Integer object) {
        Ͱ ͱ2 = object2;
        Object object2 = object;
        object = ͱ2;
        IRenderer3D iRenderer3D2 = iRenderer3D;
        class_1297 class_12973 = class_12972;
        float f2 = f;
        BooleanSetting booleanSetting = ((Ͱ)object).y;
        Boolean bl = (Boolean)Setting.getValue();
        boolean bl2 = Boolean.booleanValue();
        int n = Integer.intValue();
        Object object3 = object2;
        boolean bl3 = Boolean.booleanValue();
        Boolean bl4 = (Boolean)Setting.getValue();
        IRenderer3D.drawBox((class_1297)((Ͱ)object).Ι, (float)bl4, bl3, (boolean)object3, n);
    }

    @Override
    public void onEnable() {
        ConcurrentHashMap<class_1923, ҙ_0> concurrentHashMap = this.Ϲ;
        ConcurrentHashMap.clear();
        џ_0 џ_02 = џ_0.π;
        Ĺ ĺ = џ_0.ȴ();
        Ĺ.reloadChunks();
    }

    /*
     * Exception decompiling
     */
    public int ʂ(class_2248 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl257 : IRETURN - null : trying to set 2 previously set to 3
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

    private /* synthetic */ Object lambda$new$1() {
        Ͱ ͱ2 = arrayList;
        ArrayList arrayList = new ArrayList();
        Ͱ ͱ3 = ͱ2;
        Ͱ.Ʊ((object, object2, object3) -> Ͱ.lambda$new$0(arrayList, (class_2338)object, (class_265)object2, (Integer)object3));
        return arrayList;
    }

    @Subscribe
    private void Ѫ(EventEntity$Add object) {
        Ͱ ͱ2 = object2;
        Object object2 = object;
        object = ͱ2;
        Object object3 = object2;
        Object object4 = object2 = EventEntity.getEntity();
        Object object5 = object;
        RusherHackAPI.schedule(() -> Ͱ.lambda$wrap$1((Ͱ)object5, (class_1297)object4));
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void Ö(EventRender3D var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl198 : ALOAD_0 - null : trying to set 22 previously set to 23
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
    @Subscribe(stage=Stage.POST)
    private void è(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl115 : RETURN - null : trying to set 8 previously set to 9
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
    private /* synthetic */ void lambda$onEntityAdd$7(class_1297 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl279 : ICONST_0 - null : trying to set 13 previously set to 15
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
     * Exception decompiling
     */
    private static /* synthetic */ boolean lambda$onTick$2(List var0, class_1923 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl42 : ICONST_1 - null : trying to set 2 previously set to 3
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

    @Override
    public void onDisable() {
        ConcurrentHashMap<class_1923, ҙ_0> concurrentHashMap = this.Ϲ;
        ConcurrentHashMap.clear();
    }

    public static void ϵ(String string) {
        ö = string;
    }

    public static String Շ() {
        return ö;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = 2254902914893L;
        long l = a ^ 0x3EC17AA09518L;
        e = new HashMap(13);
        Ͱ.ϵ("eXhdqb");
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -5020082958676546231L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                j = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

    private static /* synthetic */ void lambda$wrap$1(Ͱ ͱ2, class_1297 class_12972) {
        ͱ2.lambda$onEntityAdd$7(class_12972);
    }

    private static /* synthetic */ void lambda$wrap$2(Ͱ ͱ2, IRenderer3D iRenderer3D, Object object, Object object2, Object object3) {
        ͱ2.lambda$onRender3D$3(iRenderer3D, (class_2338)object, (class_265)object2, (Integer)object3);
    }

    private static /* synthetic */ void lambda$wrap$3(Ͱ ͱ2, IRenderer3D iRenderer3D, float f, Object object, Object object2) {
        ͱ2.lambda$onRender3D$4(iRenderer3D, f, (class_1297)object, (Integer)object2);
    }

    private static /* synthetic */ void lambda$wrap$4(IRenderer3D iRenderer3D, Object object, Object object2, Object object3) {
        Ͱ.lambda$onRender3D$5(iRenderer3D, (class_2338)object, (class_265)object2, (Integer)object3);
    }

    private static /* synthetic */ void lambda$wrap$5(float f, IRenderer3D iRenderer3D, Object object, Object object2) {
        Ͱ.lambda$onRender3D$6(f, iRenderer3D, (class_1297)object, (Integer)object2);
    }

    private static /* synthetic */ boolean lambda$wrap$6(List list, Object object) {
        return Ͱ.lambda$onTick$2(list, (class_1923)object);
    }
}

