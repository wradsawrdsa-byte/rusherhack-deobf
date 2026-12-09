/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2IntMap
 *  it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.ints.IntIntPair
 *  it.unimi.dsi.fastutil.longs.LongOpenHashSet
 *  it.unimi.dsi.fastutil.longs.LongSet
 *  it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap
 *  it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_151
 *  net.minecraft.class_1511
 *  net.minecraft.class_1774
 *  net.minecraft.class_1799
 *  net.minecraft.class_2338
 *  net.minecraft.class_2338$class_2339
 *  net.minecraft.class_2350
 *  net.minecraft.class_238
 *  net.minecraft.class_2382
 *  net.minecraft.class_243
 *  net.minecraft.class_2596
 *  net.minecraft.class_2767
 *  net.minecraft.class_3532
 *  org.apache.commons.lang3.tuple.MutablePair
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.ints.Int2IntMap;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntIntPair;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_1511;
import net.minecraft.class_1774;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2767;
import net.minecraft.class_3532;
import org.apache.commons.lang3.tuple.MutablePair;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventInteract;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.ĉ_0;
import org.rusherhack.client.impl.Ġ;
import org.rusherhack.client.impl.ƨ;
import org.rusherhack.client.impl.ƭ_0;
import org.rusherhack.client.impl.ȇ;
import org.rusherhack.client.impl.Ȼ;
import org.rusherhack.client.impl.ɺ;
import org.rusherhack.client.impl.θ_0;
import org.rusherhack.client.impl.Ж;
import org.rusherhack.client.impl.ӌ;
import org.rusherhack.client.impl.Ԝ;
import org.rusherhack.client.impl.Վ;
import org.rusherhack.client.τ;
import org.rusherhack.client.ц;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.core.utils.Timer;

/*
 * Exception performing whole class analysis ignored.
 */
public final class T
extends ToggleableModule {
    private int ư;
    private final NumberSetting<Integer> Ǥ;
    private final BooleanSetting ĉ;
    private final BooleanSetting Ӏ;
    private final NumberSetting<Integer> ʒ;
    private final ȇ Ǚ;
    private final NumberSetting<Float> ӕ;
    private final EnumSetting<Վ> ř;
    private final BooleanSetting ɾ;
    private final NumberSetting<Float> Չ;
    private final EnumSetting<ĉ_0> ǜ;
    private final NumberSetting<Float> Ճ;
    private final LongSet È;
    private final BooleanSetting ϟ;
    private final BooleanSetting Ǜ;
    private final Map<class_2338, ӌ> Ɩ;
    private final NumberSetting<Integer> z;
    private final BooleanSetting à;
    private final BooleanSetting Ϭ;
    private final BooleanSetting Ҫ;
    private class_243 y;
    private final BooleanSetting Ň;
    private float κ;
    private final Timer Ǎ;
    private final NumberSetting<Float> З;
    private final NumberSetting<Integer> ȭ;
    private final Timer ө;
    private final EnumSetting<Ԝ> ś;
    private final Map<class_1511, Long> Ί;
    private class_1511 ԋ;
    private final BooleanSetting ġ;
    private final BooleanSetting Ԑ;
    private int ц;
    private class_1309 Х;
    private final BooleanSetting ʙ;
    private class_1511 ŧ;
    private final NumberSetting<Integer> դ;
    private final BooleanSetting Ζ;
    private final BooleanSetting ē;
    private class_2350 қ;
    private int Ã;
    private final NullSetting ց;
    private final NumberSetting<Integer> ӷ;
    private final BooleanSetting c;
    private final BooleanSetting Ҷ;
    private final NumberSetting<Float> ҩ;
    private Map<class_2338, class_243> Έ;
    private int ѱ;
    private final NumberSetting<Integer> Ə;
    private final List<class_2338> i;
    private final NumberSetting<Integer> Ϸ;
    private final BooleanSetting Ħ;
    private final Deque<MutablePair<class_2338, Integer>> ʆ;
    private final EnumSetting<Վ> ʤ;
    private final List<class_2338> ђ;
    private final Int2IntMap ɳ;
    private final BooleanSetting Ⱥ;
    private class_1309 ȣ;
    private final NumberSetting<Integer> չ;
    private final NumberSetting<Integer> Ҹ;
    private final NumberSetting<Integer> ç;
    private final ColorSetting Յ;
    private boolean ͻ;
    private final Timer Ծ;
    private final BooleanSetting ԥ;
    private final BooleanSetting Ǽ;
    private final List<class_1511> Ǘ;
    private final Int2ObjectMap<IntIntPair> Ѹ;
    private final BooleanSetting σ;
    private final BooleanSetting ѡ;
    private class_2338 ԝ;
    private Ȼ О;
    private final BooleanSetting Ó;
    private class_2338 ф;
    private int ų;
    private final BooleanSetting ɂ;
    private final BindSetting Ӣ;
    private final BooleanSetting Ԕ;
    private final BooleanSetting Ά;
    private final NumberSetting<Integer> Ҿ;
    private final BooleanSetting Ա;
    private int ք;
    private final BooleanSetting ș;
    private final Timer ǌ;
    private final EnumSetting<ɺ> ϖ;
    private final NumberSetting<Float> ұ;
    private final NumberSetting<Integer> Ү;
    private final NumberSetting<Integer> ĩ;
    private final BooleanSetting ѭ;
    private final BooleanSetting Ǔ;
    private final BooleanSetting ϒ;
    private final EnumSetting<Ġ> Ɗ;
    private class_2382 Ǧ;
    private final BooleanSetting ϴ;
    private final BooleanSetting ӭ;
    private class_2338 ī;
    private final BooleanSetting Ц;
    private class_2338.class_2339[] Χ;
    private final EnumSetting<θ_0> Ʊ;
    private final NumberSetting<Integer> ǵ;
    private final BooleanSetting Ő;
    private final BooleanSetting ʣ;
    private final BooleanSetting Ԧ;
    private final BooleanSetting Λ;
    private final NullSetting ɢ;
    private final NumberSetting<Integer> ւ;
    private final NullSetting Т;
    private final NumberSetting<Integer> Շ;
    private final BooleanSetting Ư;
    private boolean Ș;
    private final BooleanSetting ɪ;
    private final NumberSetting<Integer> ɔ;
    private final Timer é;
    private int ϐ;
    private final BooleanSetting a;
    private static final class_2350[] ɯ;
    private final NumberSetting<Integer> ʵ;
    private final NumberSetting<Double> ǎ;
    private float ɰ;
    private final NullSetting Г;
    private final NumberSetting<Integer> ŷ;
    private final List<class_1309> B;
    private final ColorSetting ĺ;
    private final Map<class_2338, Long> Ύ;
    private final NumberSetting<Float> ȼ;
    private class_1309 Е;
    private final BooleanSetting Ѣ;
    private final NumberSetting<Integer> Ғ;
    private final NumberSetting<Integer> պ;
    private boolean I;
    private final BooleanSetting Ӧ;
    private float ӌ;
    private class_1511 ʎ;
    private final BooleanSetting ӄ;
    private boolean Ю;
    public static T п;
    private final BooleanSetting Կ;
    private final NumberSetting<Integer> Ŝ;
    private final BooleanSetting Ҧ;
    private final NumberSetting<Integer> Ǳ;
    private final NumberSetting<Integer> ѿ;
    private final BooleanSetting Ϧ;
    private final NumberSetting<Float> ը;
    private final NullSetting ņ;
    private final BooleanSetting к;
    private Map<class_1511, class_243> Ń;
    private final NumberSetting<Integer> o;
    private final BooleanSetting Ҵ;
    private final NullSetting å;
    private final NumberSetting<Integer> f;
    private class_2338 Î;
    private final BooleanSetting ȥ;
    private class_1309 Ɣ;
    private final BooleanSetting ɫ;
    private final NumberSetting<Integer> ɠ;
    private final ColorSetting Ç;
    private final LongSet Μ;
    private int v;
    private final BooleanSetting թ;
    private class_1511 Ǻ;
    private final BooleanSetting E;
    private int ę;
    private float ĝ;
    private class_1511 ǉ;
    private final BooleanSetting Ʌ;
    private final ColorSetting Ƴ;
    private final BooleanSetting Ȏ;
    private final NumberSetting<Float> Ӈ;
    private final DecimalFormat ƈ;
    private static final long b;
    private static final Map j;

    /*
     * Exception decompiling
     */
    @Subscribe(priority=-2)
    private void Ч(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl943 : ALOAD - null : trying to set 60 previously set to 62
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

    private /* synthetic */ void lambda$onUpdate$10(MutablePair object) {
        T t = t2;
        T t2 = object;
        object = t;
        T t3 = t2;
        T t4 = t3;
        T t5 = t3;
        Integer n = (Integer)MutablePair.getRight();
        int n2 = Integer.intValue();
        NumberSetting<Integer> numberSetting = ((T)object).ĩ;
        MutablePair.setRight((Object)((int)((Integer)Setting.getValue() - Integer.intValue())));
    }

    private static /* synthetic */ boolean lambda$onEntityRemoved$14(class_2338 class_23382, MutablePair mutablePair) {
        class_2338 class_23383 = class_23382;
        class_23382 = mutablePair;
        mutablePair = class_23383;
        class_2338 class_23384 = class_23382;
        class_2338 class_23385 = (class_2338)MutablePair.getLeft();
        return class_2338.equals((Object)mutablePair);
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.PRE, priority=1000)
    private void Ԧ(EventPlayerUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl63 : RETURN - null : trying to set 2 previously set to 3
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
    private void ƶ(EventRender3D var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl713 : INVOKESTATIC - null : trying to set 78 previously set to 73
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
    private void ɼ(class_1511 var1, int var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl619 : ALOAD_1 - null : trying to set 44 previously set to 45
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

    private static /* synthetic */ boolean lambda$reset$17(long l) {
        int[] nArray = ƭ_0.ƒ();
        if (System.currentTimeMillis() - l > 1050L) {
            return 5 >> 2;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    private boolean č(class_1309 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl89 : INVOKESTATIC - null : trying to set 17 previously set to 10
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
    private void ұ(EventEntity$Remove var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl315 : ICONST_0 - null : trying to set 26 previously set to 25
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
    private void Т(EventPacket$Receive object) {
        int[] nArray = ƭ_0.ƒ();
        T t = object2;
        Object object2 = object;
        object = t;
        Object object3 = object2;
        class_2596<?> class_25962 = EventPacket.getPacket();
        if (!(class_25962 instanceof class_2767)) {
            return;
        }
        object2 = (class_2767)class_25962;
        class_2767 class_27672 = object2;
        RusherHackAPI.schedule(() -> T.lambda$onPacketReceive$15(class_27672));
    }

    /*
     * Exception decompiling
     */
    private void ҿ(class_1511 var1, class_2338 var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl276 : ALOAD - null : trying to set 14 previously set to 11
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
    private Ȼ ʯ(class_2338 var1, class_1309 var2, class_2338 var3, float var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl678 : POP - null : trying to set 46 previously set to 47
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

    static {
        b = 111574576115014L;
        j = new HashMap(13);
        class_2350[] class_2350Array = new class_2350[6];
        class_2350Array[3 & 4] = class_2350.field_11036;
        class_2350Array[5 >> 2] = class_2350.field_11033;
        class_2350Array[2] = class_2350.field_11043;
        class_2350Array[3] = class_2350.field_11035;
        class_2350Array[4] = class_2350.field_11034;
        class_2350Array[5] = class_2350.field_11039;
        ɯ = class_2350Array;
    }

    /*
     * Exception decompiling
     */
    @Override
    public String getMetadata() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl234 : ALOAD_0 - null : trying to set 16 previously set to 19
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
    private static /* synthetic */ void lambda$onPacketReceive$15(class_2767 var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl94 : INVOKESTATIC - null : trying to set 15 previously set to 9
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
    private boolean җ(class_1297 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl89 : DUP - null : trying to set 6 previously set to 7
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
    public void onEnable() {
        T t = this;
        T t2 = t;
        T t3 = t;
        T.Ӈ((3 & 5) != 0);
        T.ɋ();
    }

    private static /* synthetic */ boolean lambda$reset$19(Long l) {
        int[] nArray = ƭ_0.ƒ();
        long l2 = System.currentTimeMillis();
        if (l - Long.longValue() > 1050L) {
            return (3 & 5) != 0;
        }
        return false;
    }

    private static /* synthetic */ boolean lambda$placeCrystal$16(class_1799 class_17992) {
        class_1799 class_17993 = class_17992;
        return class_1799.method_7909() instanceof class_1774;
    }

    /*
     * Exception decompiling
     */
    public static void Ǻ(int var0, int var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl64 : RETURN - null : trying to set 2 previously set to 3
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

    private static /* synthetic */ boolean lambda$onUpdate$11(MutablePair mutablePair) {
        int[] nArray = ƭ_0.ƒ();
        MutablePair mutablePair2 = mutablePair;
        Integer n = (Integer)MutablePair.getRight();
        if (Integer.intValue() <= 0) {
            return (3 & 5) != 0;
        }
        return false;
    }

    private void Â(String object) {
        int n;
        int[] nArray = ƭ_0.ƒ();
        T t = object2;
        Object object2 = object;
        object = t;
        BooleanSetting booleanSetting = ((T)object).Ц;
        Boolean bl = (Boolean)Setting.getValue();
        if (!Boolean.booleanValue()) {
            return;
        }
        Object object3 = object;
        ChatUtils.print(((T)object3).v - ((T)object3).ք + ", " + (String)object2);
        ((T)object).ք = n = ((T)object).v;
    }

    public T() {
        super(τ.ˤ("\\@iZ^GdFiTq"), StringUtils.$("%$>\t080\b=q=2\"D0\n5D4!\b> 4q? q#\"0\b\"D7#D2(%=D!!"), ModuleCategory.COMBAT);
        Object2ObjectOpenHashMap object2ObjectOpenHashMap;
        Object2ObjectOpenHashMap object2ObjectOpenHashMap2;
        class_2382 class_23822;
        class_243 class_2432;
        ȇ ȇ2;
        T t = this;
        ȇ ȇ2 = ȇ2;
        ȇ2 = new ȇ(τ.ˤ("IToRxAt[z"), StringUtils.$(",>q06%q#q4\b4%5"));
        boolean bl = 4 ^ 5;
        T t3 = this;
        t3 = t3;
        ((T)((Object)ȇ.Є((boolean)bl, (2 & 5) != 0))).Ǚ = ȇ.ξ(t2::ɋ);
        T t7 = this;
        t7 = t7;
        t7 = t4;
        t7 = this;
        t7.ś = new EnumSetting<Ԝ>(τ.ˤ("eo\\rGtAd"), StringUtils.$(",>q06%q#q4\b4%5"), Ԝ.ANGLE);
        T t8 = this;
        t4.ʵ = new NumberSetting<Integer>(τ.ˤ("vuP~^Q\\p\\i"), StringUtils.$(")08\t$\tq06%q>D2\f4:D&\f8\b4D\"=28\n6"), 5, 3 & 5, 10);
        T t9 = this;
        t8.Կ = new BooleanSetting(τ.ˤ("gx[yPo"), StringUtils.$("006%D7"), 5 >> 3);
        T t10 = this;
        int n = 64;
        ((T)((Object)new ColorSetting((String)τ.ˤ((String)"^ZqZo"), (String)StringUtils.$((String)"09q>\b>q7D%\f4D3)"), (Color)ColorUtils.transparency((Color)Color.WHITE, (int)n)))).Յ = ColorSetting.setThemeSync(3 >> 1);
        T t11 = this;
        t4.ӭ = new BooleanSetting(τ.ˤ("stYq"), StringUtils.$("\"8\b=D%\f4D3)"), (3 & 5) != 0);
        T t12 = this;
        t4.ϴ = new BooleanSetting(τ.ˤ("R@iYt[x"), StringUtils.$("%\b8\n4D%\f4D3)"), 5 >> 2);
        T t13 = this;
        t4.ը = new NumberSetting<Float>(τ.ˤ("J\\yAu"), StringUtils.$("38 %\fq7D>%\b8\n4"), Float.valueOf(2.0f), Float.valueOf(0.1f), Float.valueOf(3.0f));
        T t14 = this;
        t4.Ԧ = new BooleanSetting(τ.ˤ("YPmAuaxFi"), StringUtils.$("\r5q\f8 5?D\"\r5\""), (3 & 4) != 0);
        T t15 = this;
        t4.ց = new NullSetting(τ.ˤ("XMmYrQx"), StringUtils.$("!)=5q#\"0\b\""));
        T t16 = this;
        t4.Ҿ = new NumberSetting<Integer>(τ.ˤ("NExPy"), StringUtils.$(")08\t$\tq#\"0\bq%0:q4q4>\n5"), 20, 3 & 5, 20);
        T t17 = this;
        t4.ȼ = new NumberSetting<Float>(τ.ˤ("OTsRx"), StringUtils.$(")08\t$\tq0\n6q>D2(%="), Float.valueOf(3.0f), Float.valueOf(0.0f), Float.valueOf(6.0f));
        T t18 = this;
        t4.Չ = new NumberSetting<Float>(τ.ˤ("JTqYOTsRx"), StringUtils.$(")08\t$\tq0\n6q>D2(%=D8q\r%D8q\f8 5?"), Float.valueOf(3.0f), Float.valueOf(0.0f), Float.valueOf(6.0f));
        T t19 = this;
        t4.ѿ = new NumberSetting<Integer>(τ.ˤ("U\\itiAxXmAn"), StringUtils.$(")08\t$\tq8\t4q>q0\nq%0:D0D2(%="), 2, 3 & 5, 5);
        T t20 = this;
        t4.չ = new NumberSetting<Integer>(τ.ˤ("atVvFXMtFiPy"), StringUtils.$(")8\n8\t$\tq8:qq#\"0\bq\t$%D48%"), 5 >> 3, 5 >> 3, 20);
        T t21 = this;
        t4.ņ = new NullSetting(τ.ˤ("YTpTzP^TqVn"), StringUtils.$("'0\b2=%q 0\t04"));
        T t22 = this;
        t4.ւ = new NumberSetting<Integer>(τ.ˤ("P\\sq|X|Rx"), StringUtils.$(")8\n8\t$\tq 0\t04D0D2(%=D\"\f>= q >D%q9q06%"), 8, 3 >> 1, 20);
        T t23 = this;
        t4.Ү = new NumberSetting<Integer>(τ.ˤ("NPqSYTpTzPQ\\p\\i"), StringUtils.$(")\r<<D5<6qq#\"0\bq9$\b5D5q>D($"), 6, 3 >> 1, 20);
        T t24 = this;
        t4.Ճ = new NumberSetting<Float>(τ.ˤ("NPqSYTpTzPOTi\\r"), StringUtils.$(")08\t$\tq08q4&4\nq06%D0\n5D\"=q 0\t04"), Float.valueOf(1.0f), Float.valueOf(0.1f), Float.valueOf(5.0f));
        T t25 = this;
        t4.Ə = new NumberSetting<Integer>(τ.ˤ("|z[rGxg|AtZH[yPo"), StringUtils.$("+'#8 4D#%\r>D&\f4\nq 0\t04D8q? 4q9\r\""), 4, 3 >> 1, 20);
        T t26 = this;
        t4.Ǜ = new BooleanSetting(τ.ˤ("T[nA|[i"), StringUtils.$(" 4%>q=25D2(%=D$>\nq!&\n8\n6"), 3 >> 1);
        T t27 = this;
        t4.Ŝ = new NumberSetting<Integer>(τ.ˤ("xNb|\\i"), StringUtils.$("\r=\b84>\n5q>D&8q4>4D9\r%8\n6"), 3 >> 2, 3 ^ 3, 50);
        T t28 = this;
        t4.c = new BooleanSetting(τ.ˤ("vq\\x[ifd[~"), StringUtils.$("?q#08\n6D&\r%\fq9q=\r4\n%"), (4 ^ 5) != 0);
        T t29 = this;
        t4.ɪ = new BooleanSetting(τ.ˤ("tsAtbxTv[xFn"), StringUtils.$("82\fq>D0D&0>\nq9?D($D9'q4:\n4\""), (4 ^ 5) != 0);
        T t30 = this;
        t4.ʤ = new EnumSetting<Վ>(τ.ˤ("xrQx"), StringUtils.$(")495D$4 q>q&!8\n6"), Վ.SWITCH);
        T t31 = this;
        t4.ѭ = new BooleanSetting(τ.ˤ("ftYx[i"), StringUtils.$("82\fq4'#D\"\r5q?\b("), (3 & 4) != 0);
        T t32 = this;
        boolean bl2 = 2 ^ 3;
        ((T)((Object)new BooleanSetting((String)τ.ˤ((String)"gxAhGs"), (String)StringUtils.$((String)"%#\n\"D%q9q#'\r>\"D84\tq>q44D9= 8\n6"), (Boolean)Boolean.valueOf((boolean)bl2)))).ϒ = BooleanSetting.setVisibility(() -> {
            int[] nArray = ƭ_0.ƒ();
            BooleanSetting booleanSetting = this.ѭ;
            Boolean bl = (Boolean)Setting.getValue();
            if (!Boolean.booleanValue()) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        T t36 = this;
        t36 = t36;
        t36 = t33;
        t36 = this;
        t36.ɠ = new NumberSetting<Integer>(τ.ˤ("I\\~^n"), StringUtils.$("\r2\"D%q0\r%D$\n%\r=D($D\"0q0:"), 10, 2 ^ 3, 20);
        T t37 = this;
        t33.ɫ = new BooleanSetting(τ.ˤ("J]tYxp|At[z"), StringUtils.$("%<%D%q%0:D2(%=q9\r=q08\n6"), (2 ^ 3) != 0);
        T t38 = this;
        t37.ʣ = new BooleanSetting(τ.ˤ("J]tYxxt[t[z"), StringUtils.$("%<%D%q%0:D2(%=q9\r=q\t8\n8\n6"), 5 >> 2);
        T t39 = this;
        t33.ș = new BooleanSetting(τ.ˤ("gx[yPo"), StringUtils.$("(%=D7"), 3 >> 2);
        T t40 = this;
        t33.Ȏ = new BooleanSetting(τ.ˤ("NBt[z"), StringUtils.$("8\n6D9? q!?D0%28\n6D0D2(%="), (3 & 5) != 0);
        T t41 = this;
        int n2 = 64;
        ((T)((Object)new ColorSetting((String)τ.ˤ((String)"^ZqZo"), (String)StringUtils.$((String)"09q>\b>q7D%\f4D3)"), (Color)ColorUtils.transparency((Color)Color.WHITE, (int)n2)))).ĺ = ColorSetting.setThemeSync(5 >> 2);
        T t42 = this;
        t33.E = new BooleanSetting(τ.ˤ("stYq"), StringUtils.$("\"8\b=D%\f4D3)"), 5 >> 2);
        T t43 = this;
        t33.ē = new BooleanSetting(τ.ˤ("R@iYt[x"), StringUtils.$("%\b8\n4D%\f4D3)"), (3 & 5) != 0);
        T t44 = this;
        t33.З = new NumberSetting<Float>(τ.ˤ("J\\yAu"), StringUtils.$("38 %\fq7D>%\b8\n4"), Float.valueOf(2.0f), Float.valueOf(0.1f), Float.valueOf(3.0f));
        T t45 = this;
        t33.ԥ = new BooleanSetting(τ.ˤ("YPmAuaxFi"), StringUtils.$("\r5q\f8 5?D\"\r5\""), (3 & 4) != 0);
        T t46 = this;
        t33.Ҫ = new BooleanSetting(τ.ˤ("MY|Vx"), StringUtils.$("4=2q#\"0\b\""), (3 & 5) != 0);
        T t47 = this;
        t33.Ϸ = new NumberSetting<Integer>(τ.ˤ("NExPy"), StringUtils.$(")\r<<D2(%=D!\b04q4q4>\n5"), 20, 4 ^ 5, 20);
        T t48 = this;
        t33.ҩ = new NumberSetting<Float>(τ.ˤ("OTsRx"), StringUtils.$(")08\t$\tq0\n6q>D3\b>:"), Float.valueOf(3.0f), Float.valueOf(0.0f), Float.valueOf(6.0f));
        T t49 = this;
        t33.ұ = new NumberSetting<Float>(τ.ˤ("JTqYOTsRx"), StringUtils.$(")08\t$\tq0\n6q>D3\b>:D8q\r%D8q\f8 5?"), Float.valueOf(3.0f), Float.valueOf(0.0f), Float.valueOf(6.0f));
        T t50 = this;
        t33.ŷ = new NumberSetting<Integer>(τ.ˤ("TRsZoPI\\~^n"), StringUtils.$(")\r<<D%\r2\"D($D2?D8?#qq#:?D2(%=D7#"), 3 & 5, 2 & 5, 5);
        T t51 = this;
        t33.Г = new NullSetting(τ.ˤ("YTpTzP^TqVn"), StringUtils.$("'0\b2=%q 0\t04"));
        T t52 = this;
        t33.Ҹ = new NumberSetting<Integer>(τ.ˤ("P\\sq|X|Rx"), StringUtils.$(")8\n8\t$\tq 0\t04D0D2(%=D\"\f>= q >D%q9q06%"), 8, 3 & 5, 20);
        T t53 = this;
        t33.Ǳ = new NumberSetting<Integer>(τ.ˤ("NPqSYTpTzPQ\\p\\i"), StringUtils.$(")\r<<D5<6qq#\"0\bq9$\b5D5q>D($"), 6, 3 >> 1, 20);
        T t54 = this;
        t33.ӕ = new NumberSetting<Float>(τ.ˤ("NPqSYTpTzPOTi\\r"), StringUtils.$(")08\t$\tq08q4&4\nq06%D0\n5D\"=q 0\t04"), Float.valueOf(1.0f), Float.valueOf(0.1f), Float.valueOf(5.0f));
        T t55 = this;
        t33.ç = new NumberSetting<Integer>(τ.ˤ("|z[rGxg|AtZH[yPo"), StringUtils.$("+'#8 4D#%\r>D&\f4\nq 0\t04D8q? 4q9\r\""), 4, 3 & 5, 20);
        T t56 = this;
        t33.Ӏ = new BooleanSetting(τ.ˤ("T[nA|[i"), StringUtils.$("4=2qq#\"0\bq74q?q\r\"D5\"#(5"), 5 >> 2);
        T t57 = this;
        t33.z = new NumberSetting<Integer>(τ.ˤ("xNb|\\i"), StringUtils.$("\r=\b84>\n5q>D&8q4>4D!\b08\n6"), 3 ^ 3, 3 & 4, 50);
        T t58 = this;
        t33.թ = new BooleanSetting(τ.ˤ("_TnPMY|Vx"), StringUtils.$("\b04q38 8?D8q9#q#q\n>D'=\r5D!\"\r%\r>\n\""), (3 ^ 3) != 0);
        T t59 = this;
        t33.Ň = new BooleanSetting(τ.ˤ("\\B|\\i"), StringUtils.$(" >\"\nvq%4\t!q>D!\b04D$\n%\r=D($D9'q#:?D0D2(%="), 3 >> 1);
        T t60 = this;
        t33.Շ = new NumberSetting<Integer>(τ.ˤ("I\\pPr@i"), StringUtils.$("08:q>D!$4D!\b08\n6"), 4 ^ 5, 2 & 5, 5);
        T t61 = this;
        t33.Ԑ = new BooleanSetting(τ.ˤ("vq\\x[ifd[~"), StringUtils.$("7(\n2D!\b08\n6D&\r%\fq9q=\r4\n%"), 5 >> 2);
        T t62 = this;
        t33.Ⱥ = new BooleanSetting(τ.ˤ("3//"), StringUtils.$("\">q4'#q89D'#8?q4\b>qUUb"), (3 & 4) != 0);
        T t63 = this;
        ((T)((Object)new BooleanSetting((String)τ.ˤ((String)"^GdFiTqeke3v^"), (String)StringUtils.$((String)"\">q9q4'#D2(%='2"), (Boolean)Boolean.valueOf((3 & 4) != 0)))).Ó = BooleanSetting.setVisibility(() -> {
            int[] nArray = ƭ_0.ƒ();
            BooleanSetting booleanSetting = this.Ⱥ;
            Boolean bl = (Boolean)Setting.getValue();
            if (!Boolean.booleanValue()) {
                return (3 & 5) != 0;
            }
            return false;
        });
        T t65 = this;
        t65 = this;
        t65.Ʌ = new BooleanSetting(τ.ˤ("TRsZoPIPoG|\\s"), StringUtils.$("'0\b2=%q 0\t04D%\f#$9D4!\b> 0=q=2\""), (4 ^ 5) != 0);
        T t66 = this;
        this.Ǽ = new BooleanSetting(τ.ˤ("thArfj\\iVu"), StringUtils.$("82\fq>D0D2(%="), (3 & 5) != 0);
        T t67 = this;
        t66.ř = new EnumSetting<Վ>(τ.ˤ("xrQx"), StringUtils.$(")495D$4 q>q&!8\n6"), Վ.SWITCH);
        T t68 = this;
        this.ġ = new BooleanSetting(τ.ˤ("ftYx[i"), StringUtils.$("82\fq4'#D\"\r5q?\b("), (2 & 5) != 0);
        T t69 = this;
        boolean bl3 = 3 & 5;
        ((T)((Object)new BooleanSetting((String)τ.ˤ((String)"gxAhGs"), (String)StringUtils.$((String)"%#\n\"D%q9q#'\r>\"D84\tq>q44D9= 8\n6"), (Boolean)Boolean.valueOf((boolean)bl3)))).Ԕ = BooleanSetting.setVisibility(() -> {
            int[] nArray = ƭ_0.ƒ();
            BooleanSetting booleanSetting = this.ġ;
            Boolean bl = (Boolean)Setting.getValue();
            if (!Boolean.booleanValue()) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        T t73 = this;
        t73 = t73;
        t73 = t70;
        t73 = this;
        t73.Ǥ = new NumberSetting<Integer>(τ.ˤ("I\\~^n"), StringUtils.$("\r2\"D%q0\r%D$\n%\r=D($D\"0q0:"), 10, 3 & 5, 20);
        T t74 = this;
        t70.Ӧ = new BooleanSetting(τ.ˤ("[T~PMY|Vx"), StringUtils.$("74%\r?\"D2?#=\b8\n6D&\f4\nq>D72!\b04"), 3 >> 1);
        T t75 = this;
        t74.ɔ = new NumberSetting<Integer>(τ.ˤ("}xTqAu"), StringUtils.$("0\b%\fq>D\"0%D72!\b08\n6"), 4, 3 & 4, 36);
        T t76 = this;
        t70.ǵ = new NumberSetting<Integer>(τ.ˤ("toXrGMPoVx[i"), StringUtils.$("<#D5<6q>D\"0%D72!\b08\n6"), 10, 3 >> 2, 100);
        T t77 = this;
        t70.à = new BooleanSetting(τ.ˤ("{r[[@qY\\GpZo"), StringUtils.$("\"04=2q\r7D%#4q >\"D?%D9'q$\b=D0<#"), 3 >> 1);
        T t78 = this;
        t70.o = new NumberSetting<Integer>(τ.ˤ("NExPy"), StringUtils.$(")\r<<D72!\b04q4q4>\n5"), 20, 3 >> 1, 20);
        T t79 = this;
        t70.Ӣ = new BindSetting(τ.ˤ("[ZoVx"), StringUtils.$("\r? q>D7#4D72!\b08\n6"), NullKey.INSTANCE);
        T t80 = this;
        t70.Ǔ = new BooleanSetting(τ.ˤ("J]tYxp|At[z"), StringUtils.$("%%4\t!q>D!\b04D2(%=q9\r=q08\n6"), (2 & 5) != 0);
        T t81 = this;
        t70.ѡ = new BooleanSetting(τ.ˤ("J]tYxxt[t[z"), StringUtils.$("%%4\t!q>D!\b04D2(%=q9\r=q\t8\n8\n6"), 3 >> 2);
        T t82 = this;
        t70.Ά = new BooleanSetting(τ.ˤ("gx[yPo"), StringUtils.$("\b04D#? 4\""), (2 ^ 3) != 0);
        T t83 = this;
        t70.Λ = new BooleanSetting(τ.ˤ("NBt[z"), StringUtils.$("8\n6D9? q!?D!\b08\n6D0D2(%="), (3 & 4) != 0);
        T t84 = this;
        t70.Ա = new BooleanSetting(τ.ˤ("q|X|Rx"), StringUtils.$("64\n5#D%\f4D2#4\n%D!\b04D!\"\r%\r>\nq 0\t04"), 5 >> 2);
        T t85 = this;
        t70.ɂ = new BooleanSetting(τ.ˤ("vhFiZpsr[i"), StringUtils.$("1\"q$%<D7?q4\n5##"), 3 >> 1);
        T t86 = this;
        ((T)((Object)new ColorSetting((String)τ.ˤ((String)"^ZqZo"), (String)StringUtils.$((String)"\f4D2=#D>q9q4%"), (Color)Color.WHITE))).Ç = ColorSetting.setAlphaAllowed(false);
        T t87 = this;
        t70.Ϭ = new BooleanSetting(τ.ˤ("_Ze"), StringUtils.$("64\n5#D0D3)D>\nq9q$#?q=2q>88?"), true);
        T t88 = this;
        t70.ϖ = new EnumSetting<ɺ>(τ.ˤ("xrQx"), StringUtils.$("64\n5#\r?q#?88?D\"(\b4"), ɺ.STATIC);
        T t89 = this;
        ((T)((Object)new NumberSetting<Double>((String)τ.ˤ((String)"fq\\yPNExPy"), (String)StringUtils.$((String)"7!4 q7D3)D\"\b8 8\n6"), Double.valueOf((double)1.0), Double.valueOf((double)0.5), Double.valueOf((double)5.0)))).ǎ = NumberSetting.setVisibility(() -> {
            EnumSetting<ɺ> enumSetting = this.ϖ;
            if (Setting.getValue() == ɺ.SLIDE) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        T t92 = this;
        t92 = this;
        t92 = t92;
        ((T)((Object)new NumberSetting<Integer>((String)τ.ˤ((String)"[TyPNExPy"), (String)StringUtils.$((String)"45D>q>q0 8\n6"), Integer.valueOf((int)5), Integer.valueOf((int)1), Integer.valueOf((int)10)))).ĩ = NumberSetting.setVisibility(() -> {
            EnumSetting<ɺ> enumSetting = this.ϖ;
            if (Setting.getValue() == ɺ.FADE) {
                return (3 & 5) != 0;
            }
            return false;
        });
        T t96 = this;
        t96 = t96;
        t96 = t93;
        t96 = this;
        int n3 = 64;
        ((T)((Object)new ColorSetting((String)τ.ˤ((String)"^ZqZo"), (String)StringUtils.$((String)"09q>\b>q7D%\f4D3)"), (Color)ColorUtils.transparency((Color)Color.WHITE, (int)n3)))).Ƴ = ColorSetting.setThemeSync(true);
        T t97 = this;
        t96.Ҵ = new BooleanSetting(τ.ˤ("stYq"), StringUtils.$("\"8\b=D%\f4D3)"), true);
        T t98 = this;
        t97.Ѣ = new BooleanSetting(τ.ˤ("R@iYt[x"), StringUtils.$("%\b8\n4D%\f4D3)"), true);
        T t99 = this;
        t93.Ӈ = new NumberSetting<Float>(τ.ˤ("J\\yAu"), StringUtils.$("38 %\fq7D>%\b8\n4"), Float.valueOf(2.0f), Float.valueOf(0.1f), Float.valueOf(3.0f));
        T t100 = this;
        t93.Ő = new BooleanSetting(τ.ˤ("YPmAuaxFi"), StringUtils.$("\r5q\f8 5?D\"\r5\""), false);
        T t101 = this;
        t93.Ζ = new BooleanSetting(τ.ˤ("grA|Ax"), StringUtils.$("%%\r>\n\""), true);
        T t102 = this;
        t93.ǜ = new EnumSetting<ĉ_0>(τ.ˤ("atXt[z"), StringUtils.$("\r<\r?q\t495D$4 q>q#08\n6D0\n5D!\b08\n6"), ĉ_0.ALTERNATE);
        T t103 = this;
        t93.ȥ = new BooleanSetting(τ.ˤ("vr[nA|[i"), StringUtils.$("30\r%qq4q<$\n%D>q8:q4>4D#\"%8\n6"), true);
        T t104 = this;
        t93.ȭ = new NumberSetting<Integer>(τ.ˤ("I\\~^n"), StringUtils.$("08:q>D&8q4>4D#\"%8\n6"), 1, 1, 20);
        T t105 = this;
        ((T)((Object)new BooleanSetting((String)τ.ˤ((String)"JTtA[ZogrA|Ax"), (String)StringUtils.$((String)"$4D4!\b> 8\n6D0\n5D!\b08\n6D$\n%\r=D#%%5"), (Boolean)Boolean.valueOf((boolean)true)))).Ư = BooleanSetting.setVisibility(() -> {
            EnumSetting<ĉ_0> enumSetting = this.ǜ;
            if (Setting.getValue() != ĉ_0.INSTANT) {
                return (3 & 5) != 0;
            }
            return false;
        });
        T t109 = this;
        t109 = t109;
        t109 = this;
        t109 = this;
        t109.պ = new NumberSetting<Integer>(τ.ˤ("H[mThFxb|\\i"), StringUtils.$("08:q>D&8q4>4D$\n!$8\n6"), 0, 0, 5);
        T t110 = this;
        this.Ғ = new NumberSetting<Integer>(τ.ˤ("peEqZyPNExPy"), StringUtils.$("45D>q>08?"), 180, 1, 180);
        T t111 = this;
        t110.ʒ = new NumberSetting<Integer>(τ.ˤ("eqT~PNExPy"), StringUtils.$("45D>q>08?"), 180, 1, 180);
        T t112 = this;
        this.ϟ = new BooleanSetting(τ.ˤ("g|[yZp\\gPNExPy"), StringUtils.$("? >\t84q>08?D\"45"), false);
        T t113 = this;
        this.Ʊ = new EnumSetting<θ_0>(τ.ˤ("NAo\\~AY\\o"), StringUtils.$("602\"q=2q04"), θ_0.NORMAL);
        T t114 = this;
        this.Т = new NullSetting(τ.ˤ("MGxQtVi"), StringUtils.$("4 8%\r>\nq4%\r?\""));
        T t115 = this;
        this.Ħ = new BooleanSetting(τ.ˤ("xrAtZs"), false);
        T t116 = this;
        this.դ = new NumberSetting<Integer>(StringUtils.$("#4%0>\b08?"), τ.ˤ("UZjpTsL=AtVvF=\\si]x{@i@oP=ArxMiG|ErY|Ax"), 0, 0, 5);
        T t117 = this;
        this.f = new NumberSetting<Integer>(StringUtils.$("=%0>\b08?"), τ.ˤ("UZjpTsL=AtVvF=\\si]x{@i@oP=ArxMiG|ErY|Ax"), 0, 0, 5);
        T t118 = this;
        this.å = new NullSetting(StringUtils.$("\r\"4\b=?>\""), τ.ˤ("xtF~PqY|[xZhF=FxAi\\sRn"));
        T t119 = this;
        this.ӷ = new NumberSetting<Integer>(StringUtils.$("$4%%,"), τ.ˤ("}xTqAuiZ=E|@nP=Zs"), 2, 0, 36);
        T t120 = this;
        this.Ɗ = new EnumSetting<Ġ>(StringUtils.$("4#\r>8("), τ.ˤ("buTi|Vi\\r[=FuZhYyo@s{\\oFi"), Ġ.EXPLODE);
        T t121 = this;
        this.ӄ = new BooleanSetting(StringUtils.$(")40 00"), τ.ˤ("buTiiZ=QtFmY|L=Zsu@y"), true);
        T t122 = this;
        this.Ҷ = new BooleanSetting(StringUtils.$("006%"), τ.ˤ("{|XxrS=AuP=VhGoPsA=A|GzPi"), true);
        T t123 = this;
        this.к = new BooleanSetting(StringUtils.$("'#\"0\b$\n%"), τ.ˤ("auP=[hXPorS=VoLnA|Ynt[=Lr@ot[kPsArGd"), true);
        T t124 = this;
        this.Ҧ = new BooleanSetting(StringUtils.$("<6\""), τ.ˤ("I]x~@oGx[iyTpTzP=V|Y~@qTi\\r[n"), false);
        T t125 = this;
        this.ɾ = new BooleanSetting(StringUtils.$("7!4 \""), τ.ˤ("UZjpTsL=AtXxF=ExG=FxVr[ydZh|GxxMmYrQt[z|[ymY|Vt[z"), false);
        T t126 = this;
        ((T)((Object)new NullSetting((String)StringUtils.$((String)"36")))).ɢ = NullSetting.setHidden(true);
        T t127 = this;
        this.ʙ = new BooleanSetting(τ.ˤ("eo\\sA,"), false);
        T t128 = this;
        this.σ = new BooleanSetting(StringUtils.$("4#\r?c"), false);
        T t129 = this;
        this.ĉ = new BooleanSetting(τ.ˤ("K\\n@|Y,"), false);
        T t130 = this;
        this.a = new BooleanSetting(StringUtils.$("\r\"0\bc"), false);
        T t131 = this;
        this.Ц = new BooleanSetting(τ.ˤ("atVvfxDhPsVx"), false);
        T t132 = this;
        this.Ϧ = new BooleanSetting(StringUtils.$("%?("), false);
        T t133 = this;
        this.ƈ = new DecimalFormat(τ.ˤ(">>"));
        T t134 = this;
        this.Ǎ = new Timer();
        T t135 = this;
        this.Ծ = new Timer();
        T t136 = this;
        this.ǌ = new Timer();
        T t137 = this;
        this.é = new Timer();
        T t138 = this;
        this.ө = new Timer();
        T t139 = this;
        this.B = new ArrayList<class_1309>();
        T t140 = this;
        this.Ǘ = new ArrayList<class_1511>();
        T t141 = this;
        this.ɳ = new Int2IntOpenHashMap();
        T t142 = this;
        this.Ѹ = new Int2ObjectOpenHashMap();
        T t143 = this;
        this.ђ = new ArrayList<class_2338>();
        T t144 = this;
        this.i = new ArrayList<class_2338>();
        T t145 = this;
        this.Μ = new LongOpenHashSet();
        T t146 = this;
        this.È = new LongOpenHashSet();
        T t147 = this;
        this.Ί = new WeakHashMap<class_1511, Long>();
        T t148 = this;
        this.Ύ = new Object2LongOpenHashMap();
        T t149 = this;
        this.Ɩ = new HashMap<class_2338, ӌ>();
        T t150 = this;
        this.ʆ = new ArrayDeque<MutablePair<class_2338, Integer>>();
        T t151 = this;
        ((T)-999).ų = (int)t151;
        T t152 = this;
        ((T)-999).ц = (int)t152;
        t108.y = class_2432 = class_243.field_1353;
        this.Ǧ = class_23822 = class_2382.field_11176;
        T t153 = this;
        t108.Ń = object2ObjectOpenHashMap2 = new Object2ObjectOpenHashMap();
        T t154 = this;
        t108.Έ = object2ObjectOpenHashMap = new Object2ObjectOpenHashMap();
        T t155 = t106;
        ((T)false).ք = (int)t155;
        п = t106;
        џ_0 џ_02 = џ_0.π;
        ƨ ƨ2 = џ_0.Ɣ();
        T t156 = this;
        IFieldRegistry$Accessor iFieldRegistry$Accessor = () -> this.Е;
        ƨ.registerField(t156, StringUtils.$("06%"), iFieldRegistry$Accessor);
        џ_0 џ_03 = џ_0.π;
        ƨ ƨ3 = џ_0.Ɣ();
        T t157 = this;
        IFieldRegistry$Accessor iFieldRegistry$Accessor2 = () -> this.ԋ;
        ƨ.registerField(t157, τ.ˤ("~GdFiTq"), iFieldRegistry$Accessor2);
        џ_0 џ_04 = џ_0.π;
        ƨ ƨ4 = џ_0.Ɣ();
        T t158 = this;
        IFieldRegistry$Accessor iFieldRegistry$Accessor3 = () -> this.ԝ;
        ƨ.registerField(t158, StringUtils.$("=2\""), iFieldRegistry$Accessor3);
        int[] nArray = ƭ_0.ƒ();
        BooleanSetting booleanSetting = this.c;
        Setting setting = BooleanSetting.setHidden(true);
        T t159 = this;
        BooleanSetting booleanSetting2 = this.ȥ;
        T t160 = t159;
        NumberSetting<Integer> cfr_ignored_0 = t159.պ;
        NumberSetting.setHidden(true);
        BooleanSetting.setHidden(true);
        ȇ ȇ4 = ((T)((Object)BooleanSetting.setHidden((boolean)true))).Ǚ;
        Setting[] settingArray = new Setting[3];
        settingArray[0] = this.ś;
        settingArray[1] = this.ʵ;
        settingArray[2] = this.Կ;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting3 = this.Կ;
        Setting[] settingArray2 = new Setting[4];
        settingArray2[0] = this.Յ;
        settingArray2[1] = this.ӭ;
        settingArray2[2] = this.ϴ;
        settingArray2[3] = this.Ԧ;
        Setting.addSubSettings(settingArray2);
        BooleanSetting booleanSetting4 = this.ϴ;
        Setting[] settingArray3 = new Setting[1];
        settingArray3[0] = this.ը;
        Setting.addSubSettings(settingArray3);
        NullSetting nullSetting = this.ց;
        Setting[] settingArray4 = new Setting[12];
        settingArray4[0] = this.Ҿ;
        settingArray4[1] = this.ȼ;
        settingArray4[2] = this.Չ;
        settingArray4[3] = this.ѿ;
        settingArray4[4] = this.չ;
        settingArray4[5] = this.ņ;
        settingArray4[6] = this.Ǜ;
        settingArray4[7] = this.c;
        settingArray4[8] = this.ɪ;
        settingArray4[9] = this.ɫ;
        settingArray4[10] = this.ʣ;
        settingArray4[11] = this.ș;
        Setting.addSubSettings(settingArray4);
        Setting[] settingArray5 = new Setting[4];
        settingArray5[0] = this.ւ;
        settingArray5[1] = this.Ү;
        settingArray5[2] = this.Ճ;
        settingArray5[3] = this.Ə;
        Setting.addSubSettings(settingArray5);
        NullSetting nullSetting2 = this.ņ;
        BooleanSetting booleanSetting5 = this.Ǜ;
        Setting[] settingArray6 = new Setting[1];
        settingArray6[0] = this.Ŝ;
        Setting.addSubSettings(settingArray6);
        BooleanSetting booleanSetting6 = this.ɪ;
        Setting[] settingArray7 = new Setting[1];
        settingArray7[0] = this.ϒ;
        Setting.addSubSettings(settingArray7);
        BooleanSetting booleanSetting7 = this.ϒ;
        Setting[] settingArray8 = new Setting[1];
        settingArray8[0] = this.ɠ;
        Setting.addSubSettings(settingArray8);
        BooleanSetting booleanSetting8 = this.ș;
        Setting[] settingArray9 = new Setting[5];
        settingArray9[0] = this.Ȏ;
        settingArray9[1] = this.ĺ;
        settingArray9[2] = this.E;
        settingArray9[3] = this.ē;
        settingArray9[4] = this.ԥ;
        Setting.addSubSettings(settingArray9);
        BooleanSetting booleanSetting9 = this.ē;
        Setting[] settingArray10 = new Setting[1];
        settingArray10[0] = this.З;
        Setting.addSubSettings(settingArray10);
        BooleanSetting booleanSetting10 = this.Ҫ;
        Setting[] settingArray11 = new Setting[17];
        settingArray11[0] = this.Ϸ;
        settingArray11[1] = this.ҩ;
        settingArray11[2] = this.ұ;
        settingArray11[3] = this.ŷ;
        settingArray11[4] = this.Г;
        settingArray11[5] = this.Ӏ;
        settingArray11[6] = this.թ;
        settingArray11[7] = this.Ň;
        settingArray11[8] = this.Ԑ;
        settingArray11[9] = this.Ⱥ;
        settingArray11[10] = this.Ó;
        settingArray11[11] = this.Ʌ;
        settingArray11[12] = this.Ǽ;
        settingArray11[13] = this.Ӧ;
        settingArray11[14] = this.Ǔ;
        settingArray11[15] = this.ѡ;
        settingArray11[16] = this.Ά;
        Setting.addSubSettings(settingArray11);
        NullSetting nullSetting3 = this.Г;
        Setting[] settingArray12 = new Setting[4];
        settingArray12[0] = this.Ҹ;
        settingArray12[1] = this.Ǳ;
        settingArray12[2] = this.ӕ;
        settingArray12[3] = this.ç;
        Setting.addSubSettings(settingArray12);
        BooleanSetting booleanSetting11 = this.Ӏ;
        Setting[] settingArray13 = new Setting[1];
        settingArray13[0] = this.z;
        Setting.addSubSettings(settingArray13);
        BooleanSetting booleanSetting12 = this.Ň;
        Setting[] settingArray14 = new Setting[1];
        settingArray14[0] = this.Շ;
        Setting.addSubSettings(settingArray14);
        BooleanSetting booleanSetting13 = this.Ǽ;
        Setting[] settingArray15 = new Setting[3];
        settingArray15[0] = this.ř;
        settingArray15[1] = this.ġ;
        settingArray15[2] = this.Ԕ;
        Setting.addSubSettings(settingArray15);
        BooleanSetting booleanSetting14 = this.Ԕ;
        Setting[] settingArray16 = new Setting[1];
        settingArray16[0] = this.Ǥ;
        Setting.addSubSettings(settingArray16);
        BooleanSetting booleanSetting15 = this.Ӧ;
        Setting[] settingArray17 = new Setting[5];
        settingArray17[0] = this.ɔ;
        settingArray17[1] = this.ǵ;
        settingArray17[2] = this.à;
        settingArray17[3] = this.o;
        settingArray17[4] = this.Ӣ;
        Setting.addSubSettings(settingArray17);
        BooleanSetting booleanSetting16 = this.Ά;
        Setting[] settingArray18 = new Setting[3];
        settingArray18[0] = this.Λ;
        settingArray18[1] = this.Ա;
        settingArray18[2] = this.Ϭ;
        Setting.addSubSettings(settingArray18);
        BooleanSetting booleanSetting17 = this.Ա;
        Setting[] settingArray19 = new Setting[2];
        settingArray19[0] = this.ɂ;
        settingArray19[1] = this.Ç;
        Setting.addSubSettings(settingArray19);
        BooleanSetting booleanSetting18 = this.Ϭ;
        Setting[] settingArray20 = new Setting[7];
        settingArray20[0] = this.ϖ;
        settingArray20[1] = this.ǎ;
        settingArray20[2] = this.ĩ;
        settingArray20[3] = this.Ƴ;
        settingArray20[4] = this.Ҵ;
        settingArray20[5] = this.Ѣ;
        settingArray20[6] = this.Ő;
        Setting.addSubSettings(settingArray20);
        BooleanSetting booleanSetting19 = this.Ѣ;
        Setting[] settingArray21 = new Setting[1];
        settingArray21[0] = this.Ӈ;
        Setting.addSubSettings(settingArray21);
        BooleanSetting booleanSetting20 = this.Ζ;
        Setting[] settingArray22 = new Setting[6];
        settingArray22[0] = this.ȥ;
        settingArray22[1] = this.Ư;
        settingArray22[2] = this.Ғ;
        settingArray22[3] = this.ʒ;
        settingArray22[4] = this.ϟ;
        settingArray22[5] = this.Ʊ;
        Setting.addSubSettings(settingArray22);
        BooleanSetting booleanSetting21 = this.ȥ;
        Setting[] settingArray23 = new Setting[1];
        settingArray23[0] = this.ȭ;
        Setting.addSubSettings(settingArray23);
        BooleanSetting booleanSetting22 = this.Ư;
        Setting[] settingArray24 = new Setting[1];
        settingArray24[0] = this.պ;
        Setting.addSubSettings(settingArray24);
        NullSetting nullSetting4 = this.Т;
        Setting[] settingArray25 = new Setting[1];
        settingArray25[0] = this.Ħ;
        Setting.addSubSettings(settingArray25);
        BooleanSetting booleanSetting23 = this.Ħ;
        Setting[] settingArray26 = new Setting[2];
        settingArray26[0] = this.դ;
        settingArray26[1] = this.f;
        Setting.addSubSettings(settingArray26);
        NullSetting nullSetting5 = this.å;
        Setting[] settingArray27 = new Setting[4];
        settingArray27[0] = this.ӷ;
        settingArray27[1] = this.ǜ;
        settingArray27[2] = this.Ɗ;
        settingArray27[3] = this.ӄ;
        Setting.addSubSettings(settingArray27);
        BooleanSetting booleanSetting24 = this.ӄ;
        Setting[] settingArray28 = new Setting[4];
        settingArray28[0] = this.Ҷ;
        settingArray28[1] = this.к;
        settingArray28[2] = this.Ҧ;
        settingArray28[3] = this.ɾ;
        Setting.addSubSettings(settingArray28);
        NullSetting nullSetting6 = this.ɢ;
        Setting[] settingArray29 = new Setting[6];
        settingArray29[0] = this.ʙ;
        settingArray29[1] = this.σ;
        settingArray29[2] = this.ĉ;
        settingArray29[3] = this.a;
        settingArray29[4] = this.Ц;
        settingArray29[5] = this.Ϧ;
        Setting.addSubSettings(settingArray29);
        T t161 = this;
        Setting[] settingArray30 = new Setting[7];
        settingArray30[0] = this.Ǚ;
        settingArray30[1] = this.ց;
        settingArray30[2] = this.Ҫ;
        settingArray30[3] = this.Ζ;
        settingArray30[4] = this.Т;
        settingArray30[5] = this.å;
        settingArray30[6] = this.ɢ;
        Module.registerSettings(settingArray30);
        if (nullSetting2 != null) {
            Setting.Ǭ(!Setting.ϓ());
        }
    }

    /*
     * Exception decompiling
     */
    private boolean ǐ(class_2338 var1, class_1297 var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl90 : ALOAD - null : trying to set 13 previously set to 17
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
    private void ŀ(EventPlayerUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl48 : ALOAD - null : trying to set 1 previously set to 3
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
    private void Ł() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl752 : ALOAD - null : trying to set 57 previously set to 58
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
    private Ж Ŷ(class_1309 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl70 : INVOKESTATIC - null : trying to set 12 previously set to 6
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
    private void Ò(EventEntity$Add var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl253 : RETURN - null : trying to set 20 previously set to 21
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
    private void ϡ(int var1, boolean var2, Վ var3, boolean var4, int var5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl51 : LOOKUPSWITCH - null : trying to set 1 previously set to 2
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
    public void Ņ(EventInteract var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl46 : RETURN - null : trying to set 1 previously set to 2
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
    public void onDisable() {
        int n;
        T t = this;
        int n2 = 4 ^ 5;
        T t2 = t;
        t.Ã = n = 5 >> 3;
        T.č();
        T.Ӈ((boolean)t);
    }

    /*
     * Exception decompiling
     */
    private void Ļ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl117 : INVOKESTATIC - null : trying to set 9 previously set to 7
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
    private Ȼ Ֆ(class_1309 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl214 : INVOKESTATIC - null : trying to set 24 previously set to 18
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
    private void ƹ(@Nullable class_1511 var1, @Nullable class_2338 var2, Stage var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl187 : CHECKCAST - null : trying to set 14 previously set to 15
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
    private void ı(class_2338 var1, class_2350 var2, int var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl531 : ALOAD - null : trying to set 33 previously set to 34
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

    private static /* synthetic */ boolean lambda$onUpdate$9(class_2338 class_23382) {
        int[] nArray = ƭ_0.ƒ();
        if (org.rusherhack.client.ц.Μ(class_23382) > 6.0f) {
            return 5 >> 2;
        }
        return false;
    }

    private void X() {
        class_2382 class_23822;
        int n;
        long l = b ^ 0x79CBF30C0EE5L;
        int[] nArray = ƭ_0.ƒ();
        T t = this;
        if (t.Χ != null) {
            return;
        }
        class_2338.class_2339[] class_2339Array = new class_2338.class_2339[925];
        t.Χ = class_2339Array;
        long cfr_ignored_0 = 0x5FE5FE618AE99843L ^ l;
        long cfr_ignored_1 = 0x5FE5FE618AE99843L ^ l;
        int n2 = class_3532.method_34954((int)6);
        int n3 = 3 >> 2;
        long cfr_ignored_2 = 0x22E26D853626985BL ^ l;
        int n4 = n = -6;
        while (true) {
            int n5;
            if (n4 > 6) break;
            int n6 = class_3532.method_34954((int)n);
            int n7 = n5 = -6;
            while (true) {
                if (n7 > 6) break;
                int n8 = n6 + class_3532.method_34954((int)n5);
                if (n8 <= n2) {
                    int n9;
                    int n10 = n9 = -6;
                    while (true) {
                        if (n10 > 6) break;
                        if (n8 + class_3532.method_34954((int)n9) <= n2) {
                            t.Χ[n3++] = new class_2338.class_2339(n, n5, n9);
                        }
                        n10 = ++n9;
                    }
                }
                n7 = ++n5;
            }
            n4 = ++n;
        }
        t.Ǧ = class_23822 = class_2382.field_11176;
    }

    private static /* synthetic */ boolean lambda$onUpdate$12(class_2338 class_23382, MutablePair mutablePair) {
        class_2338 class_23383 = class_23382;
        class_23382 = mutablePair;
        mutablePair = class_23383;
        class_2338 class_23384 = class_23382;
        class_2338 class_23385 = (class_2338)MutablePair.getLeft();
        return class_2338.equals((Object)mutablePair);
    }

    private static /* synthetic */ boolean lambda$reset$20(Long l) {
        int[] nArray = ƭ_0.ƒ();
        long l2 = System.currentTimeMillis();
        if (l - Long.longValue() > 1050L) {
            return (3 & 5) != 0;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    private void ɋ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl11 : INVOKESTATIC - null : trying to set 6 previously set to 3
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
    private void у(EventLoadWorld object) {
        T t = object2;
        Object object2 = object;
        Object object3 = object = t;
        Object object4 = object3;
        Object object5 = object3;
        T.Ӈ((3 & 5) != 0);
        T.ɋ();
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void ђ(EventPacket$Send var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl48 : RETURN - null : trying to set 4 previously set to 6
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
    private void Ϡ(EventQuit object) {
        T t = object2;
        Object object2 = object;
        Object object3 = object = t;
        T.Ӈ((4 ^ 5) != 0);
    }

    /*
     * Exception decompiling
     */
    private void è() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl171 : ILOAD - null : trying to set 58 previously set to 25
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
    private ӌ Ĳ(class_2338.class_2339 var1, List<class_1297> var2, class_238 var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl133 : INVOKESTATIC - null : trying to set 15 previously set to 10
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
    private void Λ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl113 : INVOKESTATIC - null : trying to set 16 previously set to 13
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

    private static /* synthetic */ boolean lambda$reset$18(long l) {
        int[] nArray = ƭ_0.ƒ();
        if (System.currentTimeMillis() - l > 1050L) {
            return (2 ^ 3) != 0;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    private void Ӈ(boolean var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl340 : GETSTATIC - null : trying to set 18 previously set to 19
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
    private boolean Ã(class_1511 var1, class_2338 var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl169 : ICONST_0 - null : trying to set 3 previously set to 6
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
    private void č() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl78 : IFEQ - null : trying to set 2 previously set to 3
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

    private static /* synthetic */ boolean lambda$onEntityRemoved$13(int n, class_1309 class_13092) {
        int[] nArray = ƭ_0.ƒ();
        class_1309 class_13093 = class_13092;
        int n2 = n;
        class_1309 class_13094 = class_13093;
        if (class_1309.method_5628() == n2) {
            return (4 ^ 5) != 0;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    private void s(String var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl55 : RETURN - null : trying to set 4 previously set to 6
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
    private Ж Ā(class_1511 var1, class_1309 var2, class_1511 var3, float var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl425 : ALOAD - null : trying to set 36 previously set to 38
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
    private void Ձ(EventRender2D var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl211 : ALOAD_1 - null : trying to set 39 previously set to 27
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

    private static /* synthetic */ boolean lambda$wrap$0(class_2338 class_23382, Object object) {
        return T.lambda$onUpdate$12(class_23382, (MutablePair)object);
    }

    private static /* synthetic */ boolean lambda$wrap$1(int n, Object object) {
        return T.lambda$onEntityRemoved$13(n, (class_1309)object);
    }

    private static /* synthetic */ boolean lambda$wrap$2(class_2338 class_23382, Object object) {
        return T.lambda$onEntityRemoved$14(class_23382, (MutablePair)object);
    }
}

