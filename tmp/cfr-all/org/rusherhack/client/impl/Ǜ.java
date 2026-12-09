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
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.impl.Ã;
import org.rusherhack.client.impl.Ӟ;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class Ǜ
extends ShortListHudElement {
    private final ColorSetting ɱ;
    private double Ǆ;
    private BooleanSetting Ӆ;
    private final BooleanSetting ŉ;
    private int Ԋ;
    private final BooleanSetting ӫ;
    private BooleanSetting X;
    private static final Map p = new HashMap(13);

    /*
     * Exception decompiling
     */
    @Override
    public void tick() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl29 : ALOAD - null : trying to set 7 previously set to 1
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
    public class_2561[] getComponents() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl121 : ALOAD - null : trying to set 14 previously set to 16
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

    public Ǜ() {
        Ã ã;
        BooleanSetting booleanSetting;
        BooleanSetting booleanSetting2;
        String[] stringArray = Ӟ.Ϸ();
        Ǜ ǜ = this;
        Ǜ ǜ2 = ǜ;
        super(ItemReference.$("lJ5GFM"));
        Ǜ ǜ3 = this;
        ǜ.Ӆ = booleanSetting2 = new BooleanSetting(Animation.$("Nsqn"), 3 >> 1);
        Ǜ ǜ4 = this;
        ǜ3.X = booleanSetting = new BooleanSetting(ItemReference.$("{]CZ"), (3 ^ 3) != 0);
        Ǜ ǜ5 = this;
        ǜ.ӫ = new BooleanSetting(Animation.$("Qq"), 3 >> 1);
        Ǜ ǜ6 = this;
        Ã ã2 = ã;
        ã = new Ã(this, ItemReference.$("5GG"), new Color(3 >> 2, 100, 255));
        ((Ǜ)((Object)ColorSetting.setVisibility((BooleanSupplier)(BooleanSupplier)LambdaMetafactory.metafactory(null, null, null, ()Z, lambda$new$0(), ()Z)()))).ɱ = ColorSetting.setAlphaAllowed((3 & 4) != 0);
        Ǜ ǜ7 = this;
        Ǜ ǜ8 = ǜ7;
        Ǜ ǜ9 = this;
        ǜ7.ŉ = new BooleanSetting(Animation.$("^\rq\rs"), 3 >> 1);
        HudElement.setDescription(ItemReference.$("k]\\\b@\b]JZVG\b@[[VA\b@\bMLZVL[IK"));
        BooleanSetting booleanSetting3 = ǜ7.ӫ;
        Setting[] settingArray = new Setting[2];
        settingArray[3 & 4] = this.ɱ;
        settingArray[3 & 5] = this.ŉ;
        Setting.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3];
        settingArray2[3 >> 2] = this.ӫ;
        settingArray2[4 ^ 5] = this.Ӆ;
        settingArray2[2] = this.X;
        IFeatureConfigurable.registerSettings(settingArray2);
        Ǜ ǜ10 = this;
    }

    private static /* synthetic */ boolean lambda$new$0() {
        String[] stringArray = Ӟ.Ϸ();
        IHudManager iHudManager = RusherHackAPI.getHudManager();
        if (!IHudManager.isThemeColorSynced()) {
            return 5 >> 2;
        }
        return false;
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

