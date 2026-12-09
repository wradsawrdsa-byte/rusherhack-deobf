/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_746
 *  net.minecraft.class_9331
 *  net.minecraft.class_9334
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_746;
import net.minecraft.class_9331;
import net.minecraft.class_9334;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.api.utils.ContainerUtils;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.events.game.ľ;
import org.rusherhack.client.impl.ƨ;
import org.rusherhack.client.impl.ȃ_0;
import org.rusherhack.client.impl.Ύ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

/*
 * Renamed from org.rusherhack.client.impl.ƭ
 */
public final class ƭ_0
extends ToggleableModule {
    private final BooleanSetting ŋ;
    private final NumberSetting<Integer> Ϝ;
    private final BindSetting ԍ;
    private final Timer Ÿ;
    private final BooleanSetting ľ;
    private final BooleanSetting Ȥ;
    public static ƭ_0 ʠ;
    private boolean Ȇ;
    private final BooleanSetting ҙ;
    private final BooleanSetting E;
    private final BooleanSetting Ɨ;
    private final NumberSetting<Integer> É;
    private boolean ō;
    private final BooleanSetting ȇ;
    private final BooleanSetting Ѧ;
    private final BooleanSetting ό;
    private final Queue<Runnable> Ԋ;
    private final EnumSetting<Ύ> Ŧ;
    private final BooleanSetting Į;
    private final BooleanSetting Ġ;
    private final BooleanSetting Ƣ;
    private final BooleanSetting w;
    private int ɕ;
    private final BooleanSetting ė;
    private final EnumSetting<ȃ_0> Ⱥ;
    private int Ȗ;
    private final NumberSetting<Integer> Ə;
    private final BooleanSetting ő;
    private final BooleanSetting ʓ;
    private final BooleanSetting ɚ;
    private static int[] Ӕ;
    private static final Map e;

    /*
     * Exception decompiling
     */
    private boolean ҁ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl143 : ALOAD - null : trying to set 19 previously set to 16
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
    private void Ў(ľ var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl49 : RETURN - null : trying to set 3 previously set to 4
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

    public ƭ_0() {
        super(Scrollbar.$("};H!h!H+Q"), DrawMode.$("Erphifpngfhk}'tkedat$f$sksaj$nj'}hqu$hbalfjc"), ModuleCategory.COMBAT);
        ƭ_0 ƭ_02 = this;
        this.Ⱥ = new EnumSetting<ȃ_0>(Scrollbar.$("S*Y"), ȃ_0.NORMAL);
        ƭ_0 ƭ_03 = this;
        ((ƭ_0)((Object)new NumberSetting<Integer>((String)DrawMode.$((String)"Lbekpo"), Integer.valueOf((int)8), Integer.valueOf((int)(3 & 4)), Integer.valueOf((int)20)))).Ə = NumberSetting.setVisibility(() -> {
            EnumSetting<ȃ_0> enumSetting = this.Ⱥ;
            ȃ_0 ȃ_02 = (ȃ_0)((Object)((Object)((Object)Setting.getValue())));
            return ȃ_0.equals((Object)ȃ_0.HEALTH);
        });
        ƭ_0 ƭ_04 = this;
        this.Ŧ = new EnumSetting<Ύ>(Scrollbar.$("}\"H+N ]:YH+Q"), Ύ.CRYSTAL);
        ƭ_0 ƭ_05 = this;
        boolean bl = 2 ^ 3;
        ((ƭ_0)((Object)new BooleanSetting((String)DrawMode.$((String)"FqskEhhgl"), (String)Scrollbar.$((String)"I:S#]:U-]\"P7,P!_%OnI=U [nE!I<=T'Y\"X"), (Boolean)Boolean.valueOf((boolean)bl)))).Ȥ = BooleanSetting.setVisibility(() -> {
            EnumSetting<Ύ> enumSetting = this.Ŧ;
            if (Setting.getValue() == Ύ.SHIELD) {
                return (3 & 5) != 0;
            }
            return false;
        });
        ƭ_0 ƭ_07 = this;
        ƭ_07 = this;
        ƭ_07.Ƣ = new BooleanSetting(DrawMode.$("Kih~MiAtkktmhjUeicb"), Scrollbar.$("R\"En^\"S-WnE!I<=T'Y\"XnR+]</RnY6L\"S=U!R"), (3 & 5) != 0);
        ƭ_0 ƭ_08 = this;
        this.ɚ = new BooleanSetting(DrawMode.$("FhsaujfpbSoai"), 5 >> 3);
        ƭ_0 ƭ_09 = this;
        ƭ_08.ʓ = new BooleanSetting(Scrollbar.$("n+M;U<Y=};H!<E=H/P"), (2 & 5) != 0);
        ƭ_0 ƭ_010 = this;
        boolean bl2 = 2 ^ 3;
        ((ƭ_0)((Object)new BooleanSetting((String)DrawMode.$((String)"Wpku`Rwb"), (Boolean)Boolean.valueOf((boolean)bl2)))).E = BooleanSetting.setVisibility(() -> {
            EnumSetting<Ύ> enumSetting = this.Ŧ;
            class_1792 class_17922 = ((Ύ)((Object)((Object)((Object)Setting.getValue())))).item;
            class_1799 class_17992 = class_1792.method_7854();
            return class_1799.method_57826((class_9331)class_9334.field_50075);
        });
        ƭ_0 ƭ_011 = this;
        this.ԍ = new BindSetting(Scrollbar.$("w+EY\"X"), NullKey.INSTANCE);
        ƭ_0 ƭ_012 = this;
        boolean bl3 = 3 >> 1;
        ((ƭ_0)((Object)new BooleanSetting((String)DrawMode.$((String)"Phc`hb"), (Boolean)Boolean.valueOf((boolean)bl3)))).ό = BooleanSetting.onChange(object -> {
            ƭ_0 ƭ_02 = object2;
            Object object2 = object;
            object = ƭ_02;
            int n = 5 >> 3;
            ((ƭ_0)object).Ȇ = n;
        });
        ƭ_0 ƭ_014 = this;
        ƭ_014 = this;
        ƭ_014.Ɨ = new BooleanSetting(Scrollbar.$("h!H+QT+R"), (3 & 5) != 0);
        ƭ_0 ƭ_015 = this;
        this.Ϝ = new NumberSetting<Integer>(DrawMode.$("Bfhk@nwseigb"), 20, 3 & 4, 20);
        ƭ_0 ƭ_016 = this;
        ƭ_015.ȇ = new BooleanSetting(Scrollbar.$(" S z;P\"}<Q!N"), (2 ^ 3) != 0);
        ƭ_0 ƭ_017 = this;
        this.ŋ = new BooleanSetting(DrawMode.$("KaslfhDv~wsek"), (2 & 5) != 0);
        ƭ_0 ƭ_018 = this;
        this.ľ = new BooleanSetting(Scrollbar.$("S:^/NN'S<U:E"), (3 & 4) != 0);
        ƭ_0 ƭ_019 = this;
        this.É = new NumberSetting<Integer>(DrawMode.$("Cake~"), 3 & 4, 2 & 5, 20);
        ƭ_0 ƭ_020 = this;
        this.Ѧ = new BooleanSetting(Scrollbar.$("H!LS:U!R"), 3 >> 2);
        ƭ_0 ƭ_021 = this;
        this.ő = new BooleanSetting(DrawMode.$("WskwAfpnj`"), 3 >> 1);
        ƭ_0 ƭ_022 = this;
        boolean bl4 = 3 & 5;
        ((ƭ_0)((Object)new BooleanSetting((String)Scrollbar.$((String)"k&U\"Y]:U ["), (Boolean)Boolean.valueOf((boolean)bl4)))).ҙ = BooleanSetting.setVisibility(() -> {
            int[] nArray = ƭ_0.ƒ();
            BooleanSetting booleanSetting = this.ő;
            Boolean bl = (Boolean)Setting.getValue();
            if (!Boolean.booleanValue()) {
                return (3 & 5) != 0;
            }
            return false;
        });
        ƭ_0 ƭ_023 = this;
        boolean bl5 = 2 ^ 3;
        ƭ_0 ƭ_025 = this;
        ƭ_025 = ƭ_025;
        ((ƭ_0)((Object)new BooleanSetting((String)DrawMode.$((String)"FftkutsmhjDlbgl"), (Boolean)Boolean.valueOf((boolean)bl5)))).w = BooleanSetting.setVisibility(() -> {
            EnumSetting<ȃ_0> enumSetting = this.Ⱥ;
            ȃ_0 ȃ_02 = (ȃ_0)((Object)((Object)((Object)Setting.getValue())));
            return ȃ_0.equals((Object)ȃ_0.HEALTH);
        });
        ƭ_0 ƭ_026 = this;
        ƭ_026.Ġ = new BooleanSetting(Scrollbar.$("u J+R:S<E"), (3 & 5) != 0);
        ƭ_0 ƭ_027 = this;
        this.ė = new BooleanSetting(DrawMode.$("Ghjsenjbvt"), (2 ^ 3) != 0);
        ƭ_0 ƭ_028 = this;
        ƭ_027.Į = new BooleanSetting(Scrollbar.$("S(H"), 3 >> 2);
        ƭ_0 ƭ_029 = this;
        this.Ԋ = new ConcurrentLinkedQueue<Runnable>();
        ƭ_0 ƭ_030 = this;
        this.Ÿ = new Timer();
        ʠ = this;
        џ_0 џ_02 = џ_0.π;
        ƨ ƨ2 = џ_0.Ɣ();
        ƭ_0 ƭ_031 = this;
        IFieldRegistry$Accessor iFieldRegistry$Accessor = ƭ_031::ʎ;
        ƨ.registerField(ƭ_031, DrawMode.$("mtEdpnrb"), iFieldRegistry$Accessor);
        BooleanSetting booleanSetting = this.w;
        Setting setting = BooleanSetting.setHidden((3 & 5) != 0);
        ƭ_0 ƭ_032 = this;
        BooleanSetting booleanSetting2 = this.Ġ;
        ƭ_0 ƭ_033 = ƭ_032;
        BooleanSetting cfr_ignored_0 = ƭ_032.ė;
        BooleanSetting.setHidden((3 & 5) != 0);
        BooleanSetting.setHidden((4 ^ 5) != 0);
        BooleanSetting booleanSetting3 = ((ƭ_0)((Object)BooleanSetting.setHidden((boolean)(5 >> 2)))).Ȥ;
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[3 ^ 3] = this.Ƣ;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting4 = this.ɚ;
        Setting[] settingArray2 = new Setting[3];
        settingArray2[3 >> 2] = this.ʓ;
        settingArray2[2 ^ 3] = this.E;
        settingArray2[2] = this.ԍ;
        Setting.addSubSettings(settingArray2);
        BindSetting bindSetting = this.ԍ;
        Setting[] settingArray3 = new Setting[4 ^ 5];
        settingArray3[3 & 4] = this.ό;
        Setting.addSubSettings(settingArray3);
        BooleanSetting booleanSetting5 = this.Ɨ;
        Setting[] settingArray4 = new Setting[3];
        settingArray4[3 ^ 3] = this.Ϝ;
        settingArray4[4 ^ 5] = this.ȇ;
        settingArray4[2] = this.ŋ;
        Setting.addSubSettings(settingArray4);
        ƭ_0 ƭ_034 = this;
        Setting[] settingArray5 = new Setting[15];
        settingArray5[3 & 4] = this.Ⱥ;
        settingArray5[4 ^ 5] = this.Ə;
        settingArray5[2] = this.w;
        settingArray5[3] = this.Ŧ;
        settingArray5[4] = this.Ȥ;
        settingArray5[5] = this.ɚ;
        settingArray5[6] = this.Ɨ;
        settingArray5[7] = this.ľ;
        settingArray5[8] = this.Ġ;
        settingArray5[9] = this.ė;
        settingArray5[10] = this.É;
        settingArray5[11] = this.Į;
        settingArray5[12] = this.Ѧ;
        settingArray5[13] = this.ő;
        settingArray5[14] = this.ҙ;
        Module.registerSettings(settingArray5);
    }

    private static /* synthetic */ void lambda$onUpdate$6(int n) {
        int n2;
        n = n2 = n;
        int[] nArray = ƭ_0.ƒ();
        class_746 class_7462 = Globals.mc.field_1724;
        if (class_746.method_45015()) {
            n -= 9;
            n += ContainerUtils.getMenuSize(Globals.mc.field_1724.field_7512);
        }
        InventoryUtils.swapSlots(n, 40);
    }

    /*
     * Exception decompiling
     */
    @Subscribe(priority=50)
    private void Ɨ(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl363 : IFEQ - null : trying to set 29 previously set to 23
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
    public String getMetadata() {
        return String.valueOf(this.Ȗ);
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void ʱ(EventKeyboard var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl75 : RETURN - null : trying to set 2 previously set to 4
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
    @Subscribe(priority=-1337)
    private void ѷ(EventMove var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl41 : RETURN - null : trying to set 3 previously set to 5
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
    private void ԗ(EventMouse$Key var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl84 : RETURN - null : trying to set 2 previously set to 4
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
        int n = 3 ^ 3;
        this.Ȇ = n;
    }

    /*
     * Exception decompiling
     */
    public boolean ʎ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl37 : ICONST_0 - null : trying to set 1 previously set to 2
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
    private boolean Ԍ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl88 : ALOAD_3 - null : trying to set 16 previously set to 12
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
    @Subscribe(stage=Stage.POST, priority=-100)
    private void b(EventPlayerUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl38 : RETURN - null : trying to set 3 previously set to 4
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

    public static void ʄ(int[] nArray) {
        Ӕ = nArray;
    }

    public static int[] ƒ() {
        return Ӕ;
    }

    static {
        e = new HashMap(13);
        ƭ_0.ʄ(null);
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

    private static /* synthetic */ void lambda$wrap$0(int n) {
        ƭ_0.lambda$onUpdate$6(n);
    }
}

