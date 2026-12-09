/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.IdentifierException
 *  net.minecraft.world.phys.Vec3
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.IdentifierException;
import net.minecraft.world.phys.Vec3;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.impl.ModuleCommand$4;
import org.rusherhack.client.impl.member_0567005F0030;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.StringUtils;

public final class Module_B2AB97
extends ToggleableModule {
    private final BooleanSetting member_0192;
    private final BooleanSetting member_04DB;
    private final BooleanSetting member_0575;
    private final BooleanSetting Module_6E2431;
    private final ColorSetting C_044B;
    private final NumberSetting<Float> member_03AE;
    private final NumberSetting<Float> PopupWindow$2;
    private final BooleanSetting member_03E9;
    private final EnumSetting<member_0567005F0030> RusherhackImpl8;
    private final BooleanSetting Module_DC0F83;
    private final BooleanSetting m;
    private static final Map e = new HashMap(13);

    /*
     * Exception decompiling
     */
    private HashMap<Waypoint, Vec3> C_045C() {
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
    private void elementCodec(EventRender3D var1) {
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
    private void RusherhackImpl53(EventRender2D var1) {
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
    private void RusherhackImpl13(EventUpdate var1) {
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

    public Module_B2AB97() {
        Module_B2AB97 local_03C60032 = this;
        Module_B2AB97 local_03C60033 = local_03C60032;
        super(StringUtils.$("(>\r?\""), Animation.$("1|xBm\rt\fi=sBi\nxBj\royB|\fyBkx=up"), ModuleCategory.WORLD);
        Module_B2AB97 local_03C60034 = this;
        local_03C60032.RusherhackImpl8 = new EnumSetting<member_0567005F0030>(StringUtils.$(")> 4"), member_0567005F0030.COORDS);
        Module_B2AB97 local_03C60035 = this;
        local_03C60034.member_0192 = new BooleanSetting(Animation.$("BlockListSetting$4piz"), (2 ^ 3) != 0);
        Module_B2AB97 local_03C60036 = this;
        local_03C60032.Module_6E2431 = new BooleanSetting(StringUtils.$("'$%<\">\n%"), 5 >> 2);
        Module_B2AB97 local_03C60037 = this;
        local_03C60032.m = new BooleanSetting(Animation.$("4xi~q"), (3 & 5) != 0);
        Module_B2AB97 local_03C60038 = this;
        local_03C60032.PopupWindow$2 = new NumberSetting<Float>(StringUtils.$("0\b4"), Float.valueOf(1.0f), Float.valueOf(0.1f), Float.valueOf(5.0f));
        Module_B2AB97 local_03C60039 = this;
        local_03C60032.Module_DC0F83 = new BooleanSetting(Animation.$(" xp"), (3 & 5) != 0);
        Module_B2AB97 local_03C600310030 = this;
        local_03C60032.member_0575 = new BooleanSetting(StringUtils.$(")"), (2 & 5) != 0);
        Module_B2AB97 local_03C600310031 = this;
        local_03C60032.member_03E9 = new BooleanSetting(Animation.$("6o~o"), 5 >> 3);
        Module_B2AB97 local_03C600310032 = this;
        local_03C60032.member_04DB = new BooleanSetting(StringUtils.$("%$> 82?\n4%"), 5 >> 3);
        Module_B2AB97 local_03C600310033 = this;
        local_03C60032.member_03AE = new NumberSetting<Float>(Animation.$("Osx"), Float.valueOf(20.0f), Float.valueOf(0.0f), Float.valueOf(100.0f));
        Module_B2AB97 local_03C600310034 = this;
        ((Module_B2AB97)((Object)new ColorSetting((String)StringUtils.$((String)"=#"), (Color)Color.CYAN))).C_044B = ColorSetting.setThemeSync((4 ^ 5) != 0);
        BooleanSetting booleanSetting = local_03C60032.member_0192;
        Setting[] settingArray = new Setting[3];
        settingArray[5 >> 3] = this.Module_6E2431;
        settingArray[4 ^ 5] = this.m;
        settingArray[2] = this.PopupWindow$2;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting2 = this.member_04DB;
        Setting[] settingArray2 = new Setting[3 & 5];
        settingArray2[3 ^ 3] = this.member_03AE;
        Setting.addSubSettings(settingArray2);
        Module_B2AB97 local_03C600310035 = this;
        Setting[] settingArray3 = new Setting[7];
        settingArray3[3 & 4] = this.RusherhackImpl8;
        settingArray3[2 ^ 3] = this.member_0192;
        settingArray3[2] = this.Module_DC0F83;
        settingArray3[3] = this.member_0575;
        settingArray3[4] = this.member_03E9;
        settingArray3[5] = this.member_04DB;
        settingArray3[6] = this.C_044B;
        Module.registerSettings(settingArray3);
    }

    public ModuleCommand Module_C8F3C2() {
        Module_B2AB97 local_03C60032 = this;
        return new ModuleCommand$4(local_03C60032, local_03C60032);
    }

    @Override
    public AbstractCommand createCommand() {
        Module_B2AB97 local_03C60032 = this;
        return Module_B2AB97.Module_C8F3C2();
    }

    private static IdentifierException keyCodec(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String keyCodec(byte[] byArray) {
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

