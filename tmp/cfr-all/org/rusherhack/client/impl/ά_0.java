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
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.impl.render.ԡ;
import org.rusherhack.client.impl.ʈ;
import org.rusherhack.client.impl.Х;
import org.rusherhack.client.τ;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

/*
 * Renamed from org.rusherhack.client.impl.ά
 */
public final class ά_0
extends ShortListHudElement {
    private final DecimalFormat π;
    private final BooleanSetting ų;
    private final ColorSetting ƹ;
    private final BooleanSetting Ϩ;
    private final BooleanSetting Ŗ;
    private static final Map p = new HashMap(13);

    /*
     * Exception decompiling
     */
    @Override
    public class_2561[] getComponents() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl123 : ALOAD - null : trying to set 16 previously set to 18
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

    private static /* synthetic */ boolean lambda$new$0() {
        Setting[] settingArray = Х.ʊ();
        IHudManager iHudManager = RusherHackAPI.getHudManager();
        if (!IHudManager.isThemeColorSynced()) {
            return 5 >> 2;
        }
        return false;
    }

    public ά_0() {
        super(ԡ.Ǥ("@6R=G"));
        ʈ ʈ2;
        ά_0 ά_02 = this;
        this.ų = new BooleanSetting(τ.ˤ("QTPq"), 5 >> 2);
        ά_0 ά_03 = this;
        ʈ ʈ3 = ʈ2;
        ʈ2 = new ʈ(this, ԡ.Ǥ("v7Y7G"), new Color(5 >> 3, 100, 255));
        ((ά_0)((Object)ColorSetting.setVisibility((BooleanSupplier)(BooleanSupplier)LambdaMetafactory.metafactory(null, null, null, ()Z, lambda$new$0(), ()Z)()))).ƹ = ColorSetting.setAlphaAllowed((2 & 5) != 0);
        ά_0 ά_04 = this;
        ά_0 ά_05 = ά_04;
        ά_0 ά_06 = this;
        ά_06.Ŗ = new BooleanSetting(τ.ˤ("^ZqZs"), (3 & 5) != 0);
        ά_0 ά_07 = this;
        ά_06.Ϩ = new BooleanSetting(ԡ.Ǥ("T,@*T,\\7["), 5 >> 2);
        ά_0 ά_08 = this;
        ά_04.π = new DecimalFormat(τ.ˤ(">>"));
        HudElement.setDescription(ԡ.Ǥ("a0PxE4T!P*+;@*G=[,0@6R=GxT6QxF9A-G9A1Z64P.P4F"));
        BooleanSetting booleanSetting = ά_04.ų;
        Setting[] settingArray = new Setting[2];
        settingArray[2 & 5] = this.ƹ;
        settingArray[5 >> 2] = this.Ŗ;
        Setting.addSubSettings(settingArray);
        ά_0 ά_09 = this;
        Setting[] settingArray2 = new Setting[2];
        settingArray2[5 >> 3] = this.ų;
        settingArray2[3 >> 1] = this.Ϩ;
        IFeatureConfigurable.registerSettings(settingArray2);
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

