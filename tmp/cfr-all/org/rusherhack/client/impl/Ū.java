/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_1304
 *  net.minecraft.class_151
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_2338
 *  net.minecraft.class_745
 *  net.minecraft.class_746
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Predicate;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_745;
import net.minecraft.class_746;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.impl.ƨ;
import org.rusherhack.client.impl.ƭ_0;
import org.rusherhack.client.impl.Ǫ;
import org.rusherhack.client.ʦ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.core.utils.Timer;

public final class Ū
extends ToggleableModule {
    private final BooleanSetting Ł;
    private final NumberSetting<Integer> ж;
    private final BooleanSetting մ;
    private boolean ҳ;
    private int ҏ;
    private final Map<class_1304, class_1799> ժ;
    private final BooleanSetting Տ;
    private final BooleanSetting ʇ;
    private final BooleanSetting Қ;
    private final EnumSetting<Ǫ> Ǽ;
    private final BooleanSetting Ɓ;
    private final Queue<Runnable> Ć;
    private final NumberSetting<Float> ĩ;
    private final BooleanSetting ʡ;
    private final BooleanSetting Ͳ;
    public static Ū Ȁ;
    private final BooleanSetting Ƌ;
    public boolean ʳ;
    private final NumberSetting<Integer> Յ;
    private final BooleanSetting Ŷ;
    private final Timer β;
    private static final long a;
    private static final Map e;

    private static /* synthetic */ boolean lambda$reequipArmor$8(class_1799 class_17992, class_1799 class_17993) {
        class_1799 class_17994 = class_17992;
        class_17992 = class_17993;
        class_1799 class_17995 = class_17993 = class_17994;
        return class_1799.method_7973((class_1799)class_17992, (class_1799)class_17995);
    }

    private void Ɣ(String object) {
        block0: {
            Ū ū = object2;
            Object object2 = object;
            object = ū;
            BooleanSetting booleanSetting = ((Ū)object).ʇ;
            Boolean bl = (Boolean)Setting.getValue();
            if (!Boolean.booleanValue()) break block0;
            ChatUtils.print((String)object2);
        }
    }

    /*
     * Exception decompiling
     */
    private void і() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl132 : INVOKESTATIC - null : trying to set 14 previously set to 9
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

    private static /* synthetic */ boolean lambda$reequipArmor$7(class_1304 class_13042) {
        int[] nArray = ƭ_0.ƒ();
        class_746 class_7462 = Globals.mc.field_1724;
        class_1799 class_17992 = class_746.method_6118((class_1304)class_13042);
        if (!class_1799.method_7960()) {
            return (2 ^ 3) != 0;
        }
        return false;
    }

    private static /* synthetic */ void lambda$unequipArmor$5(int n) {
        InventoryUtils.clickSlot(n, 3 >> 2);
    }

    private static /* synthetic */ boolean lambda$unequipArmor$2(class_1297 class_12972) {
        int[] nArray = ƭ_0.ƒ();
        if (class_12972 instanceof class_745 && !(class_12972 instanceof ʦ)) {
            return (2 ^ 3) != 0;
        }
        return false;
    }

    @Override
    public void onEnable() {
        Ū ū = this;
        Ū ū2 = ū;
        Map<class_1304, class_1799> map = ū.ժ;
        Map.clear();
        Map<class_1304, class_1799> map2 = map;
        ((Ū)-1).ҏ = (int)map2;
    }

    private static /* synthetic */ void lambda$reequipArmor$10(int n) {
        InventoryUtils.clickSlot(n, (3 & 5) != 0);
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.ALL, priority=-997)
    private void ʤ(EventPlayerUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl68 : INVOKESTATIC - null : trying to set 1 previously set to 2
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

    private static /* synthetic */ void lambda$reequipArmor$11(int n) {
        InventoryUtils.clickSlot(n, (2 & 5) != 0);
    }

    public Ū() {
        Ū ū2 = this;
        ū2 = ū2;
        super(Animation.$("\\i\rX:M"), Pair.$("h=]'D)]!J)E$Ph[-Y)@:\t1F=[hH:D'["), ModuleCategory.COMBAT);
        Ū ū3 = this;
        ū.Ǽ = new EnumSetting<Ǫ>(Animation.$("/rx"), Ǫ.MACRO);
        Ū ū4 = this;
        ū3.Յ = new NumberSetting<Integer>(Pair.$("m=[)K!E!]1\f"), Animation.$("6u=x~s|xB|=u~\n=or=u\rhyB=x|oy"), 50, 3 >> 2, 99);
        Ū ū5 = this;
        ū.Ŷ = new BooleanSetting(Pair.$("\fP&H%@+h:D'["), Animation.$("IvnBr{B|\fyBoxhm=or=rBoy~=mBh|x"), 3 >> 1);
        Ū ū6 = this;
        ū.ж = new NumberSetting<Integer>(Pair.$("m-E)P"), 5 >> 2, 3 >> 2, 20);
        Ū ū7 = this;
        ū.Ƌ = new BooleanSetting(Animation.$("2|n\\i\r\\p\ro"), Pair.$("H=Z-\t<A-\t\t\\<F\t[%F:\t%F,\\$L"), 3 >> 1);
        Ū ū8 = this;
        ū.Տ = new BooleanSetting(Animation.$("N|i"), Pair.$("y)\\;L;\t?A!E-\t)\t8E)P-[h@;\t!Gh[)G/L"), (3 & 5) != 0);
        Ū ū9 = this;
        ū.ĩ = new NumberSetting<Float>(Animation.$("Osx"), Float.valueOf(10.0f), Float.valueOf(0.0f), Float.valueOf(50.0f));
        Ū ū10 = this;
        ū.Қ = new BooleanSetting(Pair.$("h$E'^j)[:P"), Animation.$("1i\ronBh\fxhmx=or=sBd\rh=o{t\fzBnrn"), (4 ^ 5) != 0);
        Ū ū11 = this;
        ū.ʡ = new BooleanSetting(Pair.$("N&F:L\rE1]:H"), Animation.$("Y\rsEiBh\fxhmBd\rh=qi|Bt=r=o=qt\fz"), (2 ^ 3) != 0);
        Ū ū12 = this;
        ū.Ł = new BooleanSetting(Pair.$("\t\\<F^!]+A"), Animation.$("#hr|t|q=jiunBi\r=mB\riqn"), (2 ^ 3) != 0);
        Ū ū13 = this;
        ū.մ = new BooleanSetting(Pair.$("@$L&]"), Animation.$("Nt~\n=xkoBny=\rsd"), 3 >> 1);
        Ū ū14 = this;
        boolean bl = 4 ^ 5;
        ((Ū)((Object)new BooleanSetting((String)Pair.$((String)"L<\\:G"), (String)Animation.$((String)"Oio\fnBi\r=u=okrnBtx=r=xxBu\rqt\fz"), (Boolean)Boolean.valueOf((boolean)bl)))).Ͳ = BooleanSetting.setVisibility(() -> {
            int[] nArray = ƭ_0.ƒ();
            BooleanSetting booleanSetting = this.մ;
            Boolean bl = (Boolean)Setting.getValue();
            if (!Boolean.booleanValue()) {
                return 3 >> 1;
            }
            return false;
        });
        Ū ū18 = this;
        ū18 = ū18;
        ū18 = this;
        ū18 = this;
        ū18.Ɓ = new BooleanSetting(Pair.$("F<H<L"), 3 >> 1);
        Ū ū19 = this;
        ((Ū)((Object)new BooleanSetting((String)Animation.$((String)"Yz"), (Boolean)Boolean.valueOf((3 & 4) != 0)))).ʇ = BooleanSetting.setHidden((2 ^ 3) != 0);
        Ū ū20 = this;
        ū17.ժ = new HashMap<class_1304, class_1799>();
        Ū ū21 = this;
        ū19.Ć = new ConcurrentLinkedQueue<Runnable>();
        Ū ū22 = this;
        ū17.β = new Timer();
        Ū ū23 = ū15;
        ((Ū)-1).ҏ = (int)ū23;
        Ȁ = ū15;
        џ_0 џ_02 = џ_0.π;
        ƨ ƨ2 = џ_0.Ɣ();
        Ū ū24 = this;
        IFieldRegistry$Accessor iFieldRegistry$Accessor = () -> {
            int[] nArray = ƭ_0.ƒ();
            Ū ū = this;
            return (ToggleableModule.isToggled() && this.ҳ ? 2 ^ 3 : 0) != 0;
        };
        ƨ.registerField(ū24, Pair.$("!Z\tJ<@>L"), iFieldRegistry$Accessor);
        BooleanSetting booleanSetting = this.Ŷ;
        Setting[] settingArray = new Setting[5];
        settingArray[3 >> 2] = this.ж;
        settingArray[3 >> 1] = this.Ƌ;
        settingArray[2] = this.Տ;
        settingArray[3] = this.Қ;
        settingArray[4] = this.ʡ;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting2 = this.Տ;
        Setting[] settingArray2 = new Setting[3 >> 1];
        settingArray2[5 >> 3] = this.ĩ;
        Setting.addSubSettings(settingArray2);
        BooleanSetting booleanSetting3 = this.Ł;
        Setting[] settingArray3 = new Setting[2];
        settingArray3[2 & 5] = this.մ;
        settingArray3[4 ^ 5] = this.Ͳ;
        Setting.addSubSettings(settingArray3);
        Ū ū25 = this;
        Setting[] settingArray4 = new Setting[6];
        settingArray4[3 & 4] = this.Ǽ;
        settingArray4[4 ^ 5] = this.Յ;
        settingArray4[2] = this.Ŷ;
        settingArray4[3] = this.Ł;
        settingArray4[4] = this.Ɓ;
        settingArray4[5] = this.ʇ;
        Module.registerSettings(settingArray4);
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void Ί(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl8 : CHECKCAST - null : trying to set 8 previously set to 1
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
    @Override
    public void onDisable() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl4 : CHECKCAST - null : trying to set 4 previously set to 2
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

    private static /* synthetic */ void lambda$unequipArmor$6(int n) {
        InventoryUtils.clickSlot(n, 5 >> 3);
    }

    /*
     * Exception decompiling
     */
    private int Њ(Predicate<class_1799> var1, boolean var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl60 : ILOAD - null : trying to set 6 previously set to 3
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

    private static /* synthetic */ void lambda$reequipArmor$12(class_1304 class_13042) {
        InventoryUtils.clickSlot(InventoryUtils.getInventorySlot(class_13042), (3 & 4) != 0);
    }

    @Override
    public String getMetadata() {
        boolean bl = 4 ^ 5;
        boolean bl2 = 3 ^ 3;
        return String.valueOf(InventoryUtils.getItemCount(class_1802.field_8287, bl2, bl));
    }

    private static /* synthetic */ void lambda$unequipArmor$4(int n) {
        InventoryUtils.clickSlot(n, (2 ^ 3) != 0);
    }

    /*
     * Exception decompiling
     */
    @Nullable
    private class_2338 Ӽ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl66 : ASTORE - null : trying to set 10 previously set to 9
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

    private static /* synthetic */ void lambda$unequipArmor$3(int n, int n2) {
        int n3 = n;
        n = n2;
        n2 = n3;
        InventoryUtils.swapSlots(n2, n - 36);
    }

    private static /* synthetic */ void lambda$reequipArmor$9(class_1304 class_13042) {
        InventoryUtils.clickSlot(InventoryUtils.getInventorySlot(class_13042), (3 ^ 3) != 0);
    }

    /*
     * Exception decompiling
     */
    private void ƃ(List<class_1304> var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl78 : ALOAD - null : trying to set 20 previously set to 10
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
        a = 100397763852082L;
        e = new HashMap(13);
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

    private static /* synthetic */ boolean lambda$wrap$0(class_1799 class_17992, Object object) {
        return Ū.lambda$reequipArmor$8(class_17992, (class_1799)object);
    }

    private static /* synthetic */ void lambda$wrap$1(int n, int n2) {
        Ū.lambda$unequipArmor$3(n, n2);
    }
}

