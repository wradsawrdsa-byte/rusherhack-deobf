/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_304
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.class_151;
import net.minecraft.class_304;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ResizeableHudElement;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.impl.ê_0;
import org.rusherhack.client.impl.Х;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;

public final class h
extends ResizeableHudElement {
    private final BooleanSetting Ӣ;
    private final BooleanSetting ӊ;
    private final ColorSetting Ţ;
    private static final Map p = new HashMap(13);

    private static /* synthetic */ boolean lambda$new$0() {
        Setting[] settingArray = Х.ʊ();
        IHudManager iHudManager = RusherHackAPI.getHudManager();
        if (!IHudManager.isThemeColorSynced()) {
            return 3 >> 1;
        }
        return false;
    }

    @Override
    public double getHeight() {
        return 129.0;
    }

    private int ӂ(class_304 object) {
        Setting[] settingArray = Х.ʊ();
        h h2 = h3;
        h h3 = object;
        object = h2;
        h h4 = h3;
        if (class_304.method_1434()) {
            return 0x7D000000;
        }
        return 0x32000000;
    }

    public h() {
        super(CommandProcessingSink.$("0=&,"));
        ê_0 ê_02;
        h h2 = this;
        h h3 = this;
        ê_0 ê_03 = ê_02;
        h h4 = h3;
        ê_02 = new ê_0(h3, MathUtils.$("esJsT"), new Color(3 >> 2, 100, 255));
        ((h)((Object)ColorSetting.setVisibility((BooleanSupplier)(BooleanSupplier)LambdaMetafactory.metafactory(null, null, null, ()Z, lambda$new$0(), ()Z)()))).Ţ = ColorSetting.setAlphaAllowed(3 >> 2);
        h h5 = this;
        int n = 3;
        h h6 = h5;
        h h7 = this;
        h7.ӊ = new BooleanSetting(CommandProcessingSink.$("<,3<='"), 3 >> 1);
        h h8 = this;
        h7.Ӣ = new BooleanSetting(MathUtils.$("ulGC^ShRsH"), (3 & 5) != 0);
        HudElement.setDescription(CommandProcessingSink.$("&:Q>(i&,,=Q\"0i;i,'i;:,"));
        Setting[] settingArray = new Setting[h5];
        settingArray[3 >> 2] = this.Ţ;
        settingArray[3 >> 1] = this.ӊ;
        settingArray[2] = this.Ӣ;
        IFeatureConfigurable.registerSettings(settingArray);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void renderContent(RenderContext var1, double var2, double var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl510 : INVOKESTATIC - null : trying to set 48 previously set to 53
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
    public double getWidth() {
        return 129.0;
    }

    private static class_151 b(class_151 class_1512) {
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

