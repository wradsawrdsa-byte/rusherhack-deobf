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
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.ƭ_0;
import org.rusherhack.client.impl.ȇ;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.core.utils.Timer;

/*
 * Renamed from org.rusherhack.client.impl.ҟ
 */
public final class ҟ_0
extends ToggleableModule {
    private final Timer ԝ;
    private final BooleanSetting ſ;
    private final ȇ Ľ;
    private final NumberSetting<Float> Ȍ;
    private static final Map e = new HashMap(13);

    public ҟ_0() {
        ҟ_0 ҟ_02 = this;
        int n = 3;
        ҟ_0 ҟ_03 = ҟ_02;
        super(MathUtils.$("HTuA{CndsR"), DrawMode.$("Erphifpngfhk}'espfgl$bjsmsmbw'poes$fvb$hj'}hqu$dvhwtlfmu"), ModuleCategory.COMBAT);
        ҟ_0 ҟ_04 = this;
        this.ſ = new BooleanSetting(MathUtils.$("qyGlIretCM"), (2 & 5) != 0);
        ҟ_0 ҟ_05 = this;
        ҟ_04.Ȍ = new NumberSetting<Float>(DrawMode.$("FpsedoTtbac"), Float.valueOf(5.0f), Float.valueOf(1.0f), Float.valueOf(20.0f));
        ҟ_0 ҟ_06 = this;
        ((ҟ_0)((Object)new ȇ())).Ľ = ȇ.Є((4 ^ 5) != 0, (2 & 5) != 0);
        ҟ_0 ҟ_07 = this;
        ҟ_02.ԝ = new Timer();
        Setting[] settingArray = new Setting[ҟ_02];
        settingArray[3 & 4] = this.ſ;
        settingArray[3 & 5] = this.Ȍ;
        settingArray[2] = this.Ľ;
        Module.registerSettings(settingArray);
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    public void ի(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl147 : INVOKESTATIC - null : trying to set 8 previously set to 14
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

    private boolean ȩ(class_1799 object) {
        int[] nArray = ƭ_0.ƒ();
        ҟ_0 ҟ_02 = ҟ_03;
        ҟ_0 ҟ_03 = object;
        object = ҟ_02;
        BooleanSetting booleanSetting = ((ҟ_0)object).ſ;
        Boolean bl = (Boolean)Setting.getValue();
        if (!Boolean.booleanValue()) {
            return (4 ^ 5) != 0;
        }
        return ItemUtils.isMeleeWeapon((class_1799)ҟ_03);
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

