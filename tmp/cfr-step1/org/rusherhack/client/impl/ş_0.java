/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.client.chat.EventChatMessage;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.Pair;

/*
 * Renamed from org.rusherhack.client.impl.ş
 */
public final class ş_0
extends ToggleableModule {
    private final StringSetting ɮ;
    private final BooleanSetting R;
    private final BooleanSetting Ɋ;
    private final BooleanSetting U;
    private final BooleanSetting ӹ;
    private final BooleanSetting Ǖ;
    private final BooleanSetting ɨ;
    private final StringSetting ɺ;
    private final String ª;
    private static final Map e = new HashMap(13);

    public ş_0() {
        ş_0 ş_02 = this;
        ş_0 ş_03 = ş_02;
        super(Pair.$("A)]\tY8L&M"), CommandException.$("SOfU[fSq[~Vks^vI2NwBffU2C}O`qRsN2WwIa[u_a"), ModuleCategory.CHAT);
        ş_0 ş_04 = this;
        ş_02.Ǖ = new BooleanSetting(Pair.$("\\;]'D"), CommandException.$("WTsX~_2Nz_2[pS~SfC2N}gIwqOaN}W2NwBf"), (3 & 4) != 0);
        ş_0 ş_05 = this;
        ş_04.ɺ = new StringSetting(Pair.$("L0]"), "rusherhack");
        ş_0 ş_06 = this;
        ş_02.ɨ = new BooleanSetting(CommandException.$("hsTvU"), Pair.$("h8Y-G,\t)\t:H&M'DhG=D*L:\t)]h] LhL&MhF.\t1F=[hD-Z;H/L"), (3 & 4) != 0);
        ş_0 ş_07 = this;
        ş_02.Ɋ = new BooleanSetting(CommandException.$("j`_tSj"), 5 >> 3);
        ş_0 ş_08 = this;
        ş_02.ӹ = new BooleanSetting(Pair.$("\\.O!Q"), (4 ^ 5) != 0);
        ş_0 ş_09 = this;
        ş_02.R = new BooleanSetting(CommandException.$("P_fMw_|"), (3 ^ 3) != 0);
        ş_0 ş_010 = this;
        ş_02.U = new BooleanSetting(Pair.$("z-Y)[)]'["), (3 & 5) != 0);
        ş_0 ş_011 = this;
        ((ş_0)((Object)new StringSetting((String)CommandException.$((String)"iwJsHsN}H2NwBf"), (String)Pair.$((String)"U")))).ɮ = StringSetting.setVisibility(this.U::getValue);
        this.ª = "ʳᵘˢʰᵉʳʰᵃᶜᵏ";
        BooleanSetting booleanSetting = this.Ǖ;
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[2 & 5] = this.ɺ;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting2 = this.U;
        Setting[] settingArray2 = new Setting[5 >> 2];
        settingArray2[5 >> 3] = this.ɮ;
        Setting.addSubSettings(settingArray2);
        ş_0 ş_012 = this;
        Setting[] settingArray3 = new Setting[6];
        settingArray3[3 >> 2] = this.Ǖ;
        settingArray3[3 >> 1] = this.ɨ;
        settingArray3[2] = this.Ɋ;
        settingArray3[3] = this.ӹ;
        settingArray3[4] = this.R;
        settingArray3[5] = this.U;
        Module.registerSettings(settingArray3);
    }

    /*
     * Exception decompiling
     */
    private String ȶ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl58 : INVOKEDYNAMIC - null : trying to set 7 previously set to 8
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
    private void Ą(EventChatMessage var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl115 : ALOAD_1 - null : trying to set 16 previously set to 17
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

