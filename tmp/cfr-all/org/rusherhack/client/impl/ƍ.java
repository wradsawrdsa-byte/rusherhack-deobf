/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_2561
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.LambdaMetafactory;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.HudElement$SnapPoint;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.impl.render.ԡ;
import org.rusherhack.client.impl.Х;
import org.rusherhack.client.impl.Ӕ;
import org.rusherhack.client.impl.ԃ_0;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class ƍ
extends ShortListHudElement {
    private final BooleanSetting ԉ;
    private final EnumSetting<ԃ_0> Ǻ;
    private final BooleanSetting я;
    private final BooleanSetting ɯ;
    public static ƍ Ǵ;
    private final DecimalFormat ƫ;
    private final DecimalFormat Ȱ;
    private final DecimalFormat Ƽ;
    private final DecimalFormat Ӛ;
    private final BooleanSetting Š;
    private final ColorSetting Ӈ;
    private final BooleanSetting ӆ;
    private static final Map p;

    /*
     * Exception decompiling
     */
    @Override
    public class_2561[] getComponents() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl606 : ALOAD_0 - null : trying to set 60 previously set to 65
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
    public String Ƚ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl26 : ILOAD - null : trying to set 4 previously set to 2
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

    private static /* synthetic */ boolean lambda$new$1() {
        Setting[] settingArray = Х.ʊ();
        IHudManager iHudManager = RusherHackAPI.getHudManager();
        if (!IHudManager.isThemeColorSynced()) {
            return 5 >> 2;
        }
        return false;
    }

    public ƍ() {
        Ӕ ӕ;
        ƍ ƍ2 = this;
        ƍ ƍ3 = ƍ2;
        super(ԡ.Ǥ("\bZ+\\,\\7["));
        ƍ ƍ4 = this;
        ƍ2.Ӛ = new DecimalFormat(PlayerReference.$("ZHZV"));
        ƍ ƍ5 = this;
        ƍ4.ƫ = new DecimalFormat(ԡ.Ǥ("{{{{{hh"));
        ƍ ƍ6 = this;
        ƍ2.Ƽ = new DecimalFormat(PlayerReference.$("E"));
        ƍ ƍ7 = this;
        ƍ2.Ȱ = new DecimalFormat(ԡ.Ǥ("{t{t{"));
        ƍ ƍ8 = this;
        ƍ2.Ǻ = new EnumSetting<ԃ_0>(PlayerReference.$("#\b\b\b\n"), ԃ_0.SEPARATED);
        ƍ ƍ9 = this;
        ((ƍ)((Object)new BooleanSetting((String)ԡ.Ǥ((String)"|6A=G<\\5P6F1Z6T4l"), (Boolean)Boolean.valueOf((boolean)(3 >> 2))))).ɯ = BooleanSetting.setVisibility(() -> {
            Setting[] settingArray = Х.ʊ();
            EnumSetting<ԃ_0> enumSetting = this.Ǻ;
            ԃ_0 ԃ_02 = (ԃ_0)((Object)((Object)Setting.getValue()));
            if (!ԃ_0.equals((Object)ԃ_0.OFF)) {
                return 3 >> 1;
            }
            return false;
        });
        ƍ ƍ10 = this;
        ƍ10.ӆ = new BooleanSetting(PlayerReference.$("*\n"), (4 ^ 5) != 0);
        ƍ ƍ11 = this;
        ƍ10.ԉ = new BooleanSetting(ԡ.Ǥ("v7Y7["), 5 >> 2);
        ƍ ƍ12 = this;
        Ӕ ӕ2 = ӕ;
        ӕ = new Ӕ(this, PlayerReference.$("%\n"), new Color(3 & 4, 100, 255));
        ((ƍ)((Object)ColorSetting.setVisibility((BooleanSupplier)(BooleanSupplier)LambdaMetafactory.metafactory(null, null, null, ()Z, lambda$new$1(), ()Z)()))).Ӈ = ColorSetting.setAlphaAllowed((3 & 4) != 0);
        Setting[] settingArray = Х.ʊ();
        ƍ ƍ13 = this;
        ƍ ƍ14 = ƍ13;
        ƍ ƍ15 = this;
        ƍ ƍ16 = ƍ13;
        ƍ ƍ17 = ƍ15;
        ƍ ƍ18 = this;
        this.я = new BooleanSetting(ԡ.Ǥ("v7X5T"), 5 >> 3);
        ƍ ƍ19 = this;
        this.Š = new BooleanSetting(PlayerReference.$(".\t"), (4 ^ 5) != 0);
        HudElement.setDescription(ԡ.Ǥ("\f]=(Y9L=GFxV-G*P6AxV7Z*Q1[9A=F"));
        Ǵ = this;
        HudElement.setToggled((boolean)ƍ15);
        HudElement.setSnapPoint(HudElement$SnapPoint.BOTTOM_LEFT);
        BooleanSetting booleanSetting = ((ƍ)(3 >> 1)).ӆ;
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 ^ 3] = this.ԉ;
        settingArray2[3 & 5] = this.Ӈ;
        Setting.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[5];
        settingArray3[3 ^ 3] = this.Ǻ;
        settingArray3[3 >> 1] = this.ɯ;
        settingArray3[2] = this.ӆ;
        settingArray3[3] = this.я;
        settingArray3[4] = this.Š;
        IFeatureConfigurable.registerSettings(settingArray3);
        ƍ ƍ20 = this;
        if (ƍ20 != null) {
            Setting.Ǭ(true);
        }
    }

    static {
        p = new HashMap(13);
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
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

