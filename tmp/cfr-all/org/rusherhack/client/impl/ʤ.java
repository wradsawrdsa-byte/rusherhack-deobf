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
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.ƃ;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class ʤ
extends ToggleableModule {
    public final EnumSetting<ƃ> Ȳ;
    public final NumberSetting<Float> Ҟ;
    public static ʤ Ų;
    public final NumberSetting<Float> ț;
    private static final Map e;

    public ʤ() {
        super(Timer.$("j/Y)P"), CommandProcessingSink.$("41,-i\b&;Q =;* 'Q-:(*"), ModuleCategory.PLAYER);
        ʤ ʤ2 = this;
        this.Ȳ = new EnumSetting<ƃ>(Timer.$("W.]"), ƃ.NORMAL);
        ʤ ʤ3 = this;
        ((ʤ)((Object)new NumberSetting<Float>((String)CommandProcessingSink.$((String)"4' 0#,*"), Float.valueOf((float)6.0f), Float.valueOf((float)0.1f), Float.valueOf((float)6.0f)))).ț = NumberSetting.setVisibility(() -> {
            EnumSetting<ƃ> enumSetting = this.Ȳ;
            if (Setting.getValue() == ƃ.NORMAL) {
                return 5 >> 2;
            }
            return false;
        });
        ʤ ʤ4 = this;
        ʤ ʤ5 = this;
        ʤ ʤ6 = ʤ5;
        ((ʤ)((Object)new NumberSetting<Float>((String)Timer.$((String)"\bT%[!j/Y)P"), Float.valueOf((float)6.0f), Float.valueOf((float)0.1f), Float.valueOf((float)6.0f)))).Ҟ = NumberSetting.setVisibility(() -> {
            EnumSetting<ƃ> enumSetting = this.Ȳ;
            if (Setting.getValue() == ƃ.NORMAL) {
                return 5 >> 2;
            }
            return false;
        });
        ʤ ʤ7 = Ų = this;
        Setting[] settingArray = new Setting[3];
        settingArray[5 >> 3] = this.Ȳ;
        settingArray[5 >> 2] = this.ț;
        settingArray[2] = this.Ҟ;
        Module.registerSettings(settingArray);
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.ALL)
    private void Ҹ(EventPacket$Send var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl156 : GETSTATIC - null : trying to set 6 previously set to 7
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

