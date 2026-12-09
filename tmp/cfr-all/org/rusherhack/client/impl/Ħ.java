/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_2338
 *  net.minecraft.class_247
 *  net.minecraft.class_259
 *  net.minecraft.class_265
 *  net.minecraft.class_638
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_247;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_638;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.client.IMixinMultiPlayerGameMode;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.events.game.Ⱥ;
import org.rusherhack.client.impl.render.ԡ;
import org.rusherhack.client.impl.Ͱ;
import org.rusherhack.client.impl.Ғ;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Version;

public final class Ħ
extends ToggleableModule {
    private final BooleanSetting Ӌ;
    private final ColorSetting ɗ;
    private float М;
    private final EnumSetting<Ғ> ɀ;
    private final BooleanSetting Ϲ;
    private final BooleanSetting f;
    private final BooleanSetting Η;
    private final BooleanSetting þ;
    private final WeakHashMap<class_2338, Float> Ҥ;
    private final NumberSetting<Float> վ;
    private final ColorSetting ɛ;
    private static final Map e = new HashMap(13);

    @Subscribe
    private void ñ(EventUpdate object) {
        Ħ ħ = object2;
        Object object2 = object;
        object = ħ;
        WeakHashMap<class_2338, Float> weakHashMap = ((Ħ)object).Ҥ;
        Set set = WeakHashMap.entrySet();
        Set.removeIf(entry -> {
            class_638 class_6382 = Globals.mc.field_1687;
            Map.Entry entry2 = entry;
            return class_638.method_22347((class_2338)((class_2338)Map.Entry.getKey()));
        });
    }

    /*
     * Exception decompiling
     */
    public static void ʓ(class_2338 var0, int var1, int var2, double var3, boolean var5, boolean var6, boolean var7, Ғ var8, IRenderer3D var9) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl284 : RETURN - null : trying to set 11 previously set to 15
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
    @Subscribe(priority=-401)
    public void б(EventRender3D var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl167 : INVOKESTATIC - null : trying to set 38 previously set to 31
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
    public String getMetadata() {
        EnumSetting<Ғ> enumSetting = this.ɀ;
        return EnumSetting.getDisplayValue();
    }

    public Ħ() {
        Ħ ħ = this;
        Ħ ħ2 = ħ;
        super(Version.$(":\f(+="), ԡ.Ǥ("}1R0Y1R0A+:Y7V3FxA0T,9G=:P1[?:G7^=["), ModuleCategory.RENDER);
        Ħ ħ3 = this;
        ħ.Ϲ = new BooleanSetting(Version.$("1\n\n\b+\b"), 5 >> 2);
        Ħ ħ4 = this;
        ħ3.ɀ = new EnumSetting<Ғ>(ԡ.Ǥ("Z<P"), Ғ.IN);
        Ħ ħ5 = this;
        int n = 50;
        ħ.ɛ = new ColorSetting(Version.$("+\f."), ColorUtils.transparency(Color.CYAN, n));
        Ħ ħ6 = this;
        int n2 = 50;
        ħ.ɗ = new ColorSetting(ԡ.Ǥ("[<v7Y7G"), ColorUtils.transparency(Color.CYAN, n2));
        Ħ ħ7 = this;
        ħ.f = new BooleanSetting(Version.$(">"), ԡ.Ǥ("\\4YxA0PxW7M"), 5 >> 2);
        Ħ ħ8 = this;
        ħ.þ = new BooleanSetting(Version.$("\"\r\b"), ԡ.Ǥ("z-A4\\6PxA0PxW7M"), 3 >> 1);
        Ħ ħ9 = this;
        ħ.վ = new NumberSetting<Float>(Version.$(":\t\f"), ԡ.Ǥ("\\<A07SxZ-A4\\6P"), Float.valueOf(2.0f), Float.valueOf(0.1f), Float.valueOf(3.0f));
        Ħ ħ10 = this;
        ((Ħ)((Object)new BooleanSetting((String)Version.$((String)"+"), (Boolean)Boolean.valueOf((3 & 4) != 0)))).Ӌ = BooleanSetting.setVisibility(() -> {
            EnumSetting<Ғ> enumSetting = this.ɀ;
            if (Setting.getValue() != Ғ.STATIC) {
                return (2 ^ 3) != 0;
            }
            return false;
        });
        Ħ ħ11 = this;
        ħ11.Η = new BooleanSetting(ԡ.Ǥ("q=E,]\fP+A"), Version.$("%\tM\tX\t"), 3 >> 2);
        ħ11.Ҥ = new WeakHashMap();
        BooleanSetting booleanSetting = this.þ;
        Setting[] settingArray = new Setting[2];
        settingArray[3 ^ 3] = this.վ;
        settingArray[3 & 5] = this.Ӌ;
        Setting.addSubSettings(settingArray);
        Ħ ħ12 = this;
        Setting[] settingArray2 = new Setting[7];
        settingArray2[5 >> 3] = this.Ϲ;
        settingArray2[5 >> 2] = this.ɀ;
        settingArray2[2] = this.ɛ;
        settingArray2[3] = this.ɗ;
        settingArray2[4] = this.f;
        settingArray2[5] = this.þ;
        settingArray2[6] = this.Η;
        Module.registerSettings(settingArray2);
    }

    private static /* synthetic */ void lambda$renderBreakESP$2(double d2, Ғ class_2652, class_265[] class_2653, double d3, double d4, double d5, double d6, double d7, double d8) {
        class_265 class_2654 = class_2652;
        class_2652 = class_2653;
        class_2653 = class_2654;
        double d9 = d3;
        double d10 = d4;
        double d11 = d5;
        String string = Ͱ.Շ();
        d3 = d6 - d3;
        d4 = d7 - d4;
        d5 = d8 - d5;
        d6 = d2 * d3;
        d7 = d2 * d4;
        d8 = d2 * d5;
        if (class_2653 != Ғ.IN_OUT) {
            d6 /= 2.0;
            d7 /= 2.0;
            d8 /= 2.0;
        }
        double d12 = d9 + d6;
        d3 = d9 + d3 - d6;
        d6 = d10 + d7;
        d4 = d10 + d4 - d7;
        d7 = d11 + d8;
        d5 = d11 + d5 - d8;
        class_2653 = d3 >= d12 ? class_259.method_1081((double)d12, (double)d6, (double)d7, (double)d3, (double)d4, (double)d5) : class_259.method_1081((double)d3, (double)d4, (double)d5, (double)d12, (double)d6, (double)d7);
        class_265 class_2655 = class_2652;
        class_247 class_2472 = class_247.field_1366;
        class_265 class_2656 = class_2653;
        class_2655[3 & 4] = class_259.method_1082((class_265)class_2655[3 & 4], (class_265)class_2656, (class_247)class_2472);
    }

    @Subscribe(stage=Stage.PRE)
    private void ˡ(Ⱥ object) {
        float f;
        Ħ ħ = object2;
        Object object2 = object;
        Object object3 = object = ħ;
        ((Ħ)((Object)((IMixinMultiPlayerGameMode)Globals.mc.field_1761))).М = f = IMixinMultiPlayerGameMode.getDestroyProgress();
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

    private static /* synthetic */ void lambda$wrap$0(double d2, Ғ ғ, class_265[] class_265Array, double d3, double d4, double d5, double d6, double d7, double d8) {
        Ħ.lambda$renderBreakESP$2(d2, ғ, class_265Array, d3, d4, d5, d6, d7, d8);
    }
}

