/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.Timer;

public final class F
extends ToggleableModule {
    private final BooleanSetting Ґ;
    private final StringSetting ŉ;
    private final BooleanSetting Ȗ;
    private final StringSetting ɳ;
    private final Timer ǳ;
    private final BooleanSetting è;
    private final StringSetting x;
    private final BooleanSetting β;
    private final StringSetting Բ;
    private final BooleanSetting ӳ;
    private final NumberSetting<Float> Կ;
    private final StringSetting ш;
    private final BooleanSetting ց;
    private final BooleanSetting ǯ;
    private static final Map e = new HashMap(13);

    /*
     * Exception decompiling
     */
    @Subscribe
    private void Ђ(EventPacket$Receive var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl300 : DUP - null : trying to set 24 previously set to 26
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

    public F() {
        F f = this;
        F f2 = f;
        F f3 = f;
        F f4 = f;
        F f5 = f;
        super(CommandException.$("SOfU@_bVk"), Notification.$("b-W7N9W1@9O4ZxQ=S4ZxW75F+P9D=P"), ModuleCategory.CHAT);
        F f6 = this;
        f.β = new BooleanSetting(CommandException.$("}~Up[~yz[f"), Notification.$("\fQ1D?F**F(O!>L*?O7A9Ox@0B,5F+P9D=P"), 5 >> 3);
        F f7 = this;
        f6.ց = new BooleanSetting(CommandException.$("wwTfS}Ta"), Notification.$("\fQ1D?F**F+S7M+FxL65F6W1L67ExW0FxS4B!F*+6B5F"), 3 >> 1);
        F f8 = this;
        f.ŉ = new StringSetting(CommandException.$("FH{]u_`nwBf"), Notification.$("w=[,,K9WxN-P,:FxJ6,K=5F+P9D=,LxW*J?D=QxBxQ=S4Z"), "");
        F f9 = this;
        f.ш = new StringSetting(CommandException.$("@_bVk"), Notification.$("w0FxQ=P(L6P=>L*?O7A9Ox@0B,5F+P9D=P"), CommandException.$("rwV~U2a|[_O"));
        F f10 = this;
        f.Ȗ = new BooleanSetting(Notification.$("K1P(F*P"), CommandException.$("n`Su]wH2HwJ~C2\\}H2MzSaJwHa"), (2 ^ 3) != 0);
        F f11 = this;
        f.è = new BooleanSetting(Notification.$("e*J=M<P"), CommandException.$("hwJ~C2N}tH{_|^a"), 3 >> 1);
        F f12 = this;
        ((F)((Object)new StringSetting((String)Notification.$((String)"q=S4Z"), (String)CommandException.$((String)"nz_2HwIbU|IwtU`tH{_|^a"), (String)Notification.$((String)"\f5P?M9N=~xjxB5e*J?K,6L/xS4F9P=5F+P9D=5FxO9W=Q")))).ɳ = StringSetting.setNameVisible((2 & 5) != 0);
        F f13 = this;
        f.ǯ = new BooleanSetting(CommandException.$("WTwW{_a"), Notification.$("\nF(O!,LxF6F5J=P"), (2 ^ 3) != 0);
        F f14 = this;
        ((F)((Object)new StringSetting((String)CommandException.$((String)"@_bVk"), (String)Notification.$((String)"\fK=*F+S7M+FxE7QxF6F5J=P"), (String)CommandException.$((String)"=Wa]2a|[_OyCa")))).x = StringSetting.setNameVisible((2 & 5) != 0);
        F f15 = this;
        f.ӳ = new BooleanSetting(Notification.$("q9M<L5P"), CommandException.$("hwJ~C2N}`[|^}Wa"), 5 >> 2);
        F f16 = this;
        ((F)((Object)new StringSetting((String)Notification.$((String)"q=S4Z"), (String)CommandException.$((String)"FRw`_aJ}Ta_2\\}H2HsTvUbVsCwHa"), (String)Notification.$((String)"wN+Dxx6B5FK79Q=!L-xb*FxZ7VxQ=O=U9M,=M7V?KxW7:FxW=O4J6DxN=+V;KxW0J6D+")))).Բ = StringSetting.setNameVisible(5 >> 3);
        F f17 = this;
        f.Ґ = new BooleanSetting(CommandException.$("|}YgIQRwYy"), Notification.$("M4ZxW*J?D=QxT0J4FxM7WxB;W1U=O!,B:A=GxJ6W7,K=?B5F"), (3 & 4) != 0);
        F f18 = this;
        ((F)((Object)new NumberSetting<Float>((String)CommandException.$((String)"n`Su]wHV_~[k"), (String)Notification.$((String)"w0FxW1N=,LxT9J,1MxP=@7M<PxA=E7Q=:F1M?9A4FxW7*F(O!,LxB6L,K=QxN=P+B?F"), Float.valueOf((float)1.0f), Float.valueOf((float)0.0f), Float.valueOf((float)5.0f)))).Կ = NumberSetting.incremental(0.1);
        F f19 = this;
        f.ǳ = new Timer();
        BooleanSetting booleanSetting = f.β;
        Setting[] settingArray = new Setting[3];
        settingArray[5 >> 3] = this.ց;
        settingArray[5 >> 2] = this.ŉ;
        settingArray[2] = this.ш;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting2 = this.è;
        Setting[] settingArray2 = new Setting[3 & 5];
        settingArray2[3 & 4] = this.ɳ;
        Setting.addSubSettings(settingArray2);
        BooleanSetting booleanSetting3 = this.ǯ;
        Setting[] settingArray3 = new Setting[2 ^ 3];
        settingArray3[3 & 4] = this.x;
        Setting.addSubSettings(settingArray3);
        BooleanSetting booleanSetting4 = this.ӳ;
        Setting[] settingArray4 = new Setting[2 ^ 3];
        settingArray4[3 >> 2] = this.Բ;
        Setting.addSubSettings(settingArray4);
        BooleanSetting booleanSetting5 = this.Ȗ;
        Setting[] settingArray5 = new Setting[3];
        settingArray5[3 >> 2] = this.è;
        settingArray5[2 ^ 3] = this.ǯ;
        settingArray5[2] = this.ӳ;
        Setting.addSubSettings(settingArray5);
        F f20 = this;
        Setting[] settingArray6 = new Setting[4];
        settingArray6[3 >> 2] = this.β;
        settingArray6[5 >> 2] = this.Ȗ;
        settingArray6[2] = this.Ґ;
        settingArray6[3] = this.Կ;
        Module.registerSettings(settingArray6);
    }

    /*
     * Exception decompiling
     */
    private void Ä(String var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl53 : CHECKCAST - null : trying to set 4 previously set to 5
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

