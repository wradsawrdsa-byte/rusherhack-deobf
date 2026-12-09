/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_124
 *  net.minecraft.class_151
 *  net.minecraft.class_2561
 *  net.minecraft.class_2583
 *  net.minecraft.class_5250
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_124;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.ȩ;
import org.rusherhack.client.impl.ջ_0;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.StringUtils;

public final class ѓ
extends ToggleableModule {
    private final ColorSetting Ǫ;
    private final ColorSetting џ;
    private final BooleanSetting Ĳ;
    private final EnumSetting<ջ_0> Ή;
    public static ѓ A;
    private final BooleanSetting ʴ;
    private final StringSetting Ԇ;
    private final BooleanSetting а;
    private final BooleanSetting ո;
    private final BooleanSetting ɤ;
    private final BooleanSetting Ҥ;
    private static final Map e;

    /*
     * Exception decompiling
     */
    @Subscribe(priority=-999)
    private void ϡ(EventAddChat var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl35 : RETURN - null : trying to set 0 previously set to 7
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

    public class_5250 ͽ() {
        ѓ ѓ2 = ѓ3;
        ѓ ѓ3 = class_2561.method_43473();
        ѓ ѓ4 = ѓ2;
        SimpleDateFormat simpleDateFormat = ѓ.ʛ();
        class_5250 class_52502 = class_2561.method_43470((String)SimpleDateFormat.format(new Date()));
        class_2583 class_25832 = class_2583.field_24360;
        ColorSetting colorSetting = ѓ2.Ǫ;
        class_5250 class_52503 = class_5250.method_10862((class_2583)class_2583.method_36139((int)ColorSetting.getValueRGB()));
        class_2583 class_25833 = class_2583.field_24360;
        ColorSetting colorSetting2 = ѓ2.џ;
        class_2583 class_25834 = class_2583.method_36139((int)ColorSetting.getValueRGB());
        ѓ ѓ5 = ѓ3;
        EnumSetting<ջ_0> enumSetting = ѓ2.Ή;
        class_5250 class_52504 = class_2561.method_43470((String)((ջ_0)((Object)Setting.getValue())).ō);
        class_5250 class_52505 = class_5250.method_10852((class_2561)((class_2561)class_5250.method_10862((class_2583)class_25834)));
        class_5250.method_10852((class_2561)((class_2561)class_52503));
        ѓ ѓ6 = ѓ3;
        EnumSetting<ջ_0> enumSetting2 = ѓ2.Ή;
        String string = ((ջ_0)((Object)Setting.getValue())).Ξ;
        BooleanSetting booleanSetting = ѓ2.ո;
        class_5250 class_52506 = class_2561.method_43470((String)((String)((Object)((Boolean)Setting.getValue())) + (Boolean.booleanValue() ? StringUtils.$("q") : "")));
        class_5250.method_10852((class_2561)((class_2561)class_5250.method_10862((class_2583)class_25834)));
        return ѓ3;
    }

    /*
     * Exception decompiling
     */
    public SimpleDateFormat ʛ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl110 : NEW - null : trying to set 10 previously set to 12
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

    public ѓ() {
        ColorSetting colorSetting;
        Color color;
        Color color2;
        ColorSetting colorSetting2;
        ѓ ѓ4 = this;
        ѓ4 = ѓ4;
        ѓ4 = ѓ2;
        super(StringUtils.$("08\t4%<\""), PlayerReference.$("'FJF\tJF"), ModuleCategory.CHAT);
        ѓ ѓ6 = ѓ2;
        ѓ6 = this;
        ColorSetting colorSetting3 = colorSetting2;
        String string = StringUtils.$("08\t4D=#");
        super(Integer.intValue(), (3 & 4) != 0);
        super((String)((Object)color2), (Color)class_124.field_1080);
        ((ѓ)((Object)string)).Ǫ = ColorSetting.setAlphaAllowed((3 ^ 3) != 0);
        ѓ ѓ7 = this;
        ((ѓ)((Object)colorSetting2)).Ҥ = new BooleanSetting(PlayerReference.$("+"), 3 >> 2);
        ѓ ѓ8 = this;
        ((ѓ)((Object)new StringSetting((String)StringUtils.$((String)"\"><%"), (String)PlayerReference.$((String)"\".P\\")))).Ԇ = StringSetting.setNameVisible((3 ^ 3) != 0);
        ѓ ѓ9 = this;
        ((ѓ)((Object)new BooleanSetting((String)StringUtils.$((String)"Ve\f#"), (Boolean)Boolean.valueOf((2 & 5) != 0)))).ʴ = BooleanSetting.setVisibility(() -> {
            String string = ȩ.i();
            BooleanSetting booleanSetting = this.Ҥ;
            Boolean bl = (Boolean)Setting.getValue();
            if (!Boolean.booleanValue()) {
                return 3 >> 1;
            }
            return false;
        });
        ѓ ѓ10 = this;
        boolean bl = 5 >> 2;
        ѓ ѓ12 = this;
        ѓ12 = ѓ12;
        ((ѓ)((Object)new BooleanSetting((String)PlayerReference.$((String)"5\b"), (Boolean)Boolean.valueOf((boolean)bl)))).Ĳ = BooleanSetting.setVisibility(() -> {
            String string = ȩ.i();
            BooleanSetting booleanSetting = this.Ҥ;
            Boolean bl = (Boolean)Setting.getValue();
            if (!Boolean.booleanValue()) {
                return 3 >> 1;
            }
            return false;
        });
        ѓ ѓ15 = this;
        ѓ15 = this;
        ѓ15 = ѓ15;
        ((ѓ)((Object)new BooleanSetting((String)StringUtils.$((String)")8\b=\r\"2? \""), (Boolean)Boolean.valueOf((3 & 4) != 0)))).а = BooleanSetting.setVisibility(() -> {
            String string = ȩ.i();
            BooleanSetting booleanSetting = this.Ҥ;
            Boolean bl = (Boolean)Setting.getValue();
            if (!Boolean.booleanValue()) {
                return (2 ^ 3) != 0;
            }
            return false;
        });
        ѓ ѓ16 = this;
        boolean bl2 = 2 ^ 3;
        ѓ ѓ18 = this;
        ѓ18 = ѓ18;
        ((ѓ)((Object)new BooleanSetting((String)PlayerReference.$((String)"''I:+"), (Boolean)Boolean.valueOf((boolean)bl2)))).ɤ = BooleanSetting.setVisibility(() -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl43 : ICONST_0 - null : trying to set 2 previously set to 4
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
        ѓ ѓ21 = this;
        ѓ21 = ѓ21;
        ѓ21 = this;
        ѓ21.Ή = new EnumSetting<ջ_0>(StringUtils.$("?%08?"), ջ_0.ARROW);
        ѓ ѓ23 = ѓ19;
        ѓ23 = this;
        String string2 = PlayerReference.$("6\b\t\bJ%\n");
        super(Integer.intValue(), (3 & 4) != 0);
        super((String)((Object)color), (Color)class_124.field_1063);
        ((ѓ)((Object)string2)).џ = ColorSetting.setAlphaAllowed(3 >> 2);
        ѓ ѓ24 = this;
        ((ѓ)((Object)colorSetting)).ո = new BooleanSetting(StringUtils.$("04"), (2 ^ 3) != 0);
        BooleanSetting booleanSetting = ((ѓ)((Object)colorSetting)).Ҥ;
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[5 >> 3] = this.Ԇ;
        Setting.addSubSettings(settingArray);
        ѓ ѓ25 = this;
        Setting[] settingArray2 = new Setting[9];
        settingArray2[3 & 4] = this.Ǫ;
        settingArray2[5 >> 2] = this.Ҥ;
        settingArray2[2] = this.ʴ;
        settingArray2[3] = this.Ĳ;
        settingArray2[4] = this.а;
        settingArray2[5] = this.ɤ;
        settingArray2[6] = this.Ή;
        settingArray2[7] = this.џ;
        settingArray2[8] = this.ո;
        Module.registerSettings(settingArray2);
        A = this;
    }

    static {
        e = new HashMap(13);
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

