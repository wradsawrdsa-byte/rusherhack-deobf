/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11633
 *  net.minecraft.class_151
 *  net.minecraft.class_310
 *  net.minecraft.class_437
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_11633;
import net.minecraft.class_151;
import net.minecraft.class_310;
import net.minecraft.class_437;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.impl.K;
import org.rusherhack.client.impl.Ā;
import org.rusherhack.client.impl.ē_0;
import org.rusherhack.client.impl.ȍ_0;
import org.rusherhack.client.impl.ə_0;
import org.rusherhack.client.impl.Ҡ;
import org.rusherhack.client.impl.ԧ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class ӿ
extends ToggleableModule {
    public static final BooleanSetting Ѫ;
    public static final BooleanSetting Ҿ;
    public static final BooleanSetting č;
    private final NullSetting π;
    public static final NumberSetting<Integer> Ƚ;
    public static final NumberSetting<Double> ƃ;
    public static final BooleanSetting à;
    public static final ColorSetting ƙ;
    public static final BooleanSetting Ҍ;
    public static final ColorSetting с;
    public static final ColorSetting Ƴ;
    public static final BooleanSetting ɷ;
    public static final NumberSetting<Float> Ҩ;
    public static final BooleanSetting x;
    public static final BooleanSetting Ԉ;
    public static final EnumSetting<ȍ_0> Ȥ;
    public static final BooleanSetting й;
    public static final BooleanSetting Ƕ;
    public static final EnumSetting<K> Ό;
    public static final ColorSetting Ē;
    public static final ColorSetting î;
    public static final NumberSetting<Integer> ԍ;
    private final BooleanSetting Ȃ;
    private static final Map e;

    /*
     * Exception decompiling
     */
    @Override
    public AbstractCommand createCommand() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl13 : ALOAD_0 - null : trying to set 7 previously set to 3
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

    @Subscribe
    private void а(EventUpdate object) {
        ӿ ӿ2 = object2;
        Object object2 = object;
        object = ӿ2;
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        HudHandlerBase hudHandlerBase = Ҡ.getHudHandler();
        HudHandlerBase.tick();
    }

    @Override
    public boolean isListening() {
        return 3 >> 1;
    }

    @Override
    public void onKeybindEvent() {
        ӿ ӿ2 = iReferenceable;
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        IReferenceable iReferenceable = Ҡ.Ƒ();
        IReferenceable iReferenceable2 = iReferenceable;
        ē_0.ʰ(Globals.mc.field_1755);
        class_310 class_3102 = Globals.mc;
        class_310.method_1507((class_437)((class_437)iReferenceable));
    }

    @Override
    public boolean reset() {
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        HudHandlerBase hudHandlerBase = Ҡ.getHudHandler();
        HudHandlerBase.setDefaultPositions();
        џ_0 џ_03 = џ_0.π;
        ԧ ԧ2 = џ_0.Ü();
        CopyOnWriteArrayList<HudElement> copyOnWriteArrayList = ԧ.K();
        CopyOnWriteArrayList.forEach(IFeatureConfigurable::reset);
        return super.reset();
    }

    public ӿ() {
        ӿ ӿ2 = this;
        ӿ ӿ3 = ӿ2;
        ӿ ӿ4 = ӿ2;
        super(StringCapture.$(""), ElementBase.$("\fzhS$y 4\rq$p640deP,g5x$m"), ModuleCategory.CLIENT);
        ӿ ӿ5 = this;
        ӿ5.π = new NullSetting(StringCapture.$("\f # =<"));
        ӿ ӿ6 = this;
        ӿ2.Ȃ = new BooleanSetting(ElementBase.$("Z*`,r,w$`,{+g"), (2 ^ 3) != 0);
        ToggleableModule.setToggled(3 >> 1);
        џ_0 џ_02 = џ_0.π;
        Ā ā = џ_0.ӡ();
        KeyboardKey keyboardKey = new KeyboardKey(44);
        BindManagerBase.setBind(this, (IKey)keyboardKey);
        NullSetting nullSetting = ((ӿ)((Object)ā)).π;
        Setting[] settingArray = new Setting[2];
        settingArray[3 & 4] = ɷ;
        settingArray[3 >> 1] = č;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting = this.Ȃ;
        Setting[] settingArray2 = new Setting[7];
        settingArray2[3 >> 2] = Ȥ;
        settingArray2[2 ^ 3] = Ҩ;
        settingArray2[2] = Ό;
        settingArray2[3] = x;
        settingArray2[4] = Ѫ;
        settingArray2[5] = й;
        settingArray2[6] = Ҍ;
        Setting.addSubSettings(settingArray2);
        ӿ ӿ7 = this;
        Setting[] settingArray3 = new Setting[6];
        settingArray3[3 & 4] = ƃ;
        settingArray3[4 ^ 5] = this.π;
        settingArray3[2] = Ԉ;
        settingArray3[3] = Ƕ;
        settingArray3[4] = Ҿ;
        settingArray3[5] = this.Ȃ;
        Module.registerSettings(settingArray3);
    }

    private boolean Ķ() {
        Setting[] settingArray = ə_0.ʋ();
        class_11633 class_116332 = Globals.mc.field_61504;
        if (class_11633.method_72776() && (!Globals.mc.field_1690.field_1842 || Globals.mc.field_1755 != null)) {
            return true;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    @Subscribe(priority=-9999)
    private void ӟ(EventRender2D var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl108 : GETSTATIC - null : trying to set 10 previously set to 15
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
        e = new HashMap(13);
        NumberSetting<Double> numberSetting = new NumberSetting<Double>(ElementBase.$("G&u)q"), StringCapture.$(",.#*o )o;'*o*!;&=*o"), 1.0, 0.5, 2.0);
        ƃ = NumberSetting.incremental(0.1);
        ɷ = new BooleanSetting(ElementBase.$("@-q(qm+w"), StringCapture.$("6!,oo, # =<o8&;'o;'*\"*"), 3 >> 2);
        BooleanSetting booleanSetting = new BooleanSetting(ElementBase.$("x*v$x"), StringCapture.$("6!,o.##o':+o, # =<"), (3 & 4) != 0);
        č = BooleanSetting.setVisibility(() -> {
            Setting[] settingArray = ə_0.ʋ();
            BooleanSetting booleanSetting = ɷ;
            Boolean bl = (Boolean)Setting.getValue();
            if (!Boolean.booleanValue()) {
                return 3 >> 1;
            }
            return false;
        });
        с = new ColorSetting(ElementBase.$("D7}(u7m"), new Color(255, 255, 255));
        Ƴ = new ColorSetting(StringCapture.$("*, !+.=6"), new Color(3 & 4, 100, 255));
        Ԉ = new BooleanSetting(ElementBase.$("u&\"f*a+p"), StringCapture.$("\r.,$(= :!+o-*'&!+oo*#*\"*!;<"), 3 >> 2);
        int n = 3 >> 2;
        Ē = new ColorSetting(ElementBase.$("W*x*f"), new Color(n, 3 ^ 3, n, 50));
        à = new BooleanSetting(StringCapture.$("\r#:="), (3 & 4) != 0);
        Ƚ = new NumberSetting<Integer>(ElementBase.$("`7q+s1|"), 3, 4 ^ 5, 5);
        Ƕ = new BooleanSetting(StringCapture.$("\f#.\"?&!("), ElementBase.$("W)u(de`*46w7q zeq!s g"), (2 & 5) != 0);
        Ҿ = new BooleanSetting(StringCapture.$("!.??&!("), ElementBase.$("z$d5}+se`*46w7q zew*f+q7g"), 5 >> 2);
        ԍ = new NumberSetting<Integer>(StringCapture.$(".!(*"), 50, 10, 50);
        Ȥ = new EnumSetting<ȍ_0>(ElementBase.$("\b{!q"), ȍ_0.HUD);
        NumberSetting<Float> numberSetting2 = new NumberSetting<Float>(StringCapture.$(",.#*"), Float.valueOf(1.0f), Float.valueOf(0.1f), Float.valueOf(2.0f));
        Ҩ = NumberSetting.incremental(0.1f);
        Ό = new EnumSetting<K>(ElementBase.$("})` f"), K.OFF);
        x = new BooleanSetting(StringCapture.$(" +:#* ((#*"), ElementBase.$("G-{24+{1}#}&u1}*z642| zey*p0x geu7qe`*s\"x p"), (3 & 5) != 0);
        î = new ColorSetting(StringCapture.$("\n!.-#*\f # ="), Color.WHITE);
        ƙ = new ColorSetting(ElementBase.$("}6u'x W*x*f"), Color.WHITE);
        Ѫ = new BooleanSetting(StringCapture.$(".,=  :;?:;"), ElementBase.$("{\"s)qec-q1| fey$w7{ew*y(u+pbge{0`5a14\"q1ged7}+` pe`*4&|$`"), 3 >> 1);
        й = new BooleanSetting(StringCapture.$("6?*=*)&7"), ElementBase.$("{\"s)qep,g5x$m,z\"4+{1}#}&u1}*ze`<d 45f r,le}+4&|$`ez*`,r,w$`,{+g"), 5 >> 2);
        Ҍ = new BooleanSetting(StringCapture.$("6?*\f # =<"), ElementBase.$("{\"s)qep,g5x$m,z\"4+{1}#}&u1}*ze`<d 4&{){7ge}+4&|$`ez*`,r,w$`,{+g"), 3 >> 1);
        BooleanSetting booleanSetting2 = č;
        Setting[] settingArray = new Setting[2];
        settingArray[3 >> 2] = с;
        settingArray[4 ^ 5] = Ƴ;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting3 = Ԉ;
        Setting[] settingArray2 = new Setting[2];
        settingArray2[5 >> 3] = Ē;
        settingArray2[3 & 5] = à;
        Setting.addSubSettings(settingArray2);
        BooleanSetting booleanSetting4 = Ҿ;
        Setting[] settingArray3 = new Setting[3 >> 1];
        settingArray3[3 >> 2] = ԍ;
        Setting.addSubSettings(settingArray3);
        BooleanSetting booleanSetting5 = à;
        Setting[] settingArray4 = new Setting[3 >> 1];
        settingArray4[3 ^ 3] = Ƚ;
        Setting.addSubSettings(settingArray4);
        BooleanSetting booleanSetting6 = x;
        Setting[] settingArray5 = new Setting[2];
        settingArray5[3 & 4] = î;
        settingArray5[5 >> 2] = ƙ;
        Setting.addSubSettings(settingArray5);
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

