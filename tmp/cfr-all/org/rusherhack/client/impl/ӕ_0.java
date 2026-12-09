/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.к_0;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.core.utils.Pair;

/*
 * Renamed from org.rusherhack.client.impl.ӕ
 */
public final class ӕ_0
extends TextHudElement {
    private double Ρ;
    private final EnumSetting<к_0> Ӳ;
    private final LinkedList<Double> º;
    private final NumberSetting<Double> Ǹ;
    private final BooleanSetting ě;
    private static final Map p = new HashMap(13);

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public String getText() {
        ӕ_0 ӕ_02 = string2;
        String string = MathUtils.round(ӕ_02.Ρ, 2) + " b/s";
        String string2 = MathUtils.round(ӕ_02.Ρ * 3.6, 4 ^ 5) + " km/h";
        EnumSetting<к_0> enumSetting = ӕ_02.Ӳ;
        к_0 к_02 = (к_0)((Object)Setting.getValue());
        switch (к_0.ordinal()) {
            default: {
                throw new MatchException(null, null);
            }
            case 0: {
                return string;
            }
            case 1: {
                return string2;
            }
            case 2: 
        }
        return (String)string2 + " (" + string + ")";
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void Ⱦ(EventPlayerUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl22 : CHECKCAST - null : trying to set 6 previously set to 2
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

    public ӕ_0() {
        double d2;
        ӕ_0 ӕ_02 = this;
        ӕ_0 ӕ_03 = ӕ_02;
        super(Pair.$("z8L-M"));
        ӕ_0 ӕ_04 = this;
        this.Ӳ = new EnumSetting<к_0>(Scrollbar.$("q+]=I<Y#Y H"), к_0.BPS);
        ӕ_0 ӕ_05 = this;
        ӕ_04.ě = new BooleanSetting(Pair.$("h>L:H/L"), (2 & 5) != 0);
        ӕ_0 ӕ_06 = this;
        this.Ǹ = new NumberSetting<Double>(Scrollbar.$("U#Y"), 2.0, 0.5, 10.0);
        ӕ_0 ӕ_07 = this;
        this.º = new LinkedList();
        ӕ_02.Ρ = d2 = 0.0;
        HudElement.setDescription(Pair.$("A-\t8E)P-[oZhJ=[:L&]hZ8L-M"));
        BooleanSetting booleanSetting = ӕ_02.ě;
        Setting[] settingArray = new Setting[5 >> 2];
        settingArray[5 >> 3] = this.Ǹ;
        Setting.addSubSettings(settingArray);
        ӕ_0 ӕ_08 = this;
        Setting[] settingArray2 = new Setting[2];
        settingArray2[2 & 5] = this.Ӳ;
        settingArray2[5 >> 2] = this.ě;
        IFeatureConfigurable.registerSettings(settingArray2);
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
}

