/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_243
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_243;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.impl.ɝ;
import org.rusherhack.client.impl.է_0;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.StringUtils;

public final class φ
extends ToggleableModule {
    private final BooleanSetting ƒ;
    private final BooleanSetting ӛ;
    private final BooleanSetting յ;
    private final BooleanSetting Җ;
    private final ColorSetting Ы;
    private final NumberSetting<Float> ή;
    private final NumberSetting<Float> ξ;
    private final BooleanSetting ϩ;
    private final EnumSetting<է_0> Ӵ;
    private final BooleanSetting ս;
    private final BooleanSetting m;
    private static final Map e = new HashMap(13);

    /*
     * Exception decompiling
     */
    private HashMap<Waypoint, class_243> Ќ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl24 : INVOKESTATIC - null : trying to set 8 previously set to 5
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
    private void b(EventRender3D var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl35 : ALOAD_1 - null : trying to set 36 previously set to 10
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
    private void η(EventRender2D var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl77 : INVOKESTATIC - null : trying to set 27 previously set to 16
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
    private void э(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl29 : INVOKESTATIC - null : trying to set 10 previously set to 7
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

    public φ() {
        φ φ2 = this;
        φ φ3 = φ2;
        super(StringUtils.$("(>\r?\""), Animation.$("1|xBm\rt\fi=sBi\nxBj\royB|\fyBkx=up"), ModuleCategory.WORLD);
        φ φ4 = this;
        φ2.Ӵ = new EnumSetting<է_0>(StringUtils.$(")> 4"), է_0.COORDS);
        φ φ5 = this;
        φ4.ƒ = new BooleanSetting(Animation.$("Spiz"), (2 ^ 3) != 0);
        φ φ6 = this;
        φ2.Җ = new BooleanSetting(StringUtils.$("'$%<\">\n%"), 5 >> 2);
        φ φ7 = this;
        φ2.m = new BooleanSetting(Animation.$("4xi~q"), (3 & 5) != 0);
        φ φ8 = this;
        φ2.ξ = new NumberSetting<Float>(StringUtils.$("0\b4"), Float.valueOf(1.0f), Float.valueOf(0.1f), Float.valueOf(5.0f));
        φ φ9 = this;
        φ2.ս = new BooleanSetting(Animation.$(" xp"), (3 & 5) != 0);
        φ φ10 = this;
        φ2.յ = new BooleanSetting(StringUtils.$(")"), (2 & 5) != 0);
        φ φ11 = this;
        φ2.ϩ = new BooleanSetting(Animation.$("6o~o"), 5 >> 3);
        φ φ12 = this;
        φ2.ӛ = new BooleanSetting(StringUtils.$("%$> 82?\n4%"), 5 >> 3);
        φ φ13 = this;
        φ2.ή = new NumberSetting<Float>(Animation.$("Osx"), Float.valueOf(20.0f), Float.valueOf(0.0f), Float.valueOf(100.0f));
        φ φ14 = this;
        ((φ)((Object)new ColorSetting((String)StringUtils.$((String)"=#"), (Color)Color.CYAN))).Ы = ColorSetting.setThemeSync((4 ^ 5) != 0);
        BooleanSetting booleanSetting = φ2.ƒ;
        Setting[] settingArray = new Setting[3];
        settingArray[5 >> 3] = this.Җ;
        settingArray[4 ^ 5] = this.m;
        settingArray[2] = this.ξ;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting2 = this.ӛ;
        Setting[] settingArray2 = new Setting[3 & 5];
        settingArray2[3 ^ 3] = this.ή;
        Setting.addSubSettings(settingArray2);
        φ φ15 = this;
        Setting[] settingArray3 = new Setting[7];
        settingArray3[3 & 4] = this.Ӵ;
        settingArray3[2 ^ 3] = this.ƒ;
        settingArray3[2] = this.ս;
        settingArray3[3] = this.յ;
        settingArray3[4] = this.ϩ;
        settingArray3[5] = this.ӛ;
        settingArray3[6] = this.Ы;
        Module.registerSettings(settingArray3);
    }

    public ModuleCommand Ȋ() {
        φ φ2 = this;
        return new ɝ(φ2, φ2);
    }

    @Override
    public AbstractCommand createCommand() {
        φ φ2 = this;
        return φ.Ȋ();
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

