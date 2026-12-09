/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.class_151
 *  net.minecraft.class_640
 *  net.minecraft.class_746
 */
package org.rusherhack.client.impl;

import com.mojang.authlib.GameProfile;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.class_151;
import net.minecraft.class_640;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.TextConfiguration;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.IRelationManager;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.impl.ʩ;
import org.rusherhack.client.impl.Ն;
import org.rusherhack.client.impl.ք_0;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.Timer;

public final class ȩ
extends ToggleableModule {
    private int ϥ;
    private TextConfiguration թ;
    private final EnumSetting<ք_0> υ;
    private final Ն ź;
    private final NumberSetting<Double> ք;
    private final StringSetting Ӧ;
    private final Timer ǫ;
    private final BooleanSetting Ź;
    private final StringSetting ɦ;
    private final NumberSetting<Double> Ɂ;
    private static String ƴ;
    private static final Map e;

    @Override
    public String getMetadata() {
        ȩ ȩ2 = this;
        int n = ȩ2.ϥ;
        Ն ն = ȩ2.ź;
        return Ն.Ʉ() + "/" + List.size();
    }

    @Override
    public AbstractCommand createCommand() {
        ȩ ȩ2 = this;
        return ȩ.Օ();
    }

    @Override
    public void onDisable() {
        int n;
        this.ϥ = n = 2 & 5;
    }

    /*
     * Exception decompiling
     */
    private String ϔ(Predicate<class_640> var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl56 : CHECKCAST - null : trying to set 6 previously set to 10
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
    public void ɮ(boolean var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl28 : ALOAD_1 - null : trying to set 0 previously set to 1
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

    private static /* synthetic */ boolean lambda$sendMessage$2(class_640 class_6402) {
        String string = ȩ.i();
        IRelationManager iRelationManager = RusherHackAPI.getRelationManager();
        class_640 class_6403 = class_6402;
        GameProfile gameProfile = class_640.method_2966();
        if (!IRelationManager.isFriend(GameProfile.name())) {
            return (2 ^ 3) != 0;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void т(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl66 : ICONST_0 - null : trying to set 15 previously set to 11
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
    public void onEnable() {
        ȩ ȩ2 = this;
        ȩ ȩ3 = ȩ2;
        ȩ ȩ4 = ȩ2;
        ȩ.ɮ((3 ^ 3) != 0);
        ȩ.Γ();
    }

    private static /* synthetic */ boolean lambda$sendMessage$3(class_640 class_6402) {
        IRelationManager iRelationManager = RusherHackAPI.getRelationManager();
        class_640 class_6403 = class_6402;
        GameProfile gameProfile = class_640.method_2966();
        return IRelationManager.isEnemy(GameProfile.name());
    }

    private static /* synthetic */ boolean lambda$sendMessage$1(class_640 class_6402) {
        IRelationManager iRelationManager = RusherHackAPI.getRelationManager();
        class_640 class_6403 = class_6402;
        GameProfile gameProfile = class_640.method_2966();
        return IRelationManager.isFriend(GameProfile.name());
    }

    /*
     * Exception decompiling
     */
    public void Γ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl45 : ILOAD - null : trying to set 11 previously set to 7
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

    public ȩ() {
        super(WindowViewHandlerBase.$(":i\bt|"), EnchantReference.$("b2P/BbR*P6"), ModuleCategory.CHAT);
        TextConfiguration textConfiguration;
        int n;
        ȩ ȩ2 = this;
        ȩ ȩ3 = this;
        ȩ ȩ4 = ȩ3;
        ((ȩ)((Object)new StringSetting((String)WindowViewHandlerBase.$((String)"_ u\f"), (String)EnchantReference.$((String)"r*^-B'5Y+R*$X.TbE-7B'$^01A#\\/T0"), (String)WindowViewHandlerBase.$((String)"\r|xu7a")))).Ӧ = StringSetting.onChange(object -> {
            ȩ ȩ2 = object2;
            Object object2 = object;
            Object object3 = object = ȩ2;
            Object object4 = object3;
            Object object5 = object3;
            ȩ.ɮ((3 & 4) != 0);
            ȩ.Γ();
        });
        String string = ȩ.i();
        ȩ ȩ5 = this;
        ȩ ȩ6 = ȩ5;
        ȩ ȩ7 = this;
        ȩ ȩ8 = this;
        ȩ ȩ9 = this;
        ȩ9.υ = new EnumSetting<ք_0>(EnchantReference.$("|-U'"), WindowViewHandlerBase.$("Zvj\f9v9|j\b~\fjIx|Ii z|\r9ktIm|Ijxt\fkI u\f"), ք_0.IN_ORDER);
        ȩ ȩ10 = this;
        ȩ8.Ź = new BooleanSetting(EnchantReference.$("Y+B2T0"), WindowViewHandlerBase.$("9k o\bm\fu9|j\b~\f9u\b`\fk9wIm|Ij\fk|9xq\fkImx9vmIp9lu zIzx"), (3 & 4) != 0);
        ȩ ȩ11 = this;
        ȩ10.ɦ = new StringSetting(EnchantReference.$("^/\\#_&"), WindowViewHandlerBase.$("j"));
        ȩ ȩ12 = this;
        ȩ8.ք = new NumberSetting<Double>(EnchantReference.$("T.P;"), 5.0, 0.1, 30.0);
        ȩ ȩ13 = this;
        ȩ7.Ɂ = new NumberSetting<Double>(WindowViewHandlerBase.$(";x}t-|x"), 0.0, 0.0, 10.0);
        ȩ ȩ14 = this;
        ȩ7.ǫ = new Timer();
        ȩ7.ϥ = n = 3 >> 2;
        ȩ ȩ15 = this;
        ȩ5.ź = new Ն();
        String string2 = WindowViewHandlerBase.$("\r|xu");
        ((ȩ)((Object)TextConfiguration.createConfiguration((String)EnchantReference.$((String)"1A#\\/T0"), (String)string2))).թ = textConfiguration = TextConfiguration.allowNewLines();
        BooleanSetting booleanSetting = ȩ5.Ź;
        Setting[] settingArray = new Setting[4 ^ 5];
        settingArray[5 >> 3] = this.ɦ;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting2 = booleanSetting;
        ȩ ȩ16 = this;
        ȩ ȩ17 = ȩ16;
        TextConfiguration textConfiguration2 = ȩ16.թ;
        File file = Configuration.getFile();
        int n2 = File.exists();
        if (booleanSetting2 == null) {
            n2 = n2 == 0 ? 5 >> 2 : 0;
        }
        ȩ.ɮ(n2 != 0);
        ȩ ȩ18 = this;
        int n3 = 5;
        ȩ ȩ19 = ȩ18;
        ȩ.Γ();
        Setting[] settingArray2 = new Setting[ȩ18];
        settingArray2[5 >> 3] = this.Ӧ;
        settingArray2[5 >> 2] = this.υ;
        settingArray2[2] = this.Ź;
        settingArray2[3] = this.ք;
        settingArray2[4] = this.Ɂ;
        Module.registerSettings(settingArray2);
    }

    private static /* synthetic */ boolean lambda$getRandomOnlinePlayer$4(class_640 class_6402) {
        String string = ȩ.i();
        class_640 class_6403 = class_6402;
        GameProfile gameProfile = class_640.method_2966();
        class_746 class_7462 = Globals.mc.field_1724;
        if (!GameProfile.equals((Object)class_746.method_7334())) {
            return 3 >> 1;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    private void Ā(String var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl234 : GETSTATIC - null : trying to set 15 previously set to 16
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

    public ModuleCommand Օ() {
        ȩ ȩ2 = this;
        return new ʩ(ȩ2, ȩ2);
    }

    public static void Џ(String string) {
        ƴ = string;
    }

    public static String i() {
        return ƴ;
    }

    static {
        e = new HashMap(13);
        ȩ.Џ(null);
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

