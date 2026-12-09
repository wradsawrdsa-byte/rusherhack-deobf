/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_247
 *  net.minecraft.class_259
 *  net.minecraft.class_265
 *  org.rusherhack.client.api.Globals
 *  org.rusherhack.client.api.accessors.render.IMixinGameRenderer
 *  org.rusherhack.client.api.events.client.EventUpdate
 *  org.rusherhack.client.api.events.render.EventRender3D
 *  org.rusherhack.client.api.feature.command.arg.BlockReference
 *  org.rusherhack.client.api.feature.module.Module
 *  org.rusherhack.client.api.feature.module.ModuleCategory
 *  org.rusherhack.client.api.feature.module.ToggleableModule
 *  org.rusherhack.client.api.setting.ColorSetting
 *  org.rusherhack.core.event.subscribe.Subscribe
 *  org.rusherhack.core.setting.BooleanSetting
 *  org.rusherhack.core.setting.NumberSetting
 *  org.rusherhack.core.setting.Setting
 *  org.rusherhack.core.utils.Pair
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_247;
import net.minecraft.class_259;
import net.minecraft.class_265;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.render.IMixinGameRenderer;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;

public final class ù
extends ToggleableModule {
    private class_265 ý;
    private class_2338 Ԑ;
    private class_265 π;
    private final BooleanSetting ҹ;
    private class_2248 Н;
    private final NumberSetting<Float> р;
    private final BooleanSetting Ѻ;
    private final ColorSetting ҽ;
    private static final Map e = new HashMap(13);

    public void onEnable() {
        IMixinGameRenderer iMixinGameRenderer = (IMixinGameRenderer)Globals.mc.field_1773;
        IMixinGameRenderer.setRenderBlockOutline((boolean)(3 >> 2));
    }

    private static /* synthetic */ void lambda$onUpdate$0(class_265[] class_265Array, double d, double d2, double d3, double d4, double d5, double d6) {
        d -= 0.001;
        d2 -= 0.001;
        d3 -= 0.001;
        d4 += 0.001;
        d5 += 0.001;
        d6 += 0.001;
        class_247 class_2472 = class_247.field_1366;
        class_265 class_2652 = class_259.method_1081((double)d, (double)d2, (double)d3, (double)d4, (double)d5, (double)d6);
        class_265Array[5 >> 3] = class_259.method_1082((class_265)class_265Array[2 & 5], (class_265)class_2652, (class_247)class_2472);
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void L(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl188 : ALOAD - null : trying to set 9 previously set to 11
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
    @Subscribe(priority=400)
    private void ɘ(EventRender3D var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl147 : ALOAD - null : trying to set 16 previously set to 18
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

    public void onDisable() {
        IMixinGameRenderer iMixinGameRenderer = (IMixinGameRenderer)Globals.mc.field_1773;
        IMixinGameRenderer.setRenderBlockOutline((2 ^ 3) != 0);
    }

    public ù() {
        ù ù2 = this;
        ù ù3 = ù2;
        int n = 4 ^ 5;
        ù ù4 = ù2;
        ù ù5 = this;
        super(BlockReference.$((String)"8\r<!\";9"), Pair.$((String)"a!N E!N ];\t<A-\t*E'J#\t1F=\t)[-\t$F'B!G/\t)]"), ModuleCategory.RENDER);
        ù ù6 = this;
        new NumberSetting((String)BlockReference.$((String)":?49$"), (String)Pair.$((String)"A!J#G-Z;\t'Oh] LhF=]$@&L"), (Number)Float.valueOf((float)1.5f), (Number)Float.valueOf((float)0.1f), (Number)Float.valueOf((float)5.0f)).р = NumberSetting.incremental((double)0.5);
        ù ù7 = this;
        this.ҹ = new BooleanSetting(BlockReference.$((String)"'?:2#9\t"), Boolean.valueOf((3 & 5) != 0));
        ù ù8 = this;
        ù6.Ѻ = new BooleanSetting(Pair.$((String)"@$E"), BlockReference.$((String)"(>;N#2N?0;0#3N58\r<N #ww\r88"), Boolean.valueOf((2 ^ 3) != 0));
        ù ù9 = this;
        new ColorSetting((String)Pair.$((String)"j'E'["), (Color)new Color((int)(3 & 4), (int)255, (int)255, (int)50)).ҽ = ColorSetting.setThemeSync((2 ^ 3) != 0);
        ù ù10 = this;
        this.ý = ù10;
        Object var8_2 = null;
        this.π = var8_2;
        Object var9_3 = null;
        ù5.Ԑ = var9_3;
        int n2 = null;
        ù5.Н = n2;
        String[] stringArray = new String[null];
        stringArray[3 & 4] = BlockReference.$((String)"8\r<&>\t?>\t?");
        Module.addAliases((String[])stringArray);
        ù ù11 = this;
        Setting[] settingArray = new Setting[4];
        settingArray[3 ^ 3] = this.р;
        settingArray[3 >> 1] = this.ҹ;
        settingArray[2] = this.Ѻ;
        settingArray[3] = this.ҽ;
        Module.registerSettings((Setting[])settingArray);
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

