/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  net.minecraft.class_151
 *  net.minecraft.class_332
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_332;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.theme.ThemeBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.impl.Î;
import org.rusherhack.client.impl.ū_0;
import org.rusherhack.client.impl.ώ_0;
import org.rusherhack.client.impl.Ц;
import org.rusherhack.client.impl.Ո;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.core.utils.Timer;

public final class Մ
extends ThemeBase {
    private final NumberSetting<Float> Ǎ;
    private final NumberSetting<Float> ϻ;
    public static final BooleanSetting Ձ;
    private final EnumSetting<ū_0> Į;
    public static final BooleanSetting ԡ;
    public static final BooleanSetting Ӧ;
    public static final BooleanSetting ҧ;
    private Object ա;
    private final BooleanSetting Ɨ;
    public static final NumberSetting<Integer> ŵ;
    public static final boolean վ;
    private final NullSetting ϴ;
    public static Մ Ւ;
    public static final BooleanSetting Ȱ;
    private Object ū;
    private final Ո Ǜ;
    private final BooleanSetting ѭ;
    public static final NumberSetting<Float> Ɔ;
    private final Timer ñ;
    public static final BooleanSetting և;
    private static final NullSetting д;
    public static final EnumSetting<ώ_0> գ;
    public static final BooleanSetting ӫ;
    public static final NumberSetting<Integer> ћ;
    private final NumberSetting<Integer> ě;
    private final BooleanSetting ś;
    private final BooleanSetting ӵ;
    private static final NullSetting Д;
    private static boolean ө;
    private final Ц ȟ;
    private final Î Ъ;
    private static final Map j;

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.POST)
    private void ˢ(EventRender2D var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl147 : RETURN - null : trying to set 2 previously set to 3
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

    public PanelHandlerBase getClickGuiHandler() {
        Մ մ2 = this;
        return Մ.č();
    }

    /*
     * Exception decompiling
     */
    private void X(class_332 var1, String var2, double var3, double var5, float var7) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl63 : INVOKESTATIC - null : trying to set 15 previously set to 11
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

    public Î č() {
        return this.Ъ;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void ż(EventRusherHack$PostInit var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl39 : RETURN - null : trying to set 2 previously set to 3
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
        j = new HashMap(13);
        String string = Animation.$("{qx");
        String string2 = System.getProperty(Pair.$(":\\;A-[ H+BfM-K=NF'E<@8Z"), string);
        վ = String.equalsIgnoreCase(Pair.$("<[=L"));
        ө = 3 ^ 3;
        BooleanSetting booleanSetting = new BooleanSetting(Animation.$("&tm|N|t\fz"), Pair.$("h,C=Z<ZhZ+H$LhK)Z-MhF&\t%F&@<F:\t:L;F$\\<@'G"), 5 >> 2);
        ҧ = BooleanSetting.onChange(bl -> {
            ө = 3 & 5;
        });
        Д = new NullSetting(Animation.$("2|\fxn"));
        Ȱ = new BooleanSetting(Pair.$("m!D"), Animation.$("Yo\tx\fnBi\nxBh\f0rhx=|i=\r{Bi\nxBmsq"), (4 ^ 5) != 0);
        Ɔ = new NumberSetting<Float>(Pair.$("L:J-G<H/L"), Float.valueOf(0.4f), Float.valueOf(0.0f), Float.valueOf(1.0f));
        Ձ = new BooleanSetting(Animation.$("Rit\fx"), (3 & 5) != 0);
        NumberSetting<Integer> numberSetting = new NumberSetting<Integer>(Pair.$(" L!N ]"), 350, 100, 500);
        ŵ = NumberSetting.incremental(10.0);
        BooleanSetting booleanSetting2 = new BooleanSetting(Animation.$("Xio\f|Msq.rv"), (3 & 5) != 0);
        և = BooleanSetting.setHidden((4 ^ 5) != 0);
        д = new NullSetting(Pair.$("`<L%Z"));
        գ = new EnumSetting<ώ_0>(Animation.$("T\fy~i\ro"), ώ_0.VERTICAL);
        Ӧ = new BooleanSetting(Pair.$("z+['E$j$H%Y"), (3 & 4) != 0);
        ӫ = new BooleanSetting(Animation.$(" qo"), (2 & 5) != 0);
        ԡ = new BooleanSetting(Pair.$("J:L-G"), 3 >> 2);
        ћ = new NumberSetting<Integer>(Animation.$("1ix\fzu"), 3, 5 >> 2, 5);
        NullSetting nullSetting = Д;
        Setting[] settingArray = new Setting[4];
        settingArray[3 & 4] = Ȱ;
        settingArray[2 ^ 3] = Ձ;
        settingArray[2] = ŵ;
        settingArray[3] = և;
        Setting.addSubSettings(settingArray);
        NullSetting nullSetting2 = д;
        Setting[] settingArray2 = new Setting[2 ^ 3];
        settingArray2[2 & 5] = գ;
        Setting.addSubSettings(settingArray2);
        BooleanSetting booleanSetting3 = ӫ;
        Setting[] settingArray3 = new Setting[2];
        settingArray3[2 & 5] = ԡ;
        settingArray3[4 ^ 5] = ћ;
        Setting.addSubSettings(settingArray3);
        BooleanSetting booleanSetting4 = Ȱ;
        Setting[] settingArray4 = new Setting[4 ^ 5];
        settingArray4[3 >> 2] = Ɔ;
        Setting.addSubSettings(settingArray4);
    }

    @Override
    public WindowHandlerBase getWindowHandler() {
        return this.Ǜ;
    }

    public Մ() {
        String[] stringArray = ώ_0.ĥ();
        Մ մ2 = this;
        Մ մ3 = մ2;
        Մ մ4 = մ2;
        super(Animation.$("^|n~"), Pair.$("A-\t,L.H=E<\t\\;A-[ H+Bh] L%L"), new Color(3 & 4, 100, 255, 200));
        Մ մ5 = this;
        մ2.Ъ = new Î(this);
        Մ մ6 = this;
        մ5.ȟ = new Ц(this);
        Մ մ7 = this;
        մ2.Ǜ = new Ո(this);
        Մ մ8 = this;
        մ2.Ɨ = new BooleanSetting(Animation.$("6r\rqtn"), (2 ^ 3) != 0);
        Մ մ9 = this;
        ((Մ)((Object)new NumberSetting<Float>((String)Pair.$((String)"m-E)P"), Float.valueOf((float)0.0f), Float.valueOf((float)0.0f), Float.valueOf((float)1.0f)))).Ǎ = NumberSetting.incremental(0.1f);
        Մ մ10 = this;
        մ2.ѭ = new BooleanSetting(Animation.$("1xisn"), 3 >> 1);
        Մ մ11 = this;
        ((Մ)((Object)new NumberSetting<Float>((String)Pair.$((String)"m-E)P"), Float.valueOf((float)0.5f), Float.valueOf((float)0.0f), Float.valueOf((float)1.0f)))).ϻ = NumberSetting.incremental(0.1f);
        Մ մ12 = this;
        մ2.ӵ = new BooleanSetting(Animation.$("6xi5om"), (3 & 5) != 0);
        Մ մ13 = this;
        մ2.ě = new NumberSetting<Integer>(Pair.$("f8H+@<P"), 200, 5 >> 3, 255);
        Մ մ14 = this;
        մ2.ś = new BooleanSetting(Animation.$("Rit\fx"), (2 ^ 3) != 0);
        Մ մ15 = this;
        մ2.ϴ = new NullSetting(Pair.$("~!G,F?Z"));
        Մ մ16 = this;
        ((Մ)((Object)new EnumSetting<ū_0>((String)Animation.$((String)"In\to1tx"), ū_0.BOTTOM))).Į = EnumSetting.onChange(var0 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl43 : RETURN - null : trying to set 3 previously set to 4
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
             *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
             *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
             *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
             *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
             *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
             *     at org.benf.cfr.reader.Main.main(Main.java:54)
             */
            throw new IllegalStateException("Decompilation failed");
        });
        Մ մ17 = մ2;
        Մ մ18 = this;
        մ18.ñ = new Timer();
        Object var8_2 = null;
        this.ա = var8_2;
        Object var9_3 = null;
        this.ū = var9_3;
        Ւ = this;
        BooleanSetting booleanSetting = this.ѭ;
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[5 >> 3] = this.ϻ;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting2 = this.Ɨ;
        Setting[] settingArray2 = new Setting[5];
        settingArray2[3 >> 2] = this.Ǎ;
        settingArray2[2 ^ 3] = this.ѭ;
        settingArray2[2] = this.ӵ;
        settingArray2[3] = this.ě;
        settingArray2[4] = this.ś;
        Setting.addSubSettings(settingArray2);
        NullSetting nullSetting = this.ϴ;
        Setting[] settingArray3 = new Setting[3 & 5];
        settingArray3[3 >> 2] = this.Į;
        Setting.addSubSettings(settingArray3);
        Մ մ19 = this;
        Setting[] settingArray4 = new Setting[7];
        settingArray4[5 >> 3] = ҧ;
        settingArray4[4 ^ 5] = this.Ɨ;
        settingArray4[2] = Д;
        settingArray4[3] = д;
        settingArray4[4] = this.ϴ;
        settingArray4[5] = Ӧ;
        settingArray4[6] = ӫ;
        IFeatureConfigurable.registerSettings(settingArray4);
        EventBus eventBus = џ_0.Վ;
        EventBus.subscribe(this);
        if (մ17 != null) {
            Setting.Ǭ(false);
        }
    }

    /*
     * Exception decompiling
     */
    public void ӥ(Object var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl37 : ALOAD_1 - null : trying to set 0 previously set to 1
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
    public HudHandlerBase getHudHandler() {
        return this.ȟ;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean deserialize(JsonElement var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl99 : ILOAD - null : trying to set 8 previously set to 12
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

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String d(byte[] byArray) {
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

