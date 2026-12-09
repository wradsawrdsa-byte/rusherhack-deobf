/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.IdentifierException
 *  net.minecraft.client.multiplayer.PlayerInfo
 *  net.minecraft.client.player.LocalPlayer
 */
package org.rusherhack.client.impl;

import com.mojang.authlib.GameProfile;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.IdentifierException;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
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
import org.rusherhack.client.impl.ModuleCommand$6;
import org.rusherhack.client.impl.Module_3DA9FF;
import org.rusherhack.client.impl.member_0584005F0030;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.Timer;

public final class Module_A8CD24
extends ToggleableModule {
    private int member_03E5;
    private TextConfiguration TextHudElementImpl17;
    private final EnumSetting<member_0584005F0030> RusherhackImpl44;
    private final Module_3DA9FF Rusherhack$154;
    private final NumberSetting<Double> C_0584;
    private final StringSetting C_04E7;
    private final Timer member_01EB;
    private final BooleanSetting Rusherhack$154_2;
    private final StringSetting member_0266;
    private final NumberSetting<Double> Rusherhack$284;
    private static String Rusherhack$3;
    private static final Map e;

    @Override
    public String getMetadata() {
        Module_A8CD24 local_02290032 = this;
        int n = local_02290032.member_03E5;
        Module_3DA9FF Module_3DA9FF = local_02290032.Rusherhack$154;
        return Module_3DA9FF.C_0289() + "/" + List.size();
    }

    @Override
    public AbstractCommand createCommand() {
        Module_A8CD24 local_02290032 = this;
        return Module_A8CD24.enemyCommand();
    }

    @Override
    public void onDisable() {
        int n;
        this.member_03E5 = n = 2 & 5;
    }

    /*
     * Exception decompiling
     */
    private String Rusherhack$33(Predicate<class_640> var1) {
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
    public void ArgImpl3(boolean var1) {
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

    private static /* synthetic */ boolean lambda$sendMessage$2(class_640 ServerMetricsSamplersProvider) {
        String string = Module_A8CD24.i();
        IRelationManager iRelationManager = RusherHackAPI.getRelationManager();
        class_640 class_6403 = ServerMetricsSamplersProvider;
        GameProfile gameProfile = class_640.getProfile();
        if (!IRelationManager.isFriend(GameProfile.name())) {
            return (2 ^ 3) != 0;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void C_0442(EventUpdate var1) {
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
        Module_A8CD24 local_02290032 = this;
        Module_A8CD24 local_02290033 = local_02290032;
        Module_A8CD24 local_02290034 = local_02290032;
        Module_A8CD24.ArgImpl3((3 ^ 3) != 0);
        Module_A8CD24.Render$9();
    }

    private static /* synthetic */ boolean lambda$sendMessage$3(class_640 ServerMetricsSamplersProvider) {
        IRelationManager iRelationManager = RusherHackAPI.getRelationManager();
        class_640 class_6403 = ServerMetricsSamplersProvider;
        GameProfile gameProfile = class_640.getProfile();
        return IRelationManager.isEnemy(GameProfile.name());
    }

    private static /* synthetic */ boolean lambda$sendMessage$1(class_640 ServerMetricsSamplersProvider) {
        IRelationManager iRelationManager = RusherHackAPI.getRelationManager();
        class_640 class_6403 = ServerMetricsSamplersProvider;
        GameProfile gameProfile = class_640.getProfile();
        return IRelationManager.isFriend(GameProfile.name());
    }

    /*
     * Exception decompiling
     */
    public void Render$9() {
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

    public Module_A8CD24() {
        super(WindowViewHandlerBase.$(":i\bt|"), EnchantReference.$("b2P/BbR*P6"), ModuleCategory.CHAT);
        TextConfiguration textConfiguration;
        int n;
        Module_A8CD24 local_02290032 = this;
        Module_A8CD24 local_02290033 = this;
        Module_A8CD24 local_02290034 = local_02290033;
        ((Module_A8CD24)((Object)new StringSetting((String)WindowViewHandlerBase.$((String)"_ u\f"), (String)EnchantReference.$((String)"r*^-B'5Y+R*$X.TbE-7B'$^01A#\\/T0"), (String)WindowViewHandlerBase.$((String)"\r|xu7a")))).C_04E7 = StringSetting.onChange(object -> {
            Module_A8CD24 local_02290032_2 = object2;
            Object object2 = object;
            Object object3 = object = local_02290032;
            Object object4 = object3;
            Object object5 = object3;
            Module_A8CD24.ArgImpl3((3 & 4) != 0);
            Module_A8CD24.Render$9();
        });
        String string = Module_A8CD24.i();
        Module_A8CD24 local_02290035 = this;
        Module_A8CD24 local_02290036 = local_02290035;
        Module_A8CD24 local_02290037 = this;
        Module_A8CD24 local_02290038 = this;
        Module_A8CD24 local_02290039 = this;
        local_02290039.RusherhackImpl44 = new EnumSetting<member_0584005F0030>(EnchantReference.$("|-U'"), WindowViewHandlerBase.$("Zvj\f9v9|j\b~\fjIx|Ii z|\r9ktIm|Ijxt\fkI u\f"), member_0584005F0030.IN_ORDER);
        Module_A8CD24 local_022900310030 = this;
        local_02290038.Rusherhack$154 = new BooleanSetting(EnchantReference.$("Y+B2T0"), WindowViewHandlerBase.$("9k o\bm\fu9|j\b~\f9u\b`\fk9wIm|Ij\fk|9xq\fkImx9vmIp9lu zIzx"), (3 & 4) != 0);
        Module_A8CD24 local_022900310031 = this;
        local_022900310030.member_0266 = new StringSetting(EnchantReference.$("^/\\#_&"), WindowViewHandlerBase.$("j"));
        Module_A8CD24 local_022900310032 = this;
        local_02290038.C_0584 = new NumberSetting<Double>(EnchantReference.$("T.P;"), 5.0, 0.1, 30.0);
        Module_A8CD24 local_022900310033 = this;
        local_02290037.Rusherhack$284 = new NumberSetting<Double>(WindowViewHandlerBase.$(";x}t-|x"), 0.0, 0.0, 10.0);
        Module_A8CD24 local_022900310034 = this;
        local_02290037.member_01EB = new Timer();
        local_02290037.member_03E5 = n = 3 >> 2;
        Module_A8CD24 local_022900310035 = this;
        local_02290035.Rusherhack$154 = new Module_3DA9FF();
        String string2 = WindowViewHandlerBase.$("\r|xu");
        ((Module_A8CD24)((Object)TextConfiguration.createConfiguration((String)EnchantReference.$((String)"1A#\\/T0"), (String)string2))).TextHudElementImpl17 = textConfiguration = TextConfiguration.allowNewLines();
        BooleanSetting booleanSetting = local_02290035.Rusherhack$154;
        Setting[] settingArray = new Setting[4 ^ 5];
        settingArray[5 >> 3] = this.member_0266;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting2 = booleanSetting;
        Module_A8CD24 local_022900310036 = this;
        Module_A8CD24 local_022900310037 = local_022900310036;
        TextConfiguration textConfiguration2 = local_022900310036.TextHudElementImpl17;
        File file = Configuration.getFile();
        int n2 = File.exists();
        if (booleanSetting2 == null) {
            n2 = n2 == 0 ? 5 >> 2 : 0;
        }
        Module_A8CD24.ArgImpl3(n2 != 0);
        Module_A8CD24 local_022900310038 = this;
        int n3 = 5;
        Module_A8CD24 local_022900310039 = local_022900310038;
        Module_A8CD24.Render$9();
        Setting[] settingArray2 = new Setting[local_022900310038];
        settingArray2[5 >> 3] = this.C_04E7;
        settingArray2[5 >> 2] = this.RusherhackImpl44;
        settingArray2[2] = this.Rusherhack$154;
        settingArray2[3] = this.C_0584;
        settingArray2[4] = this.Rusherhack$284;
        Module.registerSettings(settingArray2);
    }

    private static /* synthetic */ boolean lambda$getRandomOnlinePlayer$4(class_640 ServerMetricsSamplersProvider) {
        String string = Module_A8CD24.i();
        class_640 class_6403 = ServerMetricsSamplersProvider;
        GameProfile gameProfile = class_640.getProfile();
        LocalPlayer class_7462 = Globals.mc.player;
        if (!GameProfile.equals((Object)LocalPlayer.getGameProfile())) {
            return 3 >> 1;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    private void BindManagerBaseImpl(String var1) {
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

    public ModuleCommand enemyCommand() {
        Module_A8CD24 local_02290032 = this;
        return new ModuleCommand$6(local_02290032, local_02290032);
    }

    public static void method_040F(String string) {
        Rusherhack$3 = string;
    }

    public static String i() {
        return Rusherhack$3;
    }

    static {
        e = new HashMap(13);
        Module_A8CD24.method_040F(null);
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

