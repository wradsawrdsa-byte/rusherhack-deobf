/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  net.minecraft.class_1297
 *  net.minecraft.class_1299
 *  net.minecraft.class_1792
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1792;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.impl.Œ;
import org.rusherhack.client.impl.Ɗ;
import org.rusherhack.client.impl.ȇ;
import org.rusherhack.client.impl.Ɍ;
import org.rusherhack.client.impl.ʊ_0;
import org.rusherhack.client.impl.п_0;
import org.rusherhack.client.impl.Յ;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.ListSetting$ListHolder;
import org.rusherhack.core.setting.Setting;

public final class Ӟ
extends ListHudElement {
    private final BooleanSetting Ӟ;
    private final BooleanSetting ɦ;
    private final EnumSetting<Œ> ô;
    public final BooleanSetting õ;
    private final EnumSetting<п_0> ƀ;
    private final HashMap<class_1299<?>, Յ> җ;
    private final HashMap<class_1792, Ɍ> f;
    private final ListSetting<class_1792> Ʀ;
    private final ListSetting<class_1792> ê;
    public final HashSet<class_1297> Ф;
    public final BooleanSetting R;
    private final ListSetting<class_1299<?>> К;
    private final BooleanSetting Ε;
    private final BooleanSetting Î;
    private final ListSetting<class_1299<?>> Π;
    private final Queue<class_1297> Ԛ;
    private boolean È;
    public final BooleanSetting Ā;
    public final BooleanSetting Ƙ;
    private final EnumSetting<Ɗ> ә;
    private final ȇ Ļ;
    private final Int2ObjectMap<ʊ_0> Ӽ;
    public final BooleanSetting ς;
    public final ColorSetting ƕ;
    public final BooleanSetting ϵ;
    private static String[] ʨ;
    private static final Map q;

    @Subscribe
    private void ϕ(EventEntity$Remove object) {
        Ӟ ӟ = object2;
        Object object2 = object;
        object = ӟ;
        Object object3 = object2;
        object2 = EventEntity.getEntity();
        Queue<class_1297> queue = ((Ӟ)object).Ԛ;
        if (Queue.remove(object2)) {
            return;
        }
    }

    private /* synthetic */ void lambda$new$11(ListSetting$ListHolder object) {
        Ӟ ӟ = object2;
        Object object2 = object;
        Object object3 = object = ӟ;
        org.rusherhack.client.impl.Ӟ.ę((4 ^ 5) != 0);
    }

    private /* synthetic */ void lambda$new$4(ListSetting$ListHolder object) {
        Ӟ ӟ = object2;
        Object object2 = object;
        Object object3 = object = ӟ;
        org.rusherhack.client.impl.Ӟ.ę((3 & 5) != 0);
    }

    private /* synthetic */ void lambda$new$14() {
        Ӟ ӟ = this;
        org.rusherhack.client.impl.Ӟ.ę(3 >> 1);
    }

    private /* synthetic */ void lambda$new$13() {
        Ӟ ӟ = this;
        org.rusherhack.client.impl.Ӟ.ę(3 >> 1);
    }

    /*
     * Exception decompiling
     */
    private void ɑ(class_1297 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl103 : ALOAD - null : trying to set 8 previously set to 10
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

    public static ColorSetting Ԡ(Ӟ ӟ) {
        return ((ListHudElement)ӟ).color;
    }

    private /* synthetic */ void lambda$new$0() {
        Ӟ ӟ = this;
        org.rusherhack.client.impl.Ӟ.ę((4 ^ 5) != 0);
    }

    /*
     * Exception decompiling
     */
    private boolean ϵ(class_1297 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl172 : ICONST_1 - null : trying to set 10 previously set to 11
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

    private static /* synthetic */ boolean lambda$new$18() {
        String[] stringArray = org.rusherhack.client.impl.Ӟ.Ϸ();
        IHudManager iHudManager = RusherHackAPI.getHudManager();
        if (!IHudManager.isThemeColorSynced()) {
            return 5 >> 2;
        }
        return false;
    }

    @Subscribe
    private void և(EventLoadWorld object) {
        Ӟ ӟ = object2;
        Object object2 = object;
        Object object3 = object = ӟ;
        org.rusherhack.client.impl.Ӟ.ę(5 >> 2);
    }

    @Subscribe
    private void ϵ(EventEntity$Add object) {
        Ӟ ӟ = object2;
        Object object2 = object;
        object = ӟ;
        Object object3 = object2;
        Object object4 = object2 = EventEntity.getEntity();
        Object object5 = object;
        RusherHackAPI.schedule(() -> Ӟ.lambda$wrap$0((Ӟ)object5, (class_1297)object4));
    }

    private /* synthetic */ void lambda$new$9(ListSetting$ListHolder object) {
        Ӟ ӟ = object2;
        Object object2 = object;
        Object object3 = object = ӟ;
        org.rusherhack.client.impl.Ӟ.ę((2 ^ 3) != 0);
    }

    private /* synthetic */ void lambda$new$6(ListSetting$ListHolder object) {
        Ӟ ӟ = object2;
        Object object2 = object;
        Object object3 = object = ӟ;
        org.rusherhack.client.impl.Ӟ.ę((4 ^ 5) != 0);
    }

    /*
     * Exception decompiling
     */
    public Ӟ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl874 : INVOKESTATIC - null : trying to set 42 previously set to 38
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

    private /* synthetic */ void lambda$new$2() {
        Ӟ ӟ = this;
        org.rusherhack.client.impl.Ӟ.ę((3 & 5) != 0);
    }

    private /* synthetic */ boolean lambda$new$17() {
        String[] stringArray = org.rusherhack.client.impl.Ӟ.Ϸ();
        BooleanSetting booleanSetting = this.Ε;
        Boolean bl = (Boolean)Setting.getValue();
        if (!Boolean.booleanValue()) {
            return 5 >> 2;
        }
        return false;
    }

    public static EnumSetting ς(Ӟ ӟ) {
        return ((ListHudElement)ӟ).colorMode;
    }

    /*
     * Exception decompiling
     */
    private /* synthetic */ void lambda$onEntityAdd$20(class_1297 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl28 : RETURN - null : trying to set 1 previously set to 2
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
    @Override
    public boolean shouldUpdateAlignment() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl35 : ICONST_0 - null : trying to set 0 previously set to 1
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

    private /* synthetic */ void lambda$new$12() {
        Ӟ ӟ = this;
        org.rusherhack.client.impl.Ӟ.ę(3 >> 1);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void tick() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl32 : CHECKCAST - null : trying to set 7 previously set to 4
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

    public Comparator getComparator() {
        EnumSetting<п_0> enumSetting = this.ƀ;
        return ((п_0)((Object)Setting.getValue())).comparator;
    }

    private /* synthetic */ boolean lambda$new$10() {
        EnumSetting<Ɗ> enumSetting = this.ә;
        Ɗ ɗ2 = (Ɗ)((Object)Setting.getValue());
        return Ɗ.equals((Object)Ɗ.BLACKLIST);
    }

    @Override
    public void onDisable() {
        Ӟ ӟ = this;
        Ӟ ӟ2 = ӟ;
        super.onDisable();
        org.rusherhack.client.impl.Ӟ.ę((3 & 5) != 0);
    }

    private /* synthetic */ boolean lambda$new$8() {
        EnumSetting<Ɗ> enumSetting = this.ә;
        Ɗ ɗ2 = (Ɗ)((Object)Setting.getValue());
        return Ɗ.equals((Object)Ɗ.WHITELIST);
    }

    private /* synthetic */ void lambda$new$7() {
        Ӟ ӟ = this;
        org.rusherhack.client.impl.Ӟ.ę((3 & 5) != 0);
    }

    public static EnumSetting Ͼ(Ӟ ӟ) {
        return ((ListHudElement)ӟ).colorMode;
    }

    /*
     * Exception decompiling
     */
    private void ę(boolean var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl49 : ALOAD_1 - null : trying to set 3 previously set to 6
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

    private static /* synthetic */ boolean lambda$new$19() {
        return (3 & 5) != 0;
    }

    private /* synthetic */ boolean lambda$new$3() {
        EnumSetting<Œ> enumSetting = this.ô;
        Œ œ = (Œ)((Object)Setting.getValue());
        return Œ.equals((Object)Œ.WHITELIST);
    }

    private /* synthetic */ boolean lambda$new$15() {
        String[] stringArray = org.rusherhack.client.impl.Ӟ.Ϸ();
        BooleanSetting booleanSetting = this.Ε;
        Boolean bl = (Boolean)Setting.getValue();
        if (!Boolean.booleanValue()) {
            return (3 & 5) != 0;
        }
        return false;
    }

    public static ColorSetting ϑ(Ӟ ӟ) {
        return ((ListHudElement)ӟ).color;
    }

    private /* synthetic */ boolean lambda$new$1() {
        EnumSetting<Œ> enumSetting = this.ô;
        Œ œ = (Œ)((Object)Setting.getValue());
        return Œ.equals((Object)Œ.TARGETS);
    }

    @Override
    public void onEnable() {
        Ӟ ӟ = this;
        Ӟ ӟ2 = ӟ;
        org.rusherhack.client.impl.Ӟ.ę((2 ^ 3) != 0);
        super.onEnable();
    }

    private /* synthetic */ boolean lambda$new$16() {
        String[] stringArray = org.rusherhack.client.impl.Ӟ.Ϸ();
        BooleanSetting booleanSetting = this.Ε;
        Boolean bl = (Boolean)Setting.getValue();
        if (!Boolean.booleanValue()) {
            return 3 >> 1;
        }
        return false;
    }

    private /* synthetic */ boolean lambda$new$5() {
        EnumSetting<Œ> enumSetting = this.ô;
        Œ œ = (Œ)((Object)Setting.getValue());
        return Œ.equals((Object)Œ.BLACKLIST);
    }

    public static void ρ(String[] stringArray) {
        ʨ = stringArray;
    }

    public static String[] Ϸ() {
        return ʨ;
    }

    static {
        q = new HashMap(13);
        org.rusherhack.client.impl.Ӟ.ρ(null);
    }

    private static MatchException a(MatchException matchException) {
        return matchException;
    }

    private static String e(byte[] byArray) {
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

    private static /* synthetic */ void lambda$wrap$0(Ӟ ӟ, class_1297 class_12972) {
        ӟ.lambda$onEntityAdd$20(class_12972);
    }
}

