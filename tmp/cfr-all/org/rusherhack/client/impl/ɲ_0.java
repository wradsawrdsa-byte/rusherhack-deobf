/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_1799
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.core.utils.Timer;

/*
 * Renamed from org.rusherhack.client.impl.ɲ
 */
public final class ɲ_0
extends ToggleableModule {
    private final Timer Ǿ;
    private final NumberSetting<Integer> Ҡ;
    private final BooleanSetting Բ;
    public static ɲ_0 μ;
    public final BooleanSetting җ;
    private final NumberSetting<Float> ô;
    private final BooleanSetting Ƽ;
    public final BooleanSetting ě;
    private final BooleanSetting ɦ;
    private final BooleanSetting ǆ;
    private final BooleanSetting w;
    private final NumberSetting<Integer> Գ;
    private final BooleanSetting Ǩ;
    private static final Map e;

    /*
     * Exception decompiling
     */
    @Subscribe
    private void Ѓ(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl326 : ALOAD_1 - null : trying to set 34 previously set to 35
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
    private static /* synthetic */ boolean lambda$useTrident$0(class_1799 var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl50 : ICONST_0 - null : trying to set 0 previously set to 1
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

    public ɲ_0() {
        ɲ_0 ɲ_03 = this;
        ɲ_03 = ɲ_03;
        super(Scrollbar.$("h<U*Y HK+]%O"), Pair.$("^-H#\t<A-\t?H1\t<A)]h}:@,L&];\t?F:B"), ModuleCategory.MOVEMENT);
        ɲ_0 ɲ_04 = this;
        ɲ_02.җ = new BooleanSetting(Scrollbar.$("R7K&Y<Y"), Pair.$("h$E'^;\t1F=\t<Fh\\;Lh]:@,L&];\t'\\<\t'Oh^)]-["), (2 ^ 3) != 0);
        ɲ_0 ɲ_05 = this;
        ɲ_04.ě = new BooleanSetting(Scrollbar.$("u O:] H"), Pair.$("\tE$F?ZhP'\\h]'\t!G;])G<E1\t=Z-\t<[!M-G<Z"), (4 ^ 5) != 0);
        ɲ_0 ɲ_06 = this;
        ɲ_02.Ǩ = new BooleanSetting(Scrollbar.$("L/Q"), Pair.$("\t\\<F%H<@+H$E1\t=Z-\t)\t<[!M-G<\t?A!E-\t:@/A<\t+E!J#@&N"), 5 >> 3);
        ɲ_0 ɲ_07 = this;
        ɲ_02.Գ = new NumberSetting<Integer>(Scrollbar.$("x+P/E"), 3, 3 >> 1, 20);
        ɲ_0 ɲ_08 = this;
        ɲ_02.ǆ = new BooleanSetting(Pair.$("h=]'k'F;]"), Scrollbar.$("I:S#]:U-]\"P7;O+:N'X+R:,S!O:9T'P+#S8U ["), (2 & 5) != 0);
        ɲ_0 ɲ_09 = this;
        ɲ_02.Ҡ = new NumberSetting<Integer>(Pair.$("m-E)P"), 3, 2 ^ 3, 20);
        ɲ_0 ɲ_010 = this;
        ɲ_02.ɦ = new BooleanSetting(Scrollbar.$("U:_&o>S!Z"), (3 ^ 3) != 0);
        ɲ_0 ɲ_011 = this;
        ɲ_02.ô = new NumberSetting<Float>(Pair.$("y!]+A"), Float.valueOf(0.0f), Float.valueOf(-90.0f), Float.valueOf(90.0f));
        ɲ_0 ɲ_012 = this;
        ɲ_02.w = new BooleanSetting(Scrollbar.$("\tN'Q\nU=],P+N"), Pair.$("k1Y)Z;\t/[!DhD'_-D-G<\t+A-J#Zh^ L&\t)\t<[!M-G<\t!Zh@&\t1F=[h@&_-G<F:P"), (4 ^ 5) != 0);
        ɲ_0 ɲ_013 = this;
        ɲ_02.Բ = new BooleanSetting(Scrollbar.$("u J+R:S<E"), (3 & 5) != 0);
        ɲ_0 ɲ_014 = this;
        boolean bl = 5 >> 2;
        ((ɲ_0)((Object)new BooleanSetting((String)Pair.$((String)"L;]"), (Boolean)Boolean.valueOf((boolean)bl)))).Ƽ = BooleanSetting.setHidden((3 & 5) != 0);
        ɲ_0 ɲ_015 = this;
        ɲ_02.Ǿ = new Timer();
        μ = ɲ_02;
        BooleanSetting booleanSetting = ɲ_02.Ǩ;
        Setting[] settingArray = new Setting[2 ^ 3];
        settingArray[5 >> 3] = this.Գ;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting2 = this.ǆ;
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 ^ 3] = this.Ҡ;
        settingArray2[2 ^ 3] = this.ɦ;
        Setting.addSubSettings(settingArray2);
        BooleanSetting booleanSetting3 = this.ɦ;
        Setting[] settingArray3 = new Setting[5 >> 2];
        settingArray3[2 & 5] = this.ô;
        Setting.addSubSettings(settingArray3);
        BooleanSetting booleanSetting4 = this.w;
        Setting[] settingArray4 = new Setting[2];
        settingArray4[3 >> 2] = this.Բ;
        settingArray4[4 ^ 5] = this.Ƽ;
        Setting.addSubSettings(settingArray4);
        ɲ_0 ɲ_016 = this;
        Setting[] settingArray5 = new Setting[5];
        settingArray5[3 >> 2] = this.җ;
        settingArray5[5 >> 2] = this.ě;
        settingArray5[2] = this.Ǩ;
        settingArray5[3] = this.ǆ;
        settingArray5[4] = this.w;
        Module.registerSettings(settingArray5);
    }

    /*
     * Exception decompiling
     */
    public void Ǫ(boolean var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl253 : RETURN - null : trying to set 15 previously set to 16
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
}

