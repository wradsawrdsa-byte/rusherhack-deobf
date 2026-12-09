/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.events.client.chat.EventChatMessage;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.impl.ŧ_0;
import org.rusherhack.client.impl.ȩ;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;

/*
 * Renamed from org.rusherhack.client.impl.œ
 */
public final class œ_0
extends ToggleableModule {
    private final String[] Ԛ;
    private final String[] Ԧ;
    private final String[] ɀ;
    private final String[] ǆ;
    private final String[] ѭ;
    private final String[] ԛ;
    private final String[] Ъ;
    private final String[] Ѡ;
    private final String[] C;
    private final String[] Ÿ;
    private final String[] ĺ;
    private final EnumSetting<ŧ_0> ƕ;
    private final String[] ϻ;
    private final String[] Җ;
    private final String[] Ԅ;
    private final String[] Ő;
    private final String[] Ο;
    private final String[] Л;
    private final String[] ή;
    private final String[] ɠ;
    private final String[] Լ;
    private final String[] Ԇ;
    private final String[] m;
    private final String[] Ǟ;
    private final String[] ȏ;
    private final String[] ϸ;
    private final String[] ε;
    private final String[] Ž;
    private final String[] œ;
    private final String[] ո;
    private final String[] Ή;
    private final String[] Ĺ;
    private final String[] ԥ;
    private final String[] Į;
    private final String[] У;
    private final String[] ț;
    private final String[] ˁ;
    private final String[] Ε;
    private final String[] պ;
    private static final Map e = new HashMap(13);

    /*
     * Exception decompiling
     */
    private String ǟ(String var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl30 : INVOKESTATIC - null : trying to set 6 previously set to 4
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
    private void н(EventChatMessage var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl63 : ALOAD - null : trying to set 88 previously set to 10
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

    public œ_0() {
        super(MathUtils.$("`}H__N}R"), WindowContentHandlerBase.$("\b.6Z<0\be 1Z)*e$ \b"), ModuleCategory.CHAT);
        œ_0 œ_02 = this;
        this.ƕ = new EnumSetting<ŧ_0>(MathUtils.$("QIxC"), ŧ_0.NHACK);
        String[] stringArray = new String[3];
        stringArray[5 >> 3] = WindowContentHandlerBase.$("⃻");
        stringArray[4 ^ 5] = MathUtils.$("➦");
        stringArray[2] = WindowContentHandlerBase.$("ｫ");
        this.ϻ = stringArray;
        String[] stringArray2 = new String[3];
        stringArray2[2 & 5] = MathUtils.$("₤");
        stringArray2[3 >> 1] = WindowContentHandlerBase.$("⟻");
        stringArray2[2] = MathUtils.$("Ｔ");
        this.Л = stringArray2;
        String[] stringArray3 = new String[3];
        stringArray3[2 & 5] = WindowContentHandlerBase.$("⃹");
        stringArray3[3 >> 1] = MathUtils.$("➤");
        stringArray3[2] = WindowContentHandlerBase.$("ｩ");
        this.Ĺ = stringArray3;
        String[] stringArray4 = new String[3];
        stringArray4[3 >> 2] = MathUtils.$("₢");
        stringArray4[2 ^ 3] = WindowContentHandlerBase.$("⟹");
        stringArray4[2] = MathUtils.$("Ｒ");
        this.Ε = stringArray4;
        String[] stringArray5 = new String[3];
        stringArray5[3 & 4] = WindowContentHandlerBase.$("⃿");
        stringArray5[4 ^ 5] = MathUtils.$("➢");
        stringArray5[2] = WindowContentHandlerBase.$("ｯ");
        this.œ = stringArray5;
        String string = ȩ.i();
        String[] stringArray6 = new String[3];
        stringArray6[5 >> 3] = MathUtils.$("₠");
        stringArray6[3 & 5] = WindowContentHandlerBase.$("⟿");
        stringArray6[2] = MathUtils.$("Ｐ");
        this.Ő = stringArray6;
        String[] stringArray7 = new String[3];
        stringArray7[3 ^ 3] = WindowContentHandlerBase.$("⃽");
        stringArray7[3 & 5] = MathUtils.$("➠");
        stringArray7[2] = WindowContentHandlerBase.$("ｭ");
        this.Ž = stringArray7;
        String[] stringArray8 = new String[3];
        stringArray8[3 & 4] = MathUtils.$("₮");
        stringArray8[3 >> 1] = WindowContentHandlerBase.$("⟽");
        stringArray8[2] = MathUtils.$("＾");
        this.ɀ = stringArray8;
        String[] stringArray9 = new String[3];
        stringArray9[3 >> 2] = WindowContentHandlerBase.$("⃳");
        stringArray9[3 >> 1] = MathUtils.$("➮");
        stringArray9[2] = WindowContentHandlerBase.$("｣");
        this.ո = stringArray9;
        String[] stringArray10 = new String[4];
        stringArray10[5 >> 3] = MathUtils.$("₦");
        stringArray10[2 ^ 3] = WindowContentHandlerBase.$(" ");
        stringArray10[2] = MathUtils.$("Ⓦ");
        stringArray10[3] = WindowContentHandlerBase.$("ｪ");
        this.ĺ = stringArray10;
        String[] stringArray11 = new String[2 ^ 3];
        stringArray11[3 >> 2] = MathUtils.$("Ｇ");
        this.C = stringArray11;
        String[] stringArray12 = new String[5];
        stringArray12[5 >> 3] = WindowContentHandlerBase.$("∱");
        stringArray12[3 & 5] = MathUtils.$("▷");
        stringArray12[2] = WindowContentHandlerBase.$("☟");
        stringArray12[3] = MathUtils.$(" ");
        stringArray12[4] = WindowContentHandlerBase.$("╺");
        this.Ԛ = stringArray12;
        String[] stringArray13 = new String[6];
        stringArray13[3 >> 2] = MathUtils.$("Ⓔ");
        stringArray13[5 >> 2] = WindowContentHandlerBase.$("ⓦ");
        stringArray13[2] = MathUtils.$("⓶");
        stringArray13[3] = WindowContentHandlerBase.$("［");
        stringArray13[4] = MathUtils.$("⓶");
        stringArray13[5] = WindowContentHandlerBase.$("［");
        this.m = stringArray13;
        String[] stringArray14 = new String[6];
        stringArray14[3 & 4] = MathUtils.$("Ⓕ");
        stringArray14[3 >> 1] = WindowContentHandlerBase.$("⒫");
        stringArray14[2] = MathUtils.$("､");
        stringArray14[3] = WindowContentHandlerBase.$("ⓧ");
        stringArray14[4] = MathUtils.$("⓷");
        stringArray14[5] = WindowContentHandlerBase.$("Ｘ");
        this.Լ = stringArray14;
        String[] stringArray15 = new String[3];
        stringArray15[3 & 4] = MathUtils.$("Ⓒ");
        stringArray15[3 & 5] = WindowContentHandlerBase.$("⒨");
        stringArray15[2] = MathUtils.$("･");
        this.Ѡ = stringArray15;
        String[] stringArray16 = new String[3];
        stringArray16[5 >> 3] = WindowContentHandlerBase.$("ⓥ");
        stringArray16[2 ^ 3] = MathUtils.$("⓵");
        stringArray16[2] = WindowContentHandlerBase.$("＾");
        this.У = stringArray16;
        String[] stringArray17 = new String[3];
        stringArray17[2 & 5] = MathUtils.$("⓲");
        stringArray17[2 ^ 3] = WindowContentHandlerBase.$("ⓚ");
        stringArray17[2] = MathUtils.$("｣");
        this.Ή = stringArray17;
        String[] stringArray18 = new String[3];
        stringArray18[3 >> 2] = WindowContentHandlerBase.$("＼");
        stringArray18[3 >> 1] = MathUtils.$("⓳");
        stringArray18[2] = WindowContentHandlerBase.$("ⓛ");
        this.ț = stringArray18;
        String[] stringArray19 = new String[3];
        stringArray19[5 >> 3] = MathUtils.$("⒄");
        stringArray19[5 >> 2] = WindowContentHandlerBase.$("⒬");
        stringArray19[2] = MathUtils.$("｡");
        this.Ԇ = stringArray19;
        String[] stringArray20 = new String[3];
        stringArray20[5 >> 3] = WindowContentHandlerBase.$("⒭");
        stringArray20[2 ^ 3] = MathUtils.$("⒅");
        stringArray20[2] = WindowContentHandlerBase.$("Ｒ");
        this.Ъ = stringArray20;
        String[] stringArray21 = new String[3];
        stringArray21[5 >> 3] = MathUtils.$("ｯ");
        stringArray21[2 ^ 3] = WindowContentHandlerBase.$("⒢");
        stringArray21[2] = MathUtils.$("⒂");
        this.Į = stringArray21;
        String[] stringArray22 = new String[3];
        stringArray22[3 ^ 3] = WindowContentHandlerBase.$("⒣");
        stringArray22[3 & 5] = MathUtils.$("⒃");
        stringArray22[2] = WindowContentHandlerBase.$("Ｐ");
        this.Ο = stringArray22;
        String[] stringArray23 = new String[3];
        stringArray23[3 >> 2] = MathUtils.$("ｭ");
        stringArray23[4 ^ 5] = WindowContentHandlerBase.$("ⓜ");
        stringArray23[2] = MathUtils.$("ｭ");
        this.ѭ = stringArray23;
        String[] stringArray24 = new String[3];
        stringArray24[3 ^ 3] = WindowContentHandlerBase.$("Ｖ");
        stringArray24[3 & 5] = MathUtils.$("⒁");
        stringArray24[2] = WindowContentHandlerBase.$("⒡");
        this.ԥ = stringArray24;
        String[] stringArray25 = new String[3];
        stringArray25[3 & 4] = MathUtils.$("⓺");
        stringArray25[3 >> 1] = WindowContentHandlerBase.$("ⓒ");
        stringArray25[2] = MathUtils.$("ｫ");
        this.ǆ = stringArray25;
        String[] stringArray26 = new String[3];
        stringArray26[2 & 5] = WindowContentHandlerBase.$("Ｔ");
        stringArray26[3 >> 1] = MathUtils.$("⒏");
        stringArray26[2] = WindowContentHandlerBase.$("⒧");
        this.Ÿ = stringArray26;
        String[] stringArray27 = new String[3];
        stringArray27[2 & 5] = MathUtils.$("⒌");
        stringArray27[3 >> 1] = WindowContentHandlerBase.$("⒤");
        stringArray27[2] = MathUtils.$("ｩ");
        this.ԛ = stringArray27;
        String[] stringArray28 = new String[3];
        stringArray28[3 >> 2] = WindowContentHandlerBase.$("⒥");
        stringArray28[3 & 5] = MathUtils.$("⒍");
        stringArray28[2] = WindowContentHandlerBase.$("Ｊ");
        this.ȏ = stringArray28;
        String[] stringArray29 = new String[3];
        stringArray29[3 & 4] = MathUtils.$("⒊");
        stringArray29[2 ^ 3] = WindowContentHandlerBase.$("⒚");
        stringArray29[2] = MathUtils.$("ｷ");
        this.Ԧ = stringArray29;
        String[] stringArray30 = new String[3];
        stringArray30[3 >> 2] = WindowContentHandlerBase.$("ⓗ");
        stringArray30[3 & 5] = MathUtils.$("Ⓡ");
        stringArray30[2] = WindowContentHandlerBase.$("Ｈ");
        this.Ԅ = stringArray30;
        String[] stringArray31 = new String[3];
        stringArray31[2 & 5] = MathUtils.$("ｵ");
        stringArray31[2 ^ 3] = WindowContentHandlerBase.$("ⓔ");
        stringArray31[2] = MathUtils.$("Ⓞ");
        this.ɠ = stringArray31;
        String[] stringArray32 = new String[3];
        stringArray32[3 & 4] = WindowContentHandlerBase.$("⒙");
        stringArray32[2 ^ 3] = MathUtils.$("⒉");
        stringArray32[2] = WindowContentHandlerBase.$("Ｎ");
        this.Ǟ = stringArray32;
        String[] stringArray33 = new String[3];
        stringArray33[0] = MathUtils.$("⒖");
        stringArray33[1] = WindowContentHandlerBase.$("⒞");
        stringArray33[2] = MathUtils.$("ｳ");
        this.ˁ = stringArray33;
        String[] stringArray34 = new String[3];
        stringArray34[0] = WindowContentHandlerBase.$("Ｌ");
        stringArray34[1] = MathUtils.$("⒗");
        stringArray34[2] = WindowContentHandlerBase.$("⒟");
        this.ε = stringArray34;
        String[] stringArray35 = new String[3];
        stringArray35[0] = MathUtils.$("Ⓚ");
        stringArray35[1] = WindowContentHandlerBase.$("Ⓢ");
        stringArray35[2] = MathUtils.$("ｱ");
        this.պ = stringArray35;
        String[] stringArray36 = new String[3];
        stringArray36[0] = WindowContentHandlerBase.$("Ｂ");
        stringArray36[1] = MathUtils.$("⒕");
        stringArray36[2] = WindowContentHandlerBase.$("⒝");
        this.ϸ = stringArray36;
        String[] stringArray37 = new String[3];
        stringArray37[0] = MathUtils.$("Ⓨ");
        stringArray37[1] = WindowContentHandlerBase.$("Ⓨ");
        stringArray37[2] = MathUtils.$("ｿ");
        this.Җ = stringArray37;
        String[] stringArray38 = new String[3];
        stringArray38[0] = WindowContentHandlerBase.$("＠");
        stringArray38[1] = MathUtils.$("⒓");
        stringArray38[2] = WindowContentHandlerBase.$("⒓");
        this.ή = stringArray38;
        œ_0 œ_03 = this;
        Setting[] settingArray = new Setting[1];
        settingArray[0] = this.ƕ;
        Module.registerSettings(settingArray);
    }

    @Override
    public String getMetadata() {
        EnumSetting<ŧ_0> enumSetting = this.ƕ;
        return EnumSetting.getDisplayValue();
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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

