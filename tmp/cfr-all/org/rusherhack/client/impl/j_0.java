/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_2596
 *  net.minecraft.class_2828
 *  net.minecraft.class_6373
 *  net.minecraft.class_6374
 */
package org.rusherhack.client.impl;

import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.function.BooleanSupplier;
import net.minecraft.class_151;
import net.minecraft.class_2596;
import net.minecraft.class_2828;
import net.minecraft.class_6373;
import net.minecraft.class_6374;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.impl.events.game.Ȭ;
import org.rusherhack.client.impl.Ό;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

/*
 * Renamed from org.rusherhack.client.impl.j
 */
public final class j_0
extends ToggleableModule {
    private int о;
    private class_2828 Ц;
    private boolean ʀ;
    private final Timer Ƕ;
    private final Set<class_6374> Â;
    private boolean ǵ;
    private final NumberSetting<Integer> Ɩ;
    private final NumberSetting<Integer> Ԑ;
    private final BooleanSetting ʌ;
    private final BooleanSetting ɣ;
    private final BooleanSetting o;
    private final NumberSetting<Integer> Ā;
    private int Ƴ;
    private final BooleanSetting Э;
    private final BooleanSetting Ĥ;
    private final BooleanSetting З;
    private final NumberSetting<Integer> ԝ;
    private final Queue<class_6373> ů;
    private final EnumSetting<Ό> p;
    private boolean Ʉ;
    private static final Map e = new HashMap(13);

    private /* synthetic */ boolean lambda$new$4() {
        EnumSetting<Ό> enumSetting = this.p;
        if (Setting.getValue() == Ό.NEW_GRIM) {
            return 3 >> 1;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    @Override
    public String getMetadata() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl22 : INVOKESTATIC - null : trying to set 1 previously set to 2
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
    private void F(Ȭ var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl88 : ALOAD_0 - null : trying to set 8 previously set to 9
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
    @Subscribe(stage=Stage.PRE, priority=-1000)
    private void І(EventPacket$Send var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl56 : RETURN - null : trying to set 3 previously set to 4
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
    private void q(EventPacket$Receive var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl20 : RETURN - null : trying to set 1 previously set to 2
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

    public j_0() {
        j_0 j_03 = this;
        j_03 = j_03;
        super(Timer.$("]&W)Q>A"), InputBuilder.$("fLP\\WLG\t_G[J_KUJ_\tBLXFW@@P"), ModuleCategory.MOVEMENT);
        j_0 j_04 = this;
        j_02.Э = new BooleanSetting(Timer.$("h?K\"Q$_"), (2 ^ 3) != 0);
        j_0 j_05 = this;
        j_04.Ĥ = new BooleanSetting(InputBuilder.$("qG@@@@QZ"), (3 & 5) != 0);
        j_0 j_06 = this;
        boolean bl = 3 >> 1;
        ((j_0)((Object)new BooleanSetting((String)Timer.$((String)"o+L/J"), (Boolean)Boolean.valueOf((boolean)bl)))).ɣ = BooleanSetting.setVisibility(() -> {
            EnumSetting<Ό> enumSetting = this.p;
            if (Setting.getValue() != Ό.GRIM) {
                return (3 & 5) != 0;
            }
            return false;
        });
        j_0 j_07 = this;
        j_07.o = new BooleanSetting(InputBuilder.$("vE[J_Z"), 3 >> 1);
        j_0 j_08 = this;
        j_07.p = new EnumSetting<Ό>(Timer.$("W.]"), Ό.NEW_GRIM);
        j_0 j_09 = this;
        ((j_0)((Object)new NumberSetting<Integer>((String)InputBuilder.$((String)"|FF@NFZ]UE"), Integer.valueOf((int)(5 >> 3)), Integer.valueOf((int)(3 >> 2)), Integer.valueOf((int)100)))).ԝ = NumberSetting.setVisibility(() -> {
            EnumSetting<Ό> enumSetting = this.p;
            if (Setting.getValue() != Ό.JUMP) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        j_0 j_012 = this;
        j_012 = this;
        j_012 = j_012;
        ((j_0)((Object)new NumberSetting<Integer>((String)Timer.$((String)"]8L#[+T"), Integer.valueOf((int)(3 & 4)), Integer.valueOf((int)(5 >> 3)), Integer.valueOf((int)100)))).Ā = NumberSetting.setVisibility(() -> {
            EnumSetting<Ό> enumSetting = this.p;
            if (Setting.getValue() != Ό.JUMP) {
                return (2 ^ 3) != 0;
            }
            return false;
        });
        j_0 j_013 = this;
        NumberSetting<Integer> numberSetting = new NumberSetting<Integer>(InputBuilder.$("`[UGGHW]]FZmQEUP"), 50, 10, 200);
        j_0 j_014 = this;
        ((j_0)((Object)NumberSetting.setVisibility((BooleanSupplier)(BooleanSupplier)LambdaMetafactory.metafactory(null, null, null, ()Z, lambda$new$3(), ()Z)((j_0)this)))).Ԑ = NumberSetting.setHidden(3 >> 1);
        j_0 j_015 = this;
        NumberSetting<Integer> numberSetting2 = new NumberSetting<Integer>(Timer.$("Y?K/l#[!K"), 10, 5 >> 2, 200);
        j_0 j_016 = this;
        ((j_0)((Object)NumberSetting.setVisibility((BooleanSupplier)(BooleanSupplier)LambdaMetafactory.metafactory(null, null, null, ()Z, lambda$new$4(), ()Z)((j_0)this)))).Ɩ = NumberSetting.setHidden((4 ^ 5) != 0);
        j_0 j_018 = this;
        j_018 = j_018;
        int n = 3;
        j_0 j_020 = j_017;
        j_020 = this;
        ((j_0)((Object)new BooleanSetting((String)InputBuilder.$((String)"mQKAN"), (Boolean)Boolean.valueOf((2 & 5) != 0)))).ʌ = BooleanSetting.setHidden(5 >> 2);
        j_0 j_021 = this;
        boolean bl2 = 4 ^ 5;
        ((j_0)((Object)new BooleanSetting((String)Timer.$((String)"\rJ#UW>Q%V]9L"), (Boolean)Boolean.valueOf((boolean)bl2)))).З = BooleanSetting.setHidden((3 & 5) != 0);
        j_0 j_022 = this;
        j_020.ů = new ArrayDeque<class_6373>();
        j_0 j_023 = this;
        j_021.Â = new HashSet<class_6374>();
        j_0 j_024 = this;
        j_020.Ƕ = new Timer();
        String[] stringArray = new String[j_017];
        stringArray[3 & 4] = InputBuilder.$("hZ]]bZFWBVHWB");
        stringArray[3 & 5] = Timer.$("V>Qz");
        stringArray[2] = InputBuilder.$("zFd\\GA");
        Module.addAliases(stringArray);
        BooleanSetting booleanSetting = this.Э;
        Setting[] settingArray = new Setting[3];
        settingArray[5 >> 3] = this.Ĥ;
        settingArray[5 >> 2] = this.ɣ;
        settingArray[2] = this.o;
        Setting.addSubSettings(settingArray);
        j_0 j_025 = this;
        Setting[] settingArray2 = new Setting[8];
        settingArray2[3 >> 2] = this.Э;
        settingArray2[2 ^ 3] = this.p;
        settingArray2[2] = this.ԝ;
        settingArray2[3] = this.Ā;
        settingArray2[4] = this.Ԑ;
        settingArray2[5] = this.Ɩ;
        settingArray2[6] = this.ʌ;
        settingArray2[7] = this.З;
        Module.registerSettings(settingArray2);
    }

    /*
     * Exception decompiling
     */
    @Subscribe(priority=-1000, stage=Stage.ALL)
    private void ě(EventPlayerUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl59 : DUP - null : trying to set 3 previously set to 5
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

    private /* synthetic */ boolean lambda$new$3() {
        EnumSetting<Ό> enumSetting = this.p;
        if (Setting.getValue() == Ό.NEW_GRIM) {
            return 3 >> 1;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    private void Ț(class_2596<?> var1, EventPacket$Receive var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl154 : RETURN - null : trying to set 6 previously set to 8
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

    private /* synthetic */ void lambda$processPacket$5(EventPacket$Receive eventPacket$Receive, class_2596 object) {
        j_0 j_02 = j_03;
        j_0 j_03 = object;
        Object object2 = object = j_02;
        EventPacket$Receive eventPacket$Receive2 = eventPacket$Receive;
        j_0.Ț((class_2596)j_03, eventPacket$Receive2);
    }

    /*
     * Exception decompiling
     */
    @Subscribe(priority=1000)
    private void ȵ(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl130 : GETSTATIC - null : trying to set 4 previously set to 17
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
        int n;
        int n2;
        j_0 j_02 = this;
        j_02.о = n2 = 2 & 5;
        j_02.Ƴ = n = n2;
        j_0 j_03 = this;
        int n3 = 5 >> 3;
        j_03.Ʉ = n3;
        int n4 = n3;
        j_03.ǵ = n4;
        int n5 = n3;
        j_03.ʀ = n5;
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

    private static /* synthetic */ void lambda$wrap$0(j_0 j_02, EventPacket$Receive eventPacket$Receive, Object object) {
        j_02.lambda$processPacket$5(eventPacket$Receive, (class_2596)object);
    }
}

