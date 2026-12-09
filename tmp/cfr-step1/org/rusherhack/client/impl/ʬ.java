/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_3532
 *  net.minecraft.class_746
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.player.EventTravel;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.events.game.D;
import org.rusherhack.client.impl.Ű;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class ʬ
extends ToggleableModule {
    private final BooleanSetting Ŷ;
    private float ւ;
    private final BooleanSetting τ;
    private PlayerInput ļ;
    public static ʬ Ý;
    private final BooleanSetting γ;
    private int f;
    public final BooleanSetting ű;
    private static final Map e;

    /*
     * Exception decompiling
     */
    @Subscribe
    private void о(EventPlayerUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl160 : ALOAD_1 - null : trying to set 12 previously set to 15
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
    public boolean ȩ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl110 : ICONST_0 - null : trying to set 6 previously set to 7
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
    public boolean Լ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl77 : ICONST_0 - null : trying to set 2 previously set to 4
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
    private void ύ(D var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl175 : RETURN - null : trying to set 13 previously set to 14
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
    private void ԟ(EventInputTick var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl169 : RETURN - null : trying to set 11 previously set to 16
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

    public ʬ() {
        super(ElementBase.$("d7}+`"), StringCapture.$(":; \".;&,.##6o<?=&!;"), ModuleCategory.MOVEMENT);
        int n;
        ʬ ʬ2 = this;
        this.γ = new BooleanSetting(ElementBase.$("C$` f"), (3 & 4) != 0);
        ʬ ʬ3 = this;
        ʬ2.τ = new BooleanSetting(StringCapture.$(":; :\"?"), (2 & 5) != 0);
        ʬ ʬ4 = this;
        this.ű = new BooleanSetting(ElementBase.$("[(z,p,f w1}*z$x"), StringCapture.$("*;<o6 :o<?=&!;o&!o.##o+&=*,;& !<"), 3 >> 2);
        ʬ ʬ5 = this;
        this.Ŷ = new BooleanSetting(ElementBase.$("`7}&`"), StringCapture.$("\r6?.<<o<;=&,;*=o.!;&,'*.;<"), 3 >> 1);
        this.f = n = 3 >> 2;
        Ý = this;
        BooleanSetting booleanSetting = this.ű;
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[3 ^ 3] = this.Ŷ;
        Setting.addSubSettings(settingArray);
        ʬ ʬ6 = this;
        Setting[] settingArray2 = new Setting[3];
        settingArray2[3 & 4] = this.γ;
        settingArray2[3 & 5] = this.τ;
        settingArray2[2] = this.ű;
        Module.registerSettings(settingArray2);
    }

    public float Ӫ(PlayerInput playerInput) {
        float f;
        block32: {
            float f2;
            block30: {
                float f3;
                block31: {
                    PlayerInput playerInput2;
                    float f4;
                    block16: {
                        block17: {
                            float f5;
                            float f6;
                            block29: {
                                block23: {
                                    float f7;
                                    block25: {
                                        float f8;
                                        float f9;
                                        float f10;
                                        block28: {
                                            float f11;
                                            block26: {
                                                block27: {
                                                    float f12;
                                                    block24: {
                                                        float f13;
                                                        block18: {
                                                            block19: {
                                                                float f14;
                                                                block22: {
                                                                    float f15;
                                                                    block20: {
                                                                        block21: {
                                                                            ʬ ʬ2 = this;
                                                                            Setting[] settingArray = Ű.Ã();
                                                                            PlayerInput playerInput3 = playerInput;
                                                                            PlayerInput playerInput4 = playerInput3;
                                                                            f7 = PlayerInput.y();
                                                                            f4 = PlayerInput.x();
                                                                            playerInput2 = playerInput3;
                                                                            class_746 class_7462 = Globals.mc.field_1724;
                                                                            f2 = class_746.method_36454();
                                                                            float f16 = f7 - 0.0f;
                                                                            f3 = f16 == 0.0f ? 0 : (f16 > 0.0f ? 1 : -1);
                                                                            if (playerInput2 == null) break block16;
                                                                            if (f3 == false) break block17;
                                                                            float f17 = f4 - 0.0f;
                                                                            f13 = f17 == 0.0f ? 0 : (f17 > 0.0f ? 1 : -1);
                                                                            if (playerInput2 == null) break block18;
                                                                            if (f13 <= 0) break block19;
                                                                            float f18 = f7 - 0.0f;
                                                                            f15 = f18 == 0.0f ? 0 : (f18 > 0.0f ? 1 : -1);
                                                                            if (playerInput2 == null) break block20;
                                                                            if (f15 <= 0) break block21;
                                                                            f14 = -0.5f;
                                                                            break block22;
                                                                        }
                                                                        f14 = f7;
                                                                        if (playerInput2 == null) break block22;
                                                                        float f19 = f14 - 0.0f;
                                                                        f15 = f19 == 0.0f ? 0 : (f19 < 0.0f ? -1 : 1);
                                                                    }
                                                                    f14 = f15 < 0 ? 0.5f : 0.0f;
                                                                }
                                                                f2 += 90.0f * f14;
                                                                f6 = f7;
                                                                break block23;
                                                            }
                                                            f10 = f4;
                                                            f9 = 0.0f;
                                                            if (playerInput2 == null) break block24;
                                                            float f20 = f10 - f9;
                                                            f13 = f20 == 0.0f ? 0 : (f20 < 0.0f ? -1 : 1);
                                                        }
                                                        if (f13 >= 0) break block25;
                                                        f10 = f2;
                                                        f9 = -90.0f;
                                                    }
                                                    f11 = (f12 = f7 - 0.0f) == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1);
                                                    if (playerInput2 == null) break block26;
                                                    if (f11 <= 0) break block27;
                                                    f8 = -0.5f;
                                                    break block28;
                                                }
                                                f8 = f7;
                                                if (playerInput2 == null) break block28;
                                                float f21 = f8 - 0.0f;
                                                f11 = f21 == 0.0f ? 0 : (f21 < 0.0f ? -1 : 1);
                                            }
                                            f8 = f11 < 0 ? 0.5f : 0.0f;
                                        }
                                        f2 = f10 + f9 * f8;
                                    }
                                    f6 = f7;
                                }
                                f5 = 0.0f;
                                if (playerInput2 == null) break block29;
                                if (!(f6 < f5)) break block30;
                                float f22 = f2 + 180.0f;
                                f5 = f22;
                                f6 = f22;
                            }
                            f2 = f5;
                            return f6;
                        }
                        float f23 = f4 - 0.0f;
                        f3 = f23 == 0.0f ? 0 : (f23 > 0.0f ? 1 : -1);
                    }
                    if (playerInput2 == null) break block31;
                    if (f3 > 0) {
                        return f2 -= 90.0f;
                    }
                    f = f4;
                    if (playerInput2 == null) break block32;
                    float f24 = f - 0.0f;
                    f3 = f24 == 0.0f ? 0 : (f24 < 0.0f ? -1 : 1);
                }
                if (f3 < 0) {
                    f2 += 90.0f;
                }
            }
            f = f2;
        }
        return f;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void δ(EventPacket$Send var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl114 : RETURN - null : trying to set 8 previously set to 12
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
    private void Ƹ(EventTravel var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl77 : ALOAD_0 - null : trying to set 6 previously set to 7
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

    private float ų(float f) {
        float f2 = f;
        ʬ ʬ2 = this;
        float f3 = f2;
        return f3 + class_3532.method_15393((float)(ʬ2.ւ - f3));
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

